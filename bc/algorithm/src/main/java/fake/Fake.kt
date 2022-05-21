package fake

import service.extension.couchdb.models.Doc

object Fake {

    @JvmStatic
    fun fakeData(doc: Doc): String {
        return """
    {
      "_id": "${doc._id}",
      "code": 0,
      "message": "success",
      "data": {
        "id": ${doc.data.id},
        "name": "${doc.data.name}",
        "bfirstletter": "${doc.data.bfirstletter}",
        "logo": "${doc.data.logo}",
        "country": "${doc.data.country}",
        "countryid": ${doc.data.countryid}
      }
    }    
        """.trimIndent()
    }


}

fun main() {

}