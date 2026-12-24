
package com.encore.nvql4prep

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight
import com.encore.nvql4prep.data.Question
import com.encore.nvql4prep.ui.theme.*
import androidx.compose.ui.graphics.Color

@Composable
fun ReviewScreen(
    incorrectQuestions: List<Question>,
    selectedAnswers: Map<String, String>,
    optionOrders: Map<String, List<String>>,
    onReturnHome: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        // Screen heading
        Text(
            text = "වැරදි පිළිතුරු සමාලෝචනය",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = EncoreCharcoal
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "ඔබ වැරදි ලෙස පිළිතුරු දුන් ප්‍රශ්න නැවත අධ්‍යයනය කරන්න.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Incorrect answer summary
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = EncoreIvory
            ),
            border = BorderStroke(
                1.dp,
                EncoreOrange.copy(alpha = 0.35f)
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Text(
                    text = "වැරදි පිළිතුරු ගණන",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = EncoreCharcoal
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "${incorrectQuestions.size}",
                    style = MaterialTheme.typography.displayMedium,
                    fontWeight = FontWeight.Bold,
                    color = IncorrectRed
                )

                Text(
                    text = "මෙම සැසියේදී වැරදි වූ ප්‍රශ්න",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Empty review state
        if (incorrectQuestions.isEmpty()) {

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = EncoreEmeraldLight
                )
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Text(
                        text = "විශිෂ්ටයි! 🎉",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = CorrectGreen
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "මෙම සැසියේ වැරදි පිළිතුරු නොමැත.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = EncoreCharcoal
                    )
                }
            }

        } else {

            // Individual incorrect question cards
            incorrectQuestions.forEachIndexed { index, question ->

                val selectedAnswer = selectedAnswers[question.key]

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    border = BorderStroke(
                        1.dp,
                        EncoreGold.copy(alpha = 0.3f)
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 1.dp
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        // Question number and incorrect status
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "ප්‍රශ්නය ${index + 1}",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = EncoreCharcoal
                            )

                            Surface(
                                shape = RoundedCornerShape(20.dp),
                                color = Color(0xFFFBE4E4)
                            ) {
                                Text(
                                    text = "✕ වැරදියි",
                                    modifier = Modifier.padding(
                                        horizontal = 10.dp,
                                        vertical = 5.dp
                                    ),
                                    color = IncorrectRed,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Actual question
                        Text(
                            text = question.questionText,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Spacer(modifier = Modifier.height(18.dp))

                        // Preserve original randomized option order
                        (optionOrders[question.key] ?: question.options)
                            .forEach { option ->

                                val isSelected = option == selectedAnswer
                                val isCorrect = option == question.correctAnswer

                                val backgroundColor = when {
                                    isCorrect -> EncoreEmeraldLight
                                    isSelected -> Color(0xFFFBE4E4)
                                    else -> MaterialTheme.colorScheme.surfaceVariant
                                }

                                val textColor = when {
                                    isCorrect -> CorrectGreen
                                    isSelected -> IncorrectRed
                                    else -> MaterialTheme.colorScheme.onSurface
                                }

                                val label = when {
                                    isCorrect -> "✓ නිවැරදි පිළිතුර"
                                    isSelected -> "✕ ඔබ තෝරාගත් පිළිතුර"
                                    else -> null
                                }

                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp),
                                    color = backgroundColor,
                                    border = if (isCorrect || isSelected) {
                                        BorderStroke(
                                            1.dp,
                                            textColor.copy(alpha = 0.45f)
                                        )
                                    } else {
                                        null
                                    }
                                ) {
                                    Column(
                                        modifier = Modifier.padding(12.dp)
                                    ) {
                                        if (label != null) {
                                            Text(
                                                text = label,
                                                style = MaterialTheme.typography.labelLarge,
                                                fontWeight = FontWeight.Bold,
                                                color = textColor
                                            )

                                            Spacer(
                                                modifier = Modifier.height(5.dp)
                                            )
                                        }

                                        Text(
                                            text = option,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = textColor
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(8.dp))
                            }

                        Spacer(modifier = Modifier.height(8.dp))

                        HorizontalDivider(
                            color = MaterialTheme.colorScheme.outlineVariant
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // Original PDF page reference
                        Text(
                            text = "මූලාශ්‍ර PDF පිටුව: ${question.sourcePage}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Return home
        Button(
            onClick = onReturnHome,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = EncoreGold,
                contentColor = EncoreCharcoal
            )
        ) {
            Text(
                text = "ප්‍රධාන පිටුවට යන්න",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}
