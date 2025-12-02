package com.example.ui.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.R

@Composable
fun ContrastCard(
    modifier: Modifier = Modifier,
    type: String // "low", "overlay", "blur"
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .height(500.dp)
            .fillMaxWidth(),
        contentAlignment = Alignment.BottomStart
    ) {
        Image(
            painter = painterResource(id = R.drawable.mountain),
            contentDescription = "Mountain",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        when (type) {
            // 🌗 Overlay: thêm lớp phủ tối
            "overlay" -> Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(125.dp)
                    .align(Alignment.BottomCenter)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color.Black.copy(alpha = 0.65f)
                            )
                        )
                    )
            )

            // 🌀 Blur: làm mờ phần dưới ảnh
            "blur" -> Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(77.dp)
                    .align(Alignment.BottomCenter)
            ) {
                // Cắt và làm mờ phần dưới ảnh
                Image(
                    painter = painterResource(id = R.drawable.mountain),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .matchParentSize()
                        .blur(0.5.dp) // 👈 Làm mờ thật nền ảnh
                )

                // Phủ thêm một lớp gradient nhẹ để dễ đọc chữ
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color.Black.copy(alpha = 0.4f)
                                )
                            )
                        )
                )
            }
        }

        // Nội dung chữ và nút
        Row(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Dolomites,",
                    color = Color(0xFFE0E0E0),
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Italy",
                    color = Color(0xFFE0E0E0),
                    fontSize = 16.sp
                )
            }

            Button(
                onClick = {},
                modifier = Modifier.height(44.dp)
            ) {
                Text(
                    text = "Directions",
                    color = Color.White
                )
            }
        }
    }
}
