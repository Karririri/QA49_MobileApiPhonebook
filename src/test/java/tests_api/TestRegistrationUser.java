package tests_api;

import io.restassured.http.Header;
import io.restassured.response.Response;
import manager.AuthenticationController;
import models.ErrorMessageDto;
import models.User;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import utils.UserFactory;

import java.time.LocalDate;

public class TestRegistrationUser extends AuthenticationController {

    SoftAssert softAssert = new SoftAssert();

    @Test
    public void registration_PositiveTest(){
        User user = UserFactory.positiveUser();
        Response response = requestRegLogin(user, REGISTRATION);
        System.out.println(response.getStatusLine());
        System.out.println(response.getStatusCode());
        System.out.println(response.body().print());
        softAssert.assertEquals(response.getStatusCode(), 200);
        softAssert.assertTrue(response.getStatusLine().contains("OK"));
        softAssert.assertTrue(response.body().print().contains("token"));
        softAssert.assertAll();
    }

    @Test
    public void registration_passwordMinBorder_PositiveTest() {
        User user = UserFactory.positiveUser();
        user.setPassword("Abcdef1@");
        Response response = requestRegLogin(user, REGISTRATION);
        System.out.println(response.getStatusLine());
        System.out.println(response.getStatusCode());
        System.out.println(response.body().print());
        softAssert.assertEquals(response.getStatusCode(), 200);
        softAssert.assertTrue(response.getStatusLine().contains("OK"));
        softAssert.assertTrue(response.body().print().contains("token"));
        softAssert.assertAll();
    }

    @Test
    public void registration_passwordMaxBorder_PositiveTest() {
        User user = UserFactory.positiveUser();
        user.setPassword("Abcdef12345@!");
        Response response = requestRegLogin(user, REGISTRATION);
        System.out.println(response.getStatusLine());
        System.out.println(response.getStatusCode());
        System.out.println(response.body().print());
        softAssert.assertEquals(response.getStatusCode(), 200);
        softAssert.assertTrue(response.getStatusLine().contains("OK"));
        softAssert.assertTrue(response.body().print().contains("token"));
        softAssert.assertAll();
    }

    @Test
    public void registration_emailMissingAt_NegativeTest() {
        User user = UserFactory.positiveUser();
        user.setUsername("ivanov33gmail.com");
        Response response = requestRegLogin(user, REGISTRATION);
        ErrorMessageDto errorMessageDto = response.body().as(ErrorMessageDto.class);
        softAssert.assertEquals(response.getStatusCode(), 400);
        softAssert.assertTrue(response.getStatusLine().contains("Bad Request"));
        softAssert.assertTrue(errorMessageDto.getMessage().toString()
                .contains("must be a well-formed email address"));
        softAssert.assertAll();
    }

    @Test
    public void registration_emailTwoAts_NegativeTest() {
        User user = UserFactory.positiveUser();
        user.setUsername("ivanov22@@gmail.com");
        Response response = requestRegLogin(user, REGISTRATION);
        ErrorMessageDto errorMessageDto = response.body().as(ErrorMessageDto.class);
        softAssert.assertEquals(response.getStatusCode(), 400);
        softAssert.assertTrue(response.getStatusLine().contains("Bad Request"));
        softAssert.assertTrue(errorMessageDto.getMessage().toString()
                .contains("must be a well-formed email address"));
        softAssert.assertAll();
    }

    @Test
    public void registration_emailNoCharBeforeAt_NegativeTest() {
        User user = UserFactory.positiveUser();
        user.setUsername("@gmail.com");
        Response response = requestRegLogin(user, REGISTRATION);
        ErrorMessageDto errorMessageDto = response.body().as(ErrorMessageDto.class);
        softAssert.assertEquals(response.getStatusCode(), 400);
        softAssert.assertTrue(response.getStatusLine().contains("Bad Request"));
        softAssert.assertTrue(errorMessageDto.getMessage().toString()
                .contains("must be a well-formed email address"));
        softAssert.assertAll();
    }

    @Test
    public void registration_emailNoCharAfterAt_NegativeTest() {
        User user = UserFactory.positiveUser();
        user.setUsername("ivanov@");
        Response response = requestRegLogin(user, REGISTRATION);
        ErrorMessageDto errorMessageDto = response.body().as(ErrorMessageDto.class);
        softAssert.assertEquals(response.getStatusCode(), 400);
        softAssert.assertTrue(response.getStatusLine().contains("Bad Request"));
        softAssert.assertTrue(errorMessageDto.getMessage().toString()
                .contains("must be a well-formed email address"));
        softAssert.assertAll();
    }

    @Test  //failed 409 but user wasn't registered
    public void registration_emailNonDot_NegativeTest() {
        User user = UserFactory.positiveUser();
        user.setUsername("ivanttt511@gmailcom");
        Response response = requestRegLogin(user, REGISTRATION);
        System.out.println(response.getStatusLine());
        System.out.println(response.getStatusCode());
        System.out.println(response.body().print());
        softAssert.assertEquals(response.getStatusCode(), 400);
        softAssert.assertTrue(response.getStatusLine().contains("Bad Request"));
        softAssert.assertAll();
    }

    @Test
    public void registration_emailWithSpaces_NegativeTest() {
        User user = UserFactory.positiveUser();
        user.setUsername("ivanov55 @gmail.com");
        Response response = requestRegLogin(user, REGISTRATION);
        ErrorMessageDto errorMessageDto = response.body().as(ErrorMessageDto.class);
        softAssert.assertEquals(response.getStatusCode(), 400);
        softAssert.assertTrue(response.getStatusLine().contains("Bad Request"));
        softAssert.assertTrue(errorMessageDto.getMessage().toString()
                .contains("must be a well-formed email address"));
        softAssert.assertAll();
    }

    @Test
    public void registration_emailNull_NegativeTest() {
        User user = UserFactory.positiveUser();
        user.setUsername(null);
        Response response = requestRegLogin(user, REGISTRATION);
        System.out.println(response.getStatusLine());
        System.out.println(response.getStatusCode());
        System.out.println(response.body().print());
        softAssert.assertEquals(response.getStatusCode(), 400);
        softAssert.assertTrue(response.getStatusLine().contains("Bad Request"));
        ErrorMessageDto errorMessageDto = response.body().as(ErrorMessageDto.class);
        System.out.println(errorMessageDto.getTimestamp());
        softAssert.assertTrue(errorMessageDto.getTimestamp().contains(LocalDate.now().toString()));
        softAssert.assertAll();
    }

    @Test
    public void registration_emailBlank_NegativeTest() {
        User user = UserFactory.positiveUser();
        user.setUsername("   ");
        Response response = requestRegLogin(user, REGISTRATION);
        System.out.println(response.getStatusLine());
        System.out.println(response.getStatusCode());
        System.out.println(response.body().print());
        softAssert.assertEquals(response.getStatusCode(), 400);
        softAssert.assertTrue(response.getStatusLine().contains("Bad Request"));
        softAssert.assertAll();
    }

    @Test
    public void registration_emailEmpty_NegativeTest() {
        User user = UserFactory.positiveUser();
        user.setUsername("");
        Response response = requestRegLogin(user, REGISTRATION);
        System.out.println(response.getStatusLine());
        System.out.println(response.getStatusCode());
        System.out.println(response.body().print());
        softAssert.assertEquals(response.getStatusCode(), 400);
        softAssert.assertTrue(response.getStatusLine().contains("Bad Request"));
        softAssert.assertAll();
    }

    @Test
    public void registration_emailTooLong_NegativeTest() {
        User user = UserFactory.positiveUser();
        user.setUsername("i".repeat(270) + "@gmail.com");
        Response response = requestRegLogin(user, REGISTRATION);
        System.out.println(response.body().asString());
        softAssert.assertEquals(response.getStatusCode(), 400);
        softAssert.assertTrue(response.getStatusLine().contains("Bad Request"));
        softAssert.assertAll();
    }

    @Test  // failed 200
    public void registration_emailNonEnglishLetters_NegativeTest() {
        User user = UserFactory.positiveUser();
        user.setUsername("пользователь33@gmail.com");
        Response response = requestRegLogin(user, REGISTRATION);
        System.out.println(response.body().asString());
        softAssert.assertEquals(response.getStatusCode(), 400);
        softAssert.assertTrue(response.getStatusLine().contains
                ("Bad Request"));
        softAssert.assertAll();
    }

    @Test
    public void registration_emailDuplicate_NegativeTest() {
        String timestamp = String.valueOf(System.currentTimeMillis());
        String duplicateEmail = "user" + timestamp + "@gmail.com";
        User firstUser = UserFactory.positiveUser();
        firstUser.setUsername(duplicateEmail);
        Response firstResponse = requestRegLogin(firstUser, REGISTRATION);
        softAssert.assertEquals(firstResponse.getStatusCode(), 200);
        User secondUser = UserFactory.positiveUser();
        secondUser.setUsername(duplicateEmail);
        Response secondResponse = requestRegLogin(secondUser, REGISTRATION);
        ErrorMessageDto errorMessageDto = secondResponse.body().as(ErrorMessageDto.class);
        softAssert.assertEquals(secondResponse.getStatusCode(), 409);
        softAssert.assertTrue(secondResponse.getStatusLine().contains("Conflict"));
        softAssert.assertTrue(errorMessageDto.getMessage().toString().contains("already exists"));
        softAssert.assertAll();
    }

    @Test
    public void registration_passwordNull_NegativeTest() {
        User user = UserFactory.positiveUser();
        user.setPassword(null);
        Response response = requestRegLogin(user, REGISTRATION);
        System.out.println(response.getStatusLine());
        System.out.println(response.getStatusCode());
        System.out.println(response.body().print());
        softAssert.assertEquals(response.getStatusCode(), 400);
        softAssert.assertTrue(response.getStatusLine().contains("Bad Request"));
        ErrorMessageDto errorMessageDto = response.body().as(ErrorMessageDto.class);
        System.out.println(errorMessageDto.getTimestamp());
        softAssert.assertTrue(errorMessageDto.getTimestamp().contains(LocalDate.now().toString()));
        softAssert.assertAll();
    }

    @Test
    public void registration_passwordEmpty_NegativeTest() {
        User user = UserFactory.positiveUser();
        user.setPassword("");
        Response response = requestRegLogin(user, REGISTRATION);
        System.out.println(response.getStatusLine());
        System.out.println(response.getStatusCode());
        System.out.println(response.body().print());
        softAssert.assertEquals(response.getStatusCode(), 400);
        softAssert.assertTrue(response.getStatusLine().contains("Bad Request"));
        softAssert.assertAll();
    }

    @Test
    public void registration_passwordBlank_NegativeTest() {
        User user = UserFactory.positiveUser();
        user.setPassword("   ");
        Response response = requestRegLogin(user, REGISTRATION);
        System.out.println(response.getStatusLine());
        System.out.println(response.getStatusCode());
        System.out.println(response.body().print());
        softAssert.assertEquals(response.getStatusCode(), 400);
        softAssert.assertTrue(response.getStatusLine().contains("Bad Request"));
        softAssert.assertAll();
    }

    @Test
    public void registration_passwordLessMinBorder_NegativeTest() {
        User user = UserFactory.positiveUser();
        user.setPassword("Abc123!"); //7 chars
        Response response = requestRegLogin(user, REGISTRATION);
        System.out.println(response.getStatusLine());
        System.out.println(response.getStatusCode());
        System.out.println(response.body().print());
        softAssert.assertEquals(response.getStatusCode(), 400);
        softAssert.assertTrue(response.getStatusLine().contains("Bad Request"));
        softAssert.assertAll();
    }

    @Test
    public void registration_passwordNonSpecialChar_NegativeTest() {
        User user = UserFactory.positiveUser();
        user.setPassword("Abc12345");
        Response response = requestRegLogin(user, REGISTRATION);
        System.out.println(response.getStatusLine());
        System.out.println(response.getStatusCode());
        System.out.println(response.body().print());
        softAssert.assertEquals(response.getStatusCode(), 400);
        softAssert.assertTrue(response.getStatusLine().contains("Bad Request"));
        softAssert.assertAll();
    }

    @Test
    public void registration_passwordNonEnglishLetters_NegativeTest() {
        User user = UserFactory.positiveUser();
        user.setPassword("АбвГд123!");
        Response response = requestRegLogin(user, REGISTRATION);
        System.out.println(response.getStatusLine());
        System.out.println(response.getStatusCode());
        System.out.println(response.body().print());
        softAssert.assertEquals(response.getStatusCode(), 400);
        softAssert.assertTrue(response.getStatusLine().contains("Bad Request"));
        softAssert.assertAll();
    }

    @Test
    public void registration_passwordNoUpperCase_NegativeTest() {
        User user = UserFactory.positiveUser();
        user.setPassword("abcdef12!");
        Response response = requestRegLogin(user, REGISTRATION);
        System.out.println(response.getStatusLine());
        System.out.println(response.getStatusCode());
        System.out.println(response.body().print());
        softAssert.assertEquals(response.getStatusCode(), 400);
        softAssert.assertTrue(response.getStatusLine().contains("Bad Request"));
        softAssert.assertAll();
    }

    @Test
    public void registration_passwordNoLowerCase_NegativeTest() {
        User user = UserFactory.positiveUser();
        user.setPassword("ABCDEF12!");
        Response response = requestRegLogin(user, REGISTRATION);
        System.out.println(response.getStatusLine());
        System.out.println(response.getStatusCode());
        System.out.println(response.body().print());
        softAssert.assertEquals(response.getStatusCode(), 400);
        softAssert.assertTrue(response.getStatusLine().contains("Bad Request"));
        softAssert.assertAll();
    }

    @Test
    public void registration_passwordNoNumber_NegativeTest() {
        User user = UserFactory.positiveUser();
        user.setPassword("Abcdefgh!");
        Response response = requestRegLogin(user, REGISTRATION);
        System.out.println(response.getStatusLine());
        System.out.println(response.getStatusCode());
        System.out.println(response.body().print());
        softAssert.assertEquals(response.getStatusCode(), 400);
        softAssert.assertTrue(response.getStatusLine().contains("Bad Request"));
        softAssert.assertAll();
    }

    @Test  //failed 200
    public void registration_passwordMoreMaxBorder_NegativeTest() {
        User user = UserFactory.positiveUser();
        user.setPassword("Abcdef123456!@#"); // 16 chars
        Response response = requestRegLogin(user, REGISTRATION);
        System.out.println(response.getStatusLine());
        System.out.println(response.getStatusCode());
        System.out.println(response.body().print());
        softAssert.assertEquals(response.getStatusCode(), 400);
        softAssert.assertTrue(response.getStatusLine().contains("Bad Request"));
        softAssert.assertAll();
    }
}
