
package com.encore.nvql4prep

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.encore.nvql4prep.ui.theme.*

@Composable
fun SplashScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(EncoreWhite)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "ENCORE",
            fontSize = 38.sp,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 5.sp,
            color = EncoreGold
        )

        Spacer(modifier = Modifier.height(10.dp))

        Box(
            modifier = Modifier
                .width(65.dp)
                .height(3.dp)
                .background(
                    EncoreGold,
                    RoundedCornerShape(50.dp)
                )
        )

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "NVQ L4 PREP",
            style = MaterialTheme.typography.titleMedium,
            letterSpacing = 3.sp,
            color = EncoreCharcoal
        )

        Spacer(modifier = Modifier.height(42.dp))

        CircularProgressIndicator(
            modifier = Modifier.size(30.dp),
            color = EncoreGold,
            strokeWidth = 3.dp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Preparing your learning experience...",
            style = MaterialTheme.typography.bodySmall,
            color = EncoreCharcoal.copy(alpha = 0.65f)
        )
    }
}
