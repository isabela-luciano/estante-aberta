package estanteAberta;
public class Livro {
   
	// encapsulamento
	private String titulo;
	private String autor;
	private String categoria;
	private String sinopse;
	
	// todo livro tem quatro dados: titulo, autor, categoria e sinopse
	public Livro (String titulo, String autor, String categoria, String sinopse) {
		this.titulo = titulo;
		this.autor = autor;
		this.categoria = categoria;
		this.sinopse = sinopse;
	}
	
	// sinopse só é mostrada em mostrarDetalhes() pelo próprio livro
	public String getTitulo() { return titulo; }
	public String getAutor() { return autor; }
	public String getCategoria() { return categoria; }
	
	// mostra todas as informações de cada livro
	public void mostrarDetalhes() {
		System.out.println("------------------");
		System.out.println("Título: " + titulo);
		System.out.println("Autor: " + autor);
		System.out.println("Categoria: " + categoria);
		System.out.println("Sinopse: " + sinopse);
	}
	
	// simulando baixar o pdf
	public void baixar() {
		System.out.println("Baixando:" + titulo +" ...");
		System.out.println("Download concluído! Arquivo salvo: " + titulo + ".pdf");
	}

   // simulando ler online
  public void lerOnline() {
	  System.out.println("Guia aberta" + titulo + "/pdf");
  }
  
}
  

