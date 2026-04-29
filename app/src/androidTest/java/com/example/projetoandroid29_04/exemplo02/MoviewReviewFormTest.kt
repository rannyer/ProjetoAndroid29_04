package com.example.projetoandroid29_04.exemplo02
import android.nfc.Tag
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import org.junit.Assert
import org.junit.Rule
import org.junit.Test

class MoviewReviewFormTest 
{
    @get:Rule
    val composableRule = createComposeRule()
    
    @Test
    fun deveExibirErroQuandoNomeDoFilmeEstiverVazio(){
        var reviewEnviada: MoviewReviewForm? = null
        
        composableRule.setContent { 
            MoviewReviewScreen (
                onSubmitReview = {
                    reviewEnviada = it
                }
            )
        }
        
        //Dar a nota
        composableRule
            .onNodeWithTag(Tags.RATING_INPUT)
            .performTextInput("5")
        
        //Escrever comentario
        composableRule
            .onNodeWithTag(Tags.COMMENT_INPUT)
            .performTextInput("Filme excelente")

        //Clicar no botao
        composableRule
            .onNodeWithTag(Tags.SEND_BUTTON)
            .performClick()
        //Verificar a existencia o erro
        composableRule
            .onNodeWithTag(Tags.ERROR_MESSAGE)
            .assertIsDisplayed()
            .assertTextContains("Informa o nome do filme")

        Assert.assertNull(reviewEnviada)
        
    }


    @Test
    fun deveEnviarReviewComSucessoQuandoFormularioForValido(){
        var reviewEnviada: MoviewReviewForm? = null
        composableRule.setContent {
            MoviewReviewScreen (
                onSubmitReview = {
                    reviewEnviada = it
                }
            )
        }


        var movie: MoviewReviewForm =
            MoviewReviewForm(
                "X-Kotlin o confronto final",
                5,
                "Filme Excelente"
            )

        composableRule
            .onNodeWithTag(Tags.MOVIE_INPUT)
            .performTextInput(movie.movieName)

        composableRule
            .onNodeWithTag(Tags.RATING_INPUT)
            .performTextInput(movie.rating.toString())

        composableRule
            .onNodeWithTag(Tags.COMMENT_INPUT)
            .performTextInput(movie.comment)


        composableRule
            .onNodeWithTag(Tags.SEND_BUTTON)
            .performClick()

        composableRule
            .onNodeWithTag(Tags.SUCCESS_MESSAGE)
            .assertIsDisplayed()
            .assertTextContains("Review Enviada com sucesso")

//        Assert.assertNotNull(reviewEnviada)
//        Assert.assertEquals(movie.movieName, reviewEnviada?.movieName)
//        Assert.assertEquals(5, reviewEnviada?.rating)
//        Assert.assertEquals(movie.comment, reviewEnviada?.comment)
    }

}


