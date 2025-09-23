package mod13;

public class PessoaJ extends Pessoa {

    public static void main(String args[]) {
        Pessoa pessoa = new PessoaJ();
        pessoa.setNome("Layson");
        pessoa.setSobrenome("Martins");
        pessoa.setCPF("123.456.789-00");
        pessoa.setCNPJ("12.345.678/0001-95");
        System.out.println("Nome:" + pessoa.getNome() );
        System.out.println("Sobrenome:" + pessoa.getSobrenome());
        System.out.println("CPF:" + pessoa.getCPF());
        System.out.println("CNPJ:" + pessoa.getCNPJ());
    }
}
