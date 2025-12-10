package tests_mobile;

import models.User;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import screens.AuthenticationScreen;
import screens.ContactListScreen;
import screens.ErrorScreen;
import screens.SplashScreen;

import static utils.UserFactory.*;

public class TestsRegistration extends TestBase{
    AuthenticationScreen authenticationScreen;

    @BeforeMethod
    public void goToAuthScreen(){
        //new SplashScreen(driver);
        authenticationScreen = new AuthenticationScreen(driver);
    }

    @Test
    public void testRegistrationPositive(){
        User user = positiveUser();
        authenticationScreen.typeAuthForm(user);
        authenticationScreen.clickBtnRegistration();
        Assert.assertTrue(new ContactListScreen(driver)
                .validateContactListScreenOpenAfterRegistration("No Contacts. Add One more!", 10));
    }

    @Test
    public void testRegistrationPositive_minBorderPassword8Chars() {
        User user = positiveUser();
        user.setPassword("Abc123!x");
        authenticationScreen.typeAuthForm(user);
        authenticationScreen.clickBtnRegistration();
        Assert.assertTrue(new ContactListScreen(driver)
                .validateContactListScreenOpenAfterRegistration("No Contacts. Add One more!", 10));
    }

    @Test
    public void testRegistrationPositive_minBorderPassword15Chars() {
        User user = positiveUser();
        user.setPassword("Abc123!Abc123!x");
        authenticationScreen.typeAuthForm(user);
        authenticationScreen.clickBtnRegistration();
        Assert.assertTrue(new ContactListScreen(driver)
                .validateContactListScreenOpenAfterRegistration("No Contacts. Add One more!", 10));
    }

    @Test //not trimming space in email (beginning and end)
    public void testRegistrationPositive_trimEmail(){
        User user = positiveUser();
        user.setUsername(" krin22@gmail.com ");
        authenticationScreen.typeAuthForm(user);
        authenticationScreen.clickBtnRegistration();
        Assert.assertTrue(new ContactListScreen(driver)
                .validateContactListScreenOpenAfterRegistration("No Contacts. Add One more!", 10));
    }

    @Test
    public void testRegistrationNegative_emptyEmail(){
        User user = positiveUser();
        user.setUsername("");
        authenticationScreen.typeAuthForm(user);
        authenticationScreen.clickBtnRegistration();
        Assert.assertTrue(new ErrorScreen(driver)
                .validateErrorText("username=must not be blank", 10));
    }

    @Test  //app  crashes
    public void testRegistrationNegative_spacesInEmail(){
        User user = positiveUser();
        user.setUsername("  ");
        authenticationScreen.typeAuthForm(user);
        authenticationScreen.clickBtnRegistration();
        Assert.assertTrue(new ErrorScreen(driver)
                .validateErrorText("username=must not be blank", 10));
    }

    @Test
    public void testRegistrationNegative_noAtEmail(){
        User user = positiveUser();
        user.setUsername("krin22gmail.com");
        authenticationScreen.typeAuthForm(user);
        authenticationScreen.clickBtnRegistration();
        Assert.assertTrue(new ErrorScreen(driver)
                .isAnyErrorDisplayed(10));
    }

    @Test
    public void testRegistrationNegative_noDomainEmail(){
        User user = positiveUser();
        user.setUsername("krin22@");
        authenticationScreen.typeAuthForm(user);
        authenticationScreen.clickBtnRegistration();
        Assert.assertTrue(new ErrorScreen(driver)
                .isAnyErrorDisplayed(10));
    }

    @Test
    public void testRegistrationNegative_domainOnlyEmail(){
        User user = positiveUser();
        user.setUsername("@gmail.com");
        authenticationScreen.typeAuthForm(user);
        authenticationScreen.clickBtnRegistration();
        Assert.assertTrue(new ErrorScreen(driver)
                .isAnyErrorDisplayed(10));
    }

    @Test
    public void testRegistrationNegative_2AtsEmail(){
        User user = positiveUser();
        user.setUsername("krin22@@gmail.com");
        authenticationScreen.typeAuthForm(user);
        authenticationScreen.clickBtnRegistration();
        Assert.assertTrue(new ErrorScreen(driver)
                .isAnyErrorDisplayed(10));
    }

    @Test  //failed. user registered
    public void testRegistrationNegative_noDotInEmail(){
        User user = positiveUser();
        user.setUsername("krin22@gmailcom");
        authenticationScreen.typeAuthForm(user);
        authenticationScreen.clickBtnRegistration();
        Assert.assertTrue(new ErrorScreen(driver)
                .isAnyErrorDisplayed(10));
    }

    @Test
    public void testRegistrationNegative_tooLongEmail255Symbols() {
        User user = positiveUser();
        String localPart = "a12".repeat(81);
        String longEmail = localPart + "@gmail.com";
        user.setUsername(longEmail);
        authenticationScreen.typeAuthForm(user);
        authenticationScreen.clickBtnRegistration();
        Assert.assertTrue(new ErrorScreen(driver)
                .isAnyErrorDisplayed(10));
    }

    @Test  //failed
    public void testRegistrationNegative_nonEngLettersEmail(){
        User user = positiveUser();
        user.setUsername("пользователь@gmailcom");
        authenticationScreen.typeAuthForm(user);
        authenticationScreen.clickBtnRegistration();
        Assert.assertTrue(new ErrorScreen(driver)
                .isAnyErrorDisplayed(10));
    }

    @Test
    public void testRegistrationNegative_noSpecialSymbolPassword() {
        User user = positiveUser();
        user.setPassword("Password123");
        authenticationScreen.typeAuthForm(user);
        authenticationScreen.clickBtnRegistration();
        Assert.assertTrue(new ErrorScreen(driver)
                .isAnyErrorDisplayed(10));
    }

    @Test
    public void testRegistrationNegative_notAllowedSpecialSymbolPassword() {
        User user = positiveUser();
        user.setPassword("Password123%");
        authenticationScreen.typeAuthForm(user);
        authenticationScreen.clickBtnRegistration();
        Assert.assertTrue(new ErrorScreen(driver)
                .isAnyErrorDisplayed(10));
    }

    @Test  //app crashes
    public void testRegistrationNegative_emptyPassword() {
        User user = positiveUser();
        user.setPassword("");
        authenticationScreen.typeAuthForm(user);
        authenticationScreen.clickBtnRegistration();
        Assert.assertTrue(new ErrorScreen(driver)
                .isAnyErrorDisplayed(10));
    }

    @Test  //app crashes
    public void testRegistrationNegative_spacesInPassword() {
        User user = positiveUser();
        user.setPassword("  ");
        authenticationScreen.typeAuthForm(user);
        authenticationScreen.clickBtnRegistration();
        Assert.assertTrue(new ErrorScreen(driver)
                .isAnyErrorDisplayed(10));
    }

    @Test
    public void testRegistrationNegative_nonEnglishLettersPassword() {
        User user = positiveUser();
        user.setPassword("Пароль123!");
        authenticationScreen.typeAuthForm(user);
        authenticationScreen.clickBtnRegistration();
        Assert.assertTrue(new ErrorScreen(driver)
                .isAnyErrorDisplayed(10));
    }

    @Test
    public void testRegistrationNegative_lowerCasePassword() {
        User user = positiveUser();
        user.setPassword("password123!");
        authenticationScreen.typeAuthForm(user);
        authenticationScreen.clickBtnRegistration();
        Assert.assertTrue(new ErrorScreen(driver)
                .isAnyErrorDisplayed(10));
    }

    @Test
    public void testRegistrationNegative_upperCasePassword() {
        User user = positiveUser();
        user.setPassword("PASSWORD123!");
        authenticationScreen.typeAuthForm(user);
        authenticationScreen.clickBtnRegistration();
        Assert.assertTrue(new ErrorScreen(driver)
                .isAnyErrorDisplayed(10));
    }

    @Test
    public void testRegistrationNegative_noNumberPassword() {
        User user = positiveUser();
        user.setPassword("Passwordaaa!");
        authenticationScreen.typeAuthForm(user);
        authenticationScreen.clickBtnRegistration();
        Assert.assertTrue(new ErrorScreen(driver)
                .isAnyErrorDisplayed(10));
    }

    @Test
    public void testRegistrationNegative_shortPassword7Chars() {
        User user = positiveUser();
        user.setPassword("Abc123!");
        authenticationScreen.typeAuthForm(user);
        authenticationScreen.clickBtnRegistration();
        Assert.assertTrue(new ErrorScreen(driver)
                .isAnyErrorDisplayed(10));
    }

    @Test //failed
    public void testRegistrationNegative_shortPassword16Chars() {
        User user = positiveUser();
        user.setPassword("Abc123!Abc123!xy");
        authenticationScreen.typeAuthForm(user);
        authenticationScreen.clickBtnRegistration();
        Assert.assertTrue(new ErrorScreen(driver)
                .isAnyErrorDisplayed(10));
    }
}
