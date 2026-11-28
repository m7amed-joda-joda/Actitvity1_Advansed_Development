package com.example.kotlin_advansed.Screens.Assignment

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kotlin_advansed.R

data class CategoryItem(
    val title: String,
    val itemsCount: Int,
    val startFromPrice: String,
    val imageRes: Int
)





@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CategoriesScreen(modifier: Modifier = Modifier) {

    val categories = listOf(
        CategoryItem(
            title = "Fish Foods",
            itemsCount = 200,
            startFromPrice = "15 SR",
            imageRes = R.drawable.fish
        ),
        CategoryItem(
            title = "Vegetables",
            itemsCount = 150,
            startFromPrice = "15 SR",
            imageRes = R.drawable.vegetables
        ),
        CategoryItem(
            title = "Meat",
            itemsCount = 70,
            startFromPrice = "15 SR",
            imageRes = R.drawable.meat,
        ),
        CategoryItem(
            title = "Salades",
            itemsCount = 200,
            startFromPrice = "15 SR",
            imageRes = R.drawable.salad
        )
    )


    Scaffold(
        modifier = modifier
            .fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Categories",
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                },
                actions = {
                    IconButton(onClick = {}) {
                        Icon(
                            imageVector = Icons.Outlined.ShoppingCart,
                            contentDescription = "Cart",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF007F6A),
                    titleContentColor = Color.White,
                    actionIconContentColor = Color.White
                )
            )
        }, content = {innerPadding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                items(categories) { item ->
                    CategoryCard(item)
                }
            }})

}

