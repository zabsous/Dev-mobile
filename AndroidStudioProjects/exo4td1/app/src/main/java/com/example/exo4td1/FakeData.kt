package com.example.gestiontaches

/**
 * Classe utilitaire qui fournit des données fictives
 * pour initialiser la liste des tâches.
 *
 * On l’utilise uniquement pour tester l’application.
 */
object FakeData {

    /**
     * Retourne un tableau de chaînes de caractères représentant des tâches.
     */
    fun get_tasks(): Array<String> {
        return arrayOf(
            "Faire les courses - Moyenne",
            "Réviser l’examen - Haute",
            "Promener le chien - Basse",
            "Appeler le médecin - Haute",
            "Lire un livre - Basse",
            "Envoyer un mail - Moyenne",
            "Nettoyer la maison - Basse"
        )
    }
}
