package webDriverMethods;

import java.util.Set;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToSetSizeOfTheWIndow {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://www.facebook.com/signup");
		Set<String> allWindows = driver.getWindowHandles();
		for (String wid : allWindows) {
			String widURL = driver.switchTo().window(wid).getCurrentUrl();
			System.out.println(widURL);
			if (widURL.equals("https://www.facebook.com/")) {

			} else if (widURL.equals("https://www.facebook.com/signup")) {
				int childWidHeight = driver.manage().window().getSize().getHeight();
				System.out.println("Child Window Height" + childWidHeight);
				int childWidWidth = driver.manage().window().getSize().getWidth();
				System.out.println("Child Window width" + childWidWidth);
				int childWidXAxis = driver.manage().window().getPosition().getX();
				System.out.println("Child Window XAxis" + childWidXAxis);
				int childWidYAxis = driver.manage().window().getPosition().getY();
				System.out.println("Child Window YAxis" + childWidYAxis);
 
				org.openqa.selenium.Dimension defindSize = new org.openqa.selenium.Dimension(400, 600);
				driver.manage().window().setSize(defindSize);
				Point definedPosition = new Point(100, 150);
				driver.manage().window().setPosition(definedPosition);
				Thread.sleep(1000);
			}
		}
		driver.manage().window().minimize();
		driver.quit();

	}

}
