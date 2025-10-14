package loginandregister;

import org.junit.Test;
import static org.junit.Assert.*;

public class sentMessagesTest {

    @Test
    public void testValidPhoneNumber_Success() {
        assertTrue(sentMessages.isValidPhoneNumber("+27831234567"));
    }

    @Test
    public void testValidPhoneNumber_Failure_MissingPlus() {
        assertFalse(sentMessages.isValidPhoneNumber("27831234567"));
    }

    @Test
    public void testValidPhoneNumber_Failure_TooShort() {
        assertFalse(sentMessages.isValidPhoneNumber("+123"));
    }

    @Test
    public void testValidPhoneNumber_Failure_Null() {
        assertFalse(sentMessages.isValidPhoneNumber(null));
    }

    @Test
    public void testValidMessage_Success() {
        assertTrue(sentMessages.isValidMessage("Short valid message."));
    }

    @Test
    public void testValidMessage_Empty() {
        assertTrue(sentMessages.isValidMessage(""));
    }

    @Test
    public void testValidMessage_Failure_TooLong() {
        String longMessage = new String(new char[251]).replace('\0', 'x');
        assertFalse(sentMessages.isValidMessage(longMessage));
    }

    @Test
    public void testValidMessage_Failure_Null() {
        assertFalse(sentMessages.isValidMessage(null));
    }

    @Test
    public void testGenerateMessageID_Format() {
        String id = sentMessages.generateMessageID();
        assertEquals(10, id.length());
        assertTrue(id.matches("\\d{10}"));
    }

    @Test
    public void testGenerateMessageHash_SpecificTestCase() {
        String id = "0000000001";
        String phone = "+27831234567";
        String message = "HITONIGHT";

        String expected = "00:0:HITONIGHT";
        String actual = sentMessages.generateMessageHash(id, phone, message);

        assertEquals(expected, actual);
    }

    @Test
    public void testGenerateMessageHash_GeneralCase() {
        String id = "0000000002";
        String phone = "+27831234567";
        String message = "Hello there!";
        String hash = sentMessages.generateMessageHash(id, phone, message);

        assertNotNull(hash);
        assertTrue(hash.length() > 0);
    }

    @Test
    public void testHandleUserAction_Send() {
        assertEquals("MessageSent", sentMessages.handleUserAction(0));
    }

    @Test
    public void testHandleUserAction_Disregard() {
        assertEquals("MessageDisregarded", sentMessages.handleUserAction(1));
    }

    @Test
    public void testHandleUserAction_Store() {
        assertEquals("MessageStored", sentMessages.handleUserAction(2));
    }

    @Test
    public void testHandleUserAction_Unknown() {
        assertEquals("UnknownAction", sentMessages.handleUserAction(99));
    }
}
