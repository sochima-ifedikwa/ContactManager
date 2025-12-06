class ContactManager {

    private val contacts = mutableListOf<Contact>()
    private var nextId = 1

    //Adds a new contact to the list
    fun addContact(name: String, phone: String, email: String) {
        val contact = Contact(nextId++, name, phone, email)
        contacts.add(contact)
        println("Contact added: $contact")
    }
    // Display all the contacts that have been saved
    fun listContacts() {
        if (contacts.isEmpty()) {
            println("No contacts available.")
        } else {
            for (c in contacts) {
                println("${c.id}. ${c.name} - ${c.phone} - ${c.email}")
            }
        }
    }
    // Searches for contacts by name (case-sensitive)
    fun searchContact(term: String) {
        val results = contacts.filter { it.name.contains(term, ignoreCase = true) }

        if (results.isEmpty()) {
            println("No contacts found.")
        } else {
            println("Results:")
            results.forEach { println(it) }
        }
    }

    //Removes a contact by their ID
    fun deleteContact(id: Int) {
        val index = contacts.indexOfFirst { it.id == id }

        if (index != -1) {
            println("Removed: ${contacts[index]}")
            contacts.removeAt(index)
        } else {
            println("Contact not found.")
        }
    }
}
