public class Main {
    public static void main(String[] args) {

        Usuario u1 = new Usuario("Aila", "ailagabriela01@gmail.com");
        System.out.println(u1.getNome());
        System.out.println(u1.getEmail());

        Livro  l1 = new Livro("Alice", "Fulano", 8.);
        System.out.println(l1.getTitulo());
        System.out.println(l1.getAutor());

        Emprestimo e1 = new Emprestimo(u1, l1);
        System.out.println("A quantidade do emprestimo foi: " + );
        System.out.println("valor total: " + e1.);
    }
}