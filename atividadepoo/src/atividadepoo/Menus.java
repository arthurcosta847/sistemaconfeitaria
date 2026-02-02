package atividadepoo;

import java.util.Scanner;

public class Menus {
    public static void menu(VetorPrateleira prateleira) throws SoBoloException{
        Scanner sc = new Scanner(System.in);
        int opcao = 0;
        System.out.println("1 - Manter Bolos"); 
        System.out.println("2 - Manter Prateleiras");
        System.out.println("3 - Manter Bolos escolhidos.");
        System.out.println("4 - Finalizar.");
        do {
            opcao = sc.nextInt();
            switch (opcao){
                case 1:
                    System.out.println("Menu de Bolos");
                    submenu(prateleira);
                    break;
                case 2:
                    System.out.println("Menu de Prateleiras");
                    submenu(prateleira);
                    break;
                case 3:
                    System.out.println("Menu de Bolos Escolhidos");
                    submenu(prateleira);
                    break;
                case 4:
                    System.out.println("Finalizando...");
                    break;
                default:
                    System.out.println("Opção Inválida!");
            }

        } while (opcao != 4);


    }

    public static void submenu(VetorPrateleira prateleira) throws SoBoloException{
        Scanner sc = new Scanner(System.in);
        int opcao = 0;
        int id;
	    double custo;
	    int form;
        int opc;
        boolean slac; 
        boolean rec;
        boolean cob;
        double ladoa;
        double ladob;
        double raio;
        System.out.println("1 - Listar Todos");
        System.out.println("2 - Cadastrar");
        System.out.println("3 - Consultar");
        System.out.println("4 - Alterar");
        System.out.println("5 - Excluir");
        System.out.println("6 - Voltar ao Menu Principal");

        do {
            opcao = sc.nextInt();
            switch (opcao){
                case 1:
                    System.out.println("1 - Listagem geral");
                    System.out.println("2 - Listagem por tipo");
                    opc = sc.nextInt();
                    if (opc == 1){
                        prateleira.listar();
                    } else if (opc == 2){
                        System.out.println("Digite o tipo do bolo (S - Simples / T - Torta): ");
                        char t = sc.next().charAt(0);
                        prateleira.listar(t);
                    } else {
                        throw new SoBoloException("Opção inválida!");
                    }
                    break;
                case 2:
                    System.out.println("Deseja cadastrar um bolo simples ou uma torta? (1 - Bolo simples/2 - Torta)");
                    opc = sc.nextInt();
                    sc.nextLine();
                    if (opc == 1){
                        System.out.println("Digite o ID:");
                            id = sc.nextInt();
                            sc.nextLine();
                        System.out.println("Digite o formato (1 - Quadrado/2 - Retangular/3 - Redondo):");
                            form = sc.nextInt();
                            sc.nextLine();
                            switch (form){
                                case 1:
                                System.out.println("Digite o lado:");
                                ladoa = sc.nextDouble();
                                sc.nextLine();
                                break;

                                case 2:
                                ladoa = sc.nextDouble();
                                sc.nextLine();
                                ladob = sc.nextDouble();
                                sc.nextLine();
                                break;

                                case 3:
                                raio = sc.nextDouble();
                                sc.nextLine();
                                break;

                                default: 
                                throw new SoBoloException("Opção inválida!");
                                break;
                            }
                        System.out.println("Digite o custo por área:");
                            custo = sc.nextDouble();
                            sc.nextLine();
                        System.out.println("Ele possui lactose? (1 - Sim/2 - Não):");
                            opc = sc.nextInt();
                            sc.nextLine();
                            if (opc == 1){
                                slac = false;
                            } else if (opc == 2){
                                slac = true;
                            } else {
                                throw new SoBoloException("Opção inválida!");
                            }
                            if (form == 1){
                                prateleira.inserir(id, custo, new FQuadrado(ladoa), slac);
                            } else if (form == 2){
                                prateleira.inserir(id, custo, new FRetangular(ladoa, ladob), slac);
                            } else if (form == 3){
                                prateleira.inserir(id, custo, new FRedondo(raio), slac);
                            } 
                    } else if(opc == 2){
                        System.out.println("Digite o ID:");
                            id = sc.nextInt();
                            sc.nextLine();
                        System.out.println("Digite o formato (1 - Quadrado/2 - Retangular/3 - Redondo):");
                            form = sc.nextInt();
                            sc.nextLine();
                            switch (form){
                                case 1:
                                System.out.println("Digite o lado:");
                                ladoa = sc.nextDouble();
                                sc.nextLine();
                                break;

                                case 2:
                                ladoa = sc.nextDouble();
                                sc.nextLine();
                                ladob = sc.nextDouble();
                                sc.nextLine();
                                break;

                                case 3:
                                raio = sc.nextDouble();
                                sc.nextLine();
                                break;

                                default: 
                                throw new SoBoloException("Opção inválida!");
                                break;
                            }
                        System.out.println("Digite o custo por área:");
                            custo = sc.nextDouble();
                            sc.nextLine();
                        System.out.println("Ele possui recheio? (1 - Sim/2 - Não):");
                            opc = sc.nextInt();
                            sc.nextLine();
                            if (opc == 1){
                                rec = true;
                            } else if (opc == 2){
                                rec = false;
                            } else {
                                throw new SoBoloException("Opção inválida!");
                            }

                            System.out.println("Ele possui cobertura? (1 - Sim/2 - Não):");
                            opc = sc.nextInt();
                            sc.nextLine();
                            if (opc == 1){
                                cob = true;
                            } else if (opc == 2){
                                cob = false;
                            } else {
                                throw new SoBoloException("Opção inválida!");
                            }
                            if (form == 1){
                                prateleira.inserir(id, custo, new FQuadrado(ladoa), rec, cob);
                            } else if (form == 2){
                                prateleira.inserir(id, custo, new FRetangular(ladoa, ladob), rec, cob);
                            } else if (form == 3){
                                prateleira.inserir(id, custo, new FRedondo(raio), rec, cob);
                            }
                    } else {
                        throw new SoBoloException("Opção inválida!");
                    }
                    
                    break;
                case 3:
                    System.out.println("Consultar");
                    break;
                case 4:
                    System.out.println("Alterar");
                    break;
                case 5:
                    System.out.println("Excluir");
                    break;
                case 6:
                    System.out.println("Voltando ao Menu Principal...");
                    break;
                default:
                    System.out.println("Opção Inválida!");
            }

        } while (opcao != 6);
    }
}
