package estanteAberta;
public class Acervo {
  
   private Livro[] acervo;
  
   public void carregarAcervo() {
      
       if (acervo != null) {
           return;
       }
       acervo = new Livro[38];
       //  Educação - livros 1 a 8
       acervo[0] = new Livro("A Revolução dos Bichos", "George Orwell", "Educação", "Fábula política de George Orwell publicada em 1945. Os animais de uma fazenda expulsam o dono humano e passam a governar a si mesmos, mas aos poucos os porcos assumem o comando e traem os ideais da revolução. A obra é uma sátira sobre o poder, a propaganda e a corrupção dos regimes autoritários.");
       acervo[1] = new Livro("A República", "Platão", "Educação", "Diálogo clássico em que Sócrates discute a justiça e imagina como seria uma cidade ideal, governada por filósofos.");
       acervo[2] = new Livro("O Cupom Falso", "Liev Tolstói", "Educação", "Novela em que uma pequena desonestidade desencadeia uma sequência de crimes e transformações na vida de várias pessoas.");
       acervo[3] = new Livro("A Sabedoria do Padre Brown", "G. K. Chesterton", "Educação", "Contos policiais em que um padre-detetive resolve crimes pela compreensão da natureza humana, e não por provas técnicas.");
       acervo[4] = new Livro("Fundamentação da Metafísica dos Costumes (Edição Comentada)", "Immanuel Kant", "Educação", "Apresenta as bases da ética kantiana e o conceito do imperativo categórico.");
       acervo[5] = new Livro("Sobre o Fundamento da Moral (Edição Comentada)", "Arthur Schopenhauer", "Educação", "Analisa a compaixão como a verdadeira base das ações morais humanas.");
       acervo[6] = new Livro("O Mundo como Vontade e Representação", "Arthur Schopenhauer", "Educação", "Explora a realidade através da dualidade entre a percepção e a vontade interior.");
       acervo[7] = new Livro("Crítica da Razão Pura (Edição Comentada)", "Immanuel Kant", "Educação", "Obra fundamental que investiga os limites e as possibilidades do conhecimento humano.");
       // Literatura - livros 9 a 18
       acervo[8] = new Livro("Iracema", "José de Alencar", "Literatura", "Romance indianista publicado em 1865 que conta o amor entre Iracema, jovem indígena tabajara, e Martim, guerreiro português. A narrativa mostra o encontro entre culturas, os conflitos entre os povos indígenas e a chegada dos portugueses ao Ceará, misturando romance, história e poesia. É uma das principais obras do Romantismo brasileiro.");
       acervo[9] = new Livro("O Cortiço", "Aluísio Azevedo", "Literatura", "Romance naturalista que retrata a vida num cortiço do Rio de Janeiro e a ambição de João Romão, mostrando como o meio molda as pessoas.");
       acervo[10] = new Livro("O Sonho de um Homem Ridículo", "Fiódor Dostoiévski", "Literatura", "Conto filosófico em que um homem desiludido tem um sonho que transforma sua visão sobre a vida e a humanidade.");
       acervo[11] = new Livro("A Metamorfose", "Franz Kafka", "Literatura", "Novela de Franz Kafka publicada em 1915. Gregor Samsa, caixeiro-viajante, acorda transformado em um inseto gigante e vê a vida da família mudar. À medida que ele perde o lugar que ocupava, a história trata de isolamento, alienação e do valor que a sociedade dá a quem deixa de ser útil.");
       acervo[12] = new Livro("O Mulato", "Aluísio Azevedo", "Literatura", "Um romance que denuncia o preconceito racial e a hipocrisia social no Maranhão do século XIX.");
       acervo[13] = new Livro("Dom Casmurro", "Machado de Assis", "Literatura", "Bentinho narra suas memórias e investiga a dúvida sobre a possível traição de Capitu.");
       acervo[14] = new Livro("Senhora", "José de Alencar", "Literatura", "Após enriquecer, Aurélia compra o casamento com o homem que a abandonou por dinheiro.");
       acervo[15] = new Livro("O Presidente Negro", "Monteiro Lobato", "Literatura", "Uma ficção futurista ambientada nos Estados Unidos do ano 2228 sobre política e sociedade.");
       acervo[16] = new Livro("Caçadas de Pedrinho", "Monteiro Lobato", "Literatura", "A turma do Sítio do Picapau Amarelo enfrenta uma perigosa onça-pintada na mata.");
       acervo[17] = new Livro("Negrinha", "Monteiro Lobato", "Literatura", "Coletânea de contos que retrata a infância e a injustiça social no Brasil pós-abolição.");
       // Artes e Cultura - livros 19 a 28
       acervo[18] = new Livro("Romeu e Julieta", "William Shakespeare", "Artes e Cultura", "Tragédia de William Shakespeare escrita no final do século XVI. Romeu e Julieta, jovens de duas famílias rivais de Verona, os Montéquio e os Capuleto, se apaixonam em segredo e tentam viver esse amor apesar do ódio entre as casas. A peça mostra como a rivalidade e a pressa das decisões levam a um desfecho trágico.");
       acervo[19] = new Livro("Alice no País das Maravilhas", "Lewis Carroll", "Artes e Cultura", "Alice cai numa toca de coelho e chega a um mundo de personagens e situações absurdas, numa fantasia clássica sobre curiosidade e imaginação.");
       acervo[20] = new Livro("Arte e Cultura: Produção, Difusão e Reapropriação", "Ezequiel Martins Ferreira (Org.)", "Artes e Cultura", "Coletânea que discute a produção, a difusão e a reapropriação da arte e da cultura.");
       acervo[21] = new Livro("A Arte da Guerra", "Sun Tzu", "Artes e Cultura", "Tratado militar chinês antigo sobre estratégia, planejamento e liderança, aplicado também a negócios e política.");
       acervo[22] = new Livro("Édipo Rei", "Sófocles", "Artes e Cultura", "Tragédia grega sobre um rei que tenta fugir de uma profecia inevitável sobre seu destino.");
       acervo[23] = new Livro("História da Arte", "Ana Cecília Soares", "Artes e Cultura", "Panorama dos principais períodos e movimentos da história da arte ao longo do tempo.");
       acervo[24] = new Livro("A Trajetória da Estética", "Giovanni Reale e Dario Antiseri", "Artes e Cultura", "Percorre a evolução das ideias sobre o belo e a arte ao longo da história da filosofia."); // VERIFICAR DIREITOS AUTORAIS
       acervo[25] = new Livro("Antígona", "Sófocles", "Artes e Cultura", "Clássico teatral sobre o conflito entre as leis humanas do Estado e o dever familiar.");
       acervo[26] = new Livro("Didascalicon", "Hugo de São Vítor", "Artes e Cultura", "Obra medieval do século XII que orienta o estudo e a leitura, organizando as artes e os saberes da época.");
       acervo[27] = new Livro("A Arte de Ler", "Émile Faguet", "Artes e Cultura", "Guia do crítico francês sobre como ler com atenção e proveito, com conselhos para diferentes tipos de leitura.");
       // Ciências e Tecnologia - livros 29 a 38
       acervo[28] = new Livro("O Alienista", "Machado de Assis", "Ciências e Tecnologia", "Novela de Machado de Assis publicada em 1882. O médico Simão Bacamarte chega a Itaguaí e funda a Casa Verde, um hospício onde passa a internar um número cada vez maior de moradores, mudando o que se entende por loucura e por sanidade. Com ironia, a obra faz uma crítica à ciência e ao poder de quem decide quem é normal.");
       acervo[29] = new Livro("I Have No Mouth, and I Must Scream", "Harlan Ellison", "Ciências e Tecnologia", "Conto de ficção científica em que cinco sobreviventes são mantidos por um supercomputador cruel."); // VERIFICAR DIREITOS AUTORAIS
       acervo[30] = new Livro("A Volta ao Mundo em Oitenta Dias", "Júlio Verne", "Ciências e Tecnologia", "Phileas Fogg aposta que consegue dar a volta ao mundo em oitenta dias, numa aventura que celebra as viagens e a tecnologia do século XIX.");
       acervo[31] = new Livro("O Espreitador", "Felipe Castilho", "Ciências e Tecnologia", "Narrativa de ficção do autor brasileiro Felipe Castilho."); // VERIFICAR DIREITOS AUTORAIS
       acervo[32] = new Livro("Tecnologia e Inovação", "Miriam de Magdala", "Ciências e Tecnologia", "Discute o impacto das novas ferramentas digitais e processos criativos na sociedade.");
       acervo[33] = new Livro("O Brincar e a Tecnologia", "Edivaldo Vianna", "Ciências e Tecnologia", "Analisa como os jogos e recursos tecnológicos influenciam o desenvolvimento infantil.");
       acervo[34] = new Livro("Arte de Viver Bem", "Dr. Flávio Gikovate", "Ciências e Tecnologia", "Reflexões psicológicas sobre saúde emocional, relacionamentos e equilíbrio pessoal."); // VERIFICAR DIREITOS AUTORAIS
       acervo[35] = new Livro("Autismo e Aprendizagem", "Angelo Papim", "Ciências e Tecnologia", "Aborda estratégias práticas e científicas para apoiar o desenvolvimento escolar no autismo.");
       acervo[36] = new Livro("Poluição Luminosa", "Matheus Barbosa", "Ciências e Tecnologia", "Explica os efeitos do excesso de luz artificial na astronomia, na saúde e nos ecossistemas.");
       acervo[37] = new Livro("Manual Primeiros Socorros para Pais e Filhos", "Rute Agulhas", "Ciências e Tecnologia", "Guia prático com orientações rápidas para agir em emergências domésticas com crianças.");
   }
   // Lista todos os livros numerados.
   public void mostrarCatalogo() {
       carregarAcervo();  // carregarAcervo() em cada método público garante que o vetor existe antes de usar
       System.out.println("----- CATÁLOGO ESTANTE ABERTA -----");
       for (int i = 0; i < acervo.length; i =+ 1) { // o vetor começa em zero, porém a numeração dos livros em 1
           System.out.println((i + 1) + " - " + acervo[i].getTitulo() + " - "  // Usamos getters porque os atributos do Livro são private
                   + acervo[i].getAutor() + " [" + acervo[i].getCategoria() + "]");
       }
   }
   public void mostrarPorcategoria(String categoriaBuscada) {
       carregarAcervo();
       System.out.println("disponíveis em " + categoriaBuscada);
       for (int i = 0; i < acervo.length; i++) {
          
           if (acervo[i].getCategoria().equalsIgnoreCase(categoriaBuscada)) {
               // Mostramos o MESMO número do catálogo geral, para o número digitado levar ao livro certo.
               System.out.println((i + 1) + " - " + acervo[i].getTitulo() + " - " + acervo[i].getAutor());
           }
       }
   }
   // Entrega o livro escolhido pelo usuário (número de 1 a 38).
   public Livro getLivro(int numero) {
       carregarAcervo();
       // Número que não existe devolve null (não foi encontrado)
       if (numero >= 1 && numero <= acervo.length) {
           return acervo[numero - 1]; // volta de 1..38 (do usuário) para 0..37 (do vetor)
       }
       return null;
   }
}
