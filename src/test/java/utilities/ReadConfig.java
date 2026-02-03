package utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class ReadConfig {

	Properties pro;

	public ReadConfig() {

		try {
			String file1 = (System.getProperty("user.dir") + "/src/test/java/properties/configuration.properties");
			FileInputStream loginapp = new FileInputStream(file1);

			pro = new Properties();
			pro.load(loginapp);

		} catch (Exception e) {
			System.out.println("Exception is " + e.getMessage());

		}
	}

	public String getnewUseremail() {
		String newuserbusinessemail = pro.getProperty("newuserbusinessemail");
		return newuserbusinessemail;
	}

	public String getuserPassword() {
		String userPassword = pro.getProperty("userPassword");
		return userPassword;
	}
}
