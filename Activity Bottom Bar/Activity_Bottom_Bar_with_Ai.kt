package com.example.kotlin_advansed.Screens.Assignment


import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kotlin_advansed.R


data class CurvedNavItem(
    val title: String,
    val icon: Int
)

@Composable
fun CurvedBottomNavigationBar(
    items: List<CurvedNavItem>,
    selectedIndex: Int,
    onItemSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val activeGreen = Color(0xFF5A9E1A)
    val activeCircleBg = Color(0xFFD8F0BE)
    val inactiveGray = Color(0xFFB3B3B3)
    val barColor = Color.White


    val animatedIndex by animateFloatAsState(
        targetValue = selectedIndex.toFloat(),
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioNoBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "curve_position"
    )

    val barHeight = 76.dp
    val bumpHeight = 26.dp

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(barHeight + bumpHeight),
        contentAlignment = Alignment.BottomCenter
    ) {

        Canvas(modifier = Modifier.fillMaxSize()) {
            val itemWidth = size.width / items.size
            val centerX = itemWidth * (animatedIndex + 0.5f)
            val topY = bumpHeight.toPx()
            val bumpRadius = 42.dp.toPx()

            val path = Path().apply {
                moveTo(0f, topY)
                lineTo((centerX - bumpRadius * 1.45f).coerceAtLeast(0f), topY)


                cubicTo(
                    x1 = centerX - bumpRadius * 0.85f,
                    y1 = topY,
                    x2 = centerX - bumpRadius * 0.65f,
                    y2 = 0f,
                    x3 = centerX,
                    y3 = 0f
                )


                cubicTo(
                    x1 = centerX + bumpRadius * 0.65f,
                    y1 = 0f,
                    x2 = centerX + bumpRadius * 0.85f,
                    y2 = topY,
                    x3 = (centerX + bumpRadius * 1.45f).coerceAtMost(size.width),
                    y3 = topY
                )

                lineTo(size.width, topY)
                lineTo(size.width, size.height)
                lineTo(0f, size.height)
                close()
            }


            drawPath(
                path = path,
                color = Color(0x14000000),
                style = Stroke(width = 2.dp.toPx())
            )
            drawPath(
                path = path,
                color = barColor
            )
        }


        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(barHeight + bumpHeight)
                .padding(horizontal = 8.dp),
            verticalAlignment = Alignment.Bottom
        ) {
            items.forEachIndexed { index, item ->
                val isSelected = index == selectedIndex

                val iconOffsetY by animateDpAsState(
                    targetValue = if (isSelected) (-10).dp else 0.dp,
                    animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
                    label = "icon_offset"
                )

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) { onItemSelected(index) }
                        .padding(bottom = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Bottom
                ) {
                    Box(
                        modifier = Modifier
                            .offset(y = iconOffsetY)
                            .size(54.dp)
                            .clip(CircleShape)
                            .background(if (isSelected) activeCircleBg else Color.Transparent),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painter = painterResource(item.icon),
                            contentDescription = item.title,
                            tint = if (isSelected) activeGreen else inactiveGray,
                            modifier = Modifier.size(26.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(2.dp))

                    Text(
                        text = item.title,
                        color = if (isSelected) activeGreen else inactiveGray,
                        fontSize = 13.sp,
                        fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal,
                        maxLines = 1
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CurvedNavPreview() {
    var currentIndex by remember { mutableIntStateOf(0) }

    val navItems = listOf(
        CurvedNavItem("Home", R.drawable.home  ),
        CurvedNavItem("Address", R.drawable.address),
        CurvedNavItem("My Order", R.drawable.my_order),
        CurvedNavItem("Contact us", R.drawable.contact_us)
    )

    Scaffold(
        containerColor = Color(0xFFF2F2F2),
        bottomBar = {
            CurvedBottomNavigationBar(
                items = navItems,
                selectedIndex = currentIndex,
                onItemSelected = { currentIndex = it }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "${navItems[currentIndex].title}", fontSize = 22.sp)
        }
    }
}