import java.util.ArrayList;
import java.util.Scanner;

class Funcionario {
        String nome;
        int matricula;

        double salarioBase = 2000;

        double vendas;
        double comissao;
        double valor;
        double quantidade;

        int tipo;

        double calcularSalario() {
        if (tipo == 1) {
            return salarioBase;
        } else if (tipo == 2) {
            return salarioBase + (vendas * comissao / 100);
        } else {
            return salarioBase + (valor * quantidade);
        }
    }
}

public class FolhaPagamento {
    public static void main(String[] args) {
        ArrayList<Funcionario> lista = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        
        String nome;
        int matricula;
        double vendas;
        double comissao;
        double valor;
        double quantidade;
        
        int opcao = 1;
        
        while (opcao != 0) {
            System.out.println("Digite o número da opção correspondente ao colaborador que será cadastrado:");
            System.out.println("1 - Cadastrar Funcionário Padrão");
            System.out.println("2 - Cadastrar Funcionário Comissionado");
            System.out.println("3 - Cadastrar Funcionário Produção");
            System.out.println("4 - Gerar Folha de Pagamento");
            System.out.println("0 - Sair do Programa");
    
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch(opcao) {
                case 1: {
                    System.out.println("Digite o nome do funcionário:");
                    nome = scanner.nextLine();
                    
                    System.out.println("Digite o número da matrícula do funcionário:");
                    matricula = scanner.nextInt();
                    scanner.nextLine();
                    
                    System.out.println("Funcionário cadastrado com sucesso!");
                    Funcionario f = new Funcionario();

                    f.nome = nome;
                    f.matricula = matricula;
                    f.tipo = 1;

                    lista.add(f);
                    
                    System.out.println("Pressione ENTER para voltar ao menu...");
                    scanner.nextLine();
                break;
                }

                case 2: {
                    System.out.println("Digite o nome do funcionário:");
                    nome = scanner.nextLine();
                    
                    System.out.println("Digite o número da matrícula do funcionário:");
                    matricula = scanner.nextInt();
                    scanner.nextLine();
                    
                    System.out.println("Digite o valor total de vendas mensais do funcionário:");
                    vendas = scanner.nextInt();
                    scanner.nextLine();
                    
                    System.out.println("Digite o percentual de comissão do funcionário:");
                    comissao = scanner.nextInt();
                    scanner.nextLine();
                    
                    System.out.println("Funcionário cadastrado com sucesso!");
                    Funcionario f = new Funcionario();
                    f.nome = nome;
                    f.matricula = matricula;
                    f.vendas = vendas;
                    f.comissao = comissao;
                    f.tipo = 2;
                    lista.add(f);
                    
                    System.out.println("Pressione ENTER para voltar ao menu...");
                    scanner.nextLine();
                break;
                }

                case 3: {
                    System.out.println("Digite o nome do funcionário:");
                    nome = scanner.nextLine();
                    
                    System.out.println("Digite o número da matrícula do funcionário:");
                    matricula = scanner.nextInt();
                    scanner.nextLine();
                    
                    System.out.println("Digite a quantidade de peças produzidas no mês:");
                    quantidade = scanner.nextInt();
                    scanner.nextLine();
                    
                    System.out.println("Digite o valor da peça:");
                    valor = scanner.nextInt();
                    scanner.nextLine();
                    
                    System.out.println("Funcionário cadastrado com sucesso!");
                    Funcionario f = new Funcionario();
                    f.nome = nome;
                    f.matricula = matricula;
                    f.valor = valor;
                    f.quantidade = quantidade;
                    f.tipo = 3;
                    lista.add(f);
                    
                    System.out.println("Pressione ENTER para voltar ao menu...");
                    scanner.nextLine();
                break;
                }

                case 4: {
                    if (lista.isEmpty()) {
                    System.out.println("Você não cadastrou nenhum funcionário!");
                } else {
                    System.out.println("\nTotal de pessoas cadastradas: " + lista.size());
                    System.out.println("------- Folha de Pagamento -------");

                for (Funcionario f : lista) {

                    System.out.println("\nNome: " + f.nome);
                    System.out.println("Matrícula: " + f.matricula);
                    System.out.println("Salário Fixo: " + f.salarioBase);

                if (f.tipo == 1) {
                    System.out.println("Extras: 0.0");
                    } 
                else if (f.tipo == 2) {
                    double comissaoCalculada = (f.vendas * f.comissao / 100);
                    System.out.println("Comissão: " + comissaoCalculada);
                } 
            else {
                    double produtividade = (f.valor * f.quantidade);
                    System.out.println("Produtividade: " + produtividade);
                }

                    System.out.println("Salário final: R$ " + String.format("%.2f", f.calcularSalario()));
                }
            }   

                    System.out.println("\nPressione ENTER para voltar ao menu...");
                    scanner.nextLine();
                break;
                }

                case 0:
                    System.out.println("Encerrando o programa...");
                break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        scanner.close();
    }
}