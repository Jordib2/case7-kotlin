package com.example.case7jordi

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.draw.alpha
import kotlin.random.Random
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.draw.scale

@Composable
fun PhishBowlHome() {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF3BA6FF), Color(0xFF004A8F))
                )
            ),
        contentAlignment = Alignment.Center
    ) {

        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            Text(
                text = "Phish Bowl",
                fontSize = 38.sp,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(30.dp))

            FishBowl()

            Spacer(modifier = Modifier.height(30.dp))

            Text(
                text = "Drop your suspicious screenshot here",
                color = Color.White
            )

            Spacer(modifier = Modifier.height(20.dp))

            Row {

                Button(onClick = { }) {
                    Text("Upload Screenshot")
                }

                Spacer(modifier = Modifier.width(16.dp))

                Button(onClick = { }) {
                    Text("Take Screenshot")
                }

            }
        }
    }
}

@Composable
fun FishBowl() {

    Box(
        modifier = Modifier.size(300.dp),
        contentAlignment = Alignment.Center
    ) {

        // WATER inside bowl
        Box(
            modifier = Modifier
                .size(260.dp)
                .offset(y = 40.dp)
                .clip(CircleShape)
                .background(Color(0x883BA6FF))
        ) {

            // Fish inside water
            SwimmingFish(startY = 10f)
            SwimmingFish(startY = 50f)
            SwimmingFish(startY = 90f)

            Bubble()
            Bubble()
        }

        // Bowl glass overlay
        Image(
            painter = painterResource(R.drawable.phisbowl),
            contentDescription = "Bowl",
            modifier = Modifier.size(300.dp),
            contentScale = ContentScale.Fit
        )

        // Ducks on top
        FloatingDuck(offsetX = -70f)
        FloatingDuck(offsetX = 70f)
    }
}
@Composable
fun SwimmingFish(startY: Float) {

    val infiniteTransition = rememberInfiniteTransition()

    val xMovement by infiniteTransition.animateFloat(
        initialValue = -120f,
        targetValue = 120f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = Random.nextInt(4000,7000),
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Reverse
        )
    )

    Image(
        painter = painterResource(id = R.drawable.clownfish),
        contentDescription = "Fish",
        modifier = Modifier
            .offset(x = xMovement.dp, y = startY.dp)
            .size(50.dp)
            .scale(
                scaleX = if (xMovement > 0) 1f else -1f,
                scaleY = 1f
            )
    )
}
@Composable
fun FloatingDuck(offsetX: Float) {

    val infiniteTransition = rememberInfiniteTransition()

    val floatY by infiniteTransition.animateFloat(
        initialValue = -10f,
        targetValue = 10f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000),
            repeatMode = RepeatMode.Reverse
        )
    )

    Image(
        painter = painterResource(id = R.drawable.duck),
        contentDescription = "Duck",
        modifier = Modifier
            .offset(x = offsetX.dp, y = (-60 + floatY).dp)
            .size(50.dp)
    )
}
@Composable
fun Bubble() {

    val infiniteTransition = rememberInfiniteTransition()

    val bubbleY by infiniteTransition.animateFloat(
        initialValue = 120f,
        targetValue = -120f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = Random.nextInt(3000,6000),
                easing = LinearEasing
            )
        )
    )

    Image(
        painter = painterResource(id = R.drawable.bubbles),
        contentDescription = "Bubble",
        modifier = Modifier
            .offset(
                x = Random.nextInt(-100,100).dp,
                y = bubbleY.dp
            )
            .size(15.dp)
            .alpha(0.8f)
    )
}