import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;
public class Usuario implements Serializable {
    private static final long serialVersionUID = 1L;
    private String nome;
    private String email;
    private int idade;
    private List<Evento> eventosConfirmados; // Lista de eventos que o usuário vai participar

    // Construtor
    public Usuario(String nome, String email, int idade) {
        this.nome = nome;
        this.email = email;
        this.idade = idade;
        this.eventosConfirmados = new ArrayList<>();
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public int getIdade() {
        return idade;
    }

    public List<Evento> getEventosConfirmados() {
        return eventosConfirmados;
    }

    // Métodos de participação
    public void confirmarEvento(Evento evento) {
        eventosConfirmados.add(evento);
        System.out.println("Usuário " + nome + " confirmado no evento: " + evento.getNome());
    }

    public void cancelarEvento(Evento evento) {
        eventosConfirmados.remove(evento);
        System.out.println("Usuário " + nome + " cancelou a participação no evento: " + evento.getNome());
    }

    // Listar eventos confirmados
    public void listarEventosConfirmados() {
        if (eventosConfirmados.isEmpty()) {
            System.out.println(nome + " ainda não confirmou nenhum evento.");
        } else {
            System.out.println("Eventos confirmados de " + nome + ":");
            for (Evento e : eventosConfirmados) {
                System.out.println(" - " + e.getNome() + " em " + e.getHorario());
            }
        }
    }

    @Override
    public String toString() {
        return "Usuário: " + nome + " (" + email + "), Idade: " + idade;
    }
}
