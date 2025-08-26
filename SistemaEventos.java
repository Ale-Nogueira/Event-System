import java.io.*;
import java.util.*;

public class SistemaEventos implements Serializable {
    private static final long serialVersionUID = 1L;

    private List<Usuario> usuarios;
    private List<Evento> eventos;

    public SistemaEventos() {
        this.usuarios = new ArrayList<>();
        this.eventos = new ArrayList<>();
    }

    // 🔹 Salvar dados em arquivo
    public void salvarDados(String caminhoArquivo) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(caminhoArquivo))) {
            oos.writeObject(this);
            System.out.println("✅ Dados salvos com sucesso!");
        } catch (IOException e) {
            System.out.println("❌ Erro ao salvar dados: " + e.getMessage());
        }
    }

    // 🔹 Carregar dados de arquivo
    public static SistemaEventos carregarDados(String caminhoArquivo) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(caminhoArquivo))) {
            return (SistemaEventos) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("⚠ Nenhum dado encontrado, iniciando novo sistema.");
            return new SistemaEventos();
        }
    }

    // 🔹 Cadastrar usuário
    public void cadastrarUsuario(Usuario usuario) {
        for (Usuario u : usuarios) {
            if (u.getEmail().equalsIgnoreCase(usuario.getEmail())) {
                System.out.println("Usuário com este email já está cadastrado!");
                return;
            }
        }
        usuarios.add(usuario);
        System.out.println("Usuário cadastrado com sucesso!");
    }

    // 🔹 Cadastrar evento
    public void cadastrarEvento(Evento evento) {
        for (Evento e : eventos) {
            if (e.getNome().equalsIgnoreCase(evento.getNome())) {
                System.out.println("Já existe um evento com esse nome!");
                return;
            }
        }
        eventos.add(evento);
        System.out.println("Evento cadastrado com sucesso!");
    }

    // 🔹 Listar eventos
    public void listarEventos() {
        if (eventos.isEmpty()) {
            System.out.println("Nenhum evento cadastrado.");
            return;
        }
        System.out.println("\n--- Lista de Eventos ---");
        for (int i = 0; i < eventos.size(); i++) {
            System.out.println((i + 1) + " - " + eventos.get(i));
        }
    }

    // 🔹 Listar usuários
    public void listarUsuarios() {
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }
        System.out.println("\n--- Lista de Usuários ---");
        for (Usuario u : usuarios) {
            System.out.println(u);
        }
    }

    // 🔹 Confirmar participação em evento pelo índice
    public void confirmarParticipacao(String email, int indiceEvento) {
        Usuario usuario = buscarUsuarioPorEmail(email);
        if (usuario == null) {
            System.out.println("Usuário não encontrado!");
            return;
        }

        if (indiceEvento < 0 || indiceEvento >= eventos.size()) {
            System.out.println("Evento inválido!");
            return;
        }

        Evento evento = eventos.get(indiceEvento);

        if (usuario.getEventosConfirmados().contains(evento)) {
            System.out.println("O usuário já confirmou presença nesse evento.");
            return;
        }

        usuario.confirmarEvento(evento);
        evento.adicionarParticipante(usuario);

        System.out.println("✅ Participação confirmada com sucesso!");
    }

    // 🔹 Listar eventos confirmados de um usuário
    public void listarEventosConfirmados(String email) {
        Usuario usuario = buscarUsuarioPorEmail(email);
        if (usuario == null) {
            System.out.println("Usuário não encontrado!");
            return;
        }

        List<Evento> confirmados = usuario.getEventosConfirmados();
        if (confirmados.isEmpty()) {
            System.out.println("O usuário ainda não confirmou participação em nenhum evento.");
            return;
        }

        System.out.println("\n--- Eventos confirmados de " + usuario.getNome() + " ---");
        for (int i = 0; i < confirmados.size(); i++) {
            System.out.println((i + 1) + " - " + confirmados.get(i));
        }
    }

    // 🔹 Cancelar participação em evento pelo índice
    public void cancelarParticipacao(String email, int numeroEvento) {
        Usuario usuario = buscarUsuarioPorEmail(email);
        if (usuario == null) {
            System.out.println("Usuário não encontrado!");
            return;
        }

        List<Evento> confirmados = usuario.getEventosConfirmados();
        if (confirmados.isEmpty()) {
            System.out.println("O usuário não está inscrito em nenhum evento.");
            return;
        }

        int indiceEvento = numeroEvento - 1; // ajuste: usuário vê 1, lista usa índice 0
        if (indiceEvento < 0 || indiceEvento >= confirmados.size()) {
            System.out.println("Evento inválido!");
            return;
        }

        Evento evento = confirmados.get(indiceEvento);
        usuario.getEventosConfirmados().remove(evento);
        evento.getParticipantes().remove(usuario);
        System.out.println("✅ Participação cancelada com sucesso!");
    }


    // 🔹 Métodos auxiliares
    public Usuario buscarUsuarioPorEmail(String email) {
        for (Usuario u : usuarios) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                return u;
            }
        }
        return null;
    }

    private Evento buscarEventoPorNome(String nome) {
        for (Evento e : eventos) {
            if (e.getNome().equalsIgnoreCase(nome)) {
                return e;
            }
        }
        return null;
    }
}
