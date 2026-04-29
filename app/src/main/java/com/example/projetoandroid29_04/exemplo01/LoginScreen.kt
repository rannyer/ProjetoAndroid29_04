package com.example.projetoandroid29_04.exemplo01

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.platform.testTag

@Composable
fun LoginScreen(
    onLoginClick:(String) -> Unit
){
    var name by remember { mutableStateOf("") }

    Column {
        TextField(
            value = name,
            onValueChange = { name = it},
            label = { Text("Nome")},
            modifier = Modifier.testTag(TestTags.Login.INPUT_NAME)
        )

        Button(
            onClick = { onLoginClick(name)},
            modifier = Modifier.testTag(TestTags.Login.BUTTON)
        ) {
            Text("Entrar")
        }
        Text("Bem vindo")


    }
}