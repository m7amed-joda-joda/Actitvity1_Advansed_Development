package com.example.kotlin_advansed.Screens.Assignment

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.kotlin_advansed.R

data class NavItem(val label: String, val icon: Int)

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun BottmBar(modifier: Modifier = Modifier) {
    var selectedIndex by remember { mutableIntStateOf(0) }

    var myList = listOf(
        NavItem("Home",  R.drawable.home),
        NavItem("Address",  R.drawable.address),
        NavItem("My order",  R.drawable.my_order),
        NavItem("Contact us", R.drawable.contact_us )
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                myList.forEachIndexed { index, navItem ->
                    NavigationBarItem(
                        selected = index == selectedIndex,
                        onClick = { selectedIndex = index },
                        icon = { Icon(painter = painterResource(navItem.icon), contentDescription = "" ) },
                        label = { Text("${navItem.label}") },
                        colors = NavigationBarItemDefaults.colors().copy(
                            selectedIndicatorColor = Color(0xFFD8F0BE),
                            selectedIconColor = Color(0xFF5A9E1A),
                            unselectedIconColor = Color(0xFFB3B3B3),
                            unselectedTextColor = Color(0xFFA2A2A2),
                            selectedTextColor = Color(0xFF5A9E1A)
                        )
                    )
                }
            }
        },
        content = { innerPadding ->
            Column(
                modifier.padding(innerPadding).fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    "${myList[selectedIndex].label}",
                    fontSize = 22.sp
                )
            }
        }

    )

}