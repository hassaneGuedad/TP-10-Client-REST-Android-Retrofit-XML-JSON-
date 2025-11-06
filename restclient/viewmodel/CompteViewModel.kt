package ma.projet.restclient.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import ma.projet.restclient.entities.Compte
import ma.projet.restclient.entities.CompteList
import ma.projet.restclient.repository.CompteRepository
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class CompteViewModel : ViewModel() {

    private val repository = CompteRepository()

    private val _comptes = MutableLiveData<List<Compte>>()
    val comptes: LiveData<List<Compte>> = _comptes

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    // Récupérer la liste des comptes en JSON
    fun fetchComptesJson() {
        repository.getAllComptesJson().enqueue(object : Callback<List<Compte>> {
            override fun onResponse(call: Call<List<Compte>>, response: Response<List<Compte>>) {
                if (response.isSuccessful && response.body() != null) {
                    _comptes.value = response.body()
                } else {
                    _error.value = "Erreur HTTP: ${response.code()}"
                }
            }

            override fun onFailure(call: Call<List<Compte>>, t: Throwable) {
                _error.value = "Erreur réseau: ${t.message}"
            }
        })
    }

    // Récupérer la liste des comptes en XML
    fun fetchComptesXml() {
        repository.getAllComptesXml().enqueue(object : Callback<CompteList> {
            override fun onResponse(call: Call<CompteList>, response: Response<CompteList>) {
                if (response.isSuccessful && response.body() != null) {
                    _comptes.value = response.body()!!.comptes
                } else {
                    _error.value = "Erreur HTTP: ${response.code()}"
                }
            }

            override fun onFailure(call: Call<CompteList>, t: Throwable) {
                _error.value = "Erreur réseau: ${t.message}"
            }
        })
    }
}
