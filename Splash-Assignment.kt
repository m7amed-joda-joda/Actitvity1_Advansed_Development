package com.example.kotlin_advansed.Screens.Assignment

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SignUp(modifier: Modifier = Modifier) {
    var fName by remember { mutableStateOf("") }
    var lName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFD9D9D9))
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.25f),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF007F6A)),
            shape = RoundedCornerShape(
                topEnd = 0.dp,
                topStart = 0.dp,
                bottomEnd = 24.dp,
                bottomStart = 24.dp
            ),
            elevation = CardDefaults.cardElevation(5.dp)
        )
        {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "SIGN UP",
                    modifier = Modifier.padding(top = 70.dp),
                    color = Color.White,
                    fontSize = 18.sp
                )
                Text(
                    text = "Welcome back!",
                    modifier = Modifier
                        .padding(top = 35.dp, start = 15.dp)
                        .align(Alignment.Start),
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 30.sp
                )

                Text(
                    text = "Type your username & password",
                    modifier = Modifier
                        .padding(top = 5.dp, start = 15.dp)
                        .align(Alignment.Start),
                    color = Color.White,
                    fontSize = 15.sp
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
        ) {
            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 35.dp),
                value = fName,
                onValueChange = { text -> fName = text },
                placeholder = { Text("Enter your first name") },
                singleLine = true,
                shape = RoundedCornerShape(10.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = Color.White,
                    unfocusedBorderColor = Color.Transparent,
                    unfocusedPlaceholderColor = Color(0x80242134)
                )

            )


            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 35.dp),
                value = lName,
                onValueChange = { text -> lName = text },
                placeholder = { Text("Enter your last name") },
                singleLine = true,
                shape = RoundedCornerShape(10.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = Color.White,
                    unfocusedBorderColor = Color.Transparent,
                    unfocusedPlaceholderColor = Color(0x80242134)
                )

            )


            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 35.dp),
                value = email,
                onValueChange = { text -> email = text },
                placeholder = { Text("Enter your email") },
                singleLine = true,
                shape = RoundedCornerShape(10.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = Color.White,
                    unfocusedBorderColor = Color.Transparent,
                    unfocusedPlaceholderColor = Color(0x80242134)
                )

            )

            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 35.dp),
                value = password,
                onValueChange = { text -> password = text },
                placeholder = { Text("Enter your password") },
                singleLine = true,
                shape = RoundedCornerShape(10.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = Color.White,
                    unfocusedBorderColor = Color.Transparent,
                    unfocusedPlaceholderColor = Color(0x80242134)
                )

            )


            Button(
                onClick = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 100.dp, bottom = 34.dp)
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF007F6A))
            ) {
                Text(text = "Sign Up", fontSize = 16.sp)
            }

            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .padding(top = 4.dp)
                    .fillMaxWidth()
            ) {
                Text(
                    text = "New user? ",
                    color = Color(0xFF9E9E9E),
                    fontSize = 14.sp
                )
                Text(
                    text = "SignIn",
                    color = Color(0xFF007F6A),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.clickable { }
                )
            }


        }


    }

}

