package api.testCases;

import api.endpoints.UserEndPoints;
import api.payloads.User;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TestUserCases {

    User userPayloads;
    Faker faker;
    @BeforeClass
    public void setup(){

        faker = new Faker();
        userPayloads = new User();
        userPayloads.setEmail(faker.internet().safeEmailAddress());
        userPayloads.setFirstName(faker.name().firstName());
        userPayloads.setLastName(faker.name().lastName());
        userPayloads.setUsername(faker.name().username());
        userPayloads.setPassword(faker.internet().password(5,8));
        userPayloads.setPhone(faker.phoneNumber().phoneNumber());
        userPayloads.setId(faker.number().hashCode());

    }

    @Test(priority = 1)
    public void testPostUser(){

        Response response = UserEndPoints.createUser(this.userPayloads);
        response.then().log().all();
        Assert.assertEquals(response.statusCode(),200);

    }

    @Test(priority = 2)
    public void testGetUser(){
        Response response = UserEndPoints.readUser(this.userPayloads.getUsername());
        response.then().log().all();
        Assert.assertEquals(response.statusCode(),200);

    }

    @Test(priority = 3)
    public void testUpdateUser(){
        Response response = UserEndPoints.updateUser(this.userPayloads,this.userPayloads.getUsername());
        response.then().log().all();
        Assert.assertEquals(response.statusCode(),200);

        Response UpdatedResponse = UserEndPoints.readUser(this.userPayloads.getUsername());
        UpdatedResponse.then().log().all();
        Assert.assertEquals(UpdatedResponse.statusCode(),200);
    }

    @Test(priority = 4)
    public void testDeleteUser(){
        Response response = UserEndPoints.deleteUser(this.userPayloads.getUsername());
        response.then().log().all();
        Assert.assertEquals(response.statusCode(),200);
    }
}

