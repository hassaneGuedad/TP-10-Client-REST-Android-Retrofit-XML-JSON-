package ma.projet.restclient.network

import ma.projet.restclient.api.CompteService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    private const val BASE_URL = "http://10.0.2.2:8083/"  // ou ton URL backend

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val compteApi: CompteService = retrofit.create(CompteService::class.java)
}
