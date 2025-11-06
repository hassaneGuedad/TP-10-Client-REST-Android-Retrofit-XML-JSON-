package ma.projet.restclient.api

import ma.projet.restclient.entities.Compte
import retrofit2.Call
import retrofit2.http.*

interface CompteApi {

    @GET("banque/comptes")
    fun getAllComptes(): Call<List<Compte>>

    @GET("banque/comptes/{id}")
    fun getCompteById(@Path("id") id: Long): Call<Compte>

    @POST("banque/comptes")
    fun addCompte(@Body compte: Compte): Call<Compte>

    @PUT("banque/comptes/{id}")
    fun updateCompte(@Path("id") id: Long, @Body compte: Compte): Call<Compte>

    @DELETE("banque/comptes/{id}")
    fun deleteCompte(@Path("id") id: Long): Call<Void>
}
