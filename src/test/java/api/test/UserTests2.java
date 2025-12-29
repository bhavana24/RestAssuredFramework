package api.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;import static org.hamcrest.Matchers.equalTo;

import com.github.javafaker.Faker;

import api.endpoints.UserEndPoint;
import api.endpoints.UserEndPoint2;
import api.payload.User;
import io.restassured.response.Response;

public class UserTests2 {
	
	Faker fake;
	User userpayload;
	
	@BeforeClass
	public void setUp()
	{
		fake= new Faker();
		userpayload= new User();
		
		userpayload.setId(fake.idNumber().hashCode());
		userpayload.setUsername(fake.name().username());
		userpayload.setFirstName(fake.name().firstName());
		userpayload.setLastName(fake.name().lastName());
		userpayload.setEmail(fake.internet().safeEmailAddress());
		userpayload.setPassword(fake.internet().password());
		userpayload.setPhoneNumber(fake.phoneNumber().cellPhone());
		
		
		
	}

	@Test(priority=1)
	public void testPostUser()
	{
		Response response=UserEndPoint2.createUser(userpayload);
		response.then().log().all();
	//Assert.assertEquals(response.getStatusCode(),201);
		
	}
	
	@Test(priority=2)
	public void testGetUser()
	{
		Response response=UserEndPoint2.getUser(this.userpayload.getUsername());
		response.then().log().all();
		response.statusCode();	
	}
	
	//@Test(priority=3)
	public void testPutUser()
	
	{
		//updating data
		userpayload.setUsername(fake.name().username());
		userpayload.setFirstName(fake.name().firstName());
		
		Response response=UserEndPoint2.updateUser(userpayload, this.userpayload.getUsername());
		response.then().log().all();
		response.statusCode();	
		
		//after update verifying using get
		
		Response response2=UserEndPoint2.getUser(this.userpayload.getUsername());
		response2.then().log().all();
		response2.statusCode();
		
		
	}
	
	//@Test(priority=4)
	public void testDeleteUser()
	{
		
		
		Response response =UserEndPoint2.deletetUser(this.userpayload.getUsername());
		response.then().log().all();
		response.statusCode();	
	}
}
