public final class LivroDeNotas {
    private String nomeDisciplina;

    LivroDeNotas(String n) {
        setNomeDisciplina(n);
    }

    
    //setter
    public void setNomeDisciplina(String n){
        if (n.length() >= 5) {
        nomeDisciplina = n;
        }
    }

    //getter
    public String getNomedisciplina(){
        return nomeDisciplina;
    }
    void exibirMensagem(){
        //System.out.println("Bem vindo ao livro de Notas de " + nomeDisciplina);
        System.out.printf("Bem vindo ao livro de Notas de %s\n", nomeDisciplina);
    }
}

