
package com.encore.nvql4prep

import android.graphics.Bitmap
import android.graphics.pdf.PdfRenderer
import android.os.ParcelFileDescriptor
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.encore.nvql4prep.ui.theme.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import kotlinx.coroutines.launch

@Composable
fun PdfViewerScreen(
    pdfAssetPath: String?,
    onBack: () -> Unit
) {
    val context = LocalContext.current

    val scope = rememberCoroutineScope()
    var isSavingPdf by remember { mutableStateOf(false) }

    var pageBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var pageCount by remember { mutableIntStateOf(0) }
    var currentPage by remember { mutableIntStateOf(0) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val saveLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/pdf")
    ) { uri ->
        if (uri != null && pdfAssetPath != null) {
            isSavingPdf = true

            scope.launch {
                try {
                    withContext(Dispatchers.IO) {
                        context.assets.open(pdfAssetPath).use { input ->
                            context.contentResolver.openOutputStream(uri)?.use { output ->
                                input.copyTo(output)
                            } ?: throw Exception("Unable to open output")
                        }
                    }
                } catch (e: Exception) {
                    errorMessage = "PDF ගොනුව සුරැකීමට නොහැකි විය."
                } finally {
                    isSavingPdf = false
                }
            }
        }
    }

    LaunchedEffect(pdfAssetPath, currentPage) {
        pageBitmap = null
        errorMessage = null

        if (pdfAssetPath == null) {
            errorMessage = "මෙම පාඩම සඳහා PDF ගොනුවක් ලබා ගත නොහැක."
        } else {
            try {
                val result = withContext(Dispatchers.IO) {
                    val file = File(context.cacheDir, "preview.pdf")

                    context.assets.open(pdfAssetPath).use { input ->
                        file.outputStream().use { output ->
                            input.copyTo(output)
                        }
                    }

                    val descriptor = ParcelFileDescriptor.open(
                        file,
                        ParcelFileDescriptor.MODE_READ_ONLY
                    )

                    val renderer = PdfRenderer(descriptor)
                    val count = renderer.pageCount

                    val bitmap = if (count > 0 && currentPage < count) {
                        renderer.openPage(currentPage).use { page ->
                            val width = 1200
                            val height = (width * page.height) / page.width

                            Bitmap.createBitmap(
                                width,
                                height,
                                Bitmap.Config.ARGB_8888
                            ).also { bitmap ->
                                page.render(
                                    bitmap,
                                    null,
                                    null,
                                    PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY
                                )
                            }
                        }
                    } else {
                        null
                    }

                    renderer.close()
                    descriptor.close()

                    Pair(count, bitmap)
                }

                pageCount = result.first
                pageBitmap = result.second

            } catch (e: Exception) {
                errorMessage = "PDF ගොනුව විවෘත කිරීමට නොහැකි විය."
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "අධ්‍යයන PDF",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = EncoreCharcoal
                )

                Text(
                    text = "ඔබගේ පාඩම් මූලාශ්‍රය",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            TextButton(
                onClick = onBack,
                colors = ButtonDefaults.textButtonColors(
                    contentColor = EncoreGold
                )
            ) {
                Text("ආපසු")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (pdfAssetPath != null) {
            Button(
                onClick = {
                    saveLauncher.launch(
                        pdfAssetPath.substringAfterLast("/")
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !isSavingPdf
            ) {
                if (isSavingPdf) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        strokeWidth = 2.dp
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text("සුරකිමින්...")
                } else {
                    Text("PDF පිටපතක් සුරකින්න")
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = EncoreIvory
            ),
            border = androidx.compose.foundation.BorderStroke(
                1.dp,
                EncoreGold.copy(alpha = 0.3f)
            )
        ) {
            when {
                errorMessage != null -> {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(20.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = errorMessage!!,
                            style = MaterialTheme.typography.bodyLarge,
                            color = IncorrectRed
                        )
                    }
                }

                pageBitmap != null -> {
                    Image(
                        bitmap = pageBitmap!!.asImageBitmap(),
                        contentDescription = "PDF පිටුව ${currentPage + 1}",
                        modifier = Modifier
                            .fillMaxWidth()
                            .verticalScroll(rememberScrollState())
                    )
                }

                else -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            CircularProgressIndicator(
                                color = EncoreGold
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = "PDF පිටුව සකස් කරමින්...",
                                color = EncoreCharcoal,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (pageCount > 0 && errorMessage == null) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = { currentPage-- },
                    enabled = currentPage > 0,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = EncoreCharcoal
                    )
                ) {
                    Text("පෙර පිටුව")
                }

                Surface(
                    color = EncoreGoldLight,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = "${currentPage + 1} / $pageCount",
                        modifier = Modifier.padding(
                            horizontal = 16.dp,
                            vertical = 9.dp
                        ),
                        fontWeight = FontWeight.Bold,
                        color = EncoreCharcoal
                    )
                }

                OutlinedButton(
                    onClick = { currentPage++ },
                    enabled = currentPage < pageCount - 1,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = EncoreCharcoal
                    )
                ) {
                    Text("ඊළඟ පිටුව")
                }
            }
        }
    }
}
