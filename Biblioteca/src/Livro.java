public class Livro {
    String titulo;
    String autor;
    Double valormulta;

    public Livro(String titulo, String autor, Double valormulta) {
        this.titulo = titulo;
        this.autor = autor;
        this.valormulta = valormulta;
    }

    public double valormulta(int dias){
        double valor = valormulta * dias;
        return valor;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Double getValormulta() {
        return valormulta;
    }

    public void setValormulta(Double valormulta) {
        this.valormulta = valormulta;
    }
}
