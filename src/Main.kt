fun main() {
    // The ContactManager is used to handle the storage and operation
    val manager = ContactManager()

    // The Menu is used to control user interaction
    val menu = Menu(manager)

    // This starts running the menu loop
    menu.start()
}