package com.bhagaur.bubbleorbitblast

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bhagaur.bubbleorbitblast.ui.theme.BubbleOrbitBlastTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BubbleOrbitBlastTheme {
                var showSplashScreen by remember { mutableStateOf(true) }

                if (showSplashScreen) {
                    SplashScreen(onTimeout = { showSplashScreen = false })
                } else {
                    GameScreen(onGoToMainMenu = { showSplashScreen = true })
                }
            }
        }
    }
}

@Composable
fun SplashScreen(onTimeout: () -> Unit) {
    val gradientStart = Color(0xFF6A1B9A) // Darker purple
    val gradientEnd = Color(0xFF1A237E)   // Darker blue

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(gradientStart, gradientEnd))),
        contentAlignment = Alignment.Center
    ) {
        // Draw circles
        Canvas(modifier = Modifier.fillMaxSize()) {
            val purpleCircle = Color(0x33BBDEFB) // Light blue, semi-transparent
            val blueCircle = Color(0x33CE93D8)  // Light purple, semi-transparent

            // Top-left circle
            drawCircle(
                color = purpleCircle,
                radius = size.width * 0.3f,
                center = Offset(size.width * 0.1f, size.height * 0.2f)
            )

            // Bottom-right circle
            drawCircle(
                color = blueCircle,
                radius = size.width * 0.4f,
                center = Offset(size.width * 0.9f, size.height * 0.8f)
            )

            // Another circle (adjust as needed based on the image)
            drawCircle(
                color = purpleCircle,
                radius = size.width * 0.25f,
                center = Offset(size.width * 0.7f, size.height * 0.5f)
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "BUBBLE\nORBIT BLAST",
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                ),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(16.dp)
            )

            Spacer(modifier = Modifier.height(64.dp))

            // Tap to Start Button
            val buttonGradientStart = Color(0xFFBBDEFB).copy(alpha = 0.5f) // Light blue, semi-transparent
            val buttonGradientEnd = Color(0xFFCE93D8).copy(alpha = 0.5f)   // Light purple, semi-transparent

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(24.dp))
                    .background(Brush.horizontalGradient(listOf(buttonGradientStart, buttonGradientEnd)))
                    .clickable { onTimeout() }
                    .padding(horizontal = 32.dp, vertical = 16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "TAP TO START",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            }
        }
    }
}

@Composable
fun GameScreen(onGoToMainMenu: () -> Unit) {
    var isPaused by remember { mutableStateOf(false) }
    var isGameOver by remember { mutableStateOf(false) }
    var score by remember { mutableStateOf(570) } // Example score
    val darkBlue = Color(0xFF1A237E)
    val lightBlue = Color(0xFF81D4FA)
    val pink = Color(0xFFF48FB1)
    val orange = Color(0xFFFFB74D)
    val purple = Color(0xFFB39DDB)
    val green = Color(0xFFC8E6C9)

    val bubbleColors = listOf(lightBlue, pink, orange, purple, green)

    BackHandler(enabled = !isPaused && !isGameOver) {
        isPaused = true
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(darkBlue)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Top Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "LEVEL",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
                IconButton(onClick = { isPaused = true }) {
                    Icon(
                        imageVector = Icons.Default.Pause,
                        contentDescription = "Pause",
                        tint = Color.White,
                        modifier = Modifier.size(32.dp)
                    )
                }
            }

            // Bubble Grid
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                val bubbleSize = 36.dp
                // Row 1
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    repeat(8) {
                        Box(
                            modifier = Modifier
                                .size(bubbleSize)
                                .background(bubbleColors.random(), CircleShape)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                // Row 2
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    repeat(7) {
                        Box(
                            modifier = Modifier
                                .size(bubbleSize)
                                .background(bubbleColors.random(), CircleShape)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                // Row 3
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    repeat(8) {
                        Box(
                            modifier = Modifier
                                .size(bubbleSize)
                                .background(bubbleColors.random(), CircleShape)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Temporary button to trigger game over
            Button(onClick = { isGameOver = true }, modifier = Modifier.align(Alignment.CenterHorizontally)) {
                Text("Game Over")
            }

            // Shooter
            Box(modifier = Modifier.fillMaxWidth()){
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Bubble to be shot
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .background(pink, CircleShape)
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    // Shooter base
                    Box(
                        contentAlignment = Alignment.Center
                    ) {
                        Canvas(modifier = Modifier.size(60.dp), onDraw = {
                            drawCircle(color = purple.copy(alpha = 0.5f), radius = 30.dp.toPx())
                            drawCircle(color = darkBlue, radius = 22.dp.toPx())
                            drawCircle(color = purple, radius = 18.dp.toPx())
                        })
                    }
                }
                // Next bubble indicator
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(bottom = 16.dp, end = 32.dp)
                        .size(72.dp)
                        .background(lightBlue.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                        .padding(8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .background(lightBlue, CircleShape)
                    )
                }
            }
        }

        if (isPaused) {
            PauseScreen(
                onResume = { isPaused = false },
                onRestart = {
                    isPaused = false
                    isGameOver = false
                    score = 0
                }
            )
        }

        if (isGameOver) {
            GameOverScreen(
                score = score,
                onRetry = {
                    isGameOver = false
                    score = 0
                },
                onMainMenu = onGoToMainMenu
            )
        }
    }
}

@Composable
fun PauseScreen(onResume: () -> Unit, onRestart: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xAA1A237E)), // Semi-transparent background
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(32.dp)
        ) {
            Text(
                text = "PAUSE",
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                ),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 32.dp)
            )

            // Resume Button
            Button(
                onClick = onResume,
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7E57C2)), // Purple
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .height(60.dp)
            ) {
                Text("RESUME", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Restart Button
            Button(
                onClick = onRestart,
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2962FF)), // Blue
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .height(60.dp)
            ) {
                Text("RESTART", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            }
        }
    }
}

@Composable
fun GameOverScreen(score: Int, onRetry: () -> Unit, onMainMenu: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xAA1A237E)), // Semi-transparent background
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(32.dp)
        ) {
            Text(
                text = "GAME OVER!",
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                ),
                textAlign = TextAlign.Center
            )
            Text(
                text = "YOUR SCORE",
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontSize = 20.sp,
                    color = Color.White.copy(alpha = 0.8f)
                ),
                modifier = Modifier.padding(top = 8.dp)
            )
            Text(
                text = "$score",
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontSize = 72.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                ),
                modifier = Modifier.padding(bottom = 32.dp)
            )

            // Retry Button
            Button(
                onClick = onRetry,
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7E57C2)), // Purple
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .height(60.dp)
            ) {
                Text("RETRY", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Main Menu Button
            Button(
                onClick = onMainMenu,
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2962FF)), // Blue
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .height(60.dp)
            ) {
                Text("MAIN MENU", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GameScreenPreview() {
    BubbleOrbitBlastTheme {
        GameScreen(onGoToMainMenu = {})
    }
}

@Preview(showBackground = true)
@Composable
fun PauseScreenPreview() {
    BubbleOrbitBlastTheme {
        PauseScreen(onResume = {}, onRestart = {})
    }
}

@Preview(showBackground = true)
@Composable
fun GameOverScreenPreview() {
    BubbleOrbitBlastTheme {
        GameOverScreen(score = 570, onRetry = {}, onMainMenu = {})
    }
}