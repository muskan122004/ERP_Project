package ERP;

import Base.MobileBase;
import Base.WebBase;
import Utilities.ExcelUtility;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.windows.WindowsDriver;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.openqa.selenium.*;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.*;
import java.time.Duration;
import static io.restassured.RestAssured.*;

public class WebERPFlow {
    String searchForInvoice;
    String invoiceId;
    
    WebBase chromeWeb = new WebBase();
    
    

    @Test(priority = 1)
    public void runWebFlow() throws Exception {
        String BASE_URL = "http://49.249.28.218:8098";
        String sheetName = "Sheet1";

        ExcelUtility eUtil = new ExcelUtility();
        String VENDOR_EMAIL = eUtil.getCellData(sheetName, 1, 3);
        String VENDOR_PHONE = eUtil.getCellData(sheetName, 1, 4);
        String VENDOR_CATEGORY = eUtil.getCellData(sheetName, 1, 5);

        WebDriver driver = chromeWeb.getChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("http://49.249.28.218:8097/");
        driver.findElement(By.id("username")).sendKeys("rmgyantra");
        driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
        driver.findElement(By.xpath("//button[text()='Login']")).click();

        // full code for Vendor, Product, Campaign, Quote, Sales Order, Invoice
        // 👉 (You’ll keep your existing logic here; just make sure to call WebBase.getChromeDriver() instead of new ChromeDriver())

        
        
System.out.println("*************** ADD VENDOR *****************");
		
		driver.findElement(By.xpath("//a[text()='Vendors']")).click();
		
		driver.findElement(By.xpath("//button/span[contains(text(),'Add New Vendor')]")).click();
		
		 Random random = new Random();
	        
	     // Generate a random number between 10000 and 99999
	     int randomNumber = 10000 + random.nextInt(90000);
	     
	     String VENDOR_NAME = "FFE668"+randomNumber;
		
		
		driver.findElement(By.xpath("(//label[text()='Name']/following-sibling::input)[2]")).sendKeys(VENDOR_NAME);
		
		driver.findElement(By.xpath("(//label[text()='Email']/following-sibling::input)[2]")).sendKeys(VENDOR_EMAIL);
		
		driver.findElement(By.xpath("(//label[text()='Phone']/following-sibling::input)[2]")).sendKeys(VENDOR_PHONE);
		
		
		Select venCatSelect = new Select(driver.findElement(By.xpath("//label[text()='Category']/following-sibling::select")));
		
		venCatSelect.selectByVisibleText(VENDOR_CATEGORY);
		
		driver.findElement(By.xpath("//input[@value='Add']")).click();
		
		eUtil.setCellData(sheetName, 1, 2, VENDOR_NAME);
		
		System.out.println("****************** Create Product *******************");
		
		Thread.sleep(7000);
		driver.findElement(By.xpath("//a[text()='Products']")).click();
		
		
		driver.findElement(By.xpath("//button/span[contains(text(),'Create Product')]")).click(); 
		
		String PRODUCT_NAME = "DHP"+randomNumber;
		eUtil.setCellData(sheetName, 1, 6, PRODUCT_NAME);
		String PRODUCT_CATEGORY = eUtil.getCellData(sheetName, 1, 7);
		String PRODUCT_QUANTITY = eUtil.getCellData(sheetName, 1, 8);
		String PRODUCT_PER_PRICE = eUtil.getCellData(sheetName, 1, 9);
		
		driver.findElement(By.xpath("(//label[text()='Product Name']/following-sibling::input)[2]")).sendKeys(PRODUCT_NAME);
		
		Select prodCatSel = new Select(driver.findElement(By.xpath("//label[text()='Product Category']/following-sibling::select")));
		
		prodCatSel.selectByVisibleText(PRODUCT_CATEGORY);
		
		driver.findElement(By.xpath("//input[@name='quantity']")).clear();
		driver.findElement(By.xpath("//input[@name='quantity']")).sendKeys(PRODUCT_QUANTITY);
		
		driver.findElement(By.name("price")).sendKeys(PRODUCT_PER_PRICE);
		
		Select prodVendorSel = new Select(driver.findElement(By.name("vendorId")));
		
		prodVendorSel.selectByVisibleText(VENDOR_NAME +" - (Electronics)");
		
		driver.findElement(By.xpath("//input[@value='Add product']")).click();
		
		
		Thread.sleep(7000);
		
		WebElement productSel = driver.findElement(By.tagName("select"));
		
		Select prodSelect = new Select(productSel);
		
		prodSelect.selectByValue("productName");
		
		driver.findElement(By.xpath("//input[@placeholder='Search by product Name']")).sendKeys(PRODUCT_NAME);
		
		String productId = driver.findElement(By.xpath("//td[contains(text(),'"+PRODUCT_NAME+"')]/preceding-sibling::td")).getText();
		
		driver.quit();
		
		System.out.println("***************** CREATE CAMPAIGN ****************");
		
//		int randomNumber = 10000 + random.nextInt(90000);
		
	     String CAMPAIGN_NAME = "DHP_Campaign"+randomNumber;
		
		String campaignBody = "{\r\n"
				+ "  \"campaignId\": \"string\",\r\n"
				+ "  \"campaignName\": \""+CAMPAIGN_NAME+"\",\r\n"
				+ "  \"campaignStatus\": \"Ongoing\",\r\n"
				+ "  \"description\": \"string\",\r\n"
				+ "  \"expectedCloseDate\": \"string\",\r\n"
				+ "  \"targetAudience\": \"string\",\r\n"
				+ "  \"targetSize\": 20\r\n"
				+ "}";
		
				
		Response campaignResp = given()
				.contentType(ContentType.JSON)
				.body(campaignBody)
			.when()
				.post(BASE_URL+"/campaign");
			
			
			campaignResp.then()
				.assertThat().statusCode(201)
				.log().all();
			
			String CAMPAIGN_RESP_BODY = campaignResp.getBody().asString();
			
			
			 System.out.println("*********************** CREATE CONTACT ***************");
	        Long CONTACT_NUMBER = 1000000000L + (long)(random.nextDouble() * 9000000000L);
	        String CONTACT_EMAIL = "muskan"+CONTACT_NUMBER+"@gmail.com";
	        String CONTACT_NAME = "name"+randomNumber;
	        
	        String campaignId = campaignResp.jsonPath().getString("campaignId");
	        
	        
	        
	        String contactBody = "{\n" +
	        		"  \"contactId\": \"CT001\",\n" +
	        		"  \"contactName\": \""+CONTACT_NAME+"\",\n" +
	        		"  \"department\": \"Sales\",\n" +
	        		"  \"email\": \""+CONTACT_EMAIL+"\",\n" +
	        		"  \"mobile\": \"" + CONTACT_NUMBER + "\",\n" +
	        		"  \"officePhone\": \"022-456789\",\n" +
	        		"  \"organizationName\": \"TechCorp Pvt Ltd\",\n" +
	        		"  \"title\": \"Sales Executive\"\n" +
	        		"}";

	        Thread.sleep(2000);
	        Response contactResp = given()
	        	.contentType(ContentType.JSON)
	        	.queryParam("campaignId", campaignId)
	        	.body(contactBody)
	        .when()
	        	.post(BASE_URL+"/contact");
	        contactResp.then()
	        	.assertThat().statusCode(201)
	        	.log().all();
	        
	       String contactRespBody =  contactResp.getBody().asString();
	       String contactId = contactResp.jsonPath().getString("contactId");
	       
	       
	       eUtil.setCellData(sheetName, 1, 11, CONTACT_NAME);
	       eUtil.setCellData(sheetName, 1, 12, CONTACT_NUMBER.toString());
	       eUtil.setCellData(sheetName, 1, 13, CONTACT_EMAIL);
	        
	        String leadBody = "{\n" +
	        		"  \"address\": \"123 MG Road\",\n" +
	        		"  \"annualRevenue\": 500000,\n" +
	        		"  \"assignedTo\": \"John Doe\",\n" +
	        		"  \"city\": \"Pune\",\n" +
	        		"  \"company\": \"TechCorp Pvt Ltd\",\n" +
	        		"  \"country\": \"India\",\n" +
	        		"  \"description\": \"Lead for CRM automation testing\",\n" +
	        		"  \"email\": \"lead@techcorp.com\",\n" +
	        		"  \"industry\": \"IT Services\",\n" +
	        		"  \"leadId\": \"LD001\",\n" +
	        		"  \"leadSource\": \"Web\",\n" +
	        		"  \"leadStatus\": \"New\",\n" +
	        		"  \"name\": \"Tushar Jadhav\",\n" +
	        		"  \"noOfEmployees\": 100,\n" +
	        		"  \"phone\": \"" + CONTACT_NUMBER + "\",\n" +   // 👈 dynamic phone here
	        		"  \"postalCode\": 411001,\n" +
	        		"  \"rating\": \"Hot\",\n" +
	        		"  \"secondaryEmail\": \"tushar.alt@techcorp.com\",\n" +
	        		"  \"website\": \"www.techcorp.com\"\n" +
	        		"}";
			
			
			
	       Response leadResp = given()
	        	.contentType(ContentType.JSON)
	        	.queryParam("campaignId", campaignId)
	        	.body(leadBody)
	        .when()
	        	.post(BASE_URL + "/lead");
	        leadResp.then()
	        	.assertThat().statusCode(201)
	        	.log().all();
	        
	        
	        String leadId = leadResp.jsonPath().getString("leadId");
	        
	        System.out.println("******************* GENERATE OPPORTUNITY ****************");
	        
	        String OPP_NAME = "Opportunity_" + randomNumber;

	        String opportunityBody = "{\n" +
	        "  \"amount\": \"50000\",\n" +
	        "  \"assignedTo\": \"John Doe\",\n" +
	        "  \"businessType\": \"Direct\",\n" +
	        "  \"description\": \"Automation test opportunity\",\n" +
	        "  \"expectedCloseDate\": \"2025-12-31\",\n" +
	        "  \"nextStep\": \"Follow up meeting\",\n" +
	        "  \"opportunityId\": \"OPP" + randomNumber + "\",\n" +
	        "  \"opportunityName\": \"" + OPP_NAME + "\",\n" +
	        "  \"probability\": \"70\",\n" +
	        "  \"salesStage\": \"Prospecting\"\n" +
	        "}";
	        
	        
	        
	     Response oppResp = given()
       	.contentType(ContentType.JSON)
       	.queryParam("leadId", leadId)
       	.body(leadBody)
       .when()
       	.post(BASE_URL + "/opportunity");
	     
       oppResp.then()
       .assertThat().statusCode(201)
       	.log().all();
	        
       eUtil.setCellData(sheetName, 1, 14, OPP_NAME);
       
     String opportunityId = oppResp.jsonPath().getString("opportunityId");
	        
	        
	        
	        
	    Response productResp = given()
	     	.queryParam("productId", productId)
	     .when()
	     	.get("http://49.249.28.218:8097/product");
	    
	     productResp.then()
	     	.log().all();
	     
	     String productRespBody = productResp.getBody().asString();
//	     String productId = productResp.jsonPath().getString("productId");
	        
	     float productPrice = productResp.jsonPath().getFloat("price");
	     String productName = productResp.jsonPath().getString("productName");
	        
	        
	        
	        
	        
	        
	        
	        System.out.println("********************** CREATE QUOTE ******************");
	        
//	        String quoteId = "QTE" + random.nextInt(99999);

	        String quoteBody = "{\n" +
	        		"  \"contactId\": \"" + contactId + "\",\n" +
	        		"  \"opportunityId\": \"" + opportunityId + "\",\n" +
	        		"  \"billingAddress\": {\n" +
	        		"    \"address\": \"123 MG Road\",\n" +
	        		"    \"city\": \"Pune\",\n" +
	        		"    \"country\": \"India\",\n" +
	        		"    \"postalCode\": \"411001\",\n" +
	        		"    \"state\": \"Maharashtra\"\n" +
	        		"  },\n" +
	        		"  \"shippingAddress\": {\n" +
	        		"    \"address\": \"123 MG Road\",\n" +
	        		"    \"city\": \"Pune\",\n" +
	        		"    \"country\": \"India\",\n" +
	        		"    \"postalCode\": \"411001\",\n" +
	        		"    \"state\": \"Maharashtra\"\n" +
	        		"  },\n" +
	        		"  \"products\": [" + productRespBody + "],\n" +
	        		"  \"productQuantities\": {\n" +
	        		"    \"" + productId + "\": \"1\"\n" +
	        		"  },\n" +
	        		"  \"quotes\": {\n" +
	        		"    \"quoteId\": \"" + "String" + "\",\n" +
	        		"    \"quoteStage\": \"Created\",\n" +
	        		"    \"subject\": \"Automated Quote for " + productName + "\",\n" +
	        		"    \"discount\": 500,\n" +
	        		"    \"netTotal\": " + productPrice + ",\n" +
	        		"    \"grandTotal\": " + (productPrice - 500) + ",\n" +
	        		"    \"shippingAndHandlingCharges\": 0,\n" +
	        		"    \"validTill\": \"2025-12-31\"\n" +
	        		"  }\n" +
	        		"}";


	        
	        
	       Response quoteResp = given()
	        	.contentType(ContentType.JSON)
	        	.body(quoteBody)
	        .when()
	        	.post(BASE_URL+"/quote");
	       
	        quoteResp.then()
	        	.assertThat().statusCode(201)
	        	.log().all();
	        
	        
	       String quoteId = quoteResp.jsonPath().getString("quoteId");
	       
	       System.out.println("******************* CREATE SALES ORDER *********************");
	       
	       String salesOrderId = "SO" + random.nextInt(99999);

	       String salesOrderBody = "{\n" +
	       "  \"contactId\": \"" + contactId + "\",\n" +
	       "  \"opportunityId\": \"" + opportunityId + "\",\n" +
	       "  \"quoteId\": \"" + quoteId + "\",\n" +
	       "  \"billingAddress\": {\n" +
	       "    \"address\": \"123 MG Road\",\n" +
	       "    \"city\": \"Pune\",\n" +
	       "    \"country\": \"India\",\n" +
	       "    \"postalCode\": \"411001\",\n" +
	       "    \"state\": \"Maharashtra\"\n" +
	       "  },\n" +
	       "  \"shippingAddress\": {\n" +
	       "    \"address\": \"123 MG Road\",\n" +
	       "    \"city\": \"Pune\",\n" +
	       "    \"country\": \"India\",\n" +
	       "    \"postalCode\": \"411001\",\n" +
	       "    \"state\": \"Maharashtra\"\n" +
	       "  },\n" +
	       "  \"products\": [" + productRespBody + "],\n" +
	       "  \"productQuantities\": {\n" +
	       "    \"" + productId + "\": \"1\"\n" +
	       "  },\n" +
	       "  \"salesOrder\": {\n" +
	       "    \"orderId\": \"" + salesOrderId + "\",\n" +
	       "    \"subject\": \"Sales Order for " + productName + "\",\n" +
	       "    \"status\": \"Created\",\n" +
	       "    \"discount\": 500,\n" +
	       "    \"netTotal\": " + productPrice + ",\n" +
	       "    \"grandTotal\": " + (productPrice - 500) + ",\n" +
	       "    \"shippingAndHandlingCharges\": 0,\n" +
	       "    \"validTill\": \"2025-12-31\",\n" +
	       "    \"quote\": {\n" +
	       "      \"quoteId\": \"" + quoteId + "\",\n" +
	       "      \"quoteStage\": \"Created\",\n" +
	       "      \"subject\": \"Automated Quote for " + productName + "\"\n" +
	       "    }\n" +
	       "  }\n" +
	       "}";

	       
	      Response orderResp = given()
	       		.contentType(ContentType.JSON)
	       		.body(salesOrderBody)
	       	.when()
	       		.post(BASE_URL+"/sales-order");
	      
	      
	       	orderResp.then()
	       		.assertThat().statusCode(201)
	       		.log().all();
	       
	       String orderId = orderResp.jsonPath().getString("orderId");
	       
	      System.out.println("******************* CREATE INVOICE *********************");

	      driver= chromeWeb.getChromeDriver();
	 

	      driver.manage().window().maximize();
//	      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        
	      driver.get("http://49.249.28.218:8098/");
	      
	      driver.findElement(By.xpath("//input[@placeholder='Enter Your Username']")).sendKeys("rmgyantra");
	      
	      driver.findElement(By.xpath("//input[@placeholder='Enter Your Password']")).sendKeys("rmgy@9999");
	      
	      Thread.sleep(3000);
	      
	      driver.findElement(By.xpath("//button[text()='Sign In']")).click();
	      
	  Thread.sleep(5000);
	      
	      driver.findElement(By.xpath("//a[text()='Invoice']")).click();
	      
	      driver.findElement(By.xpath("//button/span[text()='Create Invoice']")).click();
	      
	      driver.findElement(By.xpath("//label[text()='Contact']/following-sibling::div/button")).click();
	      
	      
	     String parentWindow = driver.getWindowHandle();
	     
	    Set<String> windows = driver.getWindowHandles();
        
        for(String window : windows) {
        	
        	if(!window.equals(parentWindow)) {
        		driver.switchTo().window(window);
        		break;
        	}
        }
        
        Thread.sleep(5000);
        //select contact
        driver.findElement(By.id("search-input")).sendKeys(CONTACT_NAME);
        
        driver.findElement(By.xpath("//td[text()='"+CONTACT_NAME+"']/following-sibling::td/button[text()='Select']")).click();
        
        driver.switchTo().window(parentWindow);
        
        
        driver.findElement(By.name("subject")).sendKeys("Invoice for "+productId);
        searchForInvoice= "Invoice for "+productId;
        
        //sales order
        driver.findElement(By.xpath("//label[text()='Sales Order']/following-sibling::div/button")).click();
        
        windows = driver.getWindowHandles();
        
        for(String window : windows) {
        	
        	if(!window.equals(parentWindow)) {
        		driver.switchTo().window(window);
        		break;
        	}
        }
        
        Thread.sleep(5000);
        driver.findElement(By.id("search-input")).sendKeys(orderId);
        
        driver.findElement(By.xpath("//td[text()='"+orderId+"']/following-sibling::td/button[text()='Select']")).click();
        
        driver.switchTo().window(parentWindow);
        
        driver.findElement(By.name("validTill")).sendKeys(getDate());
        
     // Example: Filling Billing & Shipping Address Details in a Form

     // --- Step 1: Define values ---
     String billingAddress = "123 MG Road, Koramangala";
     String billingPOBox = "123456";
     String billingCity = "Bangalore";
     String billingState = "Karnataka";
     String billingPostalCode = "560095";
     String billingCountry = "India";

     String shippingAddress = "45 Residency Road, Richmond Town";
     String shippingPOBox = "456789";
     String shippingCity = "Bangalore";
     String shippingState = "Karnataka";
     String shippingPostalCode = "560025";
     String shippingCountry = "India";

     // --- Step 2: Fill Billing Address ---
     driver.findElement(By.xpath("//label[text()='Billing Address']/following-sibling::textarea[@name='address']"))
           .sendKeys(billingAddress);

     driver.findElement(By.xpath("//label[text()='Billing PO Box']/following-sibling::input[@name='poBox']"))
           .sendKeys(billingPOBox);

     driver.findElement(By.xpath("//label[text()='Billing City']/following-sibling::input[@name='city']"))
           .sendKeys(billingCity);

     driver.findElement(By.xpath("//label[text()='Billing State']/following-sibling::input[@name='state']"))
           .sendKeys(billingState);

     driver.findElement(By.xpath("//label[text()='Billing Postal Code']/following-sibling::input[@name='postalCode']"))
           .sendKeys(billingPostalCode);

     driver.findElement(By.xpath("//label[text()='Billing Country']/following-sibling::input[@name='country']"))
           .sendKeys(billingCountry);

     // --- Step 3: Fill Shipping Address ---
     driver.findElement(By.xpath("//label[text()='Shipping Address']/following-sibling::textarea[@name='address']"))
           .sendKeys(shippingAddress);

     driver.findElement(By.xpath("//label[text()='Shipping PO Box']/following-sibling::input[@name='poBox']"))
           .sendKeys(shippingPOBox);

     driver.findElement(By.xpath("//label[text()='Shipping City']/following-sibling::input[@name='city']"))
           .sendKeys(shippingCity);

     driver.findElement(By.xpath("//label[text()='Shipping State']/following-sibling::input[@name='state']"))
           .sendKeys(shippingState);

     driver.findElement(By.xpath("//label[text()='Shipping Postal Code']/following-sibling::input[@name='postalCode']"))
           .sendKeys(shippingPostalCode);

     driver.findElement(By.xpath("//label[text()='Shipping Country']/following-sibling::input[@name='country']"))
           .sendKeys(shippingCountry);

     
     
     driver.findElement(By.xpath("//button[text()='Add Product']")).click();
     
     windows = driver.getWindowHandles();
     
     for(String window : windows) {
     	
     	if(!window.equals(parentWindow)) {
     		driver.switchTo().window(window);
     		break;
     	}
     }
     
     Thread.sleep(5000);
        
     driver.findElement(By.id("search-input")).sendKeys(productId);
     
     driver.findElement(By.xpath("//td[text()='"+productId+"']/following-sibling::td/button[text()='Select']")).click();
     
     driver.switchTo().window(parentWindow);
     
     
     driver.findElement(By.xpath("//button[text()='Create Invoice']")).click();
     
     Thread.sleep(5000); 
     
    invoiceId= driver.findElement(By.xpath("(//td)[1]")).getText();
    System.out.println(invoiceId);
     

		
        driver.quit();
        eUtil.close();
    }

    public String getDate() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_MONTH, 10);
        return new SimpleDateFormat("dd-MM-yyyy").format(calendar.getTime());
    }
    
    
    @Test(priority = 2)
    public void runDesktopFlow() throws Throwable {
        WindowsDriver driver = null;

        try {
            // 1. Set Desired Capabilities
            DesiredCapabilities caps = new DesiredCapabilities();
            caps.setCapability("platformName", "Windows");
            caps.setCapability("deviceName", "WindowsPC");
            caps.setCapability("app", "C:\\Program Files\\brm-app\\brm-app.exe");
            caps.setCapability("automationName", "Windows");
            // Optional: increase command timeout
            caps.setCapability("newCommandTimeout", 300);

            // 2. Connect to WinAppDriver
            
            driver = new WindowsDriver(new URL("http://127.0.0.1:4724/"), caps);

            Thread.sleep(7000);
            
            WebElement username = driver.findElement(AppiumBy.accessibilityId("username"));
            username.clear();
            Thread.sleep(1000);
            
            for (char c : "rmgyantra".toCharArray()) {
                username.sendKeys(String.valueOf(c));
                Thread.sleep(50);
            }
            
            WebElement passwordField = driver.findElement(AppiumBy.accessibilityId("password"));
            passwordField.clear();
            passwordField.click();
            for (char c : "rmgy@9999".toCharArray()) {
                passwordField.sendKeys(String.valueOf(c));
                Thread.sleep(50);
            }
            
            driver.findElement(AppiumBy.accessibilityId("loginButton")).click();
            
            Thread.sleep(4000);
            
            driver.findElement(AppiumBy.name("Invoices")).click();
            Thread.sleep(3000);
            driver.findElement(AppiumBy.accessibilityId("refreshInvoices")).click();
            Thread.sleep(3000);
            driver.findElement(By.name(invoiceId)).isDisplayed();
            String text= driver.findElement(By.name(invoiceId)).getText();
            
            System.out.println(text);
            System.out.println("==== BRM Verified =====");

        } finally {

            if(driver != null) {
                driver.quit();
            }
        }
    }
    
    

    @Test(priority = 3)
    public void runMobileFlow() throws Exception {

        // ==== 1. Start Android Driver ====
        AndroidDriver driver = MobileBase.getAndroidDriver(
                "emulator-5554",
                "com.acoe.logistics_app",
                "com.acoe.logistics_app.MainActivity"
        );

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // ==== 2. Login Page ====
        // Wait for username field
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("com.acoe.logistics_app:id/usernameEditText")
        )).sendKeys("rmgyantra");

        // Password
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("com.acoe.logistics_app:id/passwordEditText")
        )).sendKeys("rmgy@9999");

        // Login button
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("com.acoe.logistics_app:id/loginButton")
        )).click();


        // ==== 3. Verify Home Screen ====
        boolean homeHeading = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//android.widget.TextView[@text='LogiTrack']")
        )).isDisplayed();

        Assert.assertTrue(homeHeading);


        // ==== 4. Search Invoice ====
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("com.acoe.logistics_app:id/searchInput")
        )).sendKeys(invoiceId);


        // ==== 5. Verify Invoice ID ====
        String actualText = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("com.acoe.logistics_app:id/invoice_id")
        )).getText();

        Assert.assertEquals(actualText, invoiceId);


        // ==== 6. Quit ====
        driver.quit();
    }

}

