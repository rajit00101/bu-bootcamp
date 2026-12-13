import java.util.*;

public class ContactManager {

    public static void main(String[] args) {

        HashMap<String, Contact> contacts = new HashMap<>();

        // Step 4: add contacts
        contacts.put("Grace Hopper", new Contact("Grace Hopper", "+1 617 555 0102"));
        contacts.put("Alan Turing", new Contact("Alan Turing", "+1 617 555 0103"));
        contacts.put("Katherine Johnson", new Contact("Katherine Johnson", "+1 617 555 0104"));
        contacts.put("Ada Lovelace", new Contact("Ada Lovelace", "+1 617 555 0101"));
        contacts.put("Edsger Dijkstra", new Contact("Edsger Dijkstra", "+1 617 555 0105"));

        // Step 5: look up a contact and test a missing name
        lookUpContact(contacts, "Ada Lovelace");
        lookUpContact(contacts, "John Smith");

        // Step 6: print the contacts in alphabetical order
        ArrayList<Contact> sorted = new ArrayList<>(contacts.values());
        sorted.sort((a, b) -> a.getName().compareTo(b.getName()));

        System.out.println("=== All Contacts ===");
        for (int i = 0; i < sorted.size(); i++) {
            System.out.println(sorted.get(i));
        }
    }

    public static void lookUpContact(HashMap<String, Contact> contacts, String name) {
        System.out.println("Looking up " + name);
        Contact contact = contacts.get(name);

        if (contact == null) {
            System.out.println("Contact not found.");
        }
        else {
            System.out.println(contact);
        }
        System.out.println();
    }
}
