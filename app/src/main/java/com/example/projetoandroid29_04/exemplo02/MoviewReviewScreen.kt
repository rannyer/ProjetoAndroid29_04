package com.example.projetoandroid29_04.exemplo02

import android.nfc.Tag
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

@Composable
fun MoviewReviewScreen(
    onSubmitReview: (MoviewReviewForm) -> Unit
) {
    var movieName by remember { mutableStateOf("") }
    var ratingText by remember { mutableStateOf("") }
    var comment by remember { mutableStateOf("") }

    var errorMessage by remember { mutableStateOf<String?>(null) }
    var successMessage by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)

    ) {
        Text(
            text = "Enviar Review",
            style = MaterialTheme.typography.headlineSmall
        )

        OutlinedTextField(
            value = movieName,
            onValueChange = {
                movieName = it
                errorMessage = null
                successMessage = null
            },
            label = { Text("Nome do filme")},
            modifier = Modifier
                .fillMaxWidth()
                .testTag(Tags.MOVIE_INPUT)
        )
        OutlinedTextField(
            value = ratingText,
            onValueChange = {
                ratingText = it
                errorMessage = null
                successMessage = null
            },
            label = { Text("Nota de 1 a 5")},
            modifier = Modifier
                .fillMaxWidth()
                .testTag(Tags.RATING_INPUT)
        )
        OutlinedTextField(
            value = comment,
            onValueChange = {
                comment = it
                errorMessage = null
                successMessage = null
            },
            label = { Text("Comentário")},
            modifier = Modifier
                .fillMaxWidth()
                .testTag(Tags.COMMENT_INPUT)
        )

        Button(
            onClick = {
                val rating = ratingText.toIntOrNull()

                when{
                    movieName.isBlank() -> {
                        errorMessage = "Informa o nome do filme"
                        successMessage = null
                    }
                    rating == null || rating !in 1..5   -> {
                        errorMessage = "A nota precisa ser entre 1 e 5"
                        successMessage = null
                    }
                    movieName.isBlank() -> {
                        errorMessage = "Informe um comentario"
                        successMessage = null
                    }
                    else -> {
                        val form = MoviewReviewForm(
                            movieName = movieName.trim(),
                            rating = rating,
                            comment  = comment.trim()
                        )


                        errorMessage = null
                        successMessage = "Review Enviada com sucesso"
                    }
                }
            },
            modifier = Modifier.testTag(Tags.SEND_BUTTON

            )
        ) {
            Text("Entrar")
        }

        errorMessage?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.testTag(Tags.ERROR_MESSAGE)
            )
        }
        successMessage?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.testTag(Tags.SUCCESS_MESSAGE)
            )
        }
    }

}