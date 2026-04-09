package Day44;

import org.testng.annotations.Test;


public class LoginTest {
	@Test(priority = 1, groups = { "sanity" })
	void loginFacebook() {
		System.out.println(" Login by facebook");
	}

	@Test(priority = 2, groups = { "sanity" })
	void loginEmail() {
		System.out.println("Login by Email");
	}

	@Test(priority = 3, groups = { "sanity" })
	void loginTwitter() {
		System.out.println("Login twitter");

	}

}
/*
 * Sanity
 * Regression
 * Functional
 * 
 * 
 * Login by facebook -Sanity
 * Login by Email    -Sanity
 * Login by Twitter  -Sanity
 * 
 * SignUpByFacebook  -Regression
 * SignUpByEmail     -Regression
 * SignUpByTwitter   -Regression
 * 
 * PaymentInRupees -Sanity,Regression -Functional
 * PaymentInDollors -Sanity,Regression -Functional
 * 
 * */