package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UserEndPoints;
import api.payloads.User;
import api.utilities.DataProvider;
import io.restassured.response.Response;

public class DataDrivenTest {

	@Test(priority=1, dataProvider="Data", dataProviderClass= DataProvider.class)
	public void testPostUser(String userId, String username, String fn, String ln, String useremail, String pw, String phone) {
		
		User userPayload = new User();
		userPayload.setId(Integer.parseInt(userId));
		userPayload.setUsername(username);
		userPayload.setFirstName(fn);
		userPayload.setLastName(ln);
		userPayload.setEmail(useremail);
		userPayload.setPassword(pw);
		userPayload.setPhone(phone);
		
		Response response=UserEndPoints.createUser(userPayload);
		//response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
	}
}
