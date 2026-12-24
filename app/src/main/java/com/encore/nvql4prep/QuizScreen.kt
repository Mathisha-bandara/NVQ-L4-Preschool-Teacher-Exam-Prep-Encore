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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.encore.nvql4prep.data.Question
import com.encore.nvql4prep.ui.theme.*

@Composable
fun QuizScreen(
    question: Question,
    options: List<String>,
    questionNumber: Int,
    totalQuestions: Int,
    isExamMode: Boolean,
    initialSelectedAnswer: String?,
    onAnswerSelected: (String) -> Unit,
    onNextQuestion: () -> Unit,
    onEndExam: () -> Unit
) {
    var selectedAnswer by remember(question.key) {
        mutableStateOf(initialSelectedAnswer)
    }
    var isAnswerConfirmed by remember(question.key) {
        mutableStateOf(initialSelectedAnswer != null)
    }
    var showEndExamDialog by remember { mutableStateOf(false) }

    val colorScheme = MaterialTheme.colorScheme

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = EncoreGoldLight)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = if (isExamMode) "විභාග ප්‍රකාරය" else "පුහුණු ප්‍රකාරය",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = EncoreCharcoal
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "ප්‍රශ්නය $questionNumber / $totalQuestions",
                    style = MaterialTheme.typography.bodyLarge,
                    color = EncoreCharcoal
                )
                Spacer(modifier = Modifier.height(10.dp))
                LinearProgressIndicator(
                    progress = {
                        if (totalQuestions > 0) {
                            questionNumber.toFloat() / totalQuestions
                        } else 0f
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(7.dp),
                    color = EncoreGold,
                    trackColor = EncoreWhite
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = colorScheme.surface),
            border = BorderStroke(1.dp, EncoreGold.copy(alpha = 0.35f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "ප්‍රශ්නය",
                    style = MaterialTheme.typography.labelLarge,
                    color = EncoreGold,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = question.questionText,
                    style = MaterialTheme.typography.headlineSmall,
                    color = colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = "මූලාශ්‍ර පිටුව: ${question.sourcePage}",
                    style = MaterialTheme.typography.bodySmall,
                    color = colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        options.forEachIndexed { index, option ->
            val isSelected = selectedAnswer == option
            val isCorrectOption = option == question.correctAnswer

            val optionBackground = when {
                isAnswerConfirmed && isCorrectOption -> EncoreEmeraldLight
                isAnswerConfirmed && isSelected -> Color(0xFFFBE4E4)
                isSelected -> EncoreGoldLight
                else -> colorScheme.surface
            }
            val optionTextColor = when {
                isAnswerConfirmed && isCorrectOption -> CorrectGreen
                isAnswerConfirmed && isSelected -> IncorrectRed
                isSelected -> EncoreCharcoal
                else -> colorScheme.onSurface
            }
            val optionBorder = when {
                isAnswerConfirmed && isCorrectOption -> CorrectGreen
                isAnswerConfirmed && isSelected -> IncorrectRed
                isSelected -> EncoreGold
                else -> colorScheme.outlineVariant
            }
            val marker = when {
                isAnswerConfirmed && isCorrectOption -> "✓"
                isAnswerConfirmed && isSelected -> "✕"
                isSelected -> "●"
                else -> listOf("A", "B", "C", "D").getOrElse(index) { "•" }
            }

            OutlinedButton(
                onClick = {
                    if (!isAnswerConfirmed) selectedAnswer = option
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 5.dp),
                enabled = !isAnswerConfirmed,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(
                    if (isSelected || (isAnswerConfirmed && isCorrectOption)) 1.8.dp else 1.dp,
                    optionBorder
                ),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = optionBackground,
                    contentColor = optionTextColor,
                    disabledContainerColor = optionBackground,
                    disabledContentColor = optionTextColor
                ),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 13.dp)
            ) {
                Text(
                    text = "$marker   $option",
                    modifier = Modifier.fillMaxWidth(),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        if (!isAnswerConfirmed) {
            Button(
                onClick = {
                    selectedAnswer?.let { answer ->
                        onAnswerSelected(answer)
                        isAnswerConfirmed = true
                    }
                },
                enabled = selectedAnswer != null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = EncoreGold,
                    contentColor = EncoreCharcoal,
                    disabledContainerColor = colorScheme.surfaceVariant,
                    disabledContentColor = colorScheme.onSurfaceVariant
                )
            ) {
                Text("පිළිතුර තහවුරු කරන්න", fontWeight = FontWeight.Bold)
            }
        } else {
            val isCorrect = selectedAnswer == question.correctAnswer
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isCorrect) EncoreEmeraldLight else Color(0xFFFBE4E4)
                )
            ) {
                Text(
                    text = if (isCorrect) "නිවැරදියි! ✓" else "වැරදියි! ✕",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    color = if (isCorrect) CorrectGreen else IncorrectRed,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onNextQuestion,
            enabled = isAnswerConfirmed,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = EncoreEmerald,
                contentColor = EncoreWhite
            )
        ) {
            Text("ඊළඟ ප්‍රශ්නය", fontWeight = FontWeight.Bold)
        }

        if (isExamMode) {
            Spacer(modifier = Modifier.height(10.dp))
            TextButton(
                onClick = { showEndExamDialog = true },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.textButtonColors(contentColor = IncorrectRed)
            ) {
                Text("විභාගය අවසන් කරන්න")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
    }

    if (showEndExamDialog) {
        AlertDialog(
            onDismissRequest = { showEndExamDialog = false },
            title = { Text("විභාගය අවසන් කරන්නද?") },
            text = {
                Text(
                    "තවම පිළිතුරු නොදුන් ප්‍රශ්නවලට ලකුණු නොලැබේ. " +
                        "ඔබට දැන් ප්‍රතිඵල බැලීමට අවශ්‍යද?"
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showEndExamDialog = false
                        onEndExam()
                    }
                ) {
                    Text("අවසන් කරන්න")
                }
            },
            dismissButton = {
                TextButton(onClick = { showEndExamDialog = false }) {
                    Text("නැවත යන්න")
                }
            }
        )
    }
}
