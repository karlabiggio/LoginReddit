package edu.iesam.loginreddit.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.iesam.loginreddit.R

@Composable
fun LoginParent(modifier: Modifier = Modifier) {
    var user by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(modifier = modifier.padding(20.dp)) {
        Spacer(Modifier.height(100.dp))
        Image(painter = painterResource(id = R.drawable.logoreddit),
            contentDescription = "Logo LinkedIn",
            modifier = Modifier.width(120.dp).align(Alignment.CenterHorizontally))
        Spacer(Modifier.height(20.dp))
        Text(text = "Log in to Reddit",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.CenterHorizontally))
        Spacer(modifier = Modifier.height(50.dp))
        UserLogin(user) { user = it }
        Spacer(Modifier.height(15.dp))
        PasswordLogin(password) { password = it }
        Spacer(Modifier.height(20.dp))
        Button(onClick = { /*TODO*/ },
            modifier = Modifier.width(350.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.LightGray, contentColor = Color.Gray))
        { Text(text = "Log in", fontSize = 18.sp)}
        Spacer(Modifier.height(20.dp))
        Text(
            text = "Forgot password?",
            fontSize = 15.sp,
            color = Color.Blue)
        Spacer(Modifier.height(10.dp))
        Text(text = "Email me a login link instead",
            fontSize = 15.sp,
            color = Color.Blue)
        Spacer(Modifier.height(190.dp))
        Divider(modifier = Modifier.padding(vertical = 20.dp), thickness = 1.dp, color = Color.LightGray)
        Text(text = "Create a new account",
            modifier = Modifier.align(Alignment.CenterHorizontally),
            fontSize = 15.sp,
            color = Color.Blue
        )
    }
}

@Composable
fun UserLogin(user: String, onUserChange: (String) -> Unit) {
    TextField(
        value = user,
        onValueChange = onUserChange,
        singleLine = true,
        label = { Text("Email or username")
        }, modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color(0xFFF1F3F4),
            unfocusedContainerColor = Color(0xFFF1F3F4),
            disabledContainerColor = Color(0xFFF1F3F4),
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        )
    )
}

@Composable
fun PasswordLogin(password: String, onPasswordChange: (String) -> Unit) {
    var passwordHidden by remember { mutableStateOf(true) }

    TextField(
        value = password,
        onValueChange = onPasswordChange,
        singleLine = true,
        label = { Text("Password") },
        visualTransformation = if (passwordHidden) PasswordVisualTransformation() else VisualTransformation.None,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color(0xFFF1F3F4),
            unfocusedContainerColor = Color(0xFFF1F3F4),
            disabledContainerColor = Color(0xFFF1F3F4),
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        )
    )
}
