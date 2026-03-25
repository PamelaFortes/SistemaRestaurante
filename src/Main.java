/*
Métodos - São funções dentro da classe (tipo ações do sistema)
    public void mostrarMenu(){
        System.out.printIn("1 - Ver Produtos");
--
Variáveis (escopo) - Onde a variável pode ser usada:

    int x = 10; // variável global (da classe)

    public void metodo() {
        int y = 5; // variável local (só existe aqui dentro)
    }
---
static - Pertence à classe, não ao objeto
    static int totalPedidos = 0;
Todos os objetos compartilham isso.
--------
Encapsulamento - Deixar atributos privados + usar getters/setters

    private String nome;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
-----
Construtor - Inicializa o objeto:

    public Cliente(String nome, String senha) {
        this.nome = nome;
        this.senha

 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Cliente cliente = new Cliente("pamela", "123");

        System.out.print("Login: ");
        String login = sc.nextLine();

        System.out.print("Senha: ");
        String senha = sc.nextLine();

        if (login.equals(cliente.getNome()) && senha.equals(cliente.getSenha())) {

            Pedido pedido = new Pedido();

            Produto p1 = new Produto("Hamburguer", 20);
            Produto p2 = new Produto("Refrigerante", 8);

            int opcao;

            do {
                System.out.println("1 - Hamburguer");
                System.out.println("2 - Refrigerante");
                System.out.println("3 - Finalizar");

                opcao = sc.nextInt();

                if (opcao == 1) {
                    pedido.adicionarProduto(p1);
                } else if (opcao == 2) {
                    pedido.adicionarProduto(p2);
                }

            } while (opcao != 3);

            pedido.mostrarPedido();

        } else {
            System.out.println("Login inválido!");
        }

        sc.close();
    }
}