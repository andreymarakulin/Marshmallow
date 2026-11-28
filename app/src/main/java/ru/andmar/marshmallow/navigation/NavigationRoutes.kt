package ru.andmar.marshmallow.navigation

import kotlinx.serialization.Serializable

sealed interface NavigationRoutes {
    @Serializable object ChatScreenRoute: NavigationRoutes
    @Serializable object CreateChatScreenRoute: NavigationRoutes
    @Serializable data class ChatDetailsScreenRoute(val chatId: String): NavigationRoutes
    @Serializable object EditChatScreenRoute: NavigationRoutes
    @Serializable object ChatSettingsScreenRoute: NavigationRoutes
    @Serializable object SignInScreenRoute: NavigationRoutes
    @Serializable object SignUpScreenRoute: NavigationRoutes
}