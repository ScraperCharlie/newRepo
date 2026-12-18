import org.testng.annotations.Test;

public class priority {

	@Test(priority = 1)
	public void Login() {
		System.out.println("User Login");
	}

	@Test(priority = 3)
	public void Billing() {
		System.out.println("User Get Billing");
	}

	@Test(priority = 0)
	public void Register() {
		System.out.println("User get Register");
	}

	@Test(priority = 2)
	public void Addtocart() {
		System.out.println("User Get Add to cart");
	}

	@Test(priority = 4)
	public void Logout() {
		System.out.println("User Logout");
	}
}
