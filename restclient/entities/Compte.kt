package ma.projet.restclient.entities

import org.simpleframework.xml.Element
import org.simpleframework.xml.Root

@Root(name = "item", strict = false)
class Compte {

    @field:Element(name = "id", required = false)
    var id: Long? = null

    @field:Element(name = "solde", required = false)
    var solde: Double = 0.0

    @field:Element(name = "type", required = false)
    var type: String? = null

    @field:Element(name = "dateCreation", required = false)
    var dateCreation: String? = null

    // Constructeur par défaut requis pour Retrofit / XML
    constructor()

    // Constructeur avec paramètres
    constructor(id: Long?, solde: Double, type: String?, dateCreation: String?) {
        this.id = id
        this.solde = solde
        this.type = type
        this.dateCreation = dateCreation
    }

    override fun toString(): String {
        return "Compte(id=$id, solde=$solde, type=$type, dateCreation=$dateCreation)"
    }
}
