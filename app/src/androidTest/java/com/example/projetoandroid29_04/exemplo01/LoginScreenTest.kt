package com.example.projetoandroid29_04.exemplo01

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import org.junit.Assert
import org.junit.Rule
import org.junit.Test

class LoginScreenTest {

    @get:Rule
    val composableRule = createComposeRule()

    @Test
    fun deveDigitarNomeEClicarEmEntrar(){
        var nomeRecebido = ""

        composableRule.setContent {
            LoginScreen (
                onLoginClick = { nomeRecebido = it}
            )
        }

        composableRule.onNodeWithTag(TestTags.Login.INPUT_NAME)
            .performTextInput("Karen Kotlin")

        composableRule.onNodeWithTag(TestTags.Login.INPUT_NAME)
            .performClick()

        Assert.assertEquals("Karen Kotlin", nomeRecebido)
        TestTags.Route.ROUTE_HOME

    }
}