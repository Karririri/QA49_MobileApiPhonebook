package tests_api;

import io.restassured.response.Response;
import manager.AuthenticationController;
import manager.ContactController;
import models.*;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.AndroidDeviceEventSimulator;
import utils.ContactFactory;

import static utils.PropertiesReader.getProperty;

public class TestEditContact extends ContactController {
    TokenDto tokenDto;
    String contactId;

    @BeforeClass
    public void login() {
        User user = new User(getProperty("base.properties", "login"),
                getProperty("base.properties", "password"));
        Response responseLogin = AuthenticationController.requestRegLogin(user, LOGIN);
        if (responseLogin.getStatusCode() == 200)
            tokenDto = responseLogin.body().as(TokenDto.class);
        else
            throw new IllegalArgumentException("Login status code =" + responseLogin.getStatusCode());
        Contact contact = ContactFactory.positiveContact();
        Response responseAdd = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        if (responseAdd.getStatusCode() == 200) {
            ResponseMessageDto responseMessageDto = responseAdd.body().as(ResponseMessageDto.class);
            System.out.println(responseMessageDto.getMessage());
            contactId = responseMessageDto.getMessage().split("ID: ")[1];
        } else
            throw new IllegalArgumentException("Add contact status code =" + responseAdd.getStatusCode());
    }

    @Test
    public void editContact_PositiveTest() {
        System.out.println(contactId);
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        if (response.getStatusCode() == 200) {
            boolean flag = false;
            ContactsDto contactsDto = getAllUserContacts();
            for (Contact contact : contactsDto.getContacts()) {
                if (contact.equals(newContact)) {
                    System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!" + contact);
                    flag = true;
                }
            }
            Assert.assertTrue(flag, "Contact is not contained in contact list");
        } else
            Assert.fail("status code " + response.getStatusCode());
    }

    @Test //failed 400
    public void editContact_IncomingSms_PositiveTest() {
        Contact contact = ContactFactory.positiveContact();
        Response responseAdd = requestAddNewContact(contact, ADD_NEW_CONTACT, tokenDto.getToken());
        ResponseMessageDto messageDto = responseAdd.body().as(ResponseMessageDto.class);
        contactId = messageDto.getMessage().split("ID: ")[1];
        Contact updateContact = new Contact();
        updateContact.setId(contactId);
        updateContact.setPhone("1234567890");
        AndroidDeviceEventSimulator simulator = new AndroidDeviceEventSimulator();
        simulator.simulateIncomingSms(updateContact.getPhone(), "Test SMS");
        Response responseUpdate = requestEditContact(updateContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(responseUpdate.getStatusCode(), 200);
        ContactsDto contactsDto = getAllUserContacts();
        boolean found = false;
        for (Contact c : contactsDto.getContacts()) {
            if (c.getId().equals(contactId) && c.getPhone().equals("1234567890")) {
                found = true;
            }
        }
        Assert.assertTrue(found);
    }

    @Test
    public void editContact_IncomingCall_PositiveTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        AndroidDeviceEventSimulator simulator = new AndroidDeviceEventSimulator();
        simulator.simulateIncomingCall("+1234567890");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
        ContactsDto contactsDto = getAllUserContacts();
        boolean found = false;
        for (Contact c : contactsDto.getContacts()) {
            if (c.equals(newContact)) {
                found = true;
            }
        }
        Assert.assertTrue(found);
    }

    @Test
    public void editContact_AlarmTriggered_PositiveTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        AndroidDeviceEventSimulator simulator = new AndroidDeviceEventSimulator();
        simulator.simulateAlarmTrigger("Alarm");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
        ContactsDto contactsDto = getAllUserContacts();
        boolean found = false;
        for (Contact c : contactsDto.getContacts()) {
            if (c.equals(newContact)) {
                found = true;
            }
        }
        Assert.assertTrue(found);
    }

    @Test
    public void editContact_PushNotification_PositiveTest() {
        Contact updatedContact = ContactFactory.positiveContact();
        updatedContact.setId(contactId);
        updatedContact.setName("UpdatedName");
        AndroidDeviceEventSimulator simulator = new AndroidDeviceEventSimulator();
        simulator.simulatePushNotification("kkk", "ooo");
        Response response = requestEditContact(updatedContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
        ContactsDto contactsDto = getAllUserContacts();
        boolean found = false;
        for (Contact c : contactsDto.getContacts()) {
            if (c.getId().equals(contactId) && c.getName().equals("UpdatedName")) {
                found = true;
            }
        }
        Assert.assertTrue(found);
    }

    @Test
    public void editContact_BatteryLow_PositiveTest() {
        Contact updatedContact = ContactFactory.positiveContact();
        updatedContact.setId(contactId);
        updatedContact.setName("UpdatedNameBatteryLow");
        AndroidDeviceEventSimulator simulator = new AndroidDeviceEventSimulator();
        simulator.simulateBatteryLow();
        Response response = requestEditContact(updatedContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
        ContactsDto contactsDto = getAllUserContacts();
        boolean found = false;
        for (Contact c : contactsDto.getContacts()) {
            if (c.getId().equals(contactId) && c.getName().equals("UpdatedNameBatteryLow")) {
                found = true;
            }
        }
        Assert.assertTrue(found);
    }

    @Test
    public void editContact_AppBackground_PositiveTest() {
        Contact updatedContact = ContactFactory.positiveContact();
        updatedContact.setId(contactId);
        updatedContact.setName("UpdatedNameAppBackground");
        AndroidDeviceEventSimulator simulator = new AndroidDeviceEventSimulator();
        simulator.simulateAppBackground();
        Response response = requestEditContact(updatedContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
        ContactsDto contactsDto = getAllUserContacts();
        boolean found = false;
        for (Contact c : contactsDto.getContacts()) {
            if (c.getId().equals(contactId) && c.getName().equals("UpdatedNameAppBackground")) {
                found = true;
            }
        }
        Assert.assertTrue(found);
    }

    @Test
    public void editContact_NetworkChange_PositiveTest() {
        Contact updatedContact = ContactFactory.positiveContact();
        updatedContact.setId(contactId);
        updatedContact.setName("UpdatedNameNetworkChange");
        AndroidDeviceEventSimulator simulator = new AndroidDeviceEventSimulator();
        simulator.simulateNetworkChange("3G");
        Response response = requestEditContact(updatedContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
        ContactsDto contactsDto = getAllUserContacts();
        boolean found = false;
        for (Contact c : contactsDto.getContacts()) {
            if (c.getId().equals(contactId) && c.getName().equals("UpdatedNameNetworkChange")) {
                found = true;
            }
        }
        Assert.assertTrue(found);
    }

    @Test
    public void editContact_DeviceRotation_PositiveTest() {
        Contact updatedContact = ContactFactory.positiveContact();
        updatedContact.setId(contactId);
        updatedContact.setName("UpdatedNameRotation");
        AndroidDeviceEventSimulator simulator = new AndroidDeviceEventSimulator();
        simulator.simulateDeviceRotation("PORTRAIT");
        Response response = requestEditContact(updatedContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
        ContactsDto contactsDto = getAllUserContacts();
        boolean found = false;
        for (Contact c : contactsDto.getContacts()) {
            if (c.getId().equals(contactId) && c.getName().equals("UpdatedNameRotation")) {
                found = true;
            }
        }
        Assert.assertTrue(found);
    }

    @Test
    public void editContact_WithRequiredFieldsOnly_PositiveTest() {
        Contact updatedContact = Contact.builder()
                .id(contactId)
                .name("Ivan")
                .lastName("Ivanov")
                .email("ivan" + System.currentTimeMillis() + "@gmail.com")
                .phone("12345678901")
                .address("Sirkin 133")
                .build();
        Response response = requestEditContact(updatedContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
        ContactsDto contactsDto = getAllUserContacts();
        boolean found = false;
        for (Contact c : contactsDto.getContacts()) {
            if (c.getId().equals(contactId) &&
                    c.getName().equals("Ivan") &&
                    c.getLastName().equals("Ivanov")) {
                found = true;
            }
        }
        Assert.assertTrue(found);
    }

    @Test
    public void editContact_Name_OneChar_PositiveTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setName("I");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        if (response.getStatusCode() == 200) {
            boolean flag = false;
            ContactsDto contactsDto = getAllUserContacts();
            for (Contact contact : contactsDto.getContacts()) {
                if (contact.equals(newContact)) {
                    flag = true;
                }
            }
            Assert.assertTrue(flag);
        } else
            Assert.fail("status code " + response.getStatusCode());
    }

    @Test
    public void editContact_NameOnlyDigits_PositiveTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setName("123456");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        if (response.getStatusCode() == 200) {
            boolean flag = false;
            ContactsDto contactsDto = getAllUserContacts();
            for (Contact contact : contactsDto.getContacts()) {
                if (contact.equals(newContact)) {
                    flag = true;
                }
            }
            Assert.assertTrue(flag);
        } else
            Assert.fail("status code " + response.getStatusCode());
    }

    @Test
    public void editContact_NameOnlySpecialSymbols_PositiveTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setName("@#$%");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        if (response.getStatusCode() == 200) {
            boolean flag = false;
            ContactsDto contactsDto = getAllUserContacts();
            for (Contact contact : contactsDto.getContacts()) {
                if (contact.equals(newContact)) {
                    flag = true;
                }
            }
            Assert.assertTrue(flag, "Name with only special symbols was not updated");
        } else
            Assert.fail("status code " + response.getStatusCode());
    }

    @Test
    public void editContact_LastNameMinLength_PositiveTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setLastName("I");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
        boolean flag = false;
        ContactsDto contactsDto = getAllUserContacts();
        for (Contact contact : contactsDto.getContacts()) {
            if (contact.equals(newContact)) {
                flag = true;
            }
        }
        Assert.assertTrue(flag);
    }

    @Test
    public void editContact_LastNameOnlyNumbers_PositiveTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setLastName("123456");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
        boolean flag = false;
        ContactsDto contactsDto = getAllUserContacts();
        for (Contact contact : contactsDto.getContacts()) {
            if (contact.equals(newContact)) {
                flag = true;
            }
        }
        Assert.assertTrue(flag);
    }

    @Test
    public void editContact_LastNameOnlySpecialSymbols_PositiveTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setLastName("!*@#");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
        boolean flag = false;
        ContactsDto contactsDto = getAllUserContacts();
        for (Contact contact : contactsDto.getContacts()) {
            if (contact.equals(newContact)) {
                flag = true;
            }
        }
        Assert.assertTrue(flag);
    }

    @Test
    public void editContact_AddressMinLength_PositiveTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setAddress("I");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        if (response.getStatusCode() == 200) {
            boolean flag = false;
            ContactsDto contactsDto = getAllUserContacts();
            for (Contact contact : contactsDto.getContacts()) {
                if (contact.equals(newContact)) {
                    flag = true;
                }
            }
            Assert.assertTrue(flag);
        } else
            Assert.fail("status code " + response.getStatusCode());
    }

    @Test
    public void editContact_AddressSpecialSymbols_PositiveTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setAddress("!@*");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        if (response.getStatusCode() == 200) {
            boolean flag = false;
            ContactsDto contactsDto = getAllUserContacts();
            for (Contact contact : contactsDto.getContacts()) {
                if (contact.equals(newContact)) {
                    flag = true;
                }
            }
            Assert.assertTrue(flag);
        } else
            Assert.fail("status code " + response.getStatusCode());
    }


    @Test
    public void editContact_AddressNumbers_PositiveTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setAddress("12345");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        if (response.getStatusCode() == 200) {
            boolean flag = false;
            ContactsDto contactsDto = getAllUserContacts();
            for (Contact contact : contactsDto.getContacts()) {
                if (contact.equals(newContact)) {
                    flag = true;
                }
            }
            Assert.assertTrue(flag);
        } else
            Assert.fail("status code " + response.getStatusCode());
    }

    @Test
    public void editContact_PhoneMinLength_PositiveTest() {  // 10 digits
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setPhone("1234567890");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        if (response.getStatusCode() == 200) {
            boolean flag = false;
            ContactsDto contactsDto = getAllUserContacts();
            for (Contact contact : contactsDto.getContacts()) {
                if (contact.equals(newContact)) {
                    flag = true;
                }
            }
            Assert.assertTrue(flag);
        } else
            Assert.fail("status code " + response.getStatusCode());
    }

    @Test
    public void editContact_PhoneMaxLength_PositiveTest() {  // 15 digits
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setPhone("123456789012345");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        if (response.getStatusCode() == 200) {
            boolean flag = false;
            ContactsDto contactsDto = getAllUserContacts();
            for (Contact contact : contactsDto.getContacts()) {
                if (contact.equals(newContact)) {
                    flag = true;
                }
            }
            Assert.assertTrue(flag);
        } else
            Assert.fail("status code " + response.getStatusCode());
    }

    @Test
    public void editContact_DescriptionEmpty_PositiveTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setDescription("");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
        ContactsDto contactsDto = getAllUserContacts();
        boolean found = false;
        for (Contact contact : contactsDto.getContacts()) {
            if (contact.getId().equals(contactId) && contact.getDescription().equals("")) {
                found = true;
            }
        }
        Assert.assertTrue(found);
    }

    @Test
    public void editContact_DescriptionBlank_PositiveTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setDescription("   ");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
        ContactsDto contactsDto = getAllUserContacts();
        boolean found = false;
        for (Contact contact : contactsDto.getContacts()) {
            if (contact.getId().equals(contactId) && contact.getDescription().equals("   ")) {
                found = true;
            }
        }
        Assert.assertTrue(found);
    }

    @Test
    public void editContact_DescriptionNull_PositiveTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setDescription(null);
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
        ContactsDto contactsDto = getAllUserContacts();
        boolean found = false;
        for (Contact contact : contactsDto.getContacts()) {
            if (contact.getId().equals(contactId) && contact.getDescription() == null) {
                found = true;
            }
        }
        Assert.assertTrue(found);
    }

    @Test
    public void editContact_DescriptionNumbers_PositiveTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setDescription("1234567890");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
        ContactsDto contactsDto = getAllUserContacts();
        boolean found = false;
        for (Contact contact : contactsDto.getContacts()) {
            if (contact.getId().equals(contactId) && contact.getDescription().equals("1234567890")) {
                found = true;
            }
        }
        Assert.assertTrue(found);
    }

    @Test
    public void editContact_DescriptionSpecialChars_PositiveTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setDescription("!@#$%^&*()");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
        ContactsDto contactsDto = getAllUserContacts();
        boolean found = false;
        for (Contact contact : contactsDto.getContacts()) {
            if (contact.getId().equals(contactId) && contact.getDescription().equals("!@#$%^&*()")) {
                found = true;
            }
        }
        Assert.assertTrue(found);
    }

    @Test
    public void editContact_EmailUpdate_PositiveTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setEmail("updated.email" + System.currentTimeMillis() + "@gmail.com");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 200);
        ContactsDto contactsDto = getAllUserContacts();
        boolean found = false;
        for (Contact contact : contactsDto.getContacts()) {
            if (contact.getId().equals(contactId) &&
                    contact.getEmail().equals(newContact.getEmail())) {
                found = true;
            }
        }
        Assert.assertTrue(found);
    }

    @Test
    public void editContact_NameNull_NegativeTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setName(null);
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void editContact_NameEmpty_NegativeTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setName("");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void editContact_NameBlank_NegativeTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setName("  ");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test // failed 200
    public void editContact_NameTooLong_NegativeTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setName("A".repeat(300));
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void editContact_LastNameNull_NegativeTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setLastName(null);
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void editContact_LastNameEmpty_NegativeTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setLastName("");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void editContact_LastNameBlank_NegativeTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setLastName("   ");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void editContact_LastNameTooLong_NegativeTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setLastName("A".repeat(300));
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void editContact_AddressNull_NegativeTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setAddress(null);
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void editContact_AddressEmpty_NegativeTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setAddress("");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void editContact_AddressBlank_NegativeTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setAddress("   ");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test  //failed 200
    public void editContact_AddressTooLong_NegativeTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setAddress("A".repeat(300));
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test  // 200
    public void editContact_PhoneNull_NegativeTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setPhone(null);
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void editContact_PhoneEmpty_NegativeTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setPhone("");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void editContact_PhoneBlank_NegativeTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setPhone("   ");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void editContact_PhoneLessMinBorder_NegativeTest() { // 9 digits
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setPhone("123456789");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void editContact_PhoneMoreThanMaxBorder_NegativeTest() { // 16 digits
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setPhone("1234567890123456");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void editContact_PhoneWithSpecialCharacters_NegativeTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setPhone("123@#45!99");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void editContact_PhoneWithLetters_NegativeTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setPhone("123ABC456qr");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test  //failed 200
    public void editContact_PhoneDuplicate_NegativeTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setPhone("1234567890");
        Response response1 = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response1.getStatusCode(), 200);
        Contact duplicateContact = ContactFactory.positiveContact();
        duplicateContact.setId(contactId);
        duplicateContact.setPhone("1234567890");
        Response response2 = requestEditContact(duplicateContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response2.getStatusCode(), 409);
    }

    @Test  //failed 200
    public void editContact_EmailNull_NegativeTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setEmail(null);
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test  //failed 200
    public void editContact_EmailEmpty_NegativeTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setEmail("");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void editContact_EmailBlank_NegativeTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setEmail("   ");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void editContact_EmailNoAt_NegativeTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setEmail("ivanovgmail.com");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void editContact_Email2Ats_NegativeTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setEmail("ivanov@@gmail.com");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void editContact_EmailNoCharBeforeAt_NegativeTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setEmail("@gmail.com");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test  //failed 200
    public void editContact_EmailNonEnglishLetters_NegativeTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setEmail("пользователь@gmail.com");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test
    public void editContact_EmailNoCharAfterAt_NegativeTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setEmail("ivanov@");
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test  //failed 200
    public void editContact_EmailDuplicate_NegativeTest() {
        Contact contact1 = ContactFactory.positiveContact();
        contact1.setId(contactId);
        contact1.setEmail("duplicate@gmail.com");
        Response response1 = requestEditContact(contact1, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response1.getStatusCode(), 200);
        Contact contact2 = ContactFactory.positiveContact();
        contact2.setId(contactId);
        contact2.setEmail("duplicate@gmail.com");
        Response response2 = requestEditContact(contact2, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response2.getStatusCode(), 409);
    }

    @Test  //failed 200
    public void editContact_DescriptionTooLong_NegativeTest() {
        Contact newContact = ContactFactory.positiveContact();
        newContact.setId(contactId);
        newContact.setDescription("A".repeat(256));
        Response response = requestEditContact(newContact, ADD_NEW_CONTACT, tokenDto.getToken());
        Assert.assertEquals(response.getStatusCode(), 400);
    }

    @Test  //failed 403
    public void editContact_TokenEmpty_NegativeTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setId(contactId);
        Response response = requestEditContact(contact, ADD_NEW_CONTACT, "");
        Assert.assertEquals(response.getStatusCode(), 401);
    }

    @Test  //failed 403
    public void editContact_TokenBlank_NegativeTest() {
        Contact contact = ContactFactory.positiveContact();
        contact.setId(contactId);
        Response response = requestEditContact(contact, ADD_NEW_CONTACT, "   ");
        Assert.assertEquals(response.getStatusCode(), 401);
    }

    @Test
    public void editContact_TokenInvalid_NegativeTest(){
        Contact contact = ContactFactory.positiveContact();
        contact.setId(contactId);
        Response response = requestEditContact(contact, ADD_NEW_CONTACT, "123456");
        Assert.assertEquals(response.getStatusCode(), 401);
    }

    private ContactsDto getAllUserContacts() {
        Response response = getAllUserContacts(ADD_NEW_CONTACT, tokenDto.getToken());
        if (response.getStatusCode() == 200) {
            return response.as(ContactsDto.class);
        }
        throw new IllegalArgumentException("Get all contacts status code =" + response.getStatusCode());
    }
}