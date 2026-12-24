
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.encore.nvql4prep.data.QuizResult
import com.encore.nvql4prep.ui.theme.*

@Composable
fun ResultScreen(
    result: QuizResult,
    onReviewIncorrect: () -> Unit,
    onReturnHome: () -> Unit
) {
    val isSuccessful = result.percentage >= 50

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "ඔබගේ ප්‍රතිඵල",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = EncoreCharcoal
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Score card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = EncoreIvory
            ),
            border = BorderStroke(
                1.dp,
                EncoreGold.copy(alpha = 0.4f)
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = if (isSuccessful) "හොඳින් කළා!" else "දිගටම උත්සාහ කරන්න!",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = if (isSuccessful) EncoreEmerald else EncoreOrange
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "${result.percentage}%",
                    style = MaterialTheme.typography.displayLarge,
                    fontWeight = FontWeight.Bold,
                    color = EncoreGold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "ඔබ ලබාගත් ලකුණු ප්‍රතිශතය",
                    style = MaterialTheme.typography.bodyMedium,
                    color = EncoreCharcoal
                )

                Spacer(modifier = Modifier.height(20.dp))

                LinearProgressIndicator(
                    progress = {
                        (result.percentage.coerceIn(0, 100) / 100f)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(9.dp),
                    color = if (isSuccessful) EncoreEmerald else EncoreOrange,
                    trackColor = EncoreWhite
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Result statistics
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            border = BorderStroke(
                1.dp,
                MaterialTheme.colorScheme.outlineVariant
            )
        ) {
            Column(
                modifier = Modifier.padding(18.dp)
            ) {
                Text(
                    text = "ප්‍රතිඵල සාරාංශය",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = EncoreCharcoal
                )

                Spacer(modifier = Modifier.height(16.dp))

                ResultRow(
                    label = "මුළු ප්‍රශ්න",
                    value = result.totalQuestions.toString(),
                    valueColor = EncoreCharcoal
                )

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 12.dp),
                    color = EncoreIvory
                )

                ResultRow(
                    label = "පිළිතුරු ලබා දුන් ප්‍රශ්න",
                    value = result.answeredQuestions.toString(),
                    valueColor = EncoreCharcoal
                )

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 12.dp),
                    color = EncoreIvory
                )

                ResultRow(
                    label = "නිවැරදි පිළිතුරු",
                    value = result.correctAnswers.toString(),
                    valueColor = CorrectGreen
                )

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 12.dp),
                    color = EncoreIvory
                )

                ResultRow(
                    label = "වැරදි පිළිතුරු",
                    value = result.incorrectAnswers.toString(),
                    valueColor = IncorrectRed
                )
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // Review incorrect answers
        if (result.incorrectQuestionKeys.isNotEmpty()) {
            Button(
                onClick = onReviewIncorrect,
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
                    text = "වැරදි පිළිතුරු නැවත බලන්න",
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(12.dp))
        }

        // Return home
        OutlinedButton(
            onClick = onReturnHome,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, EncoreGold),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = EncoreCharcoal
            )
        ) {
            Text(
                text = "ප්‍රධාන පිටුවට යන්න",
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
private fun ResultRow(
    label: String,
    value: String,
    valueColor: androidx.compose.ui.graphics.Color
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = EncoreCharcoal
        )

        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = valueColor
        )
    }
}
