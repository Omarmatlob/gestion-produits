package ma.ofppt.gestionproduits

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText

class Login : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val username = findViewById<EditText>(R.id.username)
        val password = findViewById<EditText>(R.id.password)

        findViewById<Button>(R.id.sign_in).setOnClickListener {
            val emptyField = listOf(username, password).firstOrNull { it.text.isBlank() }
            if (emptyField != null) {
                emptyField.error = getString(R.string.required_field)
                emptyField.requestFocus()
                return@setOnClickListener
            }

            password.text.clear()
            startActivity(Intent(this, AjouterProduit::class.java))
        }
    }
}
