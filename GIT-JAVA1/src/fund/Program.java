package fund;

public class Program {
    public static void main(String args[]) {
        int lines = 8; // Número de linhas da pirâmide
        int numbers = 1;
        for (int i = 1; i <= lines; i++) { 
            // Imprime as estrelas
            for (int s = 1; s <= (2 * i - 1); s++) {
                System.out.print(numbers += 1);
            }
 
            // Pula para a próxima linha
            System.out.println();
        }
    }
}
