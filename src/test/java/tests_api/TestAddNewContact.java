package tests_api;

import io.restassured.response.Response;
import manager.AuthenticationController;
import manager.ContactController;
import models.*;
import org.apache.commons.lang3.ObjectUtils;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.AndroidDeviceEventSimulator;
import utils.ContactFactory;

import static utils.PropertiesReader.*;

public class TestAddNewContact extends ContactController {

    TokenDto tokenDto;

    @BeforeClass
    public void login() {
        User user = new User(getProperty("base.properties", "login"),
                getProperty("base.properties", "password"));
        Response response = AuthenticationController.requestRegLogin(user, LOGIN);
        if(response.getStatusCode() == 200)
            tokenDto = response.body().as(TokenDto.class);
        else
            throw new IllegalArgumentException("Login status code =" + response.getStatusCode());
    }

    @Test
    public void addNewContact_PositiveTest(){
        System.out.println(tokenDto.toString());
        Contact contact = ContactFactory.positiveContact();
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        System.out.println(response.getStatusLine());
        ResponseMessageDto responseMessageDto = response.body().as(ResponseMessageDto.class);
        System.out.println(responseMessageDto.getMessage());
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void addContact_IncomingSms_PositiveTest() {
        Contact contact = ContactFactory.positiveContact();
        AndroidDeviceEventSimulator simulator = new AndroidDeviceEventSimulator();
        simulator.simulateIncomingSms("+1234567890", "Test SMS");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
        ResponseMessageDto responseMessageDto = response.body().as(ResponseMessageDto.class);
        String addedContactId = responseMessageDto.getMessage().split("ID: ")[1];
        Response responseAll = getAllUserContacts(ADD_NEW_CONTACT, tokenDto.getToken());
        ContactsDto contactsDto = responseAll.as(ContactsDto.class);
        boolean found = false;
        for (Contact c : contactsDto.getContacts()) {
            if (c.getId().equals(addedContactId) && c.getPhone().equals(contact.getPhone())) {
                found = true;
            }
        }
        Assert.assertTrue(found);
    }

    @Test
    public void addContact_IncomingCall_PositiveTest() {
        Contact contact = ContactFactory.positiveContact();
        AndroidDeviceEventSimulator simulator = new AndroidDeviceEventSimulator();
        simulator.simulateIncomingCall("+1234567890");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
        ResponseMessageDto responseMessageDto = response.body().as(ResponseMessageDto.class);
        String addedContactId = responseMessageDto.getMessage().split("ID: ")[1];
        Response responseAll = getAllUserContacts(ADD_NEW_CONTACT, tokenDto.getToken());
        ContactsDto contactsDto = responseAll.as(ContactsDto.class);
        boolean found = false;
        for (Contact c : contactsDto.getContacts()) {
            if (c.getId().equals(addedContactId) && c.getPhone().equals(contact.getPhone())) {
                found = true;
            }
        }
        Assert.assertTrue(found);
    }

    @Test
    public void addContact_AlarmTriggered_PositiveTest() {
        Contact contact = ContactFactory.positiveContact();
        AndroidDeviceEventSimulator simulator = new AndroidDeviceEventSimulator();
        simulator.simulateAlarmTrigger("Alarm");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
        ResponseMessageDto responseMessageDto = response.body().as(ResponseMessageDto.class);
        String addedContactId = responseMessageDto.getMessage().split("ID: ")[1];
        Response responseAll = getAllUserContacts(ADD_NEW_CONTACT, tokenDto.getToken());
        ContactsDto contactsDto = responseAll.as(ContactsDto.class);
        boolean found = false;
        for (Contact c : contactsDto.getContacts()) {
            if (c.getId().equals(addedContactId) && c.getPhone().equals(contact.getPhone())) {
                found = true;
            }
        }
        Assert.assertTrue(found);
    }

    @Test
    public void addContact_PushNotification_PositiveTest() {
        Contact contact = ContactFactory.positiveContact();
        AndroidDeviceEventSimulator simulator = new AndroidDeviceEventSimulator();
        simulator.simulatePushNotification("hhh", "jjjj");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
        ResponseMessageDto responseMessageDto = response.body().as(ResponseMessageDto.class);
        String addedContactId = responseMessageDto.getMessage().split("ID: ")[1];
        Response responseAll = getAllUserContacts(ADD_NEW_CONTACT, tokenDto.getToken());
        ContactsDto contactsDto = responseAll.as(ContactsDto.class);
        boolean found = false;
        for (Contact c : contactsDto.getContacts()) {
            if (c.getId().equals(addedContactId) && c.getPhone().equals(contact.getPhone())) {
                found = true;
            }
        }
        Assert.assertTrue(found);
    }

    @Test
    public void addContact_BatteryLow_PositiveTest() {
        Contact contact = ContactFactory.positiveContact();
        AndroidDeviceEventSimulator simulator = new AndroidDeviceEventSimulator();
        simulator.simulateBatteryLow();
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
        ResponseMessageDto responseMessageDto = response.body().as(ResponseMessageDto.class);
        String addedContactId = responseMessageDto.getMessage().split("ID: ")[1];
        Response responseAll = getAllUserContacts(ADD_NEW_CONTACT, tokenDto.getToken());
        ContactsDto contactsDto = responseAll.as(ContactsDto.class);
        boolean found = false;
        for (Contact c : contactsDto.getContacts()) {
            if (c.getId().equals(addedContactId)) {
                found = true;
            }
        }
        Assert.assertTrue(found);
    }

    @Test
    public void addContact_AppBackground_PositiveTest() {
        Contact contact = ContactFactory.positiveContact();
        AndroidDeviceEventSimulator simulator = new AndroidDeviceEventSimulator();
        simulator.simulateAppBackground();
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
        ResponseMessageDto responseMessageDto = response.body().as(ResponseMessageDto.class);
        String addedContactId = responseMessageDto.getMessage().split("ID: ")[1];
        Response responseAll = getAllUserContacts(ADD_NEW_CONTACT, tokenDto.getToken());
        ContactsDto contactsDto = responseAll.as(ContactsDto.class);
        boolean found = false;
        for (Contact c : contactsDto.getContacts()) {
            if (c.getId().equals(addedContactId)) {
                found = true;
            }
        }
        Assert.assertTrue(found);
    }

    @Test
    public void addContact_NetworkChange_PositiveTest() {
        Contact contact = ContactFactory.positiveContact();
        AndroidDeviceEventSimulator simulator = new AndroidDeviceEventSimulator();
        simulator.simulateNetworkChange("LTE");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
        ResponseMessageDto responseMessageDto = response.body().as(ResponseMessageDto.class);
        String addedContactId = responseMessageDto.getMessage().split("ID: ")[1];
        Response responseAll = getAllUserContacts(ADD_NEW_CONTACT, tokenDto.getToken());
        ContactsDto contactsDto = responseAll.as(ContactsDto.class);
        boolean found = false;
        for (Contact c : contactsDto.getContacts()) {
            if (c.getId().equals(addedContactId)) {
                found = true;
            }
        }
        Assert.assertTrue(found);
    }

    @Test
    public void addContact_DeviceRotation_PositiveTest() {
        Contact contact = ContactFactory.positiveContact();
        AndroidDeviceEventSimulator simulator = new AndroidDeviceEventSimulator();
        simulator.simulateDeviceRotation("LANDSCAPE");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
        ResponseMessageDto responseMessageDto = response.body().as(ResponseMessageDto.class);
        String addedContactId = responseMessageDto.getMessage().split("ID: ")[1];
        Response responseAll = getAllUserContacts(ADD_NEW_CONTACT, tokenDto.getToken());
        ContactsDto contactsDto = responseAll.as(ContactsDto.class);
        boolean found = false;
        for (Contact c : contactsDto.getContacts()) {
            if (c.getId().equals(addedContactId)) {
                found = true;
            }
        }
        Assert.assertTrue(found);
    }

    @Test
    public void addContact_WithRequiredFieldsOnly_PositiveTest() {
        Contact contact = Contact.builder()
                .name("Ivan")
                .lastName("Ivanov")
                .email("ivan" + System.currentTimeMillis() + "@gmail.com")
                .phone("12345678901")
                .address("Sirkin 133")
                .build();
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void addContact_NameWithNumbers_PositiveTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setName("Ivan123");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void addContact_LastNameWithNumbers_PositiveTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setLastName("Ivanov123");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void addContact_NameWithSpecialSymbols_PositiveTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setName("Ivan!*");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void addContact_LastNameWithSpecialSymbols_PositiveTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setLastName("Ivanov!*");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void addContact_NameMinLength_PositiveTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setName("I");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void addContact_LastNameMinLength_PositiveTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setLastName("I");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void addContact_AddressSpecialSymbols_PositiveTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setAddress("!*");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void addContact_AddressNumbers_PositiveTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setAddress("12345");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void addContact_AddressMinLength_PositiveTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setAddress("A");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void addContact_PhoneMinLength_PositiveTest() {  //10 num
        Contact contact = ContactFactory.positiveContact();
        contact.setPhone("1234567890");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void addContact_PhoneMaxLength_PositiveTest() {  //15 num
        Contact contact = ContactFactory.positiveContact();
        contact.setPhone("123456789012345");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void addContact_DescriptionEmpty_PositiveTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setDescription("");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void addContact_DescriptionBlank_PositiveTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setDescription("  ");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void addContact_DescriptionNull_PositiveTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setDescription(null);
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void addContact_DescriptionNumbers_PositiveTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setDescription("1234567890");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void addContact_DescriptionSpecialChars_PositiveTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setDescription("!@#$%^&*()");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void addContact_NameNull_NegativeTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setName(null);
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void addContact_NameEmpty_NegativeTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setName("");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void addContact_NameBlank_NegativeTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setName("  ");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test  //failed  200
    public void addContact_NameTooLong_NegativeTest() {  //256
        Contact contact = ContactFactory.positiveContact();
        contact.setName("A".repeat(256));
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void addContact_LastNameNull_NegativeTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setLastName(null);
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void addContact_LastNameEmpty_NegativeTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setLastName("");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void addContact_LastNameBlank_NegativeTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setLastName("  ");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test  //failed 200
    public void addContact_LastNameTooLong_NegativeTest() {  //256
        Contact contact = ContactFactory.positiveContact();
        contact.setLastName("A".repeat(256));
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test  //failed 200
    public void addContact_PhoneNull_NegativeTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setPhone(null);
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void addContact_PhoneEmpty_NegativeTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setPhone("");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void addContact_PhoneBlank_NegativeTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setPhone(" ");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void addContact_PhoneLessMinBorder_NegativeTest() {  //less than 10
        Contact contact = ContactFactory.positiveContact();
        contact.setPhone("123456789");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void addContact_PhoneMoreThanMaxBorder_NegativeTest() {  // more than 15 num
        Contact contact = ContactFactory.positiveContact();
        contact.setPhone("1234567890123456");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void addContact_PhoneWithSpecialCharacters_NegativeTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setPhone("123@#45!99");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void addContact_PhoneWithLetters_NegativeTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setPhone("123ABC456qr");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test  //failed 200
    public void addContact_PhoneDuplicate_NegativeTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setPhone("1234567890");
        Response response1 = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response1.getStatusCode(), 200);
        Response response2 = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response2.getStatusCode(), 409); // дубликат должен вернуть 409
    }

    @Test  //failed 200
    public void addContact_EmailNull_NegativeTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setEmail(null);
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test  //failed 200
    public void addContact_EmailEmpty_NegativeTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setEmail("");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void addContact_EmailBlank_NegativeTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setEmail(" ");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void addContact_EmailNoAt_NegativeTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setEmail("usergmailgmail.com");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void addContact_Email2Ats_NegativeTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setEmail("user@@gmail.com");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void addContact_EmailNoCharBeforeAt_NegativeTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setEmail("@gmail.com");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test  //failed 200
    public void addContact_EmailNonEnglishLetters_NegativeTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setEmail("пользователь@gmail.com");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void addContact_EmailNoCharAfterAt_NegativeTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setEmail("user@");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test  //failed 200
    public void addContact_EmailDuplicate_NegativeTest() {
        Contact contact = ContactFactory.positiveContact();
        requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 409);
    }

    @Test
    public void addContact_AddressEmpty_NegativeTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setAddress("");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void addContact_AddressNull_NegativeTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setAddress(null);
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void addContact_AddressBlank_NegativeTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setAddress("   ");
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test  //failed 200
    public void addContact_AddressTooLong_NegativeTest() {  // 256 chars
        Contact contact = ContactFactory.positiveContact();
        String longAddress = "A".repeat(256);
        contact.setAddress(longAddress);
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test  //failed 200
    public void addContact_DescriptionTooLong_NegativeTest() {  //256 chars
        Contact contact = ContactFactory.positiveContact();
        String longDescription = "A".repeat(256);
        contact.setDescription(longDescription);
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test  //failed 403
    public void addContact_TokenEmpty_NegativeTest() {
        Contact contact = ContactFactory.positiveContact();
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, "");
        Assert.assertEquals(response.getStatusCode(), 401);
    }

    @Test  //failed 403
    public void addContact_TokenBlank_NegativeTest() {
        Contact contact = ContactFactory.positiveContact();
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, " ");
        Assert.assertEquals(response.getStatusCode(), 401);
    }

    @Test
    public void addContact_TokenInvalid_NegativeTest(){
        Contact contact = ContactFactory.positiveContact();
        Response response = requestAddNewContact(contact, ADD_NEW_CONTACT, "123456");
        Assert.assertEquals(response.getStatusCode(), 401);
    }
}
