import java.time.LocalDate;
import java.util.Objects;

public class Crianca {

    private String nome;
    private LocalDate dataNascimento;
    private String responsavel;

    public Crianca(String nome, LocalDate dataNascimento, String responsavel){
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.responsavel = responsavel;
    }


    public String getNome(){
        return nome;
    }

    public LocalDate getDataNascimento(){
        return dataNascimento;
    }

    public String getResponsavel(){
        return responsavel;
    }

    @Override
    public String toString(){
        return "Crianca{" +
                "nome='" + nome + '\'' +
                ", dataNascimento=" + dataNascimento +
                ", responsavel='" + responsavel + '\'' +
                '}';
    }



}
