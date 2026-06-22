package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage extends BasePage {
	
	private final By PageTitle = By.className("title");

	public InventoryPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	public String GetTitleText() {
		return getText(PageTitle);
	}

}
