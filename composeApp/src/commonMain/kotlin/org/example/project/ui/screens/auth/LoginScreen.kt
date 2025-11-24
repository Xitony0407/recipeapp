package org.example.project.ui.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import org.jetbrains.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import org.example.project.ui.HomeScreenRoute
import org.example.project.ui.LoginScreenRoute
import org.example.project.ui.RegisterScreenRoute
import org.example.project.ui.viewmodels.AuthViewModel


@Composable
fun LoginScreen(navController: NavController) {
    val colors = MaterialTheme.colorScheme
    val authViewModel: AuthViewModel = viewModel()
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    LaunchedEffect(authViewModel.isLogged){
        if(authViewModel.isLogged){
            navController.navigate(HomeScreenRoute){
                popUpTo(LoginScreenRoute){
                    inclusive = true
                }
            }
        }
    }
    Box(
        modifier = Modifier.fillMaxSize()
            .background(colors.background)
    ) {
        //Fondo
        Column(
            modifier = Modifier.fillMaxSize()
                .background(Color.Transparent),
        ) {
            Box(
                modifier = Modifier.fillMaxWidth()
                    .height(300.dp)
                    .clip(RoundedCornerShape(bottomStart = 30.dp, bottomEnd = 30.dp))
                    .background(colors.primary)
            ) {

            }

            Box(modifier = Modifier.fillMaxWidth()) {

            }
        }
        //Card

        Column(
            modifier = Modifier
                .padding(horizontal = 20.dp)
                .fillMaxWidth()
                .align(Alignment.Center)
                // .height(350.dp) // <- Eliminado: Dejamos que el contenido defina la altura
                .shadow(8.dp, RoundedCornerShape(24.dp)) // Añadido para el efecto "flotante"
                .clip(RoundedCornerShape(24.dp))
                .background(colors.surface) // Asume que 'surface' es blanco,
            .padding(horizontal = 10.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        )
        {
            // --- Título (Añadido) ---
            Text(
                text = "Bienvenido",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = colors.onSurface,
                modifier = Modifier.padding(top = 10.dp)
            )

            // --- Campos de Texto (Modificados) ---
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                placeholder = { Text("Correo Electronico") },
                modifier = Modifier.fillMaxWidth().padding(horizontal = 6.dp),
                shape = RoundedCornerShape(16.dp), // <-- Bordes redondeados
                singleLine = true
            )
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                placeholder = { Text(text = "Contraseña") },
                modifier = Modifier.fillMaxWidth().padding(horizontal = 6.dp),
                visualTransformation = PasswordVisualTransformation(),
                shape = RoundedCornerShape(16.dp), // <-- Bordes redondeados
                singleLine = true
            )

            // --- Botón (Modificado) ---
            Button(
                onClick = {
                    if (email.isBlank() || password.isBlank()) {
                        println("Por favor, complete todos los campos.")
                        return@Button
                    }
                    authViewModel.login(
                        email = email,
                        password = password
                    )

                    println("Email: $email")
                    println("Password: $password")
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .padding(horizontal = 6.dp),
                shape = RoundedCornerShape(24.dp), // <-- Bordes redondeados
                colors = ButtonDefaults.buttonColors(
                    containerColor = colors.primary // Asume que 'primary' es el naranja
                )
            ) {
                Text("Iniciar sesion", fontWeight = FontWeight.Bold)
            }

            // --- Link de Registro (Añadido) ---
            TextButton(onClick = { navController.navigate(RegisterScreenRoute) }) {
                Text(
                    "¿No tienes una cuenta? Crea una",
                    fontSize = 14.sp
                )
            }
        }

    }
}

@Preview
@Composable
fun LoginScreenPreview(){
    MaterialTheme{
        LoginScreen(navController = rememberNavController())
    }
}