package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage{
	
	public LoginPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	private final By username_field = By.id("user-name");
	private final By password_field = By.id("password");
	private final By loginButton = By.id("login-button");
	private final By errorMessage = By.cssSelector("[data-test='error']");
	
	public InventoryPage loginWithValidCredentials(String username, String password) {
		type(username_field, username);
		type(password_field, password);
		click(loginButton);
		return new InventoryPage(driver);
		
	}
	
	public void loginWithInvalidCredentials(String username, String password) {
        type(username_field, username);
        type(password_field, password);
        click(loginButton);
    }

    public String getErrorMessageText() {
        return getText(errorMessage);
    }

}
