public class TesteFuncionario {
    public static void main(String[] args) {
        //criar o nome do funcionario e o salario
        Funcionario stark = new Funcionario();
            stark.nome = "Tony";
            stark.salario = 2469d;


        //criar o nome do funcionario e o salario
        Funcionario akerman = new Funcionario();
            akerman.nome = "Levi";
            akerman.salario = 2550d;


        //definir texto para ser exibido
        System.out.println("Nome: " + stark.nome + ", Salário: " + stark.salario);
        System.out.println("Nome: " + akerman.nome + ", Salário: " + akerman.salario);

        //aumentar salario dos funcionarios
        stark.aumentaSalario(1259d);
        akerman.aumentaSalario(1000d);

        //consultar salario dos funcionarios
        stark.consultaDados();
        akerman.consultaDados();
    }
}