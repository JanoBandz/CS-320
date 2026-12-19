package ProjectOne;

/**
 * Jonathan Ayala
 * CS320
 * ProjectOne
 */

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 *  Unit test for verifying Contact model and validation constraints
 */

public class ContactTest {

    @Test
    public void testContactCreationSuccess() {
        Contact contact = new Contact("1234567890", "John", "Doe", "5551234567", "123 Main Street, Apt 4B");
        assertEquals("1234567890", contact.getContactId());
        assertEquals("John", contact.getFirstName());
        assertEquals("Doe", contact.getLastName());
        assertEquals("5551234567", contact.getPhone());
        assertEquals("123 Main Street, Apt 4B", contact.getAddress());
    }

    @Test
    public void testContactIdNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(null, "John", "Doe", "5551234567", "123 Main Street");
        });
    }

    @Test
    public void testContactIdTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345678901", "John", "Doe", "5551234567", "123 Main Street");
        });
    }

    @Test
    public void testFirstNameNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", null, "Doe", "5551234567", "123 Main Street");
        });
    }

    @Test
    public void testFirstNameTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Johnathaniel", "Doe", "5551234567", "123 Main Street");
        });
    }

    @Test
    public void testSetFirstNameSuccessAndFailure() {
        Contact contact = new Contact("12345", "John", "Doe", "5551234567", "123 Main Street");
        contact.setFirstName("Jane");
        assertEquals("Jane", contact.getFirstName());

        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName("NameIsWayTooLong"));
    }

    @Test
    public void testLastNameNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", null, "5551234567", "123 Main Street");
        });
    }

    @Test
    public void testLastNameTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "DoeSmithsonian", "5551234567", "123 Main Street");
        });
    }

    @Test
    public void testSetLastNameSuccessAndFailure() {
        Contact contact = new Contact("12345", "John", "Doe", "5551234567", "123 Main Street");
        contact.setLastName("Smith");
        assertEquals("Smith", contact.getLastName());

        assertThrows(IllegalArgumentException.class, () -> contact.setLastName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName("LastNameTooLong"));
    }

    @Test
    public void testPhoneInvalid() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "Doe", null, "123 Main Street");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "Doe", "555123456", "123 Main Street");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "Doe", "55512345678", "123 Main Street");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "Doe", "555-123-45", "123 Main Street");
        });
    }

    @Test
    public void testSetPhoneSuccessAndFailure() {
        Contact contact = new Contact("12345", "John", "Doe", "5551234567", "123 Main Street");
        contact.setPhone("9876543210");
        assertEquals("9876543210", contact.getPhone());

        assertThrows(IllegalArgumentException.class, () -> contact.setPhone(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("12345"));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("abcdefghij"));
    }

    @Test
    public void testAddressNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "Doe", "5551234567", null);
        });
    }

    @Test
    public void testAddressTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "Doe", "5551234567", "1234567890123456789012345678901");
        });
    }

    @Test
    public void testSetAddressSuccessAndFailure() {
        Contact contact = new Contact("12345", "John", "Doe", "5551234567", "123 Main Street");
        contact.setAddress("456 Elm Street");
        assertEquals("456 Elm Street", contact.getAddress());

        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress("1234567890123456789012345678901"));
    }
}