package ru.andmar.marshmallow.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.koin.compose.koinInject
import ru.andmar.marshmallow.core.data.AuthClient
import ru.andmar.marshmallow.features.account.ui.signIn.SignInScreen
import ru.andmar.marshmallow.features.account.ui.signUp.SignUpScreen
import ru.andmar.marshmallow.features.details.ui.ChatDetailsScreen
import ru.andmar.marshmallow.features.chat.ui.ChatScreen
import ru.andmar.marshmallow.features.settings.ChatSettingsScreen
import ru.andmar.marshmallow.features.create.CreateChatScreen
import ru.andmar.marshmallow.features.edit.ui.EditChatScreen

@Composable
fun NavigationNavHost(
    auth: AuthClient = koinInject(),
    navController: NavHostController = rememberNavController()
) {

    NavHost(
        navController = navController,
        startDestination = if (auth.getCurrentUser() != null) NavigationRoutes.ChatScreenRoute else NavigationRoutes.SignInScreenRoute
    ) {
        composable<NavigationRoutes.ChatScreenRoute> {
            ChatScreen() {
                navController.navigate(it)
            }
        }
        composable<NavigationRoutes.CreateChatScreenRoute> {
            CreateChatScreen {
                navController.navigateUp()
            }
        }
        composable<NavigationRoutes.ChatDetailsScreenRoute> {
            ChatDetailsScreen {
                navController.navigateUp()
            }
        }
        composable<NavigationRoutes.ChatSettingsScreenRoute> {
            ChatSettingsScreen()
        }
        composable<NavigationRoutes.EditChatScreenRoute> {
            EditChatScreen {
                navController.navigateUp()
            }
        }

        //Account
        composable<NavigationRoutes.SignInScreenRoute> {
            SignInScreen(
                onNavNavigation = { navController.navigate(it) }
            )
        }
        composable<NavigationRoutes.SignUpScreenRoute> {
            SignUpScreen {
                navController.navigateUp()
            }
        }
    }
}