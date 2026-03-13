public class TesteLivro {
    public static void main(String[] args) {
        Livro meuLivro = new Livro();
        meuLivro.titulo = "Harry Potter";
        meuLivro.descricao = "";
        meuLivro.autor = "JK Rowling";
        meuLivro.editora = "editora";
        meuLivro.num_paginas = 500;
        meuLivro.preco = 45.50;

        System.out.println("Título: " + meuLivro.titulo);
        System.out.println("Descrição: " + meuLivro.descricao);
        System.out.println("Autor(a): " + meuLivro.autor);
        System.out.println("Editora: " + meuLivro.editora);
        System.out.println("Número de Páginas: " + meuLivro.num_paginas);
        System.out.println("Preço: " + meuLivro.preco);

    }
}
