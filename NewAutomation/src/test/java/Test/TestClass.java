package Test;

import java.time.LocalDate;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Pages.HomePage;
import SetUp.Base;

public class TestClass extends Base{
	//public WebDriver driver;
	private HomePage homePage;
	private SoftAssert softAssert;
	 @BeforeMethod
	    public void launchBrowser() throws InterruptedException {
	        openBrowser();
	        driver.get("https://testautomationpractice.blogspot.com/");
	        homePage=new HomePage(driver);
	        softAssert= new SoftAssert();
	    }
	
	    @Test (priority=1)
	    public void VerifyTheCurrentURL() {
	        String url = driver.getCurrentUrl(); // uses Base class driver
	        System.out.println(url);
	        Assert.assertEquals(url, "https://testautomationpractice.blogspot.com/");
	    }
	    
	    @Test(priority=2)
	    public void enterDetails() throws InterruptedException {
	    	homePage.enterName();
	    	softAssert.assertEquals(homePage.getNameValue(), "sagar");
	    	
	    	homePage.enterEmail();
	    	softAssert.assertEquals(homePage.getEmailValue(), "sagar@gmail.com");
	    	
	    	homePage.enterPhone();
	    	softAssert.assertEquals(homePage.getPhoneValue(), "7654324561");
	    	
	    	homePage.enterAddress();
	    	softAssert.assertEquals(homePage.getAddressValue(), " noida sector 16 ");
	    	
	    	homePage.selectGender();
	    	softAssert.assertTrue(homePage.getselectedGender());
	    	
	    	homePage.selectDayCheckBox();
	    	
	        homePage.selectCountryName();
	        softAssert.assertEquals(homePage.getselectCountryName(), "india");
	   
	        softAssert.assertAll(); // mandatory
	    }

	    @Test(priority=3)
	    public void SelectDateFunctionality() throws InterruptedException {
	    	
	    	LocalDate futureDate = LocalDate.now().plusMonths(2).withDayOfMonth(15);

	        homePage.selectDate(futureDate);
	    	
	    	// String selectedDate = homePage.selectDate();
	       //  System.out.println("Selected Date: " + selectedDate);
	    	// Assert.assertEquals(selectedDate, "07/04/2024"); 
	    	 
	    	 String selectedDatePicker2=homePage.datePicker2();
	    	 System.out.println("Selected Date Picker 2 : " + selectedDatePicker2);
	    	 Assert.assertEquals(selectedDatePicker2, "04/07/2035");
	    }
	    
	    @Test(priority=4)
	    public void fileUploadFunctionality() throws InterruptedException {
          String getStatusString=homePage.uploadSingleFile();
          System.out.println("Upload Status: " + getStatusString);

          Assert.assertTrue(getStatusString.contains("Single file selected:"),
        	        "Expected upload status to contain 'Uploaded' but found: " + getStatusString);
          String getStatusStringMultiUpload=homePage.uploadMultipleFile();
          System.out.println("Upload Status: " + getStatusStringMultiUpload);
          
          Assert.assertTrue(getStatusStringMultiUpload.contains("Upload Multiple Files"),
      	        "Expected upload status to contain 'Uploaded' but found: " + getStatusStringMultiUpload);
          
	    }
	    
	    @Test(priority=5)
	    public void dateSelectionFunctionality() throws InterruptedException {
	    
	    	homePage.getTableDate();
	    	homePage.getDynamicTableDate();
	    }
	    
	    @Test(priority=6)
	    public void paginationFunctionality() throws InterruptedException {
	    	homePage.paginationTable(2);
	    }
	    
	    @Test(priority=7)
	    public void tabFunctionality() throws InterruptedException {
	    	homePage.verifyTabFunctionality();
	    }
	    
	    @Test(priority=8)
	    public void DynamicButtonFunctionality() throws InterruptedException {
	    	String buttonText=homePage.handleDynamicButton();
	    	Assert.assertEquals(buttonText, "STOP");
	    }
	    
	    @Test(priority=9)
	    public void handleAlertFunctionality() throws InterruptedException {
	    	String actualAlertText= homePage.simpleAlertPopUp();
	    	//System.out.println(actualAlertText);
	        Assert.assertTrue(
	    		        actualAlertText.contains("I am an alert box!"),
	    		        "Alert text mismatch. Actual text: " + actualAlertText
	    		    );
	    	
	    	String actualConfirmationAlertText=homePage.handleConfirmationAlert();
	    	Assert.assertTrue(
	    			actualConfirmationAlertText.contains("You pressed OK!"),
    		        "Alert text mismatch. Actual text: " + actualConfirmationAlertText
    		    );
	    	
	    	String actualPromptAlertTextString= homePage.handlePromptAlert();
	    	
	    	Assert.assertTrue(
	    			actualPromptAlertTextString.contains("Hello Sagar Bhor! How are you today?"),
    		        "Alert text mismatch. Actual text: " + actualPromptAlertTextString
    		    );
	    }
	    
	    @Test(priority=10)
	    public void handleWindowPopUpFunctionality() throws InterruptedException {
	    	homePage.handleWindowPopup();
	    	
	    	System.out.println("handleWindowPopup");	
	    	}
	    
	    @Test (priority=11)
	    public void handleMouseHoverFunctionality() throws InterruptedException {
	    	
	    	 List<String> actualValues = homePage.handleMouseHover();
	    	    System.out.println(actualValues);
	    	    Assert.assertEquals(
	    	        actualValues.size(),
	    	        2,
	    	        "Dropdown value count mismatch"
	    	    );

	    	    Assert.assertTrue(
	    	        actualValues.contains("Mobiles"),
	    	        "Option 1 not found"
	    	    );

	    	    Assert.assertTrue(
	    	        actualValues.contains("Laptops"),
	    	        "Option 2 not found"
	    	    );
	    }
	    
	    @Test(priority=12)
	    public void handleDoubleClickFunctionality() throws InterruptedException {
	    	
	    	String field2String= homePage.handleDoubleClick();
	    	Assert.assertEquals(field2String, "Double tap on button to get a field one data in field 2");
	    }
	    
	    @Test(priority=13)
	    public void dragAndDropFunctionality() throws InterruptedException {
	    	String droppStatuString= homePage.draggAndDrop();
	    	Assert.assertEquals(droppStatuString, "Drop here");
	    }
	    
	    @Test(priority=14)
	    public void handleSliderFunctionality() throws InterruptedException {
	    	homePage.handleSlider();
	    }
	    
	    @Test(priority=15)
	    public void handleSVGElementFunctionality() throws InterruptedException {
	    //	homePage.handlesvg();
	    	
	    	List<String> colors = homePage.handlesvg();

	    	Assert.assertEquals(colors.get(0), "red");
	    	Assert.assertEquals(colors.get(1), "green");
	    	Assert.assertEquals(colors.get(2), "blue");
	    } 
	    
	    @Test(priority=16)
	    public void handleScrollingDropDownFunctionality() throws InterruptedException {
	    	homePage.handleScrollingDropDown();
	    } 
	    
	    @Test(priority=17)
	    public void handleLaptopLinksFunctionality() throws InterruptedException {
	    	homePage.handleLaptopLink();
	    } 
	   
	    @Test(priority=18)
	    public void handleBrokenLinksFunctionality() throws InterruptedException {
	    	homePage.brokenLinkWithErrorCode();
	    }
	   
	    @org.testng.annotations.AfterMethod
	    public void closedBrowser() {
	    	driver.quit();
	    }
}
