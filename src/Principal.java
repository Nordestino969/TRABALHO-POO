import java.util.Scanner;

import br.com.cdl.moviehub.calculos.CalculadoraDeTempo;
import br.com.cdl.moviehub.modelos.Filme;
import br.com.cdl.moviehub.modelos.Serie;
import br.com.cdl.moviehub.modelos.Anime;

public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Informação dos filmes
        Anime anime1 = new Anime();
        System.out.println("Digite o nome do anime:");
        anime1.setNome(scanner.nextLine());
        System.out.println("Digite o nome da categoria:");
        anime1.setCategoria(scanner.nextLine());
        System.out.println("Digite o nome do studio:");
        anime1.setStudio(scanner.nextLine());
        System.out.println("Digite o ano de lançamento do anime:");
        anime1.setAnoDeLancamento(Integer.parseInt(scanner.nextLine().trim()));
        System.out.println("Digite a duração do anime em minutos:");
        anime1.setTotalEmMinutos(Integer.parseInt(scanner.nextLine().trim()));
        System.out.println("Digite a quantidade de avaliações:");
        int qtd = Integer.parseInt(scanner.nextLine().trim());
        for (int i=0;i<qtd;i++){
            System.out.println("Digite a nota da avaliação " + (i+1) + ":");
            anime1.avalia(Double.parseDouble(scanner.nextLine().trim()));
        }


    }
}
