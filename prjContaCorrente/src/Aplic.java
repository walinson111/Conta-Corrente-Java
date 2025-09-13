import java.util.Scanner;

/**
 *
 * @author Walinson
 */
public class Aplic {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int opcao, numero;
        double saldo, deposito, saque = 0;
        ContaCorrente objCont;
        
        
        System.out.println("Digite o número da conta: ");
        numero = entrada.nextInt();
        
        System.out.println("Digite o saldo da conta: ");
        saldo = entrada.nextDouble();
        
        objCont = new ContaCorrente(numero, saldo);
        objCont.setNumero(numero);
        objCont.setSacar(saque);
        objCont.setSaldo(saldo);
        
        do{
            System.out.println("\n1 - Fazer depósito");
            System.out.println("2 - Fazer Saque");
            System.out.println("3 - Sair");
            opcao = entrada.nextInt();
            
            if(opcao == 1){
                System.out.println("\nDigite o valor do deposito: ");
                deposito = entrada.nextDouble();
                
                System.out.println("Saldo atualizado: " + objCont.calcDeposito());
            }
            else if(opcao == 2){
                System.out.println("Digite o valor do saque: ");
                saque = entrada.nextDouble();
                
                if(objCont.isInsuficiente()){
                    System.out.println("Saldo insuficiente!");
                }else{
                    System.out.println("Saldo atualizado: " + objCont.calcSaque());
                }
            }
        }while(opcao < 3);
    }
    
}
