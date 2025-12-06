import java.util.Scanner

// T
class Menu(private val manager: ContactManager) {

    // read input from the console
    private val scanner = Scanner(System.`in`)

    // Main menu loop
    fun start() {
        while (true) {
            println("\n==== Contact Manager ====")
            println("1. Add Contact")
            println("2. List Contacts")
            println("3. Search Contact")
            println("4. Delete Contact")
            println("5. Exit")
            print("Choose an option: ")


            val choice = scanner.nextLine()

            // The 'when' keyword works like a switch statement in other language as conditional
            when (choice) {
                "1" -> addContact()
                "2" -> manager.listContacts()
                "3" -> search()
                "4" -> delete()
                "5" -> {
                    println("Goodbye!")
                    return
                }
                else -> println("Invalid option, try again.")
            }
        }
    }

    // a function to gather the inputs to add to the contact
    private fun addContact() {
        print("Name: ")
        val name = scanner.nextLine()

        print("Phone: ")
        val phone = scanner.nextLine()

        print("Email: ")
        val email = scanner.nextLine()

        manager.addContact(name, phone, email)
    }

    // Collects search term
    private fun search() {
        print("Search by name: ")
        val term = scanner.nextLine()
        manager.searchContact(term)
    }

    // Collects ID and deletes contact
    private fun delete() {
        print("Enter contact ID to delete: ")
        val id = scanner.nextLine().toIntOrNull()

        if (id != null) {
            manager.deleteContact(id)
        } else {
            println("Invalid ID.")
        }
    }
}
