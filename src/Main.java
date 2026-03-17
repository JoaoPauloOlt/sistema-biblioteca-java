import enums.Sexo;
import model.*;

public class Main {
    public static void main(String[] args) {

        Pessoa[] p = new Pessoa[2];
        Livro[] l = new Livro[3];

        p[0] = new Pessoa("Pedro", 22, Sexo.MASCULINO);
        p[1] = new Pessoa("Maria", 25, Sexo.FEMININO);

        l[0] = new Livro("Aprendendo Java", "Peter P.", p[0], 200);
        l[1] = new Livro("POO para Iniciantes", "Maicon M.", p[0], 300);
        l[2] = new Livro("Java Avançado", "Karolyne K.", p[1], 700);

        System.out.println(l[0]);
    }
}