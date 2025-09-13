

/**
 *
 * @author aluno
 */
public class ContaCorrente {
    private int numero;
    private double saldo;
    private double sacar;
    private double deposito;
    
    public ContaCorrente(int numConta, double salConta){
        numero = numConta;
        saldo = salConta;
    }
    
    public int getNumero(){
       return(numero); 
    }
    
    public double getSaldo(){
        return(saldo);
    }
    
    public void setSaldo(double sal){
        saldo = sal;
    }
    
    public void setNumero(int n){
        numero = n;
    }
    
    public void setSacar(double saq){
        sacar = saq;
    }
    
    public double calcSaque(){
        return(saldo -= sacar);
    }
    
    public double calcDeposito(){
        return(saldo += deposito);
    }
    
    public boolean isInsuficiente(){
       return(sacar > saldo);
    }
    
}
