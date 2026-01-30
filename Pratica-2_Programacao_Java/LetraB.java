public class LetraB {
    public static void main(String args[]){
        int numero, quadrado, cubo;
        System.out.println("Numero  Quadrado  Cubo");
        for (int i = 0; i <= 10; i++) {
            numero = i;
            quadrado = (int)Math.pow(numero, 2);
            cubo = (int)Math.pow(numero, 3);
            System.out.println(i + "\t" + quadrado + "\t   " + cubo);
        }
    }
}
