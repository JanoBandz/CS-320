package ProjectOne;

import java.util.HashMap;
import java.util.Map;

public class ContactService {
    private final Map<String, Contact> contactMap = new HashMap<>();
    // Adds a unique contact to the service map
    public boolean addContact(Contact contact) {
        if (contact == null || contactMap.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("Contact already exists or is null");
        }
        contactMap.put(contact.getContactId(), contact);
        return true;
    }
    // Removes an existing contact by ID
    public boolean deleteContact(String contactId) {
        if (contactId == null || !contactMap.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact ID does not exist");
        }
        contactMap.remove(contactId);
        return true;
    }
   // Updates a contacts first name by ID
    public boolean updateFirstName(String contactId, String firstName) {
        Contact contact = contactMap.get(contactId);
        if (contact == null) {
            throw new IllegalArgumentException("Contact ID does not exist");
        }
        contact.setFirstName(firstName);
        return true;
    }
    // Updates a contacts last name by ID
    public boolean updateLastName(String contactId, String lastName) {
        Contact contact = contactMap.get(contactId);
        if (contact == null) {
            throw new IllegalArgumentException("Contact ID does not exist");
        }
        contact.setLastName(lastName);
        return true;
    }
    // Updates a contacts phone number by ID
    public boolean updatePhone(String contactId, String phone) {
        Contact contact = contactMap.get(contactId);
        if (contact == null) {
            throw new IllegalArgumentException("Contact ID does not exist");
        }
        contact.setPhone(phone);
        return true;
    }
    // Updates a contract address by ID
    public boolean updateAddress(String contactId, String address) {
        Contact contact = contactMap.get(contactId);
        if (contact == null) {
            throw new IllegalArgumentException("Contact ID does not exist");
        }
        contact.setAddress(address);
        return true;
    }
    // Retrieves a contact by ID
    public Contact getContact(String contactId) {
        return contactMap.get(contactId);
    }
}