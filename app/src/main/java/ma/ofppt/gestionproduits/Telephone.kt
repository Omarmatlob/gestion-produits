package ma.ofppt.gestionproduits

class Telephone(
    numero: Int,
    libelle: String,
    poids: Double,
    prix: Double,
    val tailleEcran: Double,
    val osVersion: String
) : Produit(numero, libelle, poids, prix) {

    override fun afficher() {
        super.afficher()
        println("Taille de l’écran : $tailleEcran pouces | Version de l’OS : $osVersion")
    }

    fun estNouveau(): Boolean {
        val parties = osVersion.trim().split(' ').filter { it.isNotEmpty() }
        val indexAndroid = parties.indexOfFirst { it.equals("Android", ignoreCase = true) }
        if (indexAndroid == -1) return false

        val version = parties.getOrNull(indexAndroid + 1)
            ?.substringBefore('.')
            ?.toIntOrNull() ?: return false
        return version >= 14
    }
}
