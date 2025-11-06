package ma.projet.restclient.repository

import ma.projet.restclient.api.CompteService
import ma.projet.restclient.entities.Compte
import ma.projet.restclient.entities.CompteList
import ma.projet.restclient.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class CompteRepository {

    private val api: CompteService = RetrofitClient.compteApi

    /**
     * Récupère tous les comptes en JSON.
     */
    fun getAllComptesJson(): Call<List<Compte>> = api.getAllCompteJson()

    /**
     * Récupère tous les comptes en XML.
     */
    fun getAllComptesXml(): Call<CompteList> = api.getAllCompteXml()

    /**
     * Récupère un compte par son ID.
     */
    fun getCompteById(id: Long): Call<Compte> = api.getCompteById(id)

    /**
     * Ajoute un nouveau compte.
     */
    fun addCompte(compte: Compte): Call<Compte> = api.addCompte(compte)

    /**
     * Met à jour un compte existant.
     */
    fun updateCompte(id: Long, compte: Compte): Call<Compte> = api.updateCompte(id, compte)

    /**
     * Supprime un compte par son ID.
     */
    fun deleteCompte(id: Long): Call<Void> = api.deleteCompte(id)

    /**
     * Méthode utilitaire pour récupérer les comptes en XML
     * et convertir CompteList en List<Compte>
     */
    fun getAllComptesFromXml(callback: Callback<List<Compte>>) {
        api.getAllCompteXml().enqueue(object : Callback<CompteList> {
            override fun onResponse(call: Call<CompteList>, response: Response<CompteList>) {
                if (response.isSuccessful && response.body() != null) {
                    val comptes: List<Compte> = response.body()!!.comptes
                    callback.onResponse(null, Response.success(comptes))
                } else {
                    callback.onFailure(call as Call<List<Compte>>, Throwable("Erreur XML"))
                }
            }

            override fun onFailure(call: Call<CompteList>, t: Throwable) {
                callback.onFailure(call as Call<List<Compte>>, t)
            }
        })
    }
}
