package DataprovidePackage;

import org.testng.annotations.DataProvider;

public class Data_Provider {
	@DataProvider(name="Check_out_data")
	public Object[][] Checkout_data(){
		return new Object[][] {
			  {"standard_user", "secret_sauce", "Sauce Labs Backpack","Sriram", "Ch", "500001"},

			        {"standard_user", "secret_sauce", "Sauce Labs Bike Light","Vimal", "P", "500002"}
		};
	}
}
