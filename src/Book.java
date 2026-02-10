public class Book {

    private int id;
    private String titulo;
    private String autor;
    private boolean disponivel;


    //cosntrutor
    public Book(int id, String titulo, String autor, boolean disponivel){

        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = disponivel;

    }

    @Override
    public String toString() {
        return  "Livro{" +
                " id = " + id + "\n" +
                " titulo = " + titulo + "\n" +
                " autor = " + autor + "\n" +
                " disponivel = " + disponivel +
                "}";

    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getTitulo(){
        return titulo;
    }

    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public String getAutor(){
        return autor;
    }

    public void setAutor(String autor){
        this.autor = autor;
    }

    public boolean isDisponivel(){
        return disponivel;
    }

    public void setDisponivel(boolean disponivel){
        this.disponivel = disponivel;
    }
}