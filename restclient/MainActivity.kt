package ma.projet.restclient

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import ma.projet.restclient.adapter.CompteAdapter
import ma.projet.restclient.entities.Compte
import ma.projet.restclient.repository.CompteRepository
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: CompteAdapter
    private lateinit var fabAdd: FloatingActionButton

    private val repository = CompteRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        fabAdd = findViewById(R.id.fabAdd)

        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = CompteAdapter(
            onDeleteClick = { compte ->
                Toast.makeText(this, "Supprimer ${compte.id}", Toast.LENGTH_SHORT).show()
            },
            onUpdateClick = { compte ->
                Toast.makeText(this, "Modifier ${compte.id}", Toast.LENGTH_SHORT).show()
            }
        )
        recyclerView.adapter = adapter

        fetchComptes()

        fabAdd.setOnClickListener {
            Toast.makeText(this, "Ajouter un compte", Toast.LENGTH_SHORT).show()
            // Ici tu peux lancer une nouvelle Activity pour ajouter un compte
        }
    }

    private fun fetchComptes() {
        repository.getAllComptesJson().enqueue(object : Callback<List<Compte>> {
            override fun onResponse(call: Call<List<Compte>>, response: Response<List<Compte>>) {
                if (response.isSuccessful) {
                    adapter.setComptes(response.body() ?: emptyList())
                } else {
                    Toast.makeText(this@MainActivity, "Erreur: ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<List<Compte>>, t: Throwable) {
                Toast.makeText(this@MainActivity, "Erreur: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
