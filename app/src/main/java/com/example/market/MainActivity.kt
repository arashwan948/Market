package com.example.market


import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.market.LoginActivity
import com.example.market.ProfileActivity
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Check Firebase authentication state
        val user = FirebaseAuth.getInstance().currentUser

        if (user != null) {
            // User is logged in → go to ProfileActivity
            startActivity(Intent(this, ProfileActivity::class.java))
        } else {
            // No user logged in → go to LoginActivity
            startActivity(Intent(this, LoginActivity::class.java))
        }

        // Close MainActivity so user can’t go back to it
        finish()
    }
}
