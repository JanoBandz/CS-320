package ProjectOne;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit Test for verifying ContactService logic.
 * including adding, deleting, and updating contacts. 
 */

public class ContactServiceTest {
    private ContactService service;
    private Contact contact1;

    @BeforeEach
    public void setUp() {
        service = new ContactService();
        contact1 = new Contact("001", "Alice", "Johnson", "6035550199", "742 Evergreen Terrace");
    }

    @Test
    public void testAddContactSuccess() {
        assertTrue(service.addContact(contact1));
        assertEquals(contact1, service.getContact("001"));
    }

    @Test
    public void testAddDuplicateContactFails() {
        service.addContact(contact1);
        Contact duplicateContact = new Contact("001", "Bob", "Smith", "6035550100", "100 Elm Street");
        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(duplicateContact);
        });
    }

    @Test
    public void testAddNullContactFails() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(null);
        });
    }

    @Test
    public void testDeleteContactSuccess() {
        service.addContact(contact1);
        assertTrue(service.deleteContact("001"));
        assertNull(service.getContact("001"));
    }

    @Test
    public void testDeleteNonExistentContactFails() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteContact("999");
        });
    }

    @Test
    public void testUpdateFirstNameSuccess() {
        service.addContact(contact1);
        assertTrue(service.updateFirstName("001", "Alicia"));
        assertEquals("Alicia", service.getContact("001").getFirstName());
    }

    @Test
    public void testUpdateFirstNameInvalidIdOrValue() {
        service.addContact(contact1);
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("999", "Alicia"));
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("001", "NameWayTooLong"));
    }

    @Test
    public void testUpdateLastNameSuccess() {
        service.addContact(contact1);
        assertTrue(service.updateLastName("001", "Williams"));
        assertEquals("Williams", service.getContact("001").getLastName());
    }

    @Test
    public void testUpdateLastNameInvalidIdOrValue() {
        service.addContact(contact1);
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("999", "Williams"));
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("001", null));
    }

    @Test
    public void testUpdatePhoneSuccess() {
        service.addContact(contact1);
        assertTrue(service.updatePhone("001", "6035558888"));
        assertEquals("6035558888", service.getContact("001").getPhone());
    }

    @Test
    public void testUpdatePhoneInvalidIdOrValue() {
        service.addContact(contact1);
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("999", "6035558888"));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("001", "123"));
    }

    @Test
    public void testUpdateAddressSuccess() {
        service.addContact(contact1);
        assertTrue(service.updateAddress("001", "500 Oak Avenue"));
        assertEquals("500 Oak Avenue", service.getContact("001").getAddress());
    }

    @Test
    public void testUpdateAddressInvalidIdOrValue() {
        service.addContact(contact1);
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("999", "500 Oak Avenue"));
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("001", "1234567890123456789012345678901"));
    }
}