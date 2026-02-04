package com.example.navigation

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import androidx.compose.runtime.Composable
//import androidx.compose.runtime.collectAsState
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
//import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.navigation.ui.theme.NavigationTheme

import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.room.Room
import kotlinx.serialization.Serializable

// create an instance of database
object DatabaseProvider {
    fun getDatabase(context: Context): UserDatabase =
        Room.databaseBuilder(
            context,
            UserDatabase::class.java,
            "user_db"
        ).build()
}
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = DatabaseProvider.getDatabase(this)
        val factory = ViewModelFactory(db.userDao())
        val viewModel = ViewModelProvider(this, factory)[ViewModel::class.java]

        setContent {
            NavigationTheme {
                MyNavHost(viewModel)
            }
        }
    }
}

@Serializable
object MainScreen
@Serializable
object ProfilePage


// Handles the navigation between MainPage and Profile
@Composable
fun MyNavHost(viewModel: ViewModel, modifier: Modifier= Modifier,
              navController: NavHostController = rememberNavController()) {

    //val userFlow = remember { dao.getUserName() }
    //val user: UserEntity? by userFlow.collectAsState(initial = null)

    NavHost(modifier=modifier,
        navController = navController,
        startDestination = MainScreen) {

        composable<MainScreen> {
            Conversation(viewModel,SampleData.conversationSample(viewModel),
                onNavigateToProfilePage = { navController.navigate(route=ProfilePage) })
        }

        composable<ProfilePage> {
            ProfileScreen(onNavigateToMainScreen = { navController.popBackStack() }, viewModel)
        }
    }
}

