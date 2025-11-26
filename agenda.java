public class AgendaEndereços {

    private String nome;
    private String endereco;
    private String telefone;
    private String Data_aniversario;
    private int cnt;

    public static int totalcontador = 0;

    void getdados(){
        System.out.printf("Telefone: %s | Nome: %s | Endereço: %s | Data Nascimento: %s\n", telefone, nome, endereco, Data_aniversario);
    }

    public AgendaEndereços() {
        totalcontador = totalcontador + 1;
    }


    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getData_aniversario() {
        return Data_aniversario;
    }

    public void setData_aniversario(String data_aniversario) {
        Data_aniversario = data_aniversario;
    }

    public void getcnt() {
        System.out.printf("O número de contatos salvos são: %d\n",totalcontador);
    }
}

