package ma.ofppt.gestionproduits

open class Produit(
    val numero: Int,
    val libelle: String,
    val poids: Double,
    val prix: Double
) {
    var imageUri: String? = null

    open fun afficher() {
        println("Produit n° $numero | Libellé : $libelle | Poids : $poids kg | Prix : $prix")
    }

    fun getPrice(): Double = prix
}
