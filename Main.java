import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner leitor = new Scanner(System.in)) {
        ArrayList<Carro> estoque = new ArrayList<>();
        int opcao = 0;

        while (opcao != 3) {
            System.out.println("\n---- MENU ----");
            System.out.println("Escolha uma das opções abaixo para continuar");
            System.out.println("1: Adicionar |"+
                "2: Filtrar baratos |"+
                "3: Sair"
            );
            opcao = Integer.valueOf(leitor.nextLine());


            if (opcao == 1) {
                Carro novoCarro = new Carro();
                System.out.print("Digite o modelo do carro:");
                String modelo = leitor.nextLine();
                novoCarro.setModelo(modelo);

                System.out.println("Digite o preço:");
                double preco = Double.parseDouble(leitor.nextLine());
                novoCarro.setPreco(preco);

                estoque.add(novoCarro);

                System.out.println("Cadastro realizado com sucesso!"+
                    "\nCarro: " + modelo +
                    "\nPreço: R$ " + preco
                );
            } else if (opcao == 2) {
                System.out.println("Digite o carro que deseja procurar:");
                String buscaModelo = leitor.nextLine();
                
                System.out.println("\n---- Resultados encontrados ----");
                estoque.stream()
                .filter(carro -> carro.getModelo().toLowerCase().contains(buscaModelo.toLowerCase()))
                .forEach(carro -> System.out.println("Modelo: " + carro.getModelo() +
                    "\nPreço: R$ " + carro.getPreco()
                ));
                }
            }
        }

    }
    
}
