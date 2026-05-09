package videopkg;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class readPropertiesData {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		Properties prop=new Properties();
		FileInputStream inputs=new FileInputStream("C:\\Users\\DELL\\eclipse-workspace-selenium-webdriver\\video\\src\\test\\resources\\properties\\data.properties");
		prop.load(inputs);
		String bro=prop.getProperty("browser");
		System.out.print(bro);
		String url=prop.getProperty("url");
		System.out.print(url);
		FileOutputStream outputs=new FileOutputStream("C:\\Users\\DELL\\eclipse-workspace-selenium-webdriver\\video\\src\\test\\resources\\properties\\data.properties");
		prop.setProperty("browser", "https://amazon.com");
		
		prop.store(outputs, "this is output age data send from readPropertiesData.java");
		
		
	}
}
