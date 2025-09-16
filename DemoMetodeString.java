package week03.adhityo.id.ac.umn;

import java.util.Scanner;

public class DemoMetodeString {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan Nama Anda: ");
        String nama = scanner.nextLine();

        int pilihanMenu = 0;

        do {
            System.out.println("\nString anda: " + nama);
            System.out.println("1. charAt");
            System.out.println("2. length");
            System.out.println("3. substring(n)");
            System.out.println("4. substring(m,n)");
            System.out.println("5. contains");
            System.out.println("6. concat");
            System.out.println("7. replace");
            System.out.println("8. split");
            System.out.println("9. lowerCase");
            System.out.println("10. upperCase");
            System.out.println("11. Keluar");
            System.out.print("Pilih menu: ");

            pilihanMenu = scanner.nextInt();
            scanner.nextLine(); 

            switch (pilihanMenu) {
                case 1:
                 
                    System.out.println("\n---charAt---");
                    System.out.println("Nama: " + nama);
                    System.out.print("Input: ");
                    int indeks = scanner.nextInt();
                    if (indeks >= 0 && indeks < nama.length()) {
                        System.out.println("Hasil: " + nama.charAt(indeks));
                    } else {
                        System.out.println("Indeks di luar jangkauan.");
                    }
                    break;
                case 2:
                    
                    System.out.println("\n---length---");
                    System.out.println("Nama: " + nama);
                    System.out.println("Hasil: " + nama.length());
                    break;
                case 3:
                    
                    System.out.println("\n---substring(n)---");
                    System.out.println("Nama: " + nama);
                    System.out.print("Input: ");
                    int indeksAwal = scanner.nextInt();
                    if (indeksAwal >= 0 && indeksAwal < nama.length()) {
                        System.out.println("Hasil: " + nama.substring(indeksAwal));
                    } else {
                        System.out.println("Indeks di luar jangkauan.");
                    }
                    break;
                case 4:
                    
                    System.out.println("\n---substring(m,n)---");
                    System.out.println("Nama: " + nama);
                    System.out.print("Input mulai: ");
                    int mulai = scanner.nextInt();
                    System.out.print("Input akhir: ");
                    int akhir = scanner.nextInt();
                    if (mulai >= 0 && akhir <= nama.length() && mulai <= akhir) {
                        System.out.println("Hasil: " + nama.substring(mulai, akhir));
                    } else {
                        System.out.println("Indeks di luar jangkauan.");
                    }
                    break;
                case 5:
                   
                    System.out.println("\n---contains---");
                    System.out.println("Nama: " + nama);
                    System.out.print("Input: ");
                    String urutan = scanner.nextLine();
                    System.out.println("Hasil: " + nama.contains(urutan));
                    break;
                case 6:
                    
                    System.out.println("\n---concat---");
                    System.out.println("Nama: " + nama);
                    System.out.print("Input: ");
                    String untukDigabung = scanner.nextLine();
                    System.out.println("Hasil: " + nama.concat(untukDigabung));
                    break;
                case 7:
                    
                    System.out.println("\n---replace---");
                    System.out.println("Nama: " + nama);
                    System.out.print("Input kata yang diganti: ");
                    String stringLama = scanner.nextLine();
                    System.out.print("Input kata pengganti: ");
                    String stringBaru = scanner.nextLine();
                    System.out.println("Hasil: " + nama.replace(stringLama, stringBaru));
                    break;
                case 8:
                  
                    System.out.println("\n---split---");
                    System.out.println("Nama: " + nama);
                    System.out.print("Input: ");
                    String pembatas = scanner.nextLine();
                    String[] bagian = nama.split(pembatas);
                    for (String b : bagian) {
                        System.out.println("Hasil: " + b);
                    }
                    break;
                case 9:
                   
                    System.out.println("\n---lowerCase---");
                    System.out.println("Nama: " + nama);
                    System.out.println("Hasil: " + nama.toLowerCase());
                    break;
                case 10:
                    
                    System.out.println("\n---upperCase---");
                    System.out.println("Nama: " + nama);
                    System.out.println("Hasil: " + nama.toUpperCase());
                    break;
                case 11:
                    System.out.println("Keluar dari program.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }

        } while (pilihanMenu != 11);

        scanner.close();
    }
}