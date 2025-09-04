package EstruturaDeDados;

public class Aluno {
    private String nome;
    private String serie;
    private String status;

    public Aluno(String nome, String serie, String status) {
        this.nome = nome;
        this.serie = serie;
        this.status = status;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSerie() {
        return serie;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Aluno: " + nome + " | Série: " + serie + " | Status: " + status;
    }
}
