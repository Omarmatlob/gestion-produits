package ma.ofppt.gestionproduits

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast

class AjouterProduit : Activity() {
    private lateinit var preview: ImageView
    private var imageUri: Uri? = null
    private var numeroSuivant = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ajouter_produit)

        val titre = findViewById<EditText>(R.id.product_title)
        val prix = findViewById<EditText>(R.id.product_price)
        preview = findViewById(R.id.image_preview)
        numeroSuivant = savedInstanceState?.getInt(STATE_NUMERO, 1) ?: 1
        afficherImage(savedInstanceState?.getString(STATE_IMAGE)?.let(Uri::parse))

        findViewById<Button>(R.id.choose_image).setOnClickListener {
            val choixImage = Intent(Intent.ACTION_GET_CONTENT).apply {
                addCategory(Intent.CATEGORY_OPENABLE)
                type = "image/*"
            }
            @Suppress("DEPRECATION")
            startActivityForResult(choixImage, CHOISIR_IMAGE)
        }
        findViewById<Button>(R.id.cancel).setOnClickListener { finish() }
        findViewById<Button>(R.id.create).setOnClickListener { creerProduit(titre, prix) }
    }

    private fun creerProduit(titre: EditText, prix: EditText) {
        val libelle = titre.text.toString().trim()
        if (libelle.isBlank()) {
            titre.error = getString(R.string.required_field)
            titre.requestFocus()
            return
        }

        val montant = prix.text.toString().trim().replace(',', '.').toDoubleOrNull()
        if (montant == null || !montant.isFinite() || montant < 0.0) {
            prix.error = getString(R.string.invalid_price)
            prix.requestFocus()
            return
        }

        val image = imageUri
        if (image == null) {
            Toast.makeText(this, R.string.image_required, Toast.LENGTH_SHORT).show()
            return
        }

        val produit = Produit(numeroSuivant++, libelle, poids = 0.0, prix = montant)
        produit.imageUri = image.toString()
        produit.afficher()

        AlertDialog.Builder(this)
            .setTitle(R.string.product_created)
            .setMessage(getString(R.string.product_summary, produit.numero, produit.libelle, produit.getPrice()))
            .setPositiveButton(android.R.string.ok, null)
            .show()
    }

    @Deprecated("Utilisé pour le sélecteur d’image de cette activité.")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == CHOISIR_IMAGE && resultCode == RESULT_OK) {
            data?.data?.let(::afficherImage)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString(STATE_IMAGE, imageUri?.toString())
        outState.putInt(STATE_NUMERO, numeroSuivant)
    }

    private fun afficherImage(uri: Uri?) {
        imageUri = uri
        preview.setImageURI(uri)
        preview.visibility = if (uri == null) View.GONE else View.VISIBLE
    }

    private companion object {
        const val CHOISIR_IMAGE = 1
        const val STATE_IMAGE = "image_uri"
        const val STATE_NUMERO = "numero_suivant"
    }
}
