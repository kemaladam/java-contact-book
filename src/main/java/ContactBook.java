import java.util.ArrayList;

public class ContactBook {
    private final ArrayList<Contact> contacts = new ArrayList<>();

    public void addContact(String name, String phone) {
        contacts.add(new Contact(name, phone));
        System.out.println("Kontak berhasil ditambahkan");
    }

    public void viewContacts() {
        if (contacts.isEmpty()) {
            System.out.println("Belum ada Kontak.");
        } else {
            System.out.println("Daftar kontak:");
            for (var contact : contacts) {
                System.out.println(contact);
            }
        }
    }

    public void searchContact(String keyword) {
        boolean found = false;
        for (var contact : contacts) {
            if (contact.getName().toLowerCase().contains(keyword.toLowerCase())){
                System.out.println(contact);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Kontak tidak ditemukan.");
        }
    }
}
