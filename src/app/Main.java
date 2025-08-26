package src.app;    

import java.util.Scanner;
import app.service.SistemaEventos;
import app.model.Usuario;
import app.model.Evento;
import app.model.CategoriaEvento;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;


public class Main {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String arquivo = "eventos.data";
        SistemaEventos sistema = SistemaEventos.carregarDados(arquivo);

        int opcao = 0;
        do {
            System.out.println("\n=== Sistema de Eventos ===");
            System.out.println("1 - Cadastrar usuário");
            System.out.println("2 - Cadastrar evento");
            System.out.println("3 - Listar eventos");
            System.out.println("4 - Listar usuários");
            System.out.println("5 - Confirmar participação em evento");
            System.out.println("6 - Listar eventos confirmados de um usuário");
            System.out.println("7 - Cancelar participação em evento");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Opção inválida. Digite um número.");
                scanner.nextLine();
                continue;
            }
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> cadastrarUsuario(scanner, sistema);
                case 2 -> cadastrarEvento(scanner, sistema);
                case 3 -> sistema.listarEventos();
                case 4 -> sistema.listarUsuarios();
                case 5 -> confirmarParticipacao(scanner, sistema);
                case 6 -> listarEventosConfirmados(scanner, sistema);
                case 7 -> cancelarParticipacao(scanner, sistema);
                case 0 -> {
                    System.out.println("Saindo e salvando dados...");
                    sistema.salvarDados(arquivo);
                }
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static void cadastrarUsuario(Scanner scanner, SistemaEventos sistema) {
        System.out.print("Nome do usuário: ");
        String nome = scanner.nextLine();

        System.out.print("Email do usuário: ");
        String email = scanner.nextLine();

        Integer idade = null;
        while (idade == null) {
            System.out.print("Idade do usuário (número): ");
            String idadeStr = scanner.nextLine();
            try {
                idade = Integer.parseInt(idadeStr);
            } catch (NumberFormatException e) {
                System.out.println("Idade inválida. Digite apenas números.");
            }
        }

        Usuario usuario = new Usuario(nome, email, idade);
        sistema.cadastrarUsuario(usuario);
    }

    private static void cadastrarEvento(Scanner scanner, SistemaEventos sistema) {
        System.out.print("Nome do evento: ");
        String nomeEvento = scanner.nextLine();

        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();

        System.out.println("Categorias disponíveis:");
        for (CategoriaEvento c : CategoriaEvento.values()) {
            System.out.println(" - " + c);
        }

        CategoriaEvento categoria = null;
        while (categoria == null) {
            System.out.print("Categoria (digite exatamente um dos nomes acima): ");
            String catStr = scanner.nextLine().trim().toUpperCase();
            try {
                categoria = CategoriaEvento.valueOf(catStr);
            } catch (IllegalArgumentException e) {
                System.out.println("Categoria inválida. Tente novamente.");
            }
        }

        LocalDateTime horario = null;
        while (horario == null) {
            System.out.print("Horário (yyyy-MM-dd HH:mm): ");
            String horarioStr = scanner.nextLine().trim();
            try {
                horario = LocalDateTime.parse(horarioStr, FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Formato de data/hora inválido. Exemplo: 2025-08-20 19:00");
            }
        }

        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();

        Evento evento = new Evento(nomeEvento, endereco, categoria, horario, descricao);
        sistema.cadastrarEvento(evento);
    }

    // 🔹 Confirmar participação
    private static void confirmarParticipacao(Scanner scanner, SistemaEventos sistema) {
        System.out.print("Email do usuário: ");
        String email = scanner.nextLine();

        sistema.listarEventos();
        System.out.print("Digite o número do evento: ");

        if (!scanner.hasNextInt()) {
            System.out.println("Número inválido.");
            scanner.nextLine();
            return;
        }
        
        int escolha = scanner.nextInt();
        scanner.nextLine();
        int indiceEvento = escolha - 1;

        sistema.confirmarParticipacao(email, indiceEvento);
    }

    // 🔹 Listar eventos confirmados de um usuário
    private static void listarEventosConfirmados(Scanner scanner, SistemaEventos sistema) {
        System.out.print("Email do usuário: ");
        String email = scanner.nextLine();

        sistema.listarEventosConfirmados(email);
    }

    // 🔹 Cancelar participação em evento
    private static void cancelarParticipacao(Scanner scanner, SistemaEventos sistema) {
        System.out.print("Email do usuário: ");
        String email = scanner.nextLine();

        // Lista apenas os eventos confirmados do usuário
        Usuario usuario = sistema.buscarUsuarioPorEmail(email);
        if (usuario == null) {
            System.out.println("Usuário não encontrado!");
            return;
        }

        List<Evento> confirmados = usuario.getEventosConfirmados();
        if (confirmados.isEmpty()) {
            System.out.println("O usuário não está inscrito em nenhum evento.");
            return;
        }

        System.out.println("Eventos confirmados do usuário:");
        for (int i = 0; i < confirmados.size(); i++) {
            System.out.println((i + 1) + " - " + confirmados.get(i));
        }

        System.out.print("Digite o número do evento para cancelar participação: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Número inválido.");
            scanner.nextLine();
            return;
        }

        int numero = scanner.nextInt();
        scanner.nextLine();
        sistema.cancelarParticipacao(email, numero); // método ajusta índice internamente
    }

}
