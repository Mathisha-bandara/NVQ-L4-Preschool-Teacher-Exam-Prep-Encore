package com.encore.nvql4prep

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.encore.nvql4prep.data.QuestionPools
import com.encore.nvql4prep.ui.theme.*

@Composable
fun SessionSetupScreen(
    isExamMode: Boolean,
    questionCounts: Map<String, Int>,
    onStartSession: (Int, List<String>) -> Unit,
    onViewPdf: (String) -> Unit,
    onBack: () -> Unit
) {
    var questionCount by remember { mutableFloatStateOf(10f) }
    var selectedPoolIds by remember {
        mutableStateOf(setOf(QuestionPools.FIRST_POOL_ID))
    }

    val selectedQuestionTotal = QuestionPools.all
        .filter { it.id in selectedPoolIds }
        .sumOf { questionCounts[it.id] ?: 0 }
        .coerceAtLeast(1)

    LaunchedEffect(selectedPoolIds, selectedQuestionTotal) {
        questionCount = questionCount
            .coerceAtMost(selectedQuestionTotal.toFloat())
            .coerceAtLeast(1f)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = if (isExamMode) "විභාග මාදිලිය" else "පුහුණු මාදිලිය",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = EncoreCharcoal
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (isExamMode) {
                "ඔබගේ විභාග සැසිය සකස් කරන්න."
            } else {
                "ඔබගේ පුහුණු සැසිය සකස් කරන්න."
            },
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(22.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            border = BorderStroke(1.dp, EncoreGold.copy(alpha = 0.4f))
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "ප්‍රශ්න එකතු තෝරන්න",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = EncoreCharcoal
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "එකතු එකක් හෝ කිහිපයක් තෝරාගත හැක.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(10.dp))

                QuestionPools.all.forEach { pool ->
                    val checked = pool.id in selectedPoolIds
                    val count = questionCounts[pool.id] ?: 0

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = checked,
                            onCheckedChange = { isChecked ->
                                selectedPoolIds = if (isChecked) {
                                    selectedPoolIds + pool.id
                                } else {
                                    selectedPoolIds - pool.id
                                }
                            },
                            colors = CheckboxDefaults.colors(
                                checkedColor = EncoreGold,
                                checkmarkColor = EncoreCharcoal
                            )
                        )

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = pool.title,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = EncoreCharcoal
                            )
                            Text(
                                text = "$count ප්‍රශ්න",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = if (pool.pdfAssetPath != null) {
                                    "අධ්‍යයන PDF ලබා ගත හැක"
                                } else {
                                    "අධ්‍යයන PDF ලබා ගත නොහැක"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = if (pool.pdfAssetPath != null) {
                                    EncoreEmerald
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                }
                            )
                        }

                        TextButton(
                            onClick = { onViewPdf(pool.id) },
                            enabled = pool.pdfAssetPath != null,
                            colors = ButtonDefaults.textButtonColors(
                                contentColor = EncoreGold
                            )
                        ) {
                            Text("PDF බලන්න")
                        }
                    }

                    if (pool != QuestionPools.all.last()) {
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    }
                }

                if (selectedPoolIds.isEmpty()) {
                    Text(
                        text = "කරුණාකර අවම වශයෙන් එක් ප්‍රශ්න එකතුවක් තෝරන්න.",
                        style = MaterialTheme.typography.bodySmall,
                        color = IncorrectRed
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = EncoreIvory)
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "ප්‍රශ්න ගණන",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = EncoreCharcoal
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = questionCount.toInt().toString(),
                    style = MaterialTheme.typography.displayLarge,
                    fontWeight = FontWeight.Bold,
                    color = EncoreGold
                )

                Text(
                    text = "ප්‍රශ්න",
                    style = MaterialTheme.typography.bodyLarge,
                    color = EncoreCharcoal
                )

                Spacer(modifier = Modifier.height(12.dp))

                Slider(
                    value = questionCount,
                    onValueChange = { questionCount = it },
                    valueRange = 1f..selectedQuestionTotal.toFloat(),
                    steps = 0,
                    enabled = selectedPoolIds.isNotEmpty(),
                    colors = SliderDefaults.colors(
                        thumbColor = EncoreGold,
                        activeTrackColor = EncoreGold,
                        inactiveTrackColor = EncoreGoldLight
                    )
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("1", color = EncoreCharcoal)
                    Text(
                        "උපරිම $selectedQuestionTotal",
                        color = EncoreCharcoal
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(26.dp))

        Button(
            onClick = {
                onStartSession(
                    questionCount.toInt().coerceIn(1, selectedQuestionTotal),
                    selectedPoolIds.toList()
                )
            },
            enabled = selectedPoolIds.isNotEmpty(),
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = EncoreGold,
                contentColor = EncoreCharcoal
            )
        ) {
            Text("ආරම්භ කරන්න", fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, EncoreGold),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = EncoreCharcoal
            )
        ) {
            Text("ආපසු යන්න")
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}
