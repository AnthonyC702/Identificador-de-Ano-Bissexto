package main20;


public class AnoBissexto {
    
 // Método estático que verifica se o ano é bissexto
    public static boolean ehBissexto(int ano) {
        /*
         * Regras para ser bissexto:
         * - Se for divisível por 4 e não por 100 → é bissexto.
         * - Se for divisível por 400 → também é bissexto.
         * - Caso contrário → não é bissexto.
         */
        if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)) {
            return true;
        } else {
            return false;
        }
    }
}