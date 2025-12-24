package tests_mobile;

import manager.AuthenticationController;
import models.TokenDto;
import models.User;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import screens.AddNewContactScreen;
import screens.AuthenticationScreen;
import screens.BaseScreen;
import screens.ContactListScreen;
import utils.BaseApi;
import utils.android_utils.SwipeUtils;
import utils.enums.Direction;

public class TestsDeleteContact extends TestBase {
    AuthenticationScreen authenticationScreen;
    ContactListScreen contactListScreen;


    @BeforeMethod
    public void login() {
        User user = new User("krin22@gmail.com", "Password123!");
        TokenDto tokenDto = AuthenticationController.requestRegLogin(user, BaseApi.LOGIN)
                .as(TokenDto.class);
        authenticationScreen = new AuthenticationScreen(driver);
        authenticationScreen.typeAuthForm(user);
        authenticationScreen.clickBtnLogin();
        contactListScreen = new ContactListScreen(driver);
    }

    @Test
    public void deleteContactTest() {
        contactListScreen.deleteContactMiddle();
        //validate RestAssured
    }

    @Test
    public void deleteFirstContactTest() {
        contactListScreen.deleteFirstContact();
        //validate RestAssured
    }
}
