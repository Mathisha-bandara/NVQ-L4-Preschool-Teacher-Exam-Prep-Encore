
package com.encore.nvql4prep

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.encore.nvql4prep.data.QuestionPool
import com.encore.nvql4prep.ui.theme.*

@Composable
fun PoolSelectionScreen(
    pools: List<QuestionPool>,
    questionCounts: Map<String, Int>,
    onPoolSelected: (String) -> Unit,
    onViewPdf: (String) -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            text = "ප්‍රශ්න එකතුව තෝරන්න",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = EncoreCharcoal
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "ඔබට අධ්‍යයනය කිරීමට අවශ්‍ය පාඩම තෝරන්න.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            items(pools) { pool ->
                val questionCount = questionCounts[pool.id] ?: 0
                val hasQuestions = questionCount > 0
                val hasPdf = pool.pdfAssetPath != null

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        if (hasQuestions) {
                            onPoolSelected(pool.id)
                        }
                    },
                    enabled = hasQuestions,
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = EncoreWhite,
                        disabledContainerColor = EncoreIvory
                    ),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        if (hasQuestions) EncoreGold.copy(alpha = 0.45f)
                        else EncoreIvory
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 2.dp
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp)
                    ) {
                        Text(
                            text = pool.title,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = EncoreCharcoal
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = pool.description,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                        ) {
                            Surface(
                                color = EncoreGoldLight,
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = "$questionCount ප්‍රශ්න",
                                    modifier = Modifier.padding(
                                        horizontal = 12.dp,
                                        vertical = 6.dp
                                    ),
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.SemiBold,
                                    color = EncoreCharcoal
                                )
                            }

                            Text(
                                text = if (hasQuestions) "අධ්‍යයනයට සූදානම්" else "ප්‍රශ්න නැත",
                                style = MaterialTheme.typography.labelMedium,
                                color = if (hasQuestions) EncoreEmerald else IncorrectRed
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        HorizontalDivider(color = EncoreIvory)

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "අධ්‍යයන PDF",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.SemiBold,
                                    color = EncoreCharcoal
                                )

                                Text(
                                    text = if (hasPdf) {
                                        "PDF ලබා ගත හැක"
                                    } else {
                                        "PDF ලබා ගත නොහැක"
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = if (hasPdf) EncoreEmerald else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            TextButton(
                                onClick = { onViewPdf(pool.id) },
                                enabled = hasPdf,
                                colors = ButtonDefaults.textButtonColors(
                                    contentColor = EncoreGold,
                                    disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            ) {
                                Text(
                                    text = "PDF බලන්න / සුරකින්න",
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = EncoreCharcoal
            )
        ) {
            Text("ආපසු යන්න")
        }
    }
}
