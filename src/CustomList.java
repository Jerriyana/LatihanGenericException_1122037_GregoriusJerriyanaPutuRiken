import java.util.ArrayList;
import java.util.Collections;

public class CustomList<T extends Number> {
    // List untuk menyimpan angka 
    ArrayList<Double> listAngka = new ArrayList<>();

    // Method untuk menambah angka 
    public void add(T angka){
        // Konversi ke Double supaya mudah disortir 
        listAngka.add(angka.doubleValue());
    }

    // Method untuk mendapatkan nilai 10% low 
    public void printLow10Percent(){
        if(listAngka.isEmpty()){
            System.out.println("List masih kosong.");
            return;
        }

        // 1. sort angka dari kecil ke besar 
        Collections.sort(listAngka);

        // 2. Hitung posisi index sesuai rumus contoh soal         
        int totalData = listAngka.size();
        int index = (totalData / 10) -1;

        // Jika data kurang dari 10, index bisa 0 
        if(index <0){
            index = 0;
        }

        // 3. Ambil nilai pada index tersebut         
        double hasil = listAngka.get(index);
        System.out.println("Nilai 10% low adalah: " + hasil);
    }        
}
