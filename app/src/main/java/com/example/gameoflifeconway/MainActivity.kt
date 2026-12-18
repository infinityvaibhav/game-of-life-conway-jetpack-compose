package com.example.gameoflifeconway

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gameoflifeconway.data.BackgroundImage
import com.example.gameoflifeconway.data.BoardModel
import com.example.gameoflifeconway.data.DesignType
import com.example.gameoflifeconway.presentation.BoardView
import com.example.gameoflifeconway.presentation.ControlsView
import com.example.gameoflifeconway.presentation.DesignSelectionView
import com.example.gameoflifeconway.ui.theme.GameOfLifeConwayTheme
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GameOfLifeConwayTheme {
                GameOfLifeView()
            }
        }
    }
}

@Composable
fun GameOfLifeView(modifier: Modifier = Modifier) {
    val n = 50
    var boardModel by remember { mutableStateOf(BoardModel(gridSize = n)) }
    var selectedDesign by remember { mutableStateOf(DesignType.TUB) }
    var swapXY by remember { mutableStateOf(false) }
    var showImage by remember { mutableStateOf(true) }

    var isPlaying by remember { mutableStateOf(true) }
    var speed by remember { mutableFloatStateOf(200.0f) } //generation per second
    var showDesignSelectionView by remember { mutableStateOf(true) }
    var currentImageResId by remember { mutableIntStateOf(R.drawable.mountain1) }

    //Timer Loop
    LaunchedEffect(speed, isPlaying) {
        while (true) {
            delay((1000 / speed).toLong().milliseconds)
            if (isPlaying) {
                boardModel = boardModel.nextGeneration()
            }
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        Background()
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceAround
        ) {
            TitleView()

            // TODO: Fix BoardView
            BoardView(
                boardModel = boardModel,
                selectedDesign = selectedDesign,
                swapXY = swapXY,
                currentImage = currentImageResId,
                showImage = showImage,
                gridSize = n,
                onCellTap = { row, col ->
                    boardModel = boardModel.applyDesignPattern(row, col, selectedDesign, swapXY)
                }
            )

            if (showDesignSelectionView) {
                DesignSelectionView(
                    selectedDesign = selectedDesign,
                    onDesignSelected = { newDesign ->
                        selectedDesign = newDesign
                    },
                    swapXY = swapXY,
                    onSwapXYChanged = {
                        swapXY = !swapXY
                    }
                )
            }

            ControlsView(
                speed = speed,
                isPlaying = isPlaying,
                showDesignSelectionView = showDesignSelectionView,
                onTogglePlayPause = { isPlaying = it },
                onRefresh = { boardModel.randomBoard() },
                onClear = { boardModel.clearBoard() },
                onToggleImage = { showImage = !showImage},
                onChangeImage = {
                    currentImageResId = BackgroundImage.allBackgroundImages.random()
                },
                onToggleVisibility = { showDesignSelectionView = !showDesignSelectionView },
                onSpeedChange = { speed = it }
            )
        }
    }
}

@Composable
fun TitleView() {
    Text(
        "Game of Life",
        fontSize = 32.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.fillMaxWidth(),
        textAlign = TextAlign.Center,
        color = Color.White,
        style = TextStyle(
            brush = Brush.linearGradient(
                colors = listOf(
                    colorResource(R.color.gradient_color1),
                    colorResource(R.color.gradient_color2),
                    colorResource(R.color.gradient_color3)
                )
            )
        )
    )
}

@Composable
fun RoundedButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(15),
        colors = ButtonDefaults.buttonColors(containerColor = Color.Blue)
    ) {
        Text(text = text, color = Color.White)
    }
}

@Composable
fun Background() {
    Box(modifier = Modifier
        .fillMaxSize()
        .background(colorResource(R.color.background_colo))) { }
}

@Preview
@Composable
private fun GameOfLifeViewPreview() {
    GameOfLifeView()
}