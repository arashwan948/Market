package com.example.market

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.market.databinding.ActivityProfileBinding
import com.example.market.LoginActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*

class ProfileActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProfileBinding
    private val auth = FirebaseAuth.getInstance()
    private val dbRef = FirebaseDatabase.getInstance().getReference("users")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val user = auth.currentUser ?: run {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }

        binding.tvEmail.text = user.email

        val uid = user.uid
        dbRef.child(uid).addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                binding.etName.setText(snapshot.child("name").getValue(String::class.java))
                binding.etPhone.setText(snapshot.child("phone").getValue(String::class.java))
            }
            override fun onCancelled(error: DatabaseError) {}
        })

        binding.btnSave.setOnClickListener {
            val updates = mapOf(
                "name" to binding.etName.text.toString().trim(),
                "phone" to binding.etPhone.text.toString().trim()
            )
            dbRef.child(uid).updateChildren(updates).addOnSuccessListener {
                Toast.makeText(this, "Profile updated", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnLogout.setOnClickListener {
            auth.signOut()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}
