package maratonajava.introducao.introducao;

public class arrays02 {
    public static void main(String[] args) {
        String [] nomes = new String [3];
        nomes [0] = "Carlos";
        nomes [1] = "Gonçalves";
        nomes [2] = "Henrique";
        for (int i = 0; i < nomes.length; i++) { //(nomes.length faz com que i acompanhe a quantidade declaradas
            System.out.println(nomes[i]);
        }
    }
}
