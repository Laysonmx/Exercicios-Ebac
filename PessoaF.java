package mod13;

public class PessoaF extends Pessoa {

    public static void main(String args[]) {
        Pessoa pessoa = new PessoaF();
        pessoa.setNome("Rodrigo" );
        pessoa.setSobrenome("Pires" );
        pessoa.setCPF("987.654.321-99" );
        System.out.println("Nome:" + pessoa.getNome());
        System.out.println("Sobrenome:" + pessoa.getSobrenome());
        System.out.println("CPF:" + pessoa.getCPF());
    }
}

