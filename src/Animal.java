import java.util.UUID;

public class Animal {
    private String id;
    private String nome;
    private Especie especie;
    private int idade;
    private String nomeTutor;
    private String telefoneTutor;

    public Animal(String nome, Especie especie, int idade, String nomeTutor, String telefoneTutor) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.especie = especie;
        this.idade = idade;
        this.nomeTutor = nomeTutor;
        this.telefoneTutor = telefoneTutor;
    }
}
