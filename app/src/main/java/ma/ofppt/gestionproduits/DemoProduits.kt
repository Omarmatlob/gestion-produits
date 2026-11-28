package ma.ofppt.gestionproduits

fun main() {
    val produits = ArrayList<Produit>()
    produits.add(Produit(1, "Chargeur USB-C", 0.08, 79.0))
    produits.add(Telephone(2, "Téléphone A", 0.19, 2400.0, 6.4, "Android 14"))
    produits.add(Telephone(3, "Téléphone B", 0.17, 1700.0, 6.1, "Android 13"))

    produits.forEach { produit ->
        produit.afficher()
        if (produit is Telephone) {
            println("Nouveau : ${produit.estNouveau()}")
        }
    }

    val produitTrouve = produits.find { it.getPrice() > 100.0 }
    println("\nPremier produit avec un prix supérieur à 100,00")
    if (produitTrouve == null) {
        println("Aucun produit trouvé.")
    } else {
        produitTrouve.afficher()
    }
}
