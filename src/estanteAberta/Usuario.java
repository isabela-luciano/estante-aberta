package estanteAberta;
public class Usuario {
   
	
	// encapsulamento -> a senha fica como private dentro da classe
	private String email;
	private String senha;
	
	// obriga informar o email e senha para criar um usuario
	public Usuario(String email, String senha) {
		this.email = email;
		this.senha = senha;
	}
	// o login precisa comparar o email digitado com o cadastrado
	public String getEmail() {
		return email;
	}
	// a própria classe verifica se a senha está correta
	public boolean validarSenha(String tentativa) {
		return senha.equals(tentativa);
	}
	
	
	
}

