package main20;
import java.util.Scanner;

public class Main20 {

    public static void main(String[] args) {
        // TODO code application logic here
    
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite o ano: ");
        int ano = sc.nextInt();
        
        if (AnoBissexto.ehBissexto(ano)) {
            System.out.println( ano + " é um ano bissexto! ");
        } else {
            System.out.println( ano +" não é ano bissexto! ");
        }
        
        sc.close();
    
    }
    
}
