package contact;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ContactServiceTest {

    private ContactService service;
    private Contact contact;

    @BeforeEach
    void setUp() {
        service = new ContactService();
        contact = new Contact(
                "C100", "Matt", "Smith", "1234567890", "1 Main Street");
    }

    @Test
    void testAddContact() {
        service.addContact(contact);

        assertSame(contact, service.getContact("C100"));
    }

    @Test
    void testCannotAddDuplicateContactId() {
        service.addContact(contact);

        Contact duplicate = new Contact(
                "C100", "John", "Jones", "0987654321", "2 Oak Avenue");

        assertThrows(IllegalArgumentException.class, () ->
                service.addContact(duplicate));
    }

    @Test
    void testCannotAddNullContact() {
        assertThrows(IllegalArgumentException.class, () ->
                service.addContact(null));
    }

    @Test
    void testDeleteContact() {
        service.addContact(contact);
        service.deleteContact("C100");

        assertNull(service.getContact("C100"));
    }

    @Test
    void testCannotDeleteMissingContact() {
        assertThrows(IllegalArgumentException.class, () ->
                service.deleteContact("missing"));
    }

    @Test
    void testUpdateContact() {
        service.addContact(contact);

        service.updateContact(
                "C100", "Matthew", "Jones", "0987654321", "2 Oak Avenue");

        Contact updatedContact = service.getContact("C100");

        assertEquals("C100", updatedContact.getContactId());
        assertEquals("Matthew", updatedContact.getFirstName());
        assertEquals("Jones", updatedContact.getLastName());
        assertEquals("0987654321", updatedContact.getPhone());
        assertEquals("2 Oak Avenue", updatedContact.getAddress());
    }

    @Test
    void testCannotUpdateMissingContact() {
        assertThrows(IllegalArgumentException.class, () ->
                service.updateContact(
                        "missing",
                        "Matthew",
                        "Jones",
                        "0987654321",
                        "2 Oak Avenue"));
    }
}