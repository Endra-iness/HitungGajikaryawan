package algoritma;

import java.util.Scanner;

public class HitungGaji {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
//bagian 1 input data
		System.out.print("Masukkan Golongan Karyawan (A/B/C): ");
        char golongan = input.next().charAt(0);
        System.out.print("Masukkan Jumlah Jam Lembur: ");
        int jam_lembur = input.nextInt();

//bagian 2 menentukan gaji pokok
        int gaji_pokok = 0;
        if(golongan == 'A' || golongan == 'a') {gaji_pokok = 5000000;}
        else if(golongan == 'B' || golongan == 'b') {gaji_pokok = 6500000;}
        else if(golongan == 'C' || golongan == 'c') {gaji_pokok = 9500000;}
        else {System.out.println("golongan tidak valid");}

//bagian 3 menentukan persentase lembur
        double persen = 0;
        if (jam_lembur == 1) {persen = 0.30;}
        else if (jam_lembur == 2) {persen = 0.32;}
        else if(jam_lembur == 3) {persen = 0.34;}
        else if(jam_lembur == 4) {persen = 0.36;}
        else if(jam_lembur>= 5) {persen = 0.38;} 

//bagian 4 hitung hasil
        double gaji_lembur = gaji_pokok*persen;
        double total_gaji = gaji_pokok + gaji_lembur;

//bagian 5 tampilkan output
        System.out.println("\n===RINCIAN PENGHASILAN===");
        System.out.println("gaji pokok : Rp " + gaji_pokok);
        System.out.println("gaji lembur : Rp " + gaji_lembur);
        System.out.println("total gaji : Rp " + total_gaji);

input.close();
	}
}


//SEKIAN JAWABAN DARI SAYA UNTUK TUGAS 2 INI
//SUHENDRA
//052927274
//MATKUL ALGORITMA DAN PEMROGRAMAN
