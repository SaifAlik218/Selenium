package webDriverMethods;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class CaptureTheSizeAndPositionOfTheWindow {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");//parent url
		//Below line of code is creating a new empty window
		driver.switchTo().newWindow(WindowType.WINDOW);
		//below line of code is trigger sub url of FB
		driver.get("https://www.facebook.com/signup");//child url
		//traversing both the window id
		Set<String> allWindows = driver.getWindowHandles();
		for(String wid:allWindows)
		{
			//capturing the 
			String widURL = driver.switchTo().window(wid).getCurrentUrl();
			System.out.println(widURL);
			if(widURL.equals("https://www.facebook.com/"))
			{
				
			}
			//as per procedure we can only capture the height and width of child window
			else if(widURL.equals("https://www.facebook.com/signup"))
			{
				int childWidheight = driver.manage().window().getSize().getHeight();
				System.out.println("Child Window Height"+childWidheight);
				int childWidWidth = driver.manage().window().getSize().getWidth();
				System.out.println("Child Window width"+childWidWidth);
				int childWidXAxis = driver.manage().window().getPosition().getX();
				System.out.println("Child Window XAxis"+childWidXAxis);
				int childWidYAxis = driver.manage().window().getPosition().getY();
				System.out.println("Child Window YAxis"+childWidYAxis);
				driver.close();
			}
		}
		driver.manage().window().minimize();
		driver.quit();

	}

}
