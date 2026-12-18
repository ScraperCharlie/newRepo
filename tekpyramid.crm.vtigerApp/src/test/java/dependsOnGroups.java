import org.testng.annotations.Test;

public class dependsOnGroups {
	@Test(groups = "Setup")
	public void openApp() {
		System.out.println("Registration SuccessFull");
	}

	@Test(groups = "Smoke", dependsOnGroups = "Setup")

	public void register() {
		System.out.println("Registration SuccessFull");
	}

	@Test(groups = "Smoke")
	public void Login() {
		System.out.println("Login Success Full");
	}

	@Test(groups = "Smoke")
	public void addToCart() {
		System.out.println("Product Added");
	}

	@Test(groups = "Smoke")
	public void payment() {
		System.out.println("Payment Done");
	}

}
