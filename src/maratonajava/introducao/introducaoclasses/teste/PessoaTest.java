package maratonajava.introducao.introducaoclasses.teste;

import maratonajava.introducao.introducaoclasses.dominio.Pessoa;

public class PessoaTest {
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa();
        pessoa.nome = "Henry";
        pessoa.idade = 20;
        pessoa.sexo = 'M';


        System.out.println(pessoa.nome);
        System.out.println(pessoa.idade);
        System.out.println(pessoa.sexo);
    }
}
