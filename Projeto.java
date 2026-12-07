package p1
        rojeto;
import java.util.Scanner;

public class Projeto {

   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       
        String[][] clientes = carregarClientes();
        String[][] contatos = carregarContatos();

        String opcao;
        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1 - Gerenciar clientes");
            System.out.println("2 - Gerenciar contatos");
            System.out.println("3 - Relatórios");
            System.out.println("0 - Sair");
            opcao = lerTexto(sc, "Opção: ");

            switch (opcao) {
                case "1":
                    String opCliente;
                    do {
                        mostrarMenuClientes();
                        opCliente = lerTexto(sc, "Opção: ");
                        switch (opCliente) {
                            case "1":
                                clientes = incluirCliente(sc, clientes);
                                break;
                            case "2":
                                listarClientesTabela(clientes);
                                break;
                            case "3":
                                consultarCliente(sc, clientes);
                                break;
                            case "4":
                                alterarCliente(sc, clientes);
                                break;
                            case "5":
                                String codigo = escolherClienteParaApagar(sc, clientes);
                                if (codigo != null) {
                                    
                                    contatos = apagarContatosDoCliente(contatos, codigo);
                                    clientes = apagarCliente(clientes, codigo);
                                    System.out.println("Cliente e contatos dele apagados.");
                                }
                                break;
                            case "6":
                                ordenarClientesPorNome(clientes);
                                listarClientesTabela(clientes);
                                break;
                            case "0":
                                break;
                            default:
                                System.out.println("Opção inválida.");
                        }
                    } while (!textosIguais(opCliente, "0"));
                    break;

                case "2":
                    String opContato;
                    do {
                        mostrarMenuContatos();
                        opContato = lerTexto(sc, "Opção: ");
                        switch (opContato) {
                            case "1":
                                contatos = incluirContato(sc, clientes, contatos);
                                break;
                            case "2":
                                listarContatosTabela(clientes, contatos);
                                break;
                            case "3":
                                listarContatosPorCliente(sc, clientes, contatos);
                                break;
                            case "4":
                                alterarContato(sc, clientes, contatos);
                                break;
                            case "5":
                                contatos = apagarContato(sc, clientes, contatos);
                                break;
                            case "0":
                                break;
                            default:
                                System.out.println("Opção inválida.");
                        }
                    } while (!textosIguais(opContato, "0"));
                    break;

                case "3":
                    menuRelatorios(sc, clientes, contatos);
                    break;
                case "0":
                    System.out.println("Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (!textosIguais(opcao, "0"));

        sc.close();
    }

    static void mostrarMenuClientes() {
        System.out.println("\n----- CLIENTES -----");
        System.out.println("1 - Incluir cliente");
        System.out.println("2 - Listar clientes");
        System.out.println("3 - Consultar cliente por código");
        System.out.println("4 - Alterar cliente");
        System.out.println("5 - Apagar cliente");
        System.out.println("6 - Ordenar por nome");
        System.out.println("0 - Voltar");
    }

    static void mostrarMenuContatos() {
        System.out.println("\n----- CONTATOS -----");
        System.out.println("1 - Incluir contato");
        System.out.println("2 - Listar contatos (todos os clientes)");
        System.out.println("3 - Listar contatos de um cliente");
        System.out.println("4 - Alterar contato");
        System.out.println("5 - Apagar contato");
        System.out.println("0 - Voltar");
    }

    
    static String[][] carregarClientes() {
        return new String[][] {
            {"1", "Ana Silva", "11111111111", "01/01/1990", "F", "São Paulo", "SP", "ATIVO"},
            {"2", "Bruno Costa", "22222222222", "02/02/1991", "M", "Campinas", "SP", "ATIVO"},
            {"3", "Carlos Lima", "33333333333", "03/03/1992", "M", "Santos", "SP", "ATIVO"},
            {"4", "Diana Rocha", "44444444444", "04/04/1993", "F", "Curitiba", "PR", "ATIVO"},
            {"5", "Eduardo Santos", "55555555555", "05/05/1994", "M", "BH", "MG", "ATIVO"},
            {"6", "Fernanda Dias", "66666666666", "06/06/1995", "F", "RJ", "RJ", "ATIVO"},
            {"7", "Gabriel Souza", "77777777777", "07/07/1996", "M", "Salvador", "BA", "ATIVO"},
            {"8", "Helena Martins", "88888888888", "08/08/1997", "F", "Recife", "PE", "INATIVO"},
            {"9", "Igor Alves", "99999999999", "09/09/1998", "M", "Fortaleza", "CE", "ATIVO"},
            {"10", "Juliana Gomes", "10101010101", "10/10/1999", "F", "Manaus", "AM", "ATIVO"},
            {"11", "Kevin Oliveira", "11111111112", "11/11/2000", "M", "Brasília", "DF", "ATIVO"},
            {"12", "Laura Pereira", "12121212121", "12/12/2001", "F", "Vitória", "ES", "INATIVO"},
            {"13", "Marcos Ribeiro", "13131313131", "13/01/1989", "M", "Goiânia", "GO", "ATIVO"},
            {"14", "Natália Cardoso", "14141414141", "14/02/1988", "F", "Natal", "RN", "ATIVO"},
            {"15", "Otávio Ferreira", "15151515151", "15/03/1987", "M", "João Pessoa", "PB", "ATIVO"},
            
        };
    }

    static String[][] carregarContatos() {
        return new String[][] {
            {"1", "1", "Email", "ana.silva@email.com", "ATIVO"},
            {"2", "1", "WhatsApp", "11987654321", "ATIVO"},
            {"3", "1", "Instagram", "@ana_silva", "ATIVO"},
            {"4", "2", "Email", "bruno.costa@email.com", "ATIVO"},
            {"5", "2", "Telefone", "1933334444", "ATIVO"},
            {"6", "2", "LinkedIn", "linkedin.com/in/brunocosta", "ATIVO"},
            {"7", "3", "WhatsApp", "13988887777", "ATIVO"},
            {"8", "3", "Email", "carlos.lima@email.com", "ATIVO"},
            {"9", "3", "Instagram", "@carlos_lima", "ATIVO"},
            {"10", "4", "Email", "diana.rocha@email.com", "ATIVO"},
            {"11", "4", "WhatsApp", "41999998888", "ATIVO"},
            {"12", "4", "Telefone", "4133334444", "ATIVO"},
            {"13", "5", "Email", "eduardo.santos@email.com", "ATIVO"},
            {"14", "5", "WhatsApp", "31987654321", "ATIVO"},
            {"15", "5", "Site", "www.eduardosantos.com.br", "ATIVO"},
            {"16", "6", "Email", "fernanda.dias@email.com", "ATIVO"},
            {"17", "6", "WhatsApp", "21999887766", "ATIVO"},
            {"18", "7", "Telefone", "7133334444", "ATIVO"},
            {"19", "7", "Email", "gabriel.souza@email.com", "ATIVO"},
            {"20", "8", "WhatsApp", "81988887777", "INATIVO"},
            {"21", "8", "Instagram", "@helena_martins", "ATIVO"},
            {"22", "9", "Email", "igor.alves@email.com", "ATIVO"},
            {"23", "9", "LinkedIn", "linkedin.com/in/igoralves", "ATIVO"},
            {"24", "10", "WhatsApp", "92999998888", "ATIVO"},
            {"25", "10", "Email", "juliana.gomes@email.com", "ATIVO"},
            {"26", "11", "Email", "kevin.oliveira@email.com", "ATIVO"},
            {"27", "12", "WhatsApp", "27988887777", "ATIVO"},
            {"28", "13", "Email", "marcos.ribeiro@email.com", "ATIVO"},
            {"29", "14", "Telefone", "8433334444", "ATIVO"},
            {"30", "15", "Email", "otavio.ferreira@email.com", "ATIVO"}
        };
    }

    
    static String[][] aumentarMatrizClientes(String[][] clientes) {
        String[][] nova = new String[clientes.length + 1][8];
        for (int i = 0; i < clientes.length; i++) {
            copiarLinha(clientes[i], nova[i]);
        }
        return nova;
    }

    static String[][] incluirCliente(Scanner sc, String[][] clientes) {
        String codigo = gerarCodigo(clientes);
        String[][] nova = aumentarMatrizClientes(clientes);
        int ultima = nova.length - 1;

        nova[ultima][0] = codigo;
        lerDadosCliente(sc, nova[ultima]);

        System.out.println("Cliente incluído com o código " + codigo + ".");
        return nova;
    }

   
    static void lerDadosCliente(Scanner sc, String[] cliente) {
        cliente[1] = lerTexto(sc, "Nome: ");
        cliente[2] = lerTexto(sc, "CPF/CNPJ: ");
        cliente[3] = lerTexto(sc, "Data de nascimento (dd/mm/aaaa): ");
        cliente[4] = lerTexto(sc, "Sexo (M/F): ").toUpperCase();
        cliente[5] = lerTexto(sc, "Cidade: ");
        cliente[6] = lerTexto(sc, "Estado (UF): ").toUpperCase();

        String status = lerTexto(sc, "Status (ATIVO/INATIVO): ").toUpperCase();
        while (!textosIguais(status, "ATIVO") && !textosIguais(status, "INATIVO")) {
            status = lerTexto(sc, "Digite ATIVO ou INATIVO: ").toUpperCase();
        }
        cliente[7] = status;
    }

    static void listarClientesTabela(String[][] clientes) {
        String[] titulos = {"Código", "Nome", "CPF/CNPJ", "Nascimento", "Sexo",
                            "Cidade", "Estado", "Status"};
        imprimirTabela(titulos, clientes);
    }

    
    static int buscarClientePorCodigo(String[][] clientes, String codigo) {
        for (int i = 0; i < clientes.length; i++) {
            if (textosIguais(clientes[i][0], codigo)) {
                return i;
            }
        }
        return -1;
    }

    
    static void mostrarCliente(String[][] clientes, int posicao) {
        String[][] um = new String[1][8];
        copiarLinha(clientes[posicao], um[0]);
        listarClientesTabela(um);
    }

    static void consultarCliente(Scanner sc, String[][] clientes) {
        String codigo = lerTexto(sc, "Código do cliente: ");
        int posicao = buscarClientePorCodigo(clientes, codigo);
        if (posicao == -1) {
            System.out.println("Cliente não encontrado.");
        } else {
            mostrarCliente(clientes, posicao);
        }
    }

    static void alterarCliente(Scanner sc, String[][] clientes) {
        listarClientesTabela(clientes);
        String codigo = lerTexto(sc, "Qual cliente deseja alterar => ");
        int posicao = buscarClientePorCodigo(clientes, codigo);
        if (posicao == -1) {
            System.out.println("Cliente não encontrado.");
            return;
        }
        System.out.println("Cliente encontrado:");
        mostrarCliente(clientes, posicao);

        if (confirmar(sc, "Deseja alterar este cliente? (S/N) ")) {
            System.out.println("Digite os novos dados:");
            lerDadosCliente(sc, clientes[posicao]);
            System.out.println("Cliente alterado.");
        }
    }

   
    static String escolherClienteParaApagar(Scanner sc, String[][] clientes) {
        listarClientesTabela(clientes);
        String codigo = lerTexto(sc, "Qual cliente deseja apagar => ");
        int posicao = buscarClientePorCodigo(clientes, codigo);
        if (posicao == -1) {
            System.out.println("Cliente não encontrado.");
            return null;
        }
        System.out.println("Cliente encontrado:");
        mostrarCliente(clientes, posicao);

        if (confirmar(sc, "Confirma exclusão? (S/N) ")) {
            return codigo;
        }
        return null;
    }

    
    static String[][] apagarCliente(String[][] clientes, String codigo) {
        int posicao = buscarClientePorCodigo(clientes, codigo);
        if (posicao == -1) {
            return clientes;
        }
        return removerLinha(clientes, posicao);
    }

    
    static void ordenarClientesPorNome(String[][] clientes) {
        for (int volta = 0; volta < clientes.length - 1; volta++) {
            for (int i = 0; i < clientes.length - 1 - volta; i++) {
                if (compararNomeCharPorChar(clientes[i][1], clientes[i + 1][1]) > 0) {
                    trocarLinhas(clientes, i, i + 1);
                }
            }
        }
        System.out.println("Clientes ordenados por nome.");
    }

   

    static String[][] aumentarMatrizContatos(String[][] contatos) {
        String[][] nova = new String[contatos.length + 1][5];
        for (int i = 0; i < contatos.length; i++) {
            copiarLinha(contatos[i], nova[i]);
        }
        return nova;
    }

    static String[][] incluirContato(Scanner sc, String[][] clientes, String[][] contatos) {
        String codCliente = lerTexto(sc, "Digite o código do cliente: ");
        int posicao = buscarClientePorCodigo(clientes, codCliente);
        if (posicao == -1) {
            System.out.println("Cliente não existe. Contato não incluído.");
            return contatos;
        }
        System.out.println("Cliente encontrado: " + clientes[posicao][1]);
        System.out.println("Tipos sugeridos: Telefone, WhatsApp, Email, Instagram, Site, LinkedIn, Outro");

        String codigo = gerarCodigo(contatos);
        String[][] nova = aumentarMatrizContatos(contatos);
        int ultima = nova.length - 1;

        nova[ultima][0] = codigo;
        nova[ultima][1] = clientes[posicao][0]; // liga o contato ao cliente
        nova[ultima][2] = lerTexto(sc, "Digite o tipo do contato: ");
        nova[ultima][3] = lerTexto(sc, "Digite o valor do contato: ");
        nova[ultima][4] = "ATIVO";

        System.out.println("Contato incluído com o código " + codigo + ".");
        return nova;
    }

    
    static void listarContatosTabela(String[][] clientes, String[][] contatos) {
        String[] titulos = {"CodCont", "CodCli", "Nome Cliente", "Tipo", "Valor", "Status"};
        String[][] tabela = new String[contatos.length][6];

        for (int i = 0; i < contatos.length; i++) {
            int posicao = buscarClientePorCodigo(clientes, contatos[i][1]);
            tabela[i][0] = contatos[i][0];
            tabela[i][1] = contatos[i][1];
            tabela[i][2] = clientes[posicao][1];
            tabela[i][3] = contatos[i][2];
            tabela[i][4] = contatos[i][3];
            tabela[i][5] = contatos[i][4];
        }
        imprimirTabela(titulos, tabela);
    }

    static void listarContatosPorCliente(Scanner sc, String[][] clientes, String[][] contatos) {
        listarContatosTabela(clientes, contatos);
        String codCliente = lerTexto(sc, "Selecione o cliente que quer listar os contatos => ");
        if (buscarClientePorCodigo(clientes, codCliente) == -1) {
            System.out.println("Cliente não encontrado.");
            return;
        }
        int total = contarContatos(contatos, codCliente);
        if (total == 0) {
            System.out.println("Este cliente não tem contatos.");
            return;
        }
        String[][] filtrados = new String[total][5];
        int j = 0;
        for (int i = 0; i < contatos.length; i++) {
            if (textosIguais(contatos[i][1], codCliente)) {
                copiarLinha(contatos[i], filtrados[j]);
                j++;
            }
        }
        listarContatosTabela(clientes, filtrados);
    }

    static int buscarContatoPorCodigo(String[][] contatos, String codigo) {
        for (int i = 0; i < contatos.length; i++) {
            if (textosIguais(contatos[i][0], codigo)) {
                return i;
            }
        }
        return -1;
    }

    static void mostrarContato(String[][] contatos, int posicao) {
        String[] titulos = {"CodCont", "CodCli", "Tipo", "Valor", "Status"};
        String[][] um = new String[1][5];
        copiarLinha(contatos[posicao], um[0]);
        imprimirTabela(titulos, um);
    }

    static void alterarContato(Scanner sc, String[][] clientes, String[][] contatos) {
        listarContatosTabela(clientes, contatos);
        String codigo = lerTexto(sc, "Qual contato deseja alterar => ");
        int posicao = buscarContatoPorCodigo(contatos, codigo);
        if (posicao == -1) {
            System.out.println("Contato não encontrado.");
            return;
        }
        System.out.println("Contato encontrado:");
        mostrarContato(contatos, posicao);

        if (confirmar(sc, "Deseja alterar este contato? (S/N) ")) {
            System.out.println("Digite os novos dados:");
            contatos[posicao][2] = lerTexto(sc, "Tipo: ");
            contatos[posicao][3] = lerTexto(sc, "Valor: ");
            contatos[posicao][4] = "ATIVO"; // regra do item 14
            System.out.println("Contato alterado.");
        }
    }

    static String[][] apagarContato(Scanner sc, String[][] clientes, String[][] contatos) {
        listarContatosTabela(clientes, contatos);
        String codigo = lerTexto(sc, "Qual contato deseja apagar => ");
        int posicao = buscarContatoPorCodigo(contatos, codigo);
        if (posicao == -1) {
            System.out.println("Contato não encontrado.");
            return contatos;
        }
        System.out.println("Contato encontrado:");
        mostrarContato(contatos, posicao);

        if (confirmar(sc, "Confirma exclusão? (S/N) ")) {
            System.out.println("Contato apagado.");
            return removerLinha(contatos, posicao);
        }
        return contatos;
    }

    
    static String[][] apagarContatosDoCliente(String[][] contatos, String codCliente) {
        int restantes = contatos.length - contarContatos(contatos, codCliente);
        String[][] nova = new String[restantes][5];
        int j = 0;
        for (int i = 0; i < contatos.length; i++) {
            if (!textosIguais(contatos[i][1], codCliente)) {
                copiarLinha(contatos[i], nova[j]);
                j++;
            }
        }
        return nova;
    }

    static int contarContatos(String[][] contatos, String codCliente) {
        int total = 0;
        for (int i = 0; i < contatos.length; i++) {
            if (textosIguais(contatos[i][1], codCliente)) {
                total++;
            }
        }
        return total;
    }

    
    static void menuRelatorios(Scanner sc, String[][] clientes, String[][] contatos) {
        String opcao;
        do {
            System.out.println("\n----- RELATÓRIOS -----");
            System.out.println("1 - Clientes e total de contatos");
            System.out.println("2 - Sumarização de dados");
            System.out.println("0 - Voltar");
            opcao = lerTexto(sc, "Opção: ");
            switch (opcao) {
                case "1":
                    relatorioContatosPorCliente(clientes, contatos);
                    break;
                case "2":
                    relatorioResumo(clientes, contatos);
                    break;
                case "0":
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (!textosIguais(opcao, "0"));
    }

    static void relatorioContatosPorCliente(String[][] clientes, String[][] contatos) {
        String[] titulos = {"Código", "Nome", "Qtd Contatos"};
        String[][] tabela = new String[clientes.length][3];
        for (int i = 0; i < clientes.length; i++) {
            tabela[i][0] = clientes[i][0];
            tabela[i][1] = clientes[i][1];
            tabela[i][2] = "" + contarContatos(contatos, clientes[i][0]);
        }
        imprimirTabela(titulos, tabela);
        System.out.println("Total de clientes: " + clientes.length);
        System.out.println("Total de contatos: " + contatos.length);
    }

    static void relatorioResumo(String[][] clientes, String[][] contatos) {
        int semContato = 0;
        for (int i = 0; i < clientes.length; i++) {
            if (contarContatos(contatos, clientes[i][0]) == 0) {
                semContato++;
            }
        }
        System.out.println("\nTotal de clientes: " + clientes.length);
        System.out.println("Total de contatos: " + contatos.length);

       
        int media = 0;
        if (clientes.length > 0) {
            media = contatos.length * 100 / clientes.length;
        }
        String centavos = "" + (media % 100);
        if (media % 100 < 10) {
            centavos = "0" + centavos;
        }
        System.out.println("Contatos por cliente (média): " + (media / 100) + "," + centavos);
        System.out.println("Clientes sem contato: " + semContato);
    }

    

    static void copiarLinha(String[] origem, String[] destino) {
        for (int c = 0; c < origem.length; c++) {
            destino[c] = origem[c];
        }
    }

    static void limparLinha(String[] linha) {
        for (int c = 0; c < linha.length; c++) {
            linha[c] = null;
        }
    }

    static void trocarLinhas(String[][] matriz, int a, int b) {
        String[] temp = new String[matriz[a].length];
        copiarLinha(matriz[a], temp);
        copiarLinha(matriz[b], matriz[a]);
        copiarLinha(temp, matriz[b]);
    }

    
    static String[][] removerLinha(String[][] matriz, int posicao) {
        int colunas = matriz[posicao].length;
        limparLinha(matriz[posicao]);

        String[][] nova = new String[matriz.length - 1][colunas];
        int j = 0;
        for (int i = 0; i < matriz.length; i++) {
            if (i != posicao) {
                copiarLinha(matriz[i], nova[j]);
                j++;
            }
        }
        return nova;
    }

        static String gerarCodigo(String[][] matriz) {
        int maior = 0;
        for (int i = 0; i < matriz.length; i++) {
            int numero = converterParaInt(matriz[i][0]);
            if (numero > maior) {
                maior = numero;
            }
        }
        return "" + (maior + 1);
    }

   
    static int converterParaInt(String texto) {
        int numero = 0;
        for (int i = 0; i < texto.length(); i++) {
            numero = numero * 10 + (texto.charAt(i) - '0');
        }
        return numero;
    }

    
    static int compararNomeCharPorChar(String a, String b) {
        String x = a.toUpperCase();
        String y = b.toUpperCase();
        for (int i = 0; i < x.length() && i < y.length(); i++) {
            char letraX = tirarAcento(x.charAt(i));
            char letraY = tirarAcento(y.charAt(i));
            if (letraX != letraY) {
                return letraX - letraY;
            }
        }
        return x.length() - y.length(); // "ANA" vem antes de "ANABELA"
    }

    static char tirarAcento(char letra) {
        String com = "ÁÀÂÃÉÊÍÓÔÕÚÇ";
        String sem = "AAAAEEIOOOUC";
        for (int i = 0; i < com.length() && i < sem.length(); i++) {
            if (com.charAt(i) == letra) {
                return sem.charAt(i);
            }
        }
        return letra;
    }

    
    static boolean textosIguais(String a, String b) {
        if (a.length() != b.length()) {
            return false;
        }
        String x = a.toUpperCase();
        String y = b.toUpperCase();
        for (int i = 0; i < x.length(); i++) {
            if (x.charAt(i) != y.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    
    static String lerTexto(Scanner sc, String pergunta) {
        String resultado = "";
        while (resultado.length() == 0) {
            System.out.print(pergunta);
            String digitado = sc.nextLine();

            int inicio = 0;
            int fim = digitado.length() - 1;
            while (inicio <= fim && digitado.charAt(inicio) == ' ') {
                inicio++;
            }
            while (fim >= inicio && digitado.charAt(fim) == ' ') {
                fim--;
            }
            for (int i = inicio; i <= fim; i++) {
                resultado = resultado + digitado.charAt(i);
            }
        }
        return resultado;
    }

    static boolean confirmar(Scanner sc, String pergunta) {
        String resposta = lerTexto(sc, pergunta);
        if (textosIguais(resposta, "S")) {
            return true;
        }
        System.out.println("Operação cancelada.");
        return false;
    }

   
    static void imprimirTabela(String[] titulos, String[][] dados) {
        int[] largura = new int[titulos.length];
        for (int c = 0; c < titulos.length; c++) {
            largura[c] = titulos[c].length();
            for (int i = 0; i < dados.length; i++) {
                if (dados[i][c].length() > largura[c]) {
                    largura[c] = dados[i][c].length();
                }
            }
        }
        System.out.println();
        imprimirLinha(titulos, largura);

        int total = 0;
        for (int c = 0; c < largura.length; c++) {
            total = total + largura[c] + 3;
        }
        for (int i = 0; i < total; i++) {
            System.out.print("-");
        }
        System.out.println();

        for (int i = 0; i < dados.length; i++) {
            imprimirLinha(dados[i], largura);
        }
        if (dados.length == 0) {
            System.out.println("(nenhum registro)");
        }
    }

    static void imprimirLinha(String[] linha, int[] largura) {
        for (int c = 0; c < largura.length; c++) {
            System.out.print(linha[c]);
            for (int e = linha[c].length(); e < largura[c]; e++) {
                System.out.print(" ");
            }
            if (c < largura.length - 1) {
                System.out.print(" | ");
            }
        }
        System.out.println();
    }
}