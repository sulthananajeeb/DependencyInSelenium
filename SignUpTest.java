package Day44;

import org.testng.annotations.Test;

public class SignUpTest {
	@Test(priority = 1, groups = { "regression" })
	void signUpFacebook() {
		System.out.println(" signUp by facebook");
	}

	@Test(priority = 2, groups = { "regression" })
	void signUpEmail() {
		System.out.println("signUp by Email");
	}

	@Test(priority = 3, groups = { "regression" })
	void signUpTwitter() {
		System.out.println("signUp twitter");

	}

}
