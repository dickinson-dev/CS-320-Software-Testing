package contact;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ContactTest {

    @Test
    void testValidContact() {
        Contact contact = new Contact(
                "C100", "Matt", "Smith", "1234567890", "1 Main Street");

        assertEquals("C100", contact.getContactId());
        assertEquals("Matt", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("1 Main Street", contact.getAddress());
    }

    @Test
    void testMaximumLengthsAreAccepted() {
        Contact contact = new Contact(
                "1234567890",
                "1234567890",
                "1234567890",
                "1234567890",
                "123456789012345678901234567890");

        assertEquals(10, contact.getContactId().length());
        assertEquals(10, contact.getFirstName().length());
        assertEquals(10, contact.getLastName().length());
        assertEquals(10, contact.getPhone().length());
        assertEquals(30, contact.getAddress().length());
    }

    @Test
    void testContactIdCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact(null, "Matt", "Smith",
                        "1234567890", "1 Main Street"));
    }

    @Test
    void testContactIdCannotExceedTenCharacters() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("12345678901", "Matt", "Smith",
                        "1234567890", "1 Main Street"));
    }

    @Test
    void testFirstNameRequirements() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("C100", null, "Smith",
                        "1234567890", "1 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
                new Contact("C100", "12345678901", "Smith",
                        "1234567890", "1 Main Street"));
    }

    @Test
    void testLastNameRequirements() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("C100", "Matt", null,
                        "1234567890", "1 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
                new Contact("C100", "Matt", "12345678901",
                        "1234567890", "1 Main Street"));
    }

    @Test
    void testPhoneCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("C100", "Matt", "Smith",
                        null, "1 Main Street"));
    }

    @Test
    void testPhoneMustContainExactlyTenDigits() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("C100", "Matt", "Smith",
                        "123456789", "1 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
                new Contact("C100", "Matt", "Smith",
                        "12345678901", "1 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
                new Contact("C100", "Matt", "Smith",
                        "12345abcde", "1 Main Street"));
    }

    @Test
    void testAddressRequirements() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("C100", "Matt", "Smith",
                        "1234567890", null));

        assertThrows(IllegalArgumentException.class, () ->
                new Contact("C100", "Matt", "Smith",
                        "1234567890",
                        "1234567890123456789012345678901"));
    }

    @Test
    void testFieldsCanBeUpdatedButIdRemainsUnchanged() {
        Contact contact = new Contact(
                "C100", "Matt", "Smith", "1234567890", "1 Main Street");

        contact.setFirstName("Matthew");
        contact.setLastName("Jones");
        contact.setPhone("0987654321");
        contact.setAddress("2 Oak Avenue");

        assertEquals("C100", contact.getContactId());
        assertEquals("Matthew", contact.getFirstName());
        assertEquals("Jones", contact.getLastName());
        assertEquals("0987654321", contact.getPhone());
        assertEquals("2 Oak Avenue", contact.getAddress());
    }
}