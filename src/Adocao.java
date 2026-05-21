public class Adocao {
    private String nome;
    private int idade;
    private String raca;
    private String endereco;
    private String telefone;
    private Tipo tipo;

    public Adocao(){

    }

    public Adocao(String nome, int idade, String raca, String endereco, String telefone, Tipo tipo) {
        this.nome = nome;
        this.idade = idade;
        this.raca = raca;
        this.endereco = endereco;
        this.telefone = telefone;
        this.tipo = tipo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }
}
