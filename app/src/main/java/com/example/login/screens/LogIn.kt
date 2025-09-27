package com.example.login.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.login.ui.theme.LogInTheme

@Composable
fun LogInScreen(
    navController: NavController,
    innerPadding : PaddingValues
){
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column (
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(innerPadding)
    ){
        Row (
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 100.dp)
                .padding(bottom = 100.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            Box (
                modifier = Modifier
                    .size(70.dp)
                    .clip(RoundedCornerShape(topStart = 20.dp))
                    .clip(RoundedCornerShape(bottomStart = 20.dp))
                    .clip(RoundedCornerShape(bottomEnd = 20.dp))
                    .background(Color.White)
                    .padding(bottom = 0.dp),
                contentAlignment = Alignment.Center
            ) {
                Box (
                    modifier = Modifier
                        .size(30.dp)
                        .clip(RoundedCornerShape(topStart = 15.dp))
                        .clip(RoundedCornerShape(topEnd = 15.dp))
                        .clip(RoundedCornerShape(bottomEnd = 15.dp))
                        .background(Color.Black)
                ) {}
            }
        }

        Column (
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(topStart = 70.dp))
                .background(Color(0xFFF5F5F5))
                .padding(vertical = 50.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Text(
                text = "Login",
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.White)
            ) {
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = {
                        Text(
                            text = "Email",
                            fontWeight = FontWeight.Bold
                        )
                    },
                    placeholder = {
                        Text("ejemplo@gmail.com")
                                  },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedBorderColor = Color.Transparent,
                        unfocusedBorderColor = Color.Transparent,
                        focusedLabelColor = Color.Black,
                        unfocusedLabelColor = Color.Gray
                    ),
                )
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.White)
            ) {
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it},
                    label = {
                        Text(
                            text = "Password",
                            fontWeight = FontWeight.Bold
                        )
                    },
                    placeholder = {
                        Text("Enter your password")
                    },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth(),

                    visualTransformation = PasswordVisualTransformation(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedBorderColor = Color.Transparent,
                        unfocusedBorderColor = Color.Transparent,
                        focusedLabelColor = Color.Black,
                        unfocusedLabelColor = Color.Gray
                    ),
                )
            }
            Button(
                onClick = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Black
                ),
                shape = RoundedCornerShape(topStart = 20.dp, bottomStart = 20.dp, bottomEnd = 20.dp)
            ) {
                Text(
                    text = "Login",
                    modifier = Modifier
                        .padding(vertical = 10.dp)
                )
            }

            Spacer(
                modifier = Modifier
                    .weight(1f)
            )
            Text(
                text = "Don't have any account? Sign Up",
                modifier = Modifier
                    .clickable{
                        navController.navigate(route = "signup")
                    }
            )
        }
    }
}

@Preview
@Composable
fun LogInPreview(){
    LogInTheme {
        LogInScreen(navController = rememberNavController(),
            innerPadding = PaddingValues(0.dp))
    }
}