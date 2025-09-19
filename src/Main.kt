//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
   val library=LibraryMS()
    val book1=Book("yello","Urdu","Musa",true)
    val book2=Book(isbn = "pink","Islamiat","Ali",true)
    val book3=Book("Red","Math","Hamid",true)
    val book4=Book("orange","Physisc","Bilal",true)
    library.addBook(book1)
    library.addBook(book2)
    library.addBook(book3)
    library.addBook(book4)
    library.borrowBook("yello")
    library.returnBook("yello")
    library.listavailableBooks()
}