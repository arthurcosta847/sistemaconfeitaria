package atividadepoo;

import java.util.Scanner;
import java.util.List;
import java.util.InputMismatchException;



public class Menus {

    public static void menu(LPrateleiras listaprateleiras, LBolos listabolos) throws SoBoloException{

        Scanner sc = new Scanner(System.in);
        int opcao = 0;
        do {

        System.out.println();
        System.out.println("----- Bem-vindo ao sistema Só Bolo! -----");
        System.out.println("Digite uma opção:");
        System.out.println("1 - Menu de Bolos");
        System.out.println("2 - Menu das Prateleiras");
        System.out.println("3 - Finalizar");
       
            try {

                opcao = sc.nextInt();

                switch (opcao){

                    case 1:

                        System.out.println("Menu de Bolos");
                        submenuI(listaprateleiras, listabolos);

                        break;

                    case 2:

                        System.out.println("Menu de Prateleiras");
                        submenuII(listaprateleiras, listabolos);

                        break;

                    case 3:

                        System.out.println("Finalizando...");

                        break;

                    default:

                        System.out.println("Opção Inválida!");

                }
            } catch (SoBoloException e) {

                System.out.println("Erro: " + e.getMessage() + ". Tente novamente.");

            } catch (InputMismatchException e) {

                System.out.println("Entrada inválida. Digite um número válido.");
                sc.nextLine();

            }
        } while (opcao != 3);
    }



    public static void submenuI(LPrateleiras listaprateleiras, LBolos listabolos) throws SoBoloException{

        Scanner sc = new Scanner(System.in);
        int opcao = 0;
        int id = 0;
        double custo = 0;
        int form = 0;
        int opc = 0;
        boolean slac = false;
        boolean rec = false;
        boolean cob = false;
        double ladoa = 0;
        double ladob = 0;
        double raio = 0;

        System.out.println("1 - Listar bolos cadastrados");
        System.out.println("2 - Cadastrar novo bolo");
        System.out.println("3 - Consultar bolo");
        System.out.println("4 - Alterar bolo");
        System.out.println("5 - Excluir bolo");
        System.out.println("6 - Voltar ao Menu Principal");

        do {
            try {

                System.out.println("Digite uma opção:");
                opcao = sc.nextInt();

                switch (opcao){

                    case 1:

                        System.out.println("1 - Listagem geral");
                        System.out.println("2 - Listagem por tipo");
                        opc = sc.nextInt();

                        if (opc == 1){

                            listabolos.listar();

                        } else if (opc == 2){

                            System.out.println("Digite o tipo do bolo (S - Simples / T - Torta): ");
                            char t = sc.next().charAt(0);
                            listabolos.listar(t);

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

                                System.out.println("Digite o comprimento:");
                                ladoa = sc.nextDouble();
                                sc.nextLine();
                                System.out.println("Digite a altura:");
                                ladob = sc.nextDouble();
                                sc.nextLine();

                                break;

                            case 3:

                                System.out.println("Digite o raio:");
                                raio = sc.nextDouble();
                                sc.nextLine();

                                break;

                            default:

                                throw new SoBoloException("Opção inválida!");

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

                                listabolos.inserir(new BoloSimples(id, custo, new FQuadrado(ladoa), slac));

                            } else if (form == 2){

                                listabolos.inserir(new BoloSimples(id, custo, new FRetangular(ladoa, ladob), slac));

                            } else if (form == 3){

                                listabolos.inserir(new BoloSimples(id, custo, new FRedondo(raio), slac));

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

                                System.out.println("Digite o comprimento:");
                                ladoa = sc.nextDouble();
                                sc.nextLine();
                                System.out.println("Digite a altura:");
                                ladob = sc.nextDouble();
                                sc.nextLine();

                                break;

                            case 3:

                                System.out.println("Digite o raio:");
                                raio = sc.nextDouble();
                                sc.nextLine();

                                break;

                            default:

                                throw new SoBoloException("Opção inválida!");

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

                                listabolos.inserir(new Torta(id, custo, new FQuadrado(ladoa), rec, cob));

                            } else if (form == 2){

                                listabolos.inserir(new Torta(id, custo, new FRetangular(ladoa, ladob), rec, cob));

                            } else if (form == 3){

                                listabolos.inserir(new Torta(id, custo, new FRedondo(raio), rec, cob));

                            }
                    } else {

                        throw new SoBoloException("Opção inválida!");

                    }
                    break;

                case 3:

                    System.out.println("Digite o ID do bolo que deseja consultar:");
                    id = sc.nextInt();

                    if (listabolos.buscar(id) == null) {
                        throw new SoBoloException("Bolo não encontrado!");
                    } else {
                        System.out.println(listabolos.buscar(id));
                    }
                    
                    break;

                case 4:

                    System.out.println("Digite o ID do bolo que deseja alterar:");
                    id = sc.nextInt();

                    if (listabolos.buscar(id) == null) {

                        throw new SoBoloException("Bolo não encontrado!");

                    } else if(listabolos.buscar(id) instanceof BoloSimples){

                        System.out.println("Digite o novo custo por área:");
                        custo = sc.nextDouble();
                        sc.nextLine();
                        listabolos.buscar(id).setCusto(custo);
                        System.out.println("O bolo possui lactose? (1 - Sim/2 - Não):");
                        opc = sc.nextInt();
                        sc.nextLine();

                        if (opc == 1){

                            listabolos.buscar(id).setSemLactose(false);

                        } else if (opc == 2){

                            listabolos.buscar(id).setSemLactose(true);

                        } else {

                            throw new SoBoloException("Opção inválida!");

                        }

                        System.out.println("Digite o novo formato (1 - Quadrado/2 - Retangular/3 - Redondo):");
                        form = sc.nextInt();
                        sc.nextLine();

                        switch (form){

                            case 1:

                                System.out.println("Digite o lado:");
                                ladoa = sc.nextDouble();
                                sc.nextLine();
                                listabolos.buscar(id).setFormato(new FQuadrado(ladoa));

                                break;

                            case 2:

                                System.out.println("Digite o comprimento:");
                                ladoa = sc.nextDouble();
                                sc.nextLine();
                                System.out.println("Digite a altura:");
                                ladob = sc.nextDouble();
                                sc.nextLine();
                                listabolos.buscar(id).setFormato(new FRetangular(ladoa, ladob));

                                break;

                            case 3:

                                System.out.println("Digite o raio:");
                                raio = sc.nextDouble();
                                sc.nextLine();
                                listabolos.buscar(id).setFormato(new FRedondo(raio));

                                break;

                            default:

                                throw new SoBoloException("Opção inválida!");

                            }

                            System.out.println("Digite o novo ID:");
                            int novoId = sc.nextInt();
                            sc.nextLine();
                            listabolos.buscar(id).setId(novoId);
                            System.out.println("Bolo alterado com sucesso!");

                    } else if (listabolos.buscar(id) instanceof Torta){

                        System.out.println("Digite o novo custo por área:");
                        custo = sc.nextDouble();
                        sc.nextLine();
                        listabolos.buscar(id).setCusto(custo);
                        System.out.println("A torta possui recheio? (1 - Sim/2 - Não):");
                        opc = sc.nextInt();
                        sc.nextLine();

                        if (opc == 1){

                            listabolos.buscar(id).setRecheio(true);

                        } else if (opc == 2){

                            listabolos.buscar(id).setRecheio(false);

                        } else {

                            throw new SoBoloException("Opção inválida!");

                        }

                        System.out.println("A torta possui cobertura? (1 - Sim/2 - Não):");
                        opc = sc.nextInt();
                        sc.nextLine();

                        if (opc == 1){

                            listabolos.buscar(id).setCobertura(true);

                        } else if (opc == 2){

                            listabolos.buscar(id).setCobertura(false);

                        } else {

                            throw new SoBoloException("Opção inválida!");

                        }

                        System.out.println("Digite o novo formato (1 - Quadrado/2 - Retangular/3 - Redondo):");
                        form = sc.nextInt();
                        sc.nextLine();

                        switch (form){

                            case 1:

                                System.out.println("Digite o lado:");
                                ladoa = sc.nextDouble();
                                sc.nextLine();
                                listabolos.buscar(id).setFormato(new FQuadrado(ladoa));

                                break;

                            case 2:

                                System.out.println("Digite o comprimento:");
                                ladoa = sc.nextDouble();
                                sc.nextLine();
                                System.out.println("Digite a altura:");
                                ladob = sc.nextDouble();
                                sc.nextLine();
                                listabolos.buscar(id).setFormato(new FRetangular(ladoa, ladob));

                                break;

                            case 3:

                                System.out.println("Digite o raio:");
                                raio = sc.nextDouble();
                                sc.nextLine();
                                listabolos.buscar(id).setFormato(new FRedondo(raio));

                                break;

                            default:

                                throw new SoBoloException("Opção inválida!");

                            }

                            System.out.println("Digite o novo ID:");
                            int novoId = sc.nextInt();
                            sc.nextLine();
                            listabolos.buscar(id).setId(novoId);
                            System.out.println("Torta alterada com sucesso!");

                    }
                    break;

                case 5:

                    System.out.println("Digite o ID do bolo que deseja excluir:");
                    id = sc.nextInt();
                    listabolos.remover(id);

                    break;

                case 6:

                    System.out.println("Voltando ao Menu Principal...");

                    break;

                default:

                    System.out.println("Opção Inválida!");

            }
            } catch (SoBoloException e) {

                System.out.println("Erro: " + e.getMessage() + ". Tente novamente.");

            } catch (InputMismatchException e) {

                System.out.println("Entrada inválida. Digite um número válido.");
                sc.nextLine();

            }
        } while (opcao != 6);
    }

    public static void submenuII(LPrateleiras listaprateleiras, LBolos listabolos) throws SoBoloException {

        Scanner sc = new Scanner(System.in);
        int opcao = 0;
        int id = 0;
        int opc = 0;
        int tam = 0;

        System.out.println("1 - Listar Prateleiras");
        System.out.println("2 - Listar bolos nas prateleiras");
        System.out.println("3 - Cadastrar prateleira");
        System.out.println("4 - Adicionar bolo à prateleira");
        System.out.println("5 - Consultar prateleira");
        System.out.println("6 - Alterar ID de prateleira");
        System.out.println("7 - Excluir prateleira");
        System.out.println("8 - Excluir bolo da prateleira");
        System.out.println("9 - Voltar ao Menu Principal");

        do {

            try {

                System.out.println("Digite uma opção:");
                opcao = sc.nextInt();

                switch (opcao){

                    case 1:

                    listaprateleiras.listar();

                    break;

                case 2:

                    System.out.println("1 - Listagem geral");
                    System.out.println("2 - Listagem por tipo");
                    opc = sc.nextInt();

                    if (opc == 1){

                        System.out.println("Digite o ID da prateleira:");
                        id = sc.nextInt();
                        VetorPrateleira prateleira = listaprateleiras.buscar(id);

                        if (prateleira == null) {

                            throw new SoBoloException("Prateleira não encontrada!");

                        } else {

                            prateleira.listar();

                        }
                    } else if (opc == 2){

                        System.out.println("Digite o ID da prateleira:");
                        id = sc.nextInt();
                        VetorPrateleira prateleira = listaprateleiras.buscar(id);

                        if (prateleira == null) {

                            throw new SoBoloException("Prateleira não encontrada!");

                        } else {

                        System.out.println("Digite o tipo do bolo (S - Simples / T - Torta): ");
                        char t = sc.next().charAt(0);
                        prateleira.listar(t);

                        }
                    } else {

                        throw new SoBoloException("Opção inválida!");

                    }
                    break;

                case 3:

                    System.out.println("Digite o ID da prateleira:");
                    id = sc.nextInt();
                    System.out.println("Digite o tamanho da prateleira:");
                    tam = sc.nextInt();
                    listaprateleiras.inserir(new VetorPrateleira(tam, id));

                    break;

                case 4:

                    System.out.println("Digite o ID da prateleira:");
                    id = sc.nextInt();
                    System.out.println("Digite o ID do bolo:");
                    int idb = sc.nextInt();
                    listaprateleiras.adicionarBoloAPrateleira(id, idb, listabolos);

                    break;

                case 5:

                    System.out.println("Digite o ID da prateleira que deseja consultar:");
                    id = sc.nextInt();
                    VetorPrateleira p = listaprateleiras.buscar(id);

                    if (p == null) {

                        throw new SoBoloException("Prateleira não encontrada!");

                    } else {

                        System.out.println("Prateleira encontrada:");
                        System.out.println(p);
                        System.out.println("Bolos na prateleira:");
                        p.listar();

                    }
                    break;

                case 6:

                    System.out.println("Digite o ID da prateleira que deseja alterar:");
                    id = sc.nextInt();
                    System.out.println("Digite o novo ID da prateleira:");
                    int novoId = sc.nextInt();

                    if(listaprateleiras.buscar(id) == null) {

                        throw new SoBoloException("Prateleira não encontrada!");
                        
                    } else {

                    listaprateleiras.buscar(id).setId(novoId);
                    System.out.println("ID da prateleira alterado com sucesso!");

                    }    
                    break;

                case 7:

                    System.out.println("Digite o ID da prateleira que deseja excluir:");
                    id = sc.nextInt();
                    listaprateleiras.remover(id);

                    break;

                case 8:

                    System.out.println("Digite o ID da prateleira:");
                    id = sc.nextInt();
                    System.out.println("Digite o ID do bolo que deseja excluir:");
                    idb = sc.nextInt();
                    VetorPrateleira prateleira = listaprateleiras.buscar(id);

                    if (prateleira == null) {

                        throw new SoBoloException("Prateleira não encontrada!");

                    } else {

                        prateleira.remover(listabolos.buscar(idb));
                        System.out.println("Bolo removido com sucesso!");

                    }
                    break;

                case 9:

                    System.out.println("Voltando ao Menu Principal...");

                    break;
                default:

                    System.out.println("Opção Inválida!");

            }
            } catch (SoBoloException e) {

                System.out.println("Erro: " + e.getMessage() + ". Tente novamente.");

            } catch (InputMismatchException e) {

                System.out.println("Entrada inválida. Digite um número válido.");
                sc.nextLine();

            }
        } while (opcao != 9);
    }
}