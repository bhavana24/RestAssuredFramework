package api.endpoints;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.net.URI;
import java.util.ResourceBundle;

import api.payload.User;
import io.restassured.response.Response;
public class UserEndPoint2 {
	
	
	static ResourceBundle getUrlfromProp()
	{
		ResourceBundle rb=ResourceBundle.getBundle("routes");
		return rb;
	}
	
	public static Response createUser(User payload)
	
	{
		
		String post_url= getUrlfromProp().getString("post_url");
		Response response=given()
		.contentType("application/json")
		.accept("application/json")
		.body(payload)
		.when()
		.post(post_url);
		return response;
	}
	
	

	public static Response getUser(String userName)
	{
		String get_url=getUrlfromProp().getString("get_url");
		 
		Response response=given()
				.pathParam("username", userName)
		.when()
		.get(get_url);
		return response;
	}

	public static Response updateUser(User payload, String userName)
	{
		String put_url=getUrlfromProp().getString("put_url");
		
		Response response=given()
		.contentType("application/json")
		.accept("application/json")
		.pathParam("username",userName)
		.body(payload)
		.when()
		.put(put_url);
		return response;
	
}
	
	public static Response deletetUser(String userName)
	{
		String delete_url=getUrlfromProp().getString("delete_url");
		Response response=given()
				.pathParam("username", userName)
		.when()
		.delete(delete_url);
		return response;
	}
	
}
	
	
	
	
