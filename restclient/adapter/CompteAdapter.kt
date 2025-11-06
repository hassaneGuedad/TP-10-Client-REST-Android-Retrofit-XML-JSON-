package ma.projet.restclient.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import ma.projet.restclient.R
import ma.projet.restclient.entities.Compte

class CompteAdapter(
    private val onDeleteClick: (Compte) -> Unit,
    private val onUpdateClick: (Compte) -> Unit
) : RecyclerView.Adapter<CompteAdapter.CompteViewHolder>() {

    private val comptes = mutableListOf<Compte>()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CompteViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_compte, parent, false)
        return CompteViewHolder(view)
    }

    override fun onBindViewHolder(holder: CompteViewHolder, position: Int) {
        holder.bind(comptes[position])
    }

    override fun getItemCount(): Int = comptes.size

    fun setComptes(newComptes: List<Compte>) {
        comptes.clear()
        comptes.addAll(newComptes)
        notifyDataSetChanged()
    }

    inner class CompteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvId: TextView = itemView.findViewById(R.id.tvId)
        private val tvType: TextView = itemView.findViewById(R.id.tvType)
        private val tvSolde: TextView = itemView.findViewById(R.id.tvSolde)
        private val tvDate: TextView = itemView.findViewById(R.id.tvDate)

        fun bind(compte: Compte) {
            tvId.text = "ID: ${compte.id}"
            tvType.text = "Type: ${compte.type}"
            tvSolde.text = "Solde: ${compte.solde}"
            tvDate.text = "Date: ${compte.dateCreation}"

            // Ici tu peux ajouter les actions de suppression ou mise à jour
            itemView.setOnClickListener { onUpdateClick(compte) }
            itemView.setOnLongClickListener {
                onDeleteClick(compte)
                true
            }
        }
    }
}
