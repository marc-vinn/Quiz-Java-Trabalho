public class main {
    public static void main(String[] args) {

        Cabecalho cabecalho = new Cabecalho();
        cabecalho.mostrarcabeçalho();

        int acertos = 0;
        String resposta;


        Questao n1 = new Questao();
        n1.pergunta = "1) Qual o diretor do filme 'Um Sonho de Liberdade'?";
        n1.opcaoA = "A) Francis Ford Coppola";
        n1.opcaoB = "B) Steven Spielberg";
        n1.opcaoC = "C) Frank Darabont";
        n1.opcaoD = "D) Christopher Nolan";
        n1.opcaoE = "E) Quentin Tarantino";
        n1.correta = "C";
        n1.escrevaQuestao();
        resposta = n1.leiaResposta();
        if(n1.isCorreta(resposta)) {
            acertos++; }

        System.out.println("===========================================");


        Questao n2 = new Questao();
        n2.pergunta = "2) Qual filme detém o recorde de maior bilheteria de todos os tempos?";
        n2.opcaoA = "A) Avatar";
        n2.opcaoB = "B) Vingadores: Ultimato";
        n2.opcaoC = "C) Titanic";
        n2.opcaoD = "D) Star Wars: O Despertar da Força";
        n2.opcaoE = "E) Jurassic World";
        n2.correta = "A";
        n2.escrevaQuestao();
        resposta = n2.leiaResposta();
        if(n2.isCorreta(resposta)) {
            acertos++; }

        System.out.println("===========================================");

        Questao n3 = new Questao();
        n3.pergunta = "3) Qual ator interpretou o Coringa em 'Batman: O Cavaleiro das Trevas' (2008)?";
        n3.opcaoA = "A) Joaquin Phoenix";
        n3.opcaoB = "B) Jack Nicholson";
        n3.opcaoC = "C) Jared Leto";
        n3.opcaoD = "D) Heath Ledger";
        n3.opcaoE = "E) Mark Hamill";
        n3.correta = "D";
        n3.escrevaQuestao();
        resposta = n3.leiaResposta();
        if(n3.isCorreta(resposta)) {
            acertos++; }

        System.out.println("===========================================");

        Questao n4 = new Questao();
        n4.pergunta = "4) Em 'Matrix', qual a cor da pílula que Neo toma para ver a realidade?";
        n4.opcaoA = "A) Verde";
        n4.opcaoB = "B) Azul";
        n4.opcaoC = "C) Vermelha";
        n4.opcaoD = "D) Amarela";
        n4.opcaoE = "E) Roxa";
        n4.correta = "C";
        n4.escrevaQuestao();
        resposta = n4.leiaResposta();
        if(n4.isCorreta(resposta)) {
            acertos++; }

        System.out.println("===========================================");


        Questao n5 = new Questao();
        n5.pergunta = "5) Qual foi o primeiro longa-metragem de animação da Disney?";
        n5.opcaoA = "A) Pinóquio";
        n5.opcaoB = "B) Branca de Neve e os Sete Anões";
        n5.opcaoC = "C) Bambi";
        n5.opcaoD = "D) Fantasia";
        n5.opcaoE = "E) Cinderela";
        n5.correta = "B";
        n5.escrevaQuestao();
        resposta = n5.leiaResposta();
        if(n5.isCorreta(resposta)) {
            acertos++; }

        System.out.println("===========================================");

        Questao n6 = new Questao();
        n6.pergunta = "6) Qual desses diretores nunca ganhou um Oscar de Melhor Diretor?";
        n6.opcaoA = "A) Alfred Hitchcock";
        n6.opcaoB = "B) Martin Scorsese";
        n6.opcaoC = "C) Bong Joon-ho";
        n6.opcaoD = "D) Peter Jackson";
        n6.opcaoE = "E) Guillermo del Toro";
        n6.correta = "A";
        n6.escrevaQuestao();
        resposta = n6.leiaResposta();
        if(n6.isCorreta(resposta)) {
            acertos++; }

        System.out.println("===========================================");

        Questao n7 = new Questao();
        n7.pergunta = "7) Qual filme ganhou o primeiro Oscar de Melhor Filme da história?";
        n7.opcaoA = "A) Wings (Asas)";
        n7.opcaoB = "B) E o Vento Levou";
        n7.opcaoC = "C) Casablanca";
        n7.opcaoD = "D) Metropolis";
        n7.opcaoE = "E) Luzes da Cidade";
        n7.correta = "A";
        n7.escrevaQuestao();
        resposta = n7.leiaResposta();
        if(n7.isCorreta(resposta)) {
            acertos++; }

        System.out.println("===========================================");

        Questao n8 = new Questao();
        n8.pergunta = "8) No filme 'Pulp Fiction', o que há dentro da maleta?";
        n8.opcaoA = "A) Diamantes";
        n8.opcaoB = "B) Ouro";
        n8.opcaoC = "C) Uma arma";
        n8.opcaoD = "D) Nunca é revelado";
        n8.opcaoE = "E) Documentos secretos";
        n8.correta = "D";
        n8.escrevaQuestao();
        resposta = n8.leiaResposta();
        if(n8.isCorreta(resposta)) {
            acertos++; }

        System.out.println("===========================================");

        Questao n9 = new Questao();
        n9.pergunta = "9) Qual é o nome do robô protagonista de 'Interestelar'?";
        n9.opcaoA = "A) R2-D2";
        n9.opcaoB = "B) TARS";
        n9.opcaoC = "C) HAL 9000";
        n9.opcaoD = "D) Sonny";
        n9.opcaoE = "E) Wall-E";
        n9.correta = "B";
        n9.escrevaQuestao();
        resposta = n9.leiaResposta();
        if(n9.isCorreta(resposta)) {
            acertos++; }

        System.out.println("===========================================");

        Questao n10 = new Questao();
        n10.pergunta = "10) Quem interpretou Jack Sparrow em 'Piratas do Caribe'?";
        n10.opcaoA = "A) Brad Pitt";
        n10.opcaoB = "B) Orlando Bloom";
        n10.opcaoC = "C) Johnny Depp";
        n10.opcaoD = "D) Tom Cruise";
        n10.opcaoE = "E) Robert Downey Jr.";
        n10.correta = "C";
        n10.escrevaQuestao();
        resposta = n10.leiaResposta();
        if(n10.isCorreta(resposta)) {
            acertos++; }

        System.out.println("===========================================");

        Questao n11 = new Questao();
        n11.pergunta = "11) Qual filme brasileiro foi indicado ao Oscar de Melhor Filme Estrangeiro em 1999?";
        n11.opcaoA = "A) Cidade de Deus";
        n11.opcaoB = "B) Tropa de Elite";
        n11.opcaoC = "C) Central do Brasil";
        n11.opcaoD = "D) Carandiru";
        n11.opcaoE = "E) O Auto da Compadecida";
        n11.correta = "C";
        n11.escrevaQuestao();
        resposta = n11.leiaResposta();
        if(n11.isCorreta(resposta)) {
            acertos++; }

        System.out.println("===========================================");

        Questao n12 = new Questao();
        n12.pergunta = "12) Qual o nome da inteligência artificial de '2001: Uma Odisseia no Espaço'?";
        n12.opcaoA = "A) JARVIS";
        n12.opcaoB = "B) SKYNET";
        n12.opcaoC = "C) C-3PO";
        n12.opcaoD = "D) HAL 9000";
        n12.opcaoE = "E) VIKI";
        n12.correta = "D";
        n12.escrevaQuestao();
        resposta = n12.leiaResposta();
        if(n12.isCorreta(resposta)) {
            acertos++; }

        System.out.println("===========================================");

        Questao n13 = new Questao();
        n13.pergunta = "13) Quantos filmes compõem a trilogia original de 'Star Wars'?";
        n13.opcaoA = "A) 2";
        n13.opcaoB = "B) 3";
        n13.opcaoC = "C) 4";
        n13.opcaoD = "D) 6";
        n13.opcaoE = "E) 9";
        n13.correta = "B";
        n13.escrevaQuestao();
        resposta = n13.leiaResposta();
        if(n13.isCorreta(resposta)) {
            acertos++; }

        System.out.println("===========================================");

        Questao n14 = new Questao();
        n14.pergunta = "14) Qual filme de terror se passa no Hotel Overlook?";
        n14.opcaoA = "A) O Exorcista";
        n14.opcaoB = "B) It: A Coisa";
        n14.opcaoC = "C) O Iluminado";
        n14.opcaoD = "D) Psicose";
        n14.opcaoE = "E) Invocação do Mal";
        n14.correta = "C";
        n14.escrevaQuestao();
        resposta = n14.leiaResposta();
        if(n14.isCorreta(resposta)) {
            acertos++; }

        System.out.println("===========================================");

        Questao n15 = new Questao();
        n15.pergunta = "15) Qual o nome do vilão principal de 'Vingadores: Guerra Infinita'?";
        n15.opcaoA = "A) Loki";
        n15.opcaoB = "B) Ultron";
        n15.opcaoC = "C) Kang";
        n15.opcaoD = "D) Galactus";
        n15.opcaoE = "E) Thanos";
        n15.correta = "E";
        n15.escrevaQuestao();
        resposta = n15.leiaResposta();
        if(n15.isCorreta(resposta)) {
            acertos++; }

        System.out.println("===========================================");
        System.out.println("Quiz Finalizado!");
        System.out.println("Total de acertos: " + acertos + " / 15");
        System.out.println("Média da pontuação: " + (acertos / 15.00));
        System.out.println("Obrigado por jogar!");

    }
}