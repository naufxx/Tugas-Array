import java.util.Scanner;

public class array{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah data: ");
        int n = input.nextInt();
        if (n <= 0){
            System.out.println("Jumlah data harus lebih dari 0");
        }
        
        int[] data = new int[n];
        for (int i = 0; i < n; i++){
            System.out.print("Masukkan data ke-" + (i + 1) + ": ");
            data[i] = input.nextInt();
        }

        int min = data[0];
        int max = data[0];
        int total = 0;

        for(int i = 0; i < n; i++){
            if(data[i] < min) min = data[i];
            if(data[i] > max) max = data[i];
            total += data[i];
        }

        double mean = (double) total / n;
        int[] frekuensi = new int[n];
        int frekMax = 0;

        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if (data[i] == data[j]){
                    frekuensi[i]++;
                }
            }
            if(frekuensi[i] > frekMax){
                frekMax = frekuensi[i];
            }
        }

        System.out.println("\n===== HASIL =====");
        System.out.println("Minimum : " + min);
        System.out.println("Maksimum: " + max);
        System.out.printf("Mean    : %.2f%n", mean);

        System.out.print("Modus   : ");
        if(frekMax == 1){
            System.out.println("Tidak ada modus");
        } else{
            boolean check;
            for(int i = 0; i < n; i++){
                if(frekuensi[i] == frekMax){
                    check = false;
                    for (int j = 0; j < i; j++){
                        if(data[i] == data[j]){
                            check = true;
                            break;
                        }
                    }
                    if(!check){
                        System.out.print(data[i] + " ");
                    }
                }
            }
            System.out.println("(muncul " + frekMax + " kali)");
        }
        input.close();
    }
}
