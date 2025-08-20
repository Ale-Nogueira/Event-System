import java.util.ArrayList;
import java.util.List;

public class SistemaEventos {
    private List<Usuario> usuarios = new ArrayList<>();
    private List<Evento> eventos = new ArrayList<>();
    // Vamos usar esta depois para participação/cancelamento:
    private List<Evento> eventosConfirmados = new ArrayList<>();

    // Cadastrar usuário
    public void cadastrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
        System.out.println("Usuário cadastrado: " + usuario.getNome());
    }

    // Listar usuários
    public void listarUsuarios() {
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
        } else {
            System.out.println("=== Usuários Cadastrados ===");
            for (Usuario u : usuarios) {
                System.out.println(u);
            }
        }
    }

    // Cadastrar evento
    public void cadastrarEvento(Evento evento) {
        eventos.add(evento);
        System.out.println("Evento cadastrado: " + evento.getNome());
    }

    // Listar eventos
    public void listarEventos() {
        if (eventos.isEmpty()) {
            System.out.println("Nenhum evento cadastrado.");
        } else {
            System.out.println("=== Eventos Cadastrados ===");
            for (Evento e : eventos) {
                System.out.println(e); // usa o toString() de Evento
            }
        }
    }
}
