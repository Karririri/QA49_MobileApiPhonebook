package tests_mobile;

import models.Contact;
import models.User;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import screens.AddNewContactScreen;
import screens.AuthenticationScreen;
import screens.ContactListScreen;
import screens.ErrorScreen;
import utils.ContactFactory;

public class TestsAddNewContact extends TestBase{

    AuthenticationScreen authenticationScreen;
    ContactListScreen contactListScreen;
    AddNewContactScreen addNewContactScreen;

    @BeforeMethod
    public void login(){
        authenticationScreen = new AuthenticationScreen(driver);
        User user = new User("krin22@gmail.com", "Password123!");
        authenticationScreen.typeAuthForm(user);
        authenticationScreen.clickBtnLogin();
        contactListScreen = new ContactListScreen(driver);
        contactListScreen.clickBtnAdd();
        addNewContactScreen = new AddNewContactScreen(driver);
    }

    @Test
    public void addNewContactPositiveTest(){
        Contact contact = ContactFactory.positiveContact();
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        Assert.assertTrue(contactListScreen.validatePopUpMessage(
                "Contact was added!", 10));
    }

    @Test
    public void addNewContactPositiveTest_nameWithNumbers(){
        Contact contact = ContactFactory.positiveContact();
        contact.setName("Ivan123");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        Assert.assertTrue(contactListScreen.validatePopUpMessage(
                "Contact was added!", 10));
    }

    @Test
    public void addNewContactPositiveTest_lastNameWithNumbers(){
        Contact contact = ContactFactory.positiveContact();
        contact.setLastName("Ivanov123");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        Assert.assertTrue(contactListScreen.validatePopUpMessage(
                "Contact was added!", 10));
    }

    @Test
    public void addNewContactPositiveTest_nameWithSpecialSymbols(){
        Contact contact = ContactFactory.positiveContact();
        contact.setName("Ivan!*");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        Assert.assertTrue(contactListScreen.validatePopUpMessage(
                "Contact was added!", 10));
    }

    @Test
    public void addNewContactPositiveTest_lastNameWithSpecialSymbols(){
        Contact contact = ContactFactory.positiveContact();
        contact.setLastName("Ivanov!*");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        Assert.assertTrue(contactListScreen.validatePopUpMessage(
                "Contact was added!", 10));
    }

    @Test
    public void addNewContactPositiveTest_1SymbolName(){
        Contact contact = ContactFactory.positiveContact();
        contact.setName("I");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        Assert.assertTrue(contactListScreen.validatePopUpMessage(
                "Contact was added!", 10));
    }

    @Test
    public void addNewContactPositiveTest_1SymbolLastName(){
        Contact contact = ContactFactory.positiveContact();
        contact.setLastName("I");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        Assert.assertTrue(contactListScreen.validatePopUpMessage(
                "Contact was added!", 10));
    }

    @Test
    public void addNewContactPositiveTest_specialSymbolsAddress() {
        Contact contact = ContactFactory.positiveContact();
        contact.setAddress("!*");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        Assert.assertTrue(contactListScreen.validatePopUpMessage(
                "Contact was added!", 10));
    }

    @Test
    public void addNewContactPositiveTest_numbersAddress() {
        Contact contact = ContactFactory.positiveContact();
        contact.setAddress("12345");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        Assert.assertTrue(contactListScreen.validatePopUpMessage(
                "Contact was added!", 10));
    }

    @Test
    public void addNewContactPositiveTest_min1CharAddress() {
        Contact contact = ContactFactory.positiveContact();
        contact.setAddress("A");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        Assert.assertTrue(contactListScreen.validatePopUpMessage(
                "Contact was added!", 10));
    }

    @Test
    public void addNewContactPositiveTest_minBorder10NumbersPhone() {
        Contact contact = ContactFactory.positiveContact();
        contact.setPhone("1234567890");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        Assert.assertTrue(contactListScreen.validatePopUpMessage(
                "Contact was added!", 10));
    }

    @Test
    public void addNewContactPositiveTest_maxBorder15NumbersPhone() {
        Contact contact = ContactFactory.positiveContact();
        contact.setPhone("123456789012345");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        Assert.assertTrue(contactListScreen.validatePopUpMessage(
                "Contact was added!", 10));
    }

    @Test
    public void addNewContactPositiveTest_emptyDescription() {
        Contact contact = ContactFactory.positiveContact();
        contact.setDescription("");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        Assert.assertTrue(contactListScreen.validatePopUpMessage(
                "Contact was added!", 10));
    }

    @Test
    public void addNewContactPositiveTest_spacesDescription() {
        Contact contact = ContactFactory.positiveContact();
        contact.setDescription("  ");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        Assert.assertTrue(contactListScreen.validatePopUpMessage(
                "Contact was added!", 10));
    }

    @Test
    public void addNewContactPositiveTest_numbersInDescription() {
        Contact contact = ContactFactory.positiveContact();
        contact.setDescription("1234567890");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        Assert.assertTrue(contactListScreen.validatePopUpMessage(
                "Contact was added!", 10));
    }

    @Test
    public void addNewContactPositiveTest_specialCharactersInDescription() {
        Contact contact = ContactFactory.positiveContact();
        contact.setDescription("!@#$%^&*()");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        Assert.assertTrue(contactListScreen.validatePopUpMessage(
                "Contact was added!", 10));
    }

    @Test
    public void addNewContactNegativeTest_emptyName() {
        Contact contact = ContactFactory.positiveContact();
        contact.setName("");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        ErrorScreen errorScreen = new ErrorScreen(driver);
        Assert.assertTrue(errorScreen.isAnyErrorDisplayed(10));
    }

    @Test
    public void addNewContactNegativeTest_emptyLastName() {
        Contact contact = ContactFactory.positiveContact();
        contact.setLastName("");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        ErrorScreen errorScreen = new ErrorScreen(driver);
        Assert.assertTrue(errorScreen.isAnyErrorDisplayed(10));
    }

    @Test
    public void addNewContactNegativeTest_spacesName() {
        Contact contact = ContactFactory.positiveContact();
        contact.setName("  ");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        ErrorScreen errorScreen = new ErrorScreen(driver);
        Assert.assertTrue(errorScreen.isAnyErrorDisplayed(10));
    }

    @Test
    public void addNewContactNegativeTest_spacesLastName() {
        Contact contact = ContactFactory.positiveContact();
        contact.setLastName("  ");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        ErrorScreen errorScreen = new ErrorScreen(driver);
        Assert.assertTrue(errorScreen.isAnyErrorDisplayed(10));
    }

    @Test  //failed
    public void addNewContactNegativeTest_nameTooLong256Chars() {
        Contact contact = ContactFactory.positiveContact();
        contact.setName("A".repeat(256));
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        ErrorScreen errorScreen = new ErrorScreen(driver);
        Assert.assertTrue(errorScreen.isAnyErrorDisplayed(10));
    }

    @Test  //failed
    public void addNewContactNegativeTest_lastNameTooLong256Chars() {
        Contact contact = ContactFactory.positiveContact();
        contact.setLastName("A".repeat(256));
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        ErrorScreen errorScreen = new ErrorScreen(driver);
        Assert.assertTrue(errorScreen.isAnyErrorDisplayed(10));
    }

    @Test  //failed
    public void addNewContactNegativeTest_emptyEmail() {
        Contact contact = ContactFactory.positiveContact();
        contact.setEmail("");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        ErrorScreen errorScreen = new ErrorScreen(driver);
        Assert.assertTrue(errorScreen.isAnyErrorDisplayed(10));
    }

    @Test
    public void addNewContactNegativeTest_spacesInEmail() {
        Contact contact = ContactFactory.positiveContact();
        contact.setEmail("  ");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        ErrorScreen errorScreen = new ErrorScreen(driver);
        Assert.assertTrue(errorScreen.isAnyErrorDisplayed(10));
    }

    @Test
    public void addNewContactNegativeTest_emailNoAt() {
        Contact contact = ContactFactory.positiveContact();
        contact.setEmail("usergmailgmail.com");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        ErrorScreen errorScreen = new ErrorScreen(driver);
        Assert.assertTrue(errorScreen.isAnyErrorDisplayed(10));
    }

    @Test
    public void addNewContactNegativeTest_email2Ats() {
        Contact contact = ContactFactory.positiveContact();
        contact.setEmail("user@@gmail.com");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        ErrorScreen errorScreen = new ErrorScreen(driver);
        Assert.assertTrue(errorScreen.isAnyErrorDisplayed(10));
    }

    @Test
    public void addNewContactNegativeTest_emailNoCharBeforeAt() {
        Contact contact = ContactFactory.positiveContact();
        contact.setEmail("@gmail.com");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        ErrorScreen errorScreen = new ErrorScreen(driver);
        Assert.assertTrue(errorScreen.isAnyErrorDisplayed(10));
    }

    @Test
    public void addNewContactNegativeTest_emailNoCharAfterAt() {
        Contact contact = ContactFactory.positiveContact();
        contact.setEmail("user@");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        ErrorScreen errorScreen = new ErrorScreen(driver);
        Assert.assertTrue(errorScreen.isAnyErrorDisplayed(10));
    }

    @Test  //failed
    public void addNewContactNegativeTest_emailNonEnglishLetters() {
        Contact contact = ContactFactory.positiveContact();
        contact.setEmail("пользователь@gmail.com");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        ErrorScreen errorScreen = new ErrorScreen(driver);
        Assert.assertTrue(errorScreen.isAnyErrorDisplayed(10));
    }

    @Test  //failed
    public void addNewContactNegativeTest_emailDuplicate() {
        Contact firstContact = ContactFactory.positiveContact();
        firstContact.setEmail("existing@mail.com");
        addNewContactScreen.typeContact(firstContact);
        addNewContactScreen.clickBtnCreateContact();
        Assert.assertTrue(contactListScreen.validatePopUpMessage("Contact was added!", 10));
        contactListScreen.clickBtnAdd();
        AddNewContactScreen addNewContactScreen2 = new AddNewContactScreen(driver);
        Contact secondContact = ContactFactory.positiveContact();
        secondContact.setEmail("existing@mail.com");
        addNewContactScreen2.typeContact(secondContact);
        addNewContactScreen2.clickBtnCreateContact();
        ErrorScreen errorScreen = new ErrorScreen(driver);
        Assert.assertTrue(errorScreen.isAnyErrorDisplayed(10));
    }

    @Test
    public void addNewContactNegativeTest_emptyAddress() {
        Contact contact = ContactFactory.positiveContact();
        contact.setAddress("");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        ErrorScreen errorScreen = new ErrorScreen(driver);
        Assert.assertTrue(errorScreen.isAnyErrorDisplayed(10));
    }

    @Test
    public void addNewContactNegativeTest_spacesInAddress() {
        Contact contact = ContactFactory.positiveContact();
        contact.setAddress("  ");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        ErrorScreen errorScreen = new ErrorScreen(driver);
        Assert.assertTrue(errorScreen.isAnyErrorDisplayed(10));
    }

    @Test  //failed
    public void addNewContactNegativeTest_addressTooLong256Chars() {
        Contact contact = ContactFactory.positiveContact();
        String longAddress = "A".repeat(256);
        contact.setAddress(longAddress);
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        ErrorScreen errorScreen = new ErrorScreen(driver);
        Assert.assertTrue(errorScreen.isAnyErrorDisplayed(10));
    }

    @Test
    public void addNewContactNegativeTest_emptyPhone() {
        Contact contact = ContactFactory.positiveContact();
        contact.setPhone("");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        ErrorScreen errorScreen = new ErrorScreen(driver);
        Assert.assertTrue(errorScreen.isAnyErrorDisplayed(10));
    }

    @Test
    public void addNewContactNegativeTest_spacesInPhone() {
        Contact contact = ContactFactory.positiveContact();
        contact.setPhone("  ");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        ErrorScreen errorScreen = new ErrorScreen(driver);
        Assert.assertTrue(errorScreen.isAnyErrorDisplayed(10));
    }

    @Test
    public void addNewContactNegativeTest_phoneLessThan10Digits() {
        Contact contact = ContactFactory.positiveContact();
        contact.setPhone("123456789");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        ErrorScreen errorScreen = new ErrorScreen(driver);
        Assert.assertTrue(errorScreen.isAnyErrorDisplayed(10));
    }

    @Test
    public void addNewContactNegativeTest_phoneMoreThan15Digits() {
        Contact contact = ContactFactory.positiveContact();
        contact.setPhone("1234567890123456");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        ErrorScreen errorScreen = new ErrorScreen(driver);
        Assert.assertTrue(errorScreen.isAnyErrorDisplayed(10));
    }

    @Test
    public void addNewContactNegativeTest_phoneWithSpecialCharacters() {
        Contact contact = ContactFactory.positiveContact();
        contact.setPhone("123@#45!99");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        ErrorScreen errorScreen = new ErrorScreen(driver);
        Assert.assertTrue(errorScreen.isAnyErrorDisplayed(10));
    }

    @Test
    public void addNewContactNegativeTest_phoneWithLetters() {
        Contact contact = ContactFactory.positiveContact();
        contact.setPhone("123ABC456qr");
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        ErrorScreen errorScreen = new ErrorScreen(driver);
        Assert.assertTrue(errorScreen.isAnyErrorDisplayed(10));
    }

    @Test  //failed
    public void addNewContactNegativeTest_phoneDuplicate() {
        Contact firstContact = ContactFactory.positiveContact();
        firstContact.setPhone("1234567890");
        addNewContactScreen.typeContact(firstContact);
        addNewContactScreen.clickBtnCreateContact();
        Assert.assertTrue(contactListScreen.validatePopUpMessage(
                "Contact was added!", 10));
        contactListScreen.clickBtnAdd();
        AddNewContactScreen addNewContactScreen2 = new AddNewContactScreen(driver);
        Contact secondContact = ContactFactory.positiveContact();
        secondContact.setPhone("1234567890");
        addNewContactScreen2.typeContact(secondContact);
        addNewContactScreen2.clickBtnCreateContact();
        ErrorScreen errorScreen = new ErrorScreen(driver);
        Assert.assertTrue(errorScreen.isAnyErrorDisplayed(10));
    }

    @Test  //failed
    public void addNewContactNegativeTest_descriptionTooLong256Chars() {
        Contact contact = ContactFactory.positiveContact();
        String longDescription = "A".repeat(256);
        contact.setDescription(longDescription);
        addNewContactScreen.typeContact(contact);
        addNewContactScreen.clickBtnCreateContact();
        ErrorScreen errorScreen = new ErrorScreen(driver);
        Assert.assertTrue(errorScreen.isAnyErrorDisplayed(10));
    }


}
