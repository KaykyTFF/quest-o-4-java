//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        AgendaEndereços novo = new AgendaEndereços();
        novo.setNome("Kayky");
        novo.setData_aniversario("04/07/2003");
        novo.setTelefone("(89) 994601686");
        novo.setEndereco("Arapiraca");
        novo.getdados();
        novo.getcnt();

        AgendaEndereços n2 = new AgendaEndereços();
        n2.setNome("t");
        n2.setData_aniversario("04/07/2002");
        n2.setTelefone("(89) 994601676");
        n2.setEndereco("Arapirace");
        n2.getdados();
        n2.getcnt();

        AgendaEndereços n3 = new AgendaEndereços();

        n3.getcnt();
    }
}
