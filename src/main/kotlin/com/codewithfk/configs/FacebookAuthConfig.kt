package com.codewithfk.configs


object FacebookAuthConfig {
    val clientId = "598374086669277"
    val clientSecret = "ef70d1dc0bb50aa4d9cba5d794121f9e"
    const val redirectUri = "http://localhost:8080/auth/facebook/callback"
    const val authorizeUrl = "https://www.facebook.com/v14.0/dialog/oauth"
    const val tokenUrl = "https://graph.facebook.com/v14.0/oauth/access_token"
}