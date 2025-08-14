import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ContactBook book = new ContactBook();
        int choice;

        do {
            System.out.println("\n===== CONTACT BOOK =====");
            System.out.println("1. Tambahkan Contact");
            System.out.println("2. Lihat Semua Contact");
            System.out.println("3. Cari Contact");
            System.out.println("4. Keluar");
            System.out.println("Pilih Menu: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Nama: ");
                    var name = sc.nextLine();
                    System.out.println("Nomor Telepon: ");
                    var phone = sc.nextLine();
                    book.addContact(name, phone);
                    break;

                case 2:
                    book.viewContacts();
                    break;

                case 3:
                    System.out.println("Masukkan nama yang dicari: ");
                    var keyword = sc.nextLine();
                    book.searchContact(keyword);
                    break;

                case 4:
                    System.out.println("Keluar dari program");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (choice!=4);

        sc.close();
    }
}
