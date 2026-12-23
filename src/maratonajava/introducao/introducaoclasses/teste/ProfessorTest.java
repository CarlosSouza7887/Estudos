package maratonajava.introducao.introducaoclasses.teste;

import maratonajava.introducao.introducaoclasses.dominio.Professor;

public class ProfessorTest {
    public static void main(String[] args) {
        Professor professor = new Professor();

        professor.nome = "Julius";
        professor.idade = 40;
        professor.sexo = 'M';

        System.out.println("Nome: " + professor.nome+ " idade: " + professor.idade+ " sexo: " + professor.sexo);
    }
}
