package estanteAberta;
import java.util.Scanner;
public class PaginaInicial {
 	private Scanner sc = new Scanner(System.in);
	
	// tela inicial
	private	 int entrarOpcao;
		
	// Cadastro & Login / POO - encapsulamento
   private Usuario usuario;
		
   // Login - o programa começa sem nenhum cadastro
	private	boolean logado = false;
		
	// Livros -> acervo
	private Acervo estante = new Acervo();
	
	
	
		
	// public a principalEStante tem acesso	
	public void telaInicial() {
			do {
			System.out.println("---- ESTANTE ABERTA ----");
			System.out.println("1 - Login");
			System.out.println("2 - Cadastrar");
			System.out.println("3 - Catálogo");
			System.out.println("4 - Sobre o projeto e contato");
			System.out.println("5 - Literatura");
			System.out.println("6 - Educação");
			System.out.println("7 - Artes e Cultura");
			System.out.println("8 - Ciências e Tecnologia");
			System.out.println("0 - Sair");
			
			// lerInteiro -> o programa não cai se digitar uma letra
	       entrarOpcao = lerInteiro();
		
			switch (entrarOpcao) {
			case 1:
				login();
				break;
			case 2:
				cadastrar();
				break;
			case 3:
				catalogo();
				break;
			case 4:
				sobreEcontato();
				break;
			case 5:
				literatura();
				break;
			case 6:
				educacao();
				break;
			case 7:
				artesCultura();
				break;
			case 8:
				cienciasTecnologia();
				break;
			case 0:
				System.out.println("Você saiu!");
				break;
			default:
				System.out.println("opção inválida");
			}
			
			} while(entrarOpcao != 0); // sair
			
		}
		
		
		private int lerInteiro() {
			while(true) { // repete até o return (se este der certo)
				try { // return só executa se o parseInt conseguir converter em número
					return Integer.parseInt(sc.nextLine().trim()); // nextLine lê a linha como texto
					      // parseInt: verifica se o texto é número      // trim() tira os espaços
				} catch (NumberFormatException e) { // se o return der erro, ele vai para o catch
					System.out.println("Digite apenas números.");// <- texto que não é numero
				}
				
			}
		}
		
		public void cadastrar() {
			// digitar o email
			System.out.println("insira seu melhor e-mail: ");
			String email = sc.nextLine().trim(); // trim para evitar erros com espaços
			
			// variaveis que existem durante o cadastro -> depois ficam armazenadas em Usuario.java
			String senha;
			String senhaConfirmada;
			
			// repetir a senha até digitar senhas iguais
			do {
			System.out.println("Escolha uma senha: ");
           senha = sc.nextLine();
			System.out.println("Confirme a senha: ");
			senhaConfirmada = sc.nextLine();
			
			// conferir se a primeira senha digitada é igual a segunda senha
			// digitada (confirmação de senha)
			
			if(!senhaConfirmada.equals(senha)) {
				System.out.println("Senha incorreta! \nTente novamente");
			}
		} while (!senhaConfirmada.equals(senha));
			
			//senhas iguais -> cria o usuário
			usuario = new Usuario(email, senha);
			logado = false; // -> novo cadastro tem de ter novo login
			System.out.println("cadastro realizado com sucesso!");
	}
		
		
		public void login() {
			// caso não haja cadastro
			if(usuario == null) {
				System.out.println("Usuário não cadastrado");
				return; // return, pois não há cadastro
			}
			// confere se as informações digitadas são iguais as informações
			// do cadastro
			System.out.println("Insira o email cadastrado: ");
			String emailCadastrado = sc.nextLine().trim(); // trim para evitar erros com espaço
			System.out.println("Insira sua senha: ");
			String senhaCadastrada = sc.nextLine();
			
			// email é comparado pelo getter
			// senha não é lida, é usado o validarSenha (encapsulamento)
			if(emailCadastrado.equals(usuario.getEmail()) && usuario.validarSenha(senhaCadastrada)) {
				logado = true; // download funciona
				System.out.println("entrou! Bem-vindo(a)!");
			} else {
				System.out.println("Senha ou usuário incorreto! \ntente novamente");
			}
		}
		
		public void catalogo() {
	        estante.mostrarCatalogo();
	        abrirLivro(null); // null -> catálogo geral
			}
		
		public void sobreEcontato () {
		    System.out.println(" --- SOBRE O PROJETO --- \nA motivação para o desenvolvimento da “Estante Aberta” é combater a falha na democratização da leitura no Brasil, um problema que vem crescendo ao longo do tempo e que afeta diretamente o desenvolvimento cognitivo da população – uma vez que a falta do hábito de leitura implica na interpretação, compreensão de informações e senso crítico.\n"
		            + "Com o objetivo de contribuir para a redução desse problema, criamos um projeto que busca incentivar a leitura e facilitar o acesso ao conhecimento a partir de um acervo de livros totalmente gratuito.\n");
		    System.out.println(" --- NOSSO CONTATO --- \nE-MAIL: estante.aberta@gmail.com \nTEL: (11) 98955-1464 \nRedes Sociais: Instagram | Facebook | WhatsApp \nEntre em contato para recomendações ou reclamações!");
		}
		
		public void literatura() {
			System.out.println("----- LITERATURA -----");
	         estante.mostrarPorcategoria("Literatura"); // mostra os livros
	         abrirLivro("Literatura");                  // apenas da categoria escolhida
			}
			
			public void educacao() {
				System.out.println("----- EDUCAÇÃO -----");
				estante.mostrarPorcategoria("Educação"); // mostra os livros
				  abrirLivro("Educação");                // apenas da categoria escolhida
			}
			
			public void artesCultura() {
				System.out.println("----- ARTES E CULTURA -----");
				estante.mostrarPorcategoria("Artes e Cultura"); // mostra os livros
				  abrirLivro("Artes e Cultura");                // apenas da categoria escolhida
			}
			
			public void cienciasTecnologia() {
				System.out.println("----- CIÊNCIAS E TECNOLOGIA -----");
				estante.mostrarPorcategoria("Ciências e Tecnologia"); // mostra os livros
				  abrirLivro("Ciências e Tecnologia");                // apenas da categoria escolhida
			}
			
			
			
			private void abrirLivro(String categoria) {
				// ver livros de determinada categoria
			    System.out.println("\nDigite o número do livro (ou 0 para voltar): ");
			    int escolha = lerInteiro();
			   
			    if (escolha == 0) {// volta para o menu
			        return;
			    }
			   
			    //verifica o livro no Acervo
			    Livro livro = estante.getLivro(escolha);
			    if (livro == null) {
			        System.out.println("Livro não encontrado.");
			        return;
			    }
			    // para quando digitar um número que não pertence em uma categoria especifica
			    if (categoria != null && !livro.getCategoria().equalsIgnoreCase(categoria)) {
			      System.out.println("Esse livro não está nessa categoria");	
			      return;
			    }
			   
			    // mostra o detalhes de cada livro
			    livro.mostrarDetalhes();
			    System.out.println("\n1 - Baixar PDF");
			    System.out.println("2 - Ler Online");
			    System.out.println("0 - Voltar");
			    // baixar precisa que o logado == true
	            // No HTML não funciona, no Java é apenas uma demonstração
			    
			    int opcaoLivro = lerInteiro();
			    
			    if (opcaoLivro == 1) {
			    	if (logado) {
			    	livro.baixar();
			    	// baixar pdf apenas se logado == true
			    	} else {
			    	System.out.println("Você precisa estar logado para baixar. Use 1 (login) ou 2 (cadastrar).");
			    	} 
			    } else if(opcaoLivro == 2) {
			    	if(logado) {
			    livro.lerOnline();
			    } else {
			    	System.out.println("Você precisa estar logado para baixar. Use 1 (login) ou 2 (cadastrar).");
			    }
			   }
			  }
			 }
		  
		
		
		
	
