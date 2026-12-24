
package com.encore.nvql4prep

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.encore.nvql4prep.data.ProgressStorage
import com.encore.nvql4prep.data.QuizRepository
import com.encore.nvql4prep.ui.theme.*
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            NVQL4PrepTheme {
                NVQL4PrepApp()
            }
        }
    }
}

@Composable
fun HomeScreen(
    onPracticeClick: () -> Unit,
    onExamClick: () -> Unit
) {
    val context = LocalContext.current

    val progress = remember {
        ProgressStorage(context).getProgress()
    }

    val totalQuestions = remember {
        QuizRepository().getAllQuestions().size
    }

    val progressPercentage = if (totalQuestions > 0) {
        ((progress.uniqueQuestionsAttempted.toFloat() /
                totalQuestions) * 100).toInt().coerceIn(0, 100)
    } else {
        0
    }

    Scaffold(
        containerColor = EncoreIvory
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 22.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            // ENCORE BRANDING

            Column(
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = "ENCORE",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = EncoreGold
                )

                Text(
                    text = "NVQ L4 PREP",
                    style = MaterialTheme.typography.labelLarge,
                    color = EncoreCharcoal,
                    letterSpacing = 2.sp
                )
            }

            // WELCOME CARD

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                EncoreCharcoal,
                                Color(0xFF34302A)
                            )
                        ),
                        shape = RoundedCornerShape(24.dp)
                    )
                    .padding(24.dp)
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(13.dp)
                ) {

                    Text(
                        text = "YOUR LEARNING JOURNEY",
                        style = MaterialTheme.typography.labelLarge,
                        color = EncoreGold,
                        letterSpacing = 1.5.sp
                    )

                    Text(
                        text = "NVQ Level 4\nPreschool Teacher\nExam Prep",
                        style = MaterialTheme.typography.headlineMedium,
                        color = EncoreWhite
                    )

                    Text(
                        text = "දැනුම වර්ධනය කරගනිමින් සාර්ථකත්වය කරා යමු.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = EncoreWhite.copy(alpha = 0.85f)
                    )

                    Spacer(modifier = Modifier.height(2.dp))

                    Surface(
                        shape = RoundedCornerShape(50.dp),
                        color = EncoreGold.copy(alpha = 0.16f)
                    ) {
                        Text(
                            text = "OFFLINE  •  LEARN AT YOUR PACE",
                            modifier = Modifier.padding(
                                horizontal = 13.dp,
                                vertical = 8.dp
                            ),
                            style = MaterialTheme.typography.labelSmall,
                            color = EncoreGold,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            // MODE SELECTION

            Column(
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Text(
                    text = "ඔබේ ඉගෙනුම් මාදිලිය තෝරන්න",
                    style = MaterialTheme.typography.titleLarge,
                    color = EncoreCharcoal
                )

                Text(
                    text = "Choose how you want to practise today.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF737373)
                )
            }

            ModeCard(
                title = "පුහුණු මාදිලිය",
                subtitle = "Practice Mode",
                description = "පිළිතුර තෝරා තහවුරු කළ පසු නිවැරදිදැයි දැනගන්න.",
                buttonText = "පුහුණුව ආරම්භ කරන්න",
                accentColor = EncoreEmerald,
                buttonTextColor = EncoreWhite,
                onClick = onPracticeClick
            )

            ModeCard(
                title = "විභාග මාදිලිය",
                subtitle = "Exam Mode",
                description = "සියලු ප්‍රශ්න අවසන් කළ පසු ප්‍රතිඵල බලන්න.",
                buttonText = "විභාගය ආරම්භ කරන්න",
                accentColor = EncoreOrange,
                buttonTextColor = EncoreCharcoal,
                onClick = onExamClick
            )

            // LEARNING PROGRESS

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(
                    containerColor = EncoreWhite
                ),
                border = BorderStroke(
                    1.dp,
                    EncorePurple.copy(alpha = 0.18f)
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 2.dp
                )
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(17.dp)
                ) {

                    Column(
                        verticalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Text(
                            text = "ඔබේ ප්‍රගතිය",
                            style = MaterialTheme.typography.titleLarge,
                            color = EncoreCharcoal
                        )

                        Text(
                            text = "Your Learning Progress",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFF737373)
                        )
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(3.dp)
                            .background(
                                brush = Brush.horizontalGradient(
                                    colors = listOf(
                                        EncoreGold,
                                        EncorePurple,
                                        EncoreEmerald
                                    )
                                ),
                                shape = RoundedCornerShape(50.dp)
                            )
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        ProgressItem(
                            label = "ප්‍රශ්න",
                            value = "${progress.uniqueQuestionsAttempted}/$totalQuestions",
                            accentColor = EncoreEmerald
                        )

                        ProgressItem(
                            label = "සැසි",
                            value = "${progress.completedSessions}",
                            accentColor = EncorePurple
                        )

                        ProgressItem(
                            label = "ආවරණය",
                            value = "$progressPercentage%",
                            accentColor = EncoreGold
                        )
                    }
                }
            }

            // FOOTER

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 5.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Made with care  •  ENCORE",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF858585)
                )
            }
        }
    }
}

@Composable
fun ModeCard(
    title: String,
    subtitle: String,
    description: String,
    buttonText: String,
    accentColor: Color,
    buttonTextColor: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = EncoreWhite
        ),
        border = BorderStroke(
            1.dp,
            accentColor.copy(alpha = 0.20f)
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column {

            // Coloured gradient highlight

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(5.dp)
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(
                                accentColor.copy(alpha = 0.65f),
                                accentColor,
                                accentColor.copy(alpha = 0.80f)
                            )
                        )
                    )
            )

            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                Text(
                    text = subtitle.uppercase(),
                    style = MaterialTheme.typography.labelLarge,
                    color = accentColor,
                    letterSpacing = 1.2.sp
                )

                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = EncoreCharcoal
                )

                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF666666)
                )

                Spacer(modifier = Modifier.height(3.dp))

                Button(
                    onClick = onClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(13.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = accentColor,
                        contentColor = buttonTextColor
                    )
                ) {
                    Text(
                        text = buttonText,
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}

@Composable
fun ProgressItem(
    label: String,
    value: String,
    accentColor: Color
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge,
            color = accentColor,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = Color(0xFF737373)
        )
    }
}
