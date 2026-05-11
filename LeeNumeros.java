public class LeeNumeros {
    public static void main(String[] args) {
        int primerNumero, segundoNumero;

        System.out.println("Ingresa el primer numero:");
        primerNumero = Integer.parseInt(System.console().readLine());

        System.out.println("Ingresa el segundo numero:");
        segundoNumero = Integer.parseInt(System.console().readLine());

        int total;
        total = primerNumero + segundoNumero;

        System.out.println(" El resultado es: "+ total);
        
    
    }
    
}
