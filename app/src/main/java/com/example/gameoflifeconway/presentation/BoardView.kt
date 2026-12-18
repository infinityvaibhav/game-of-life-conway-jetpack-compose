package com.example.gameoflifeconway.presentation

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.min
import com.example.gameoflifeconway.R
import com.example.gameoflifeconway.data.BoardModel
import com.example.gameoflifeconway.data.DesignType

@Composable
fun BoardView(
    boardModel: BoardModel,
    selectedDesign: DesignType,
    swapXY: Boolean,
    currentImage: Int,
    showImage: Boolean,
    gridSize: Int = 50,
    color: Color = Color.Red,
    onCellTap: (row: Int, col: Int) -> Unit
) {
    BoxWithConstraints {
        val canvasSize = min(maxWidth, maxHeight)
        val cellSize = canvasSize / gridSize
        val density: Density = LocalDensity.current
        val cellSizePx: Float = with(density) { cellSize.toPx() }

        Box(
            modifier = Modifier
                .size(canvasSize)
                .clip(RoundedCornerShape(10.dp))
                .border(1.dp, Color.Blue, RoundedCornerShape(10.dp))
                .shadow(3.dp)
                .pointerInput(Unit) {
                    detectTapGestures { tapOffset ->
                        val row = (tapOffset.y / cellSizePx).toInt()
                        val col = (tapOffset.x / cellSizePx).toInt()

                        Log.d("BoardView", "Tapped on row: $row, col: $col")

                        // Delegate to caller/parent
                        onCellTap(row, col)
                    }
                }
        ) {
            if (showImage) {
                Image(
                    painter = painterResource(id = currentImage),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
//                    modifier = Modifier.matchParentSize()
                )
            }

            CreatureGridView(
                creatures = boardModel.creatures,
                gridSize = gridSize,
                color = color
            )
        }
    }


}

@Preview(showBackground = true)
@Composable
private fun BroadPreview() {
    BoardView(
        boardModel = BoardModel(50),
        selectedDesign = DesignType.TUB,
        swapXY = false,
        currentImage = R.drawable.mountain2,
        showImage = false,
        onCellTap = { row, col -> }
    )
}