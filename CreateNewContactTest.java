package contacts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CreateNewContactTest {
	public static void main(String[] args) throws InterruptedException {
//		Open Browser 
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

//		Login
		driver.get("http://localhost:8888/");

		WebElement username = driver.findElement(By.name("user_name"));
		username.sendKeys("admin");
		WebElement password = driver.findElement(By.name("user_password"));
		password.sendKeys("manager");

		driver.findElement(By.id("submitButton")).click();
		Thread.sleep(3000);
//      Move to Contacts		
		driver.findElement(By.linkText("Contacts")).click();
//		click on add contacts button

		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
		WebElement leadSource = driver.findElement(By.name("leadsource"));
		leadSource.click();

		WebElement leadSourceValue = driver.findElement(By.xpath("//option[@value='Self Generated']"));
		leadSourceValue.click();
		
		WebElement firstNameField = driver.findElement(By.name("firstname"));
		String firstName = "Nick";
		firstNameField.sendKeys(firstName);
		Thread.sleep(2000);

		driver.findElement(By.name("lastname")).sendKeys("Mishra");

		Thread.sleep(3000);
		WebElement titleField = driver.findElement(By.id("title"));
		String title = "Government";
		titleField.sendKeys(title);
		
		WebElement departmentField = driver.findElement(By.id("department"));
		String department = "Health Care";
		departmentField.sendKeys(department);

		Thread.sleep(3000);
//		Save
		driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();

//		Verification
		
		String actFN = driver.findElement(By.id("dtlview_First Name")).getText();
		if(actFN.equals(firstName))
			System.out.println("First name is correct");
		else
			System.out.println("First name not correct");

		String actDept = driver.findElement(By.id("dtlview_Department")).getText();
		if (actDept.equals(department))
			System.out.println("Department uploaded correctly");
		else
			System.out.println("LeadSource Not uploaded correctly");

		String actTitle = driver.findElement(By.id("dtlview_Title")).getText();
		if (actTitle.equals(title))
			System.out.println("Title uploaded correctly");
		else
			System.out.println("Title not uploaded correctly");
		
WebElement profilePic = driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));
		
		Actions act = new Actions(driver);
		act.moveToElement(profilePic).build().perform();
		
		Thread.sleep(2000);
		driver.findElement(By.linkText("Sign Out")).click();
		
		Thread.sleep(3000);
		driver.quit();

	}
}