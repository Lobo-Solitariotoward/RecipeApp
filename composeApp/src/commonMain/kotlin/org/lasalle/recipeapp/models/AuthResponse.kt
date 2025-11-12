package org.lasalle.recipeapp.models

import kotlinx.serialization.Serializable

@Serializable
data class AuthResponse(
    val message : String,
    val isLoggedIn : Boolean,
    val userId : Int
)
