import java.util.Scanner;
import java.util.InputMismatchException;
public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        // Buat objek Customlist untuk Integer 
        CustomList<Integer> myNumbers = new CustomList<>();

        System.out.println("Masukan jummlah angka yang ingin diinput (misal 10 atau 20)");
        int jumlahInput = scanner.nextInt();

        System.out.println("Silahkan masukan " + jumlahInput + " angka positif");

        for(int i=0; i< jumlahInput; i++){
            try{
                System.out.print("Angka ke-" + (i+1) + ": ");
                int input = scanner.nextInt();

                // cek input negatif 
                if(input <0){
                    throw new NegativeNumberException("Errpr: Angka " + input + " adalah negatif! Harap masukan angka positif.");                    
                }

                // jika aman, masukan ke list 
                myNumbers.add(input);
            } catch (NegativeNumberException e){
                System.out.println(e.getMessage());
                i--;
            } catch(InputMismatchException e){
                System.out.println("Error: Input harus berupa angka bulat positif!");
                scanner.next();
                i--;
            } catch(Exception e){
                System.out.println("Terjadi errror : " + e);
                scanner.next();
                i--;
            }
        }
            System.out.println("==========================");
            // panggil method untuk mencari 10%
            myNumbers.printLow10Percent();
    }
}
