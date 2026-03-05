public class TesteLivroDeNotas {
    public static void main(String[] args) { //cria a função sem retorno
        LivroDeNotas Livro1 = new LivroDeNotas("Engenharia de Software"); //cria o primeiro livro de notas
        //Livro1.setNomeDisciplina("Engenharia de Softwre"); //atribui um nome
        Livro1.exibirMensagem(); //exibe a mensagem
        var Livro2 = new LivroDeNotas("POO"); //cria o segundo livro de notas
        //Livro2.setNomeDisciplina("POO"); //atribui um nome
        Livro2.exibirMensagem(); //exibe a mensagem
        System.out.println(Livro1.getNomedisciplina()); //mostra o nome da disciplina
        System.out.println(Livro2.getNomedisciplina()); //mostra o nome da disciplina
    }
}
