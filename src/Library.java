import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books;

    public Library() {
        this.books = new ArrayList<>();
    }

    public void adicionarLivro(Book book) {
        books.add(book);
    }

    public boolean removerLivro(int id) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == id) {
                books.remove(i);
                return true;
            }
        }
        return false;
    }

    public Book buscarLivro(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    public void listarLivros() {
        if (books.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }

        for (Book book : books) {
            System.out.println(book);
        }
    }

}
