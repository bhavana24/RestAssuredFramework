package api.endpoints;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import api.payload.User;
import io.restassured.response.Response;
public class UserEndPoint {
	
	
	public static Response createUser(User payload)
	{
		Response response=given()
		.contentType("application/json")
		.accept("application/json")
		.body(payload)
		.when()
		.post(Routes.post_url);
		return response;
	}
	
	

	public static Response getUser(String userName)
	{
		Response response=given()
				.pathParam("username", userName)
		.when()
		.get(Routes.get_url);
		return response;
	}

	public static Response updateUser(User payload, String userName)
	{
		Response response=given()
		.contentType("application/json")
		.accept("application/json")
		.pathParam("username",userName)
		.body(payload)
		.when()
		.put(Routes.put_url);
		return response;
	
}
	
	public static Response deletetUser(String userName)
	{
		Response response=given()
				.pathParam("username", userName)
		.when()
		.delete(Routes.delete_url);
		return response;
	}
	
}
	
	
	
	
