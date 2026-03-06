public class Funcionario {
    public String nome;
    public Double salario;

    public void consultaDados () {
        System.out.println("Nome: " + this.nome + ", Salário: " + this.salario);
    }

    public void aumentaSalario (Double quantidade) {
        this.salario = this.salario + quantidade;

    }
}
