// subclasse de pessoa
package Model;

public class Professor extends Pessoa {
    private double salario;
    //construtor
    public Professor(String nome, String cpf, String dataNasc, double salario) {
        super(nome, cpf, dataNasc);
        this.salario = salario;
    }
    public double getSalario() {
        return salario;
    }
    public void setSalario(double salario) {
        this.salario = salario;
    }
}
    

