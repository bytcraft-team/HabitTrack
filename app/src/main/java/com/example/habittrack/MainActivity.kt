package com.example.habittrack

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.habittrack.ui.theme.LoginComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LoginComposeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    LoginScreen()
                }
            }
        }
    }
}

/* ================= COLORS ================= */
private val Green = Color(0xFF4CAF50)
private val Gray = Color(0xFFB0BEC5)

/* ================= LOGIN SCREEN ================= */
@Composable
fun LoginScreen() {

    val context = LocalContext.current

    var prenom by remember { mutableStateOf("") }
    var nom by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    var prenomError by remember { mutableStateOf(false) }
    var nomError by remember { mutableStateOf(false) }
    var emailError by remember { mutableStateOf(false) }
    var passwordError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF4F6FA))
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // ===== Logo Image =====
        Image(
            painter = painterResource(id = R.drawable.imglogo),
            contentDescription = "Logo",
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .border(2.dp, Green, CircleShape)
                .padding(bottom = 24.dp)
        )

        Text(
            text = "Connexion",
            fontSize = 36.sp,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 1.sp,
            fontFamily = FontFamily.Serif
        )


        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = prenom,
            onValueChange = {
                prenom = it
                prenomError = false
            },
            label = { LabelWithIcon("Prénom", Icons.Default.Person, prenom.isNotEmpty()) },
            isError = prenomError,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = textFieldColors()
        )
        if (prenomError) { ErrorText("Le prénom ne doit pas être vide") }
        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = nom,
            onValueChange = {
                nom = it
                nomError = false
            },
            label = { LabelWithIcon("Nom", Icons.Default.Person, nom.isNotEmpty()) },
            isError = nomError,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = textFieldColors()
        )
        if (nomError) { ErrorText("Le nom ne doit pas être vide") }
        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
                emailError = false
            },
            label = { LabelWithIcon("Adresse e-mail", Icons.Default.Email, email.isNotEmpty()) },
            isError = emailError,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = textFieldColors()
        )
        if (emailError) { ErrorText("Adresse e-mail invalide") }
        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
                passwordError = false
            },
            label = { LabelWithIcon("Mot de passe", Icons.Default.Lock, password.isNotEmpty()) },
            visualTransformation =
                if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(
                        imageVector = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                        contentDescription = null,
                        tint = if (password.isNotEmpty()) Green else Gray
                    )
                }
            },
            isError = passwordError,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = textFieldColors()
        )
        if (passwordError) {
            ErrorText("Le mot de passe doit contenir au moins 8 caractères, un chiffre et un caractère spécial.")
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                val prenomValid = prenom.isNotBlank()
                val nomValid = nom.isNotBlank()
                val emailValid = Patterns.EMAIL_ADDRESS.matcher(email).matches()
                val passwordValid =
                    password.length >= 8 && password.any { it.isDigit() } && password.any { !it.isLetterOrDigit() }

                prenomError = !prenomValid
                nomError = !nomValid
                emailError = !emailValid
                passwordError = !passwordValid

                if (prenomValid && nomValid && emailValid && passwordValid) {
                    val intent = Intent(context, HabitActivity::class.java)
                    context.startActivity(intent)
                    (context as Activity).finish()
                } else {
                    Toast.makeText(context, "Vérifiez les champs", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Green)
        ) {
            Text("Se connecter", fontSize = 18.sp)
        }
    }
}

@Composable
fun LabelWithIcon(text: String, icon: ImageVector, active: Boolean) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(imageVector = icon, contentDescription = null, modifier = Modifier.size(18.dp), tint = if (active) Green else Gray)
        Spacer(modifier = Modifier.width(6.dp))
        Text(text)
    }
}

@Composable
fun ErrorText(message: String) {
    Text(text = message, color = MaterialTheme.colorScheme.error, fontSize = 12.sp, modifier = Modifier.padding(start = 8.dp, top = 4.dp))
}

@Composable
fun textFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = Green,
    unfocusedBorderColor = Gray,
    focusedLabelColor = Green,
    cursorColor = Green
)

@Preview(showBackground = true)
@Composable
fun LoginPreview() {
    LoginComposeTheme { LoginScreen() }
}
