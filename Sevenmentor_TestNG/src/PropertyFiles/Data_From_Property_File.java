package PropertyFiles;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Data_From_Property_File {

	public static void main(String[] args) throws IOException {
		Properties prop=new Properties();
		FileInputStream file=new FileInputStream("C:\\Users\\HP\\eclipse-workspace\\Sevenmentor_TestNG\\src\\PropertyFiles\\PropertyFile.properties");
		prop.load(file);
		
		System.out.println("URL is "+prop.getProperty("URL")); //URL is key taken from properties file
		System.out.println("Mobile No is"+prop.getProperty("Mob")); //Mob is key taken from properties file
		
	}

}
