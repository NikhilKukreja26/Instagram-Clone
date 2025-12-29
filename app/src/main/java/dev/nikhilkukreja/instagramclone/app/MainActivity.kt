package dev.nikhilkukreja.instagramclone.app

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import dagger.hilt.android.AndroidEntryPoint
import dev.nikhilkukreja.instagramclone.features.auth.presentation.LoginScreen
import dev.nikhilkukreja.instagramclone.ui.theme.InstagramCloneTheme

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InstagramCloneTheme {
                LoginScreen()
            }
        }
    }
}
