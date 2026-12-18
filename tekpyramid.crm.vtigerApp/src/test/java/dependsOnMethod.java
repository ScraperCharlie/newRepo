import org.testng.annotations.Test;

public class dependsOnMethod {

	@Test(dependsOnMethods  = "Register" )
	public void Login() {
		System.out.println("User Login");
	}

	@Test(dependsOnMethods  = "Login")
	public void Billing() {
		System.out.println("User Get Billing");
	}

	@Test
	public void Register() {
		System.out.println("User get Register");
	}

	@Test(dependsOnMethods  = "Login")
	public void Addtocart() {
		System.out.println("User Get Add to cart");
	}

	@Test(dependsOnMethods  = "Login")
	public void Logout() {
		System.out.println("User Logout");

	}

}
