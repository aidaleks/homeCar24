package com.homeCar24.tests;

import com.homeCar24.core.Browser;
import com.homeCar24.core.DriverFactory;
import com.homeCar24.core.DriverManager;
import com.homeCar24.homePage.HomePage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import com.homeCar24.utils.Config;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.asserts.Assertion;

public class BaseTest {
	protected WebDriver driver;
	protected String baseUrl;
	protected String startUrl;
	protected HomePage homePage;
	protected Assertion assertion;

	@Parameters("browser")
	@BeforeMethod
	public void setUp(@Optional("CHROME") String browserName) {

		// 1. Resolve browser enum
		Browser browser = Browser.valueOf(browserName.toUpperCase());

		// 2. Create driver via centralized factory
		driver = DriverFactory.createDriver(browser);   // <-- CLASS FIELD
		DriverManager.setDriver(driver);


		// 3. Browser window settings
		if (Config.isWindowMaximize()) {
			driver.manage().window().maximize();
		}

		// 4. Timeouts
		driver.manage().timeouts().pageLoadTimeout(Config.getPageLoadTimeout());
		driver.manage().timeouts().implicitlyWait(Config.getImplicitWait());
		driver.manage().timeouts().scriptTimeout(Config.getScriptTimeout());

		// 5. Core initialization
		DriverManager.setDriver(driver);
		//Utility.setUtilityDriver();

		// 6. Base URL logic
		baseUrl = Config.getBaseUrl();
		startUrl = buildStartUrl(baseUrl);
		openBaseUrl();

		// 7. Page initialization
		homePage = new HomePage();
	}

	protected void openBaseUrl() {
		driver.get(startUrl);
	}

	private String buildStartUrl(String url) {
		if (!Config.isAuthEnabled()) {
			return url;
		}
		try {
			java.net.URI uri = java.net.URI.create(url);
			String userInfo = Config.getAuthUser() + ":" + Config.getAuthPassword();
			java.net.URI withAuth = new java.net.URI(
					uri.getScheme(),
					userInfo,
					uri.getHost(),
					uri.getPort(),
					uri.getPath(),
					uri.getQuery(),
					uri.getFragment()
			);
			return withAuth.toString();
		} catch (Exception e) {
			// Fallback simple replacement if URI building fails
			String prefix = url.startsWith("https://") ? "https://" : url.startsWith("http://") ? "http://" : "";
			if (!prefix.isEmpty()) {
				return url.replace(prefix, prefix + Config.getAuthUser() + ":" + Config.getAuthPassword() + "@");
			}
			return url;
		}
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		DriverManager.quitDriver();
	}
}


