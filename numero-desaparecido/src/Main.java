import java.util.Scanner;
import java.util.Arrays;

public class Main {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int tamanho = 4;
        int[] nums = new int [tamanho];

        System.out.println("Digite " + tamanho + " números para adicionar ao array: ");

        for(int i = 0; i < tamanho; i++){
            nums[i] = scanner.nextInt();
        }
        Arrays.sort(nums);
        int numeroFaltando = -1;

        for(int i = 0; i < tamanho; i++){
            int numeroEsperado = i + 1;

            if(nums[i] != numeroEsperado){
                numeroFaltando = numeroEsperado;
                break;
            }
            if(numeroFaltando == -1){
                numeroFaltando = tamanho + 1;
            }
        }
        System.out.println("O número faltando é: " + numeroFaltando);
        scanner.close();
    }
}