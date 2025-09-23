package NewTest.Pintrest;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AppTest extends TestData {

	WebDriver driver = new ChromeDriver();
	String URL = "https://www.pinterest.com/";

	@BeforeTest
	public void mysetup() {
		driver.get(URL);

		driver.manage().window().maximize();

	}

	@Test(priority = 1, enabled = false)
	public void Language() {

		@SuppressWarnings("deprecation")
		String ActualLanguage = driver.findElement(By.tagName("html")).getAttribute("lang");
		Assert.assertEquals(ActualLanguage, ExpectedLanguage);

	}
	
	
	@Test(priority = 2, enabled = false)
	public void sign_up() throws InterruptedException {

		Thread.sleep(2000);
		driver.findElement(By.cssSelector(".X8m.tg7.fxm.wm0")).click();
		Thread.sleep(4000);
		int randomIndex = rand.nextInt(5);

		String RandomFirstName = firstname[randomIndex];

		String randomLastName = lastname[randomIndex];

		// ممكن نستخدم {valid email} بالطريقه العاديه نفس التيست تبع الباسوود

		WebElement Email = driver.findElement(By.id("email"));

		String randomemail = RandomFirstName + randomLastName + "@gmail.com";
		Email.sendKeys(randomemail);

		WebElement password = driver.findElement(By.id("password"));
		password.sendKeys("P@ssw0rd123");

		WebElement Date = driver.findElement(By.id("birthdate"));
		Date.sendKeys("9142001");

		WebElement Continue_btn = driver.findElement(By.cssSelector(".B1n.tg7.fxm.xl9.stq"));
		Continue_btn.click();

	}


	@Test(priority = 3, enabled = true)
	public void Login() throws InterruptedException {

		Thread.sleep(10000);
		WebElement Email = driver.findElement(By.id("email"));
		Email.sendKeys("test@example.com");

		WebElement Password = driver.findElement(By.id("password"));
		Password.sendKeys("Test@1234");
		Thread.sleep(1000);
		WebElement Btn1 = driver.findElement(By.cssSelector(".B1n.tg7.fxm.xl9.stq"));
		Btn1.click();

	}

	@Test(priority = 4, enabled = false)
	public void Invalid_Login() throws InterruptedException {

		Thread.sleep(10000);
		WebElement Email = driver.findElement(By.id("email"));
		Email.sendKeys("test@example.com");

		WebElement Password = driver.findElement(By.id("password"));
		Password.sendKeys("Test@1234");
		Thread.sleep(1000);
		WebElement Btn1 = driver.findElement(By.cssSelector(".B1n.tg7.fxm.xl9.stq"));
		Btn1.click();

	}

	@Test(priority = 5, enabled = false)
	public void Search() throws InterruptedException {
		Thread.sleep(40000);

		WebElement Search_Box = driver.findElement(By.cssSelector(".hjq.ujU.zI7"));
		Search_Box.click();
		Thread.sleep(2000);

		WebElement Popular_items = driver.findElement(By.cssSelector(".hs0.kzZ.un8.b23.JrK"));

		List<WebElement> list = Popular_items.findElements(By.tagName("div"));

		int index = rand.nextInt(list.size());

		WebElement Random_item = list.get(index);
		Random_item.click();

	}

	@Test(priority = 6, enabled = false)
	public void Home_Bage() throws InterruptedException {
		Thread.sleep(30000);
		WebElement Rand_Item_From_Homebage = driver.findElement(By.cssSelector(".vbI.XiG"));

		List<WebElement> list = Rand_Item_From_Homebage.findElements(By.tagName("div"));

		int index = rand.nextInt(list.size());

		WebElement Random_item = list.get(index);
		Random_item.click();
		Thread.sleep(10000);
		WebElement Save_btn = driver.findElement(By.cssSelector(".B1n.tg7.fxm.wm0"));
		Save_btn.click();
		Thread.sleep(2000);
		WebElement Like_btn = driver.findElement(By.xpath("//*[@data-test-id='react-button']"));
		Like_btn.click();

	}

	@Test(priority = 7, enabled = false)
	public void Edite() throws InterruptedException {

		Thread.sleep(30000);
		WebElement AccountOptions = driver.findElement(By.cssSelector(".SPw.hrh.uPZ"));
		AccountOptions.click();

		WebElement Account = driver.findElement(By.cssSelector(".DUt.J8R.Jea.KS5.zI7"));
		Account.click();

		Thread.sleep(2000);
		WebElement Posts = driver.findElement(By.id("_pins-profile-tab"));
		Posts.click();

		Thread.sleep(1000);

		WebElement Viwe_account = driver.findElement(By.cssSelector(".X8m.tg7.fxm.xl9.stq"));
		Viwe_account.click();

	}

	@Test(priority = 8, enabled = false)
	public void Explore() throws InterruptedException {
		Thread.sleep(10000);
		WebElement Explore_btn = driver.findElement(By.cssSelector(".Eqh.fev.i1W.zI7"));
		Explore_btn.click();

		Thread.sleep(3000);
		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("window.scrollTo(0,600)");

		Thread.sleep(5000);

		WebElement Design_Btn = driver.findElement(By.linkText("Design"));
		Design_Btn.click();

	}

	@Test(priority = 9, enabled = false)
	public void Like() throws InterruptedException {
		Thread.sleep(30000);
		WebElement Rand_Item_From_Homebage = driver.findElement(By.cssSelector(".vbI.XiG"));

		List<WebElement> list = Rand_Item_From_Homebage.findElements(By.tagName("div"));

		int index = rand.nextInt(list.size());

		WebElement Random_item = list.get(index);
		Random_item.click();
		Thread.sleep(10000);
		WebElement Like_btn = driver.findElement(By.xpath("//*[@data-test-id='react-button']"));
		Like_btn.click();

	}

	
	
	
	@Test (priority = 10 , enabled = true)
	public void logout () throws InterruptedException {
		
		
		Thread.sleep(30000);
		WebElement AccountOptions = driver.findElement(By.cssSelector(".SPw.hrh.uPZ"));
		AccountOptions.click();
		
		
		WebElement Logout_btn = driver.findElement(By.xpath("//*[@data-test-id='header-menu-options-logout']"));
		 Logout_btn.click();
		
		
		
		
		
		
	}
	
	
}
