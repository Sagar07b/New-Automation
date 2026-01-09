package Pages;

import java.awt.Desktop.Action;
import java.nio.channels.SelectableChannel;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.collections4.bag.SynchronizedSortedBag;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import dev.failsafe.internal.util.Assert;
import net.bytebuddy.dynamic.DynamicType.Builder.MethodDefinition.ParameterDefinition.Initial;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender.Size;


public class HomePage {
	private WebDriver driver1;
	private JavascriptExecutor js;
	private WebDriverWait wait;
	private Actions actions;
	
	public HomePage(WebDriver driver) {
	    this.driver1 = driver;
	    PageFactory.initElements(driver, this);
	    js = (JavascriptExecutor) driver1;
	    wait = new WebDriverWait(driver1, Duration.ofSeconds(10));
	}

	@FindBy(id="name")
	private WebElement name;
	
	@FindBy(id="email")
	private WebElement email;
	
	@FindBy(id="phone")
	private WebElement phone;
	
	@FindBy(id="textarea")
	private WebElement address;
	
	
	@FindBy(id="male")
	private WebElement gender;
	
	
	@FindBy(xpath="//input[@type='checkbox']")
	private List<WebElement> days;
	
	@FindBy(id="country")
	private WebElement country;
	
	@FindBy(xpath="//option[contains(@value,'india')]")
	private WebElement india;
	
	@FindBy(xpath="//input[@id='datepicker']")
	private WebElement clickOnCalenderFieldElement;
	
	@FindBy(xpath="//span[text()='Prev']")
	private WebElement previewElement;
	
	@FindBy(xpath="//div[@class='ui-datepicker-title']")
	private WebElement dateAndMonthElement;
	
	@FindBy(xpath="//a[@data-date='4']")
	private WebElement selectDayElement;
	
	//Date Picker 2 (dd/mm/yyyy) 
	
	@FindBy(xpath="//input[@id='txtDate']")
	private WebElement datePicker2Element;
	
	@FindBy(xpath="//select[@aria-label='Select month']")
	private WebElement selectMonthElement;
	
	@FindBy(xpath="//select[@aria-label='Select year']")
	private WebElement selectYearElement;
	
	// Date Range 
	
	@FindBy(xpath="//input[@id='start-date']")
	private WebElement startDatElement;
	
	@FindBy(xpath="//input[@id='end-date']")
	private WebElement endDatElement;
	
	
	//Single file Uploade
	
	@FindBy(xpath="//input[@id='singleFileInput']")
	private WebElement singleFileSelectElement;
	
	@FindBy(xpath="(//button[@type='submit'])[1]")
	private WebElement singleFileuploadElement;
	
	@FindBy(xpath="//p[@id='singleFileStatus']")
	private WebElement singleFileuploadStatusElement;
	
	//Multiple file Uploade
	
		@FindBy(xpath="//input[@id='multipleFilesInput']")
		private WebElement multipleFileSelectElement;
		
		@FindBy(xpath="(//button[@type='submit'])[2]")
		private WebElement multipleFileuploadElement;
		
		@FindBy(xpath="//p[@id='multipleFilesStatus']")
		private WebElement multipleFileuploadStatusElement;
	
	//Static table 
		
		@FindBy(xpath="(//h2[@class='title'])[2]")
		private WebElement scrollONStaticTablElement;
	
		//Dynamic table 
		@FindBy(xpath="(//h2[@class='title'])[3]")
		private WebElement scrollONDynamicTablElement;
	
		@FindBy(xpath="(//h2[@class='title'])[4]")
		private WebElement scrollONPaginationTablElement;
	
	// Tab 
		
		@FindBy(xpath="//input[@id='Wikipedia1_wikipedia-search-input']")
		private WebElement tabElement;
	
		@FindBy(xpath="//input[@type='submit']")
		private WebElement searchButtonElement;
		
	    @FindBy(xpath="//div[@class='wikipedia-search-results']")
	    private WebElement wikipediaSearchResults;
	
	
	// Dynamic Buttons 
	    
	    @FindBy(xpath="//button[@onclick='toggleButton(this)']")
	    private WebElement buttonElement;
	    
  //Alerts & Popups
	    
	    @FindBy(xpath="//h2[text()='Alerts & Popups']")
	    private WebElement scrollOnAlertsAndPopUpsElement;
	    
	    @FindBy(xpath="//button[@id='alertBtn']")
	    private WebElement simpleAlertElement;
	    
	//confirmBtn
	    
	    @FindBy(xpath="//button[@id='confirmBtn']")
	    private WebElement confirmBtn;
	    
	 //Prompt Alert 
	    
	    @FindBy(xpath="//button[@id='promptBtn']")
	    private WebElement promptBtn;
	    
	    @FindBy(xpath="//p[@id='demo']")
	    private WebElement getStatusDataElement;
	    
	  //PopUp Window  
	    
	  @FindBy(xpath="//button[@id='PopUp']")
	  private WebElement clickOnWindowPopupCTAElement;
	    
	  //Mouse Hover 
	  
	@FindBy(xpath="//h2[text()='Mouse Hover']")
	private WebElement scrollMouseHoverElement;
	    
	@FindBy(xpath="//button[text()='Point Me']")
	private WebElement hoverButtonElement;
	    
	//Double TAP 
	
	@FindBy(xpath="//h2[text()='Double Click']")
	private WebElement scrollOnDoubleClickElement;
	
	@FindBy(xpath="//input[@id='field1']")
	private WebElement inputFiels1;

	@FindBy(xpath="//input[@id='field2']")
	private WebElement inputFiels2;
	
	@FindBy(xpath="//button[text()='Copy Text']")
	private WebElement copyTextButtonElement;
	
	//Drag and Drop
	
	@FindBy(xpath="//h2[text()='Drag and Drop']")
	private WebElement scrollOnDragAndDropElement;
	
	@FindBy(xpath="//div[@id='draggable']")
	private WebElement draggablElement;
	
	@FindBy(xpath="//div[@id='droppable']")
	private WebElement droppablElement;
	
	
	//Slider 
	
	@FindBy(xpath="//h2[text()='Slider']")
	private WebElement scrollOnSliderElement;
	
	@FindBy(xpath="//span[@style='left: 15%;']")
	private WebElement initialSliderElement;
	
	@FindBy(xpath="//span[@style='left: 20%;']")
	private WebElement targetSliderElement;
	
	//SVG Element
	
	@FindBy(xpath="//h2[text()='SVG Elements']")
	private WebElement scrollOnSVGElement;
	
	@FindBy(xpath="//div[@class='svg-container']//*[local-name()='circle']")
	private WebElement svgCircleElement;
	
	@FindBy(xpath="//div[@class='svg-container']//*[local-name()='rect']")
	private WebElement svgRectElement;
	
	@FindBy(xpath="//div[@class='svg-container']//*[local-name()='polygon']")
	private WebElement svgpolygonElement;
	
	//Scrolling DropDown
	@FindBy(xpath="//h2[text()='Scrolling DropDown']")
	private WebElement scrollOnScrollingDropDownElement;
	
	@FindBy(id="comboBox")
	private WebElement scollBoxElement;
	
	//Laptop Links
	@FindBy(xpath="//h2[text()='Laptop Links']")
	private WebElement scrollOnLaptopLinks;
	
	//Broken Links
	
	@FindBy(xpath="//h2[text()='Broken Links']")
	private WebElement scrollOnBrokenLinks;
		
	
	
	
	
	
	public void enterName() {
		name.click();
		name.sendKeys("sagar");
	}
	
	 public String getNameValue() {
	        return name.getAttribute("value");
	    }
	
	public void enterEmail() {
		email.click();
		email.sendKeys("sagar@gmail.com");
	}
	public String getEmailValue() {
		return email.getAttribute("value");
		
	}
	
	public void enterPhone() {
		phone.click();
		phone.sendKeys("7654324561");
	}
	
	public String getPhoneValue() {
		return phone.getAttribute("value");
		
	}
	
	public void enterAddress() {
		address.click();
		address.sendKeys(" noida sector 16 ");
	}
	
	public String getAddressValue() {
		return address.getAttribute("value");
	}
	
	public void selectGender() {
		gender.click();
	}
	
	public boolean getselectedGender() {
		return gender.isSelected();
	}
	
		public void selectDayCheckBox() {
			 int count = 0;

			    for (WebElement day : days) {

			        if (!day.isSelected()) {
			            day.click();
			            count++;
			        }

			        if (count == 7) {
			            break;
			        }
			    }
	}
		
		public void selectCountryName() throws InterruptedException {
			country.click();
			Thread.sleep(2000);
			india.click();
			india.click();
			
		}
		
		public String getselectCountryName(){
			return country.getAttribute("value");
		}
	
		
	public void selectDate(LocalDate targetDate) throws InterruptedException {	
		Thread.sleep(2000);
		js=(JavascriptExecutor)driver1;
		js.executeScript("arguments[0].scrollIntoView(true);", clickOnCalenderFieldElement);
		
		clickOnCalenderFieldElement.click();
		
//		while (true) {
//            String displayedMonthYear =dateAndMonthElement.getText();
//
//            if (displayedMonthYear.equalsIgnoreCase("July 2024")) {
//                break;
//            } else {
//            	previewElement.click();
//            }
//        }
//		
//		selectDayElement.click();
//		Thread.sleep(2000);
//		return clickOnCalenderFieldElement.getAttribute("value");
		
		
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM yyyy");

	    while (true) {
	    	String displayed =dateAndMonthElement.getText();

	        LocalDate displayedDate =
	            LocalDate.parse("01 " + displayed, DateTimeFormatter.ofPattern("dd MMMM yyyy"));

	        if (displayedDate.getMonth() == targetDate.getMonth() &&
	            displayedDate.getYear() == targetDate.getYear()) {
	            break;
	        }

	        if (targetDate.isAfter(displayedDate)) {
	            driver1.findElement(By.xpath("//span[text()='Next']")).click();
	        } else {
	            driver1.findElement(By.xpath("//span[text()='Prev']")).click();
	        }
	    }

	    driver1.findElement(By.xpath("//a[text()='" + targetDate.getDayOfMonth() + "']")).click();

	}
		
	public String datePicker2() throws InterruptedException {
		
		datePicker2Element.click();
		
		selectMonthElement.click();
		Select s=new Select(selectMonthElement);
        s.selectByValue("6");
        
        selectYearElement.click();
        Select s1=new Select(selectYearElement);
        s1.selectByValue("2035");
        
        selectDayElement.click();
        Thread.sleep(2000);
        return datePicker2Element.getAttribute("value");
		
	}
		
	public String uploadSingleFile() {	
		singleFileSelectElement.sendKeys("C:\\Users\\sagar.bhor\\device-2025-02-04-161642.mp4");
		
		singleFileuploadElement.click();
		
		 wait = new WebDriverWait(driver1, Duration.ofSeconds(10));
		 wait.until(ExpectedConditions.visibilityOf(singleFileuploadStatusElement));

		    return singleFileuploadStatusElement.getText();
	}
		
	public String uploadMultipleFile() {	
		multipleFileSelectElement.sendKeys(
			    "C:\\Users\\sagar.bhor\\device-2025-07-01-153558.webm\n" +
			    "C:\\Users\\sagar.bhor\\device-2025-07-02-115856.mp4"
			);
		multipleFileuploadElement.click();
		
		 WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(10));
		 wait.until(ExpectedConditions.visibilityOf(multipleFileuploadElement));

		 return multipleFileuploadElement.getText();
	}
		
		public void getTableDate() {
			js=(JavascriptExecutor)driver1;
			js.executeScript("arguments[0].scrollIntoView(true);", scrollONStaticTablElement);
			
			List<WebElement> rows=driver1.findElements(By.xpath("//table[@name='BookTable']//tr"));
			for(int i=1;i<7 &&i< rows.size();i++) {
			System.out.println(rows.get(i).getText());
			}
		}
		
		public void getDynamicTableDate() {
			js=(JavascriptExecutor)driver1;
			js.executeScript("arguments[0].scrollIntoView(true);", scrollONDynamicTablElement);
			
			List<WebElement> rows=driver1.findElements(By.xpath("//table[@id='taskTable']//tr"));
			for(int i=1;i<7 &&i< rows.size();i++) {
			System.out.println(rows.get(i).getText());
			}
		}
		
		
		public void paginationTable(int totalPages) {
			
			js=(JavascriptExecutor)driver1;
			js.executeScript("arguments[0].scrollIntoView(true);", scrollONPaginationTablElement);
			
			
			for (int page = 1; page <= 4; page++) {

		        // Re-locate checkboxes on every page
		        List<WebElement> checkboxes = driver1.findElements(
		            By.xpath("//table[@id='productTable']//tr/td[4]//input[@type='checkbox']")
		        );

		        int limit = Math.min(5, checkboxes.size());

		        for (int i = 0; i < limit; i++) {
		            if (!checkboxes.get(i).isSelected()) {
		                checkboxes.get(i).click();
		            }
		        }

		        // Navigate to next page number
		        if (page < 4) {
		            driver1.findElement(
		                By.xpath("//ul[@id='pagination']//a[text()='" + (page + 1) + "']")
		            ).click();
		        }
		    }
			
		}
		
		
		public void verifyTabFunctionality() {
			    tabElement.click();
			    tabElement.clear();
			    tabElement.sendKeys("Noida");

			    searchButtonElement.click();

			    WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(10));

			    // WAIT until at least one result is visible
			    wait.until(ExpectedConditions.visibilityOfElementLocated(
			            By.xpath("//div[@id='wikipedia-search-result-link']/a")
			    ));

			    List<WebElement> resultList = driver1.findElements(
			            By.xpath("//div[@id='wikipedia-search-result-link']/a")
			    );

			    System.out.println("Result count: " + resultList.size());

			    for (int i = 0; i < resultList.size(); i++) {

			        // Re-fetch to avoid StaleElementReferenceException
			        resultList = driver1.findElements(
			                By.xpath("//div[@id='wikipedia-search-result-link']/a")
			        );

			        String text = resultList.get(i).getText();
			        System.out.println(text);
			        

			        if (text.contains("Noida")) {
			            resultList.get(i).click();
			            
			           ArrayList<String> addrArrayList=new ArrayList<String>(driver1.getWindowHandles());
			           driver1.switchTo().window(addrArrayList.get(1));
			           
			            String url=driver1.getCurrentUrl();
			            System.out.println(url);
			            driver1.close();
			            
			            driver1.switchTo().window(addrArrayList.get(0));
			        }
			    }
			
		}
		
		
		public String handleDynamicButton() throws InterruptedException {
			String Currenttext=buttonElement.getText();
			System.out.println(Currenttext);
			
			
			if(Currenttext.equals("START")) {
				buttonElement.click();
				Thread.sleep(3000);
			String Changetext=buttonElement.getText();
			System.out.println(Changetext);
			}
			else {
				buttonElement.click();
				String Changetext=buttonElement.getText();
				System.out.println(Changetext);
			}
			
			String Changetext=buttonElement.getText();
			return Changetext;
		}
		
		
		public String simpleAlertPopUp() {
			js=(JavascriptExecutor)driver1;
			js.executeScript("arguments[0].scrollIntoView(true);", scrollOnAlertsAndPopUpsElement);
		
			simpleAlertElement.click();
			Alert altAlert=driver1.switchTo().alert();
			
			String alertText= altAlert.getText();
			System.out.println(alertText);
			altAlert.accept();
			return alertText;
		}
		
		public String handleConfirmationAlert() {
			confirmBtn.click();
			
           Alert altAlert=driver1.switchTo().alert();
			
			String alertText= altAlert.getText();
			System.out.println(alertText);
			altAlert.accept();
			
			return getStatusDataElement.getText();
		}
		
		public String handlePromptAlert() {
			promptBtn.click();
			
			 Alert altAlert=driver1.switchTo().alert();
				
				String alertText= altAlert.getText();
				System.out.println(alertText);
				altAlert.sendKeys("Sagar Bhor");
				altAlert.accept();
				return getStatusDataElement.getText();
		}
		
		
		public void handleWindowPopup() {
			clickOnWindowPopupCTAElement.click();
			
			ArrayList<String> addArrayList=new ArrayList<String>(driver1.getWindowHandles());
			System.out.println(addArrayList.size());
			
			for(int i=0;i<addArrayList.size();i++) {
				driver1.switchTo().window(addArrayList.get(i));
				System.out.println(i+" Page URL =  "+driver1.getCurrentUrl());
				System.out.println(i+" Page Title = "+driver1.getTitle());
			}
			
		}
		
		public List<String>  handleMouseHover() throws InterruptedException {

			js=(JavascriptExecutor)driver1;
			js.executeScript("arguments[0].scrollIntoView(true);", scrollMouseHoverElement);
			
			Actions actions=new Actions(driver1);
			Thread.sleep(3000);
			actions.moveToElement(hoverButtonElement).perform();
			
			List<WebElement> dropDownList=driver1.findElements(By.xpath("//div[@class='dropdown-content']/a"));
			
			List<String> values = new ArrayList<>();
			for(WebElement list:dropDownList) {
				values.add(list.getText().trim());
			}
			  return values;
		}
		
		public String handleDoubleClick() throws InterruptedException {
			js=(JavascriptExecutor)driver1;
			js.executeScript("arguments[0].scrollIntoView(true);", scrollOnDoubleClickElement);
			
			inputFiels1.click();
			inputFiels1.clear();
			String field1TextString="Double tap on button to get a field one data in field 2";
			inputFiels1.sendKeys(field1TextString);
			Thread.sleep(3000);
		    actions=new Actions(driver1);
		    actions.doubleClick(copyTextButtonElement).perform();
		   
		   WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(10));

		   wait.until(driver1 ->
		           !inputFiels2.getAttribute("value").isEmpty()
		   );

		   String field2TextString = inputFiels2.getAttribute("value");
		   System.out.println("Field2 value: " + field2TextString);
		   
		  if(field2TextString.equals(field1TextString)) {
			  System.out.println(field2TextString);
		  }
		  else {
			  System.out.println("Field1 not match with field 2");
		  }	
		  return field2TextString;
		}
		

		public String draggAndDrop() {
			js=(JavascriptExecutor)driver1;
			js.executeScript("arguments[0].scrollIntoView(true);", scrollOnDragAndDropElement);
			
			actions=new Actions(driver1);
			String  getTextBeforeDrop=droppablElement.getText();
			System.out.println(getTextBeforeDrop);
			
			if(getTextBeforeDrop.equals("Drop here")) {
				actions.dragAndDrop(draggablElement, droppablElement).build().perform();
				
				String  getTextAfterDrop=droppablElement.getText();
				
				System.out.println("Sucssesfully dropped the element "+ getTextAfterDrop);
			}	
			return getTextBeforeDrop;
		}
		
		public void handleSlider() {
			js=(JavascriptExecutor)driver1;
			js.executeScript("arguments[0].scrollIntoView(true);", scrollOnSliderElement);
			WebElement minHandle = driver1.findElement(
			        By.xpath("//div[@id='slider-range']//span[1]")
			);
			WebElement maxHandle = driver1.findElement(
			        By.xpath("//div[@id='slider-range']//span[2]")
			);

			WebElement priceRangeBeforElement=driver1.findElement(By.xpath("//input[@id='amount']"));
			String priceRangeBefore = priceRangeBeforElement.getAttribute("value");

			System.out.println("After Changing the price Range is = " + priceRangeBefore);
			
			actions = new Actions(driver1);

			// Move min slider right
			actions.dragAndDropBy(minHandle, 25, 0).perform();

			// Move max slider left
			actions.dragAndDropBy(maxHandle, -30, 0).perform();
			
			WebElement priceRangeAfterElement=driver1.findElement(By.xpath("//input[@id='amount']"));
			
			String priceRange = priceRangeAfterElement.getAttribute("value");

			System.out.println("After Changing the price Range is = " + priceRange);
		}

		public List<String> handlesvg() {
			js=(JavascriptExecutor)driver1;
			js.executeScript("arguments[0].scrollIntoView(true);", scrollOnSVGElement);
			
//			String svgColorOfCircle=svgCircleElement.getAttribute("fill");
//			String svgColorOfRectagle=svgRectElement.getAttribute("fill");
//			String svgColorOfPolyhon=svgpolygonElement.getAttribute("fill");
			
			  return Arrays.asList(
				        svgCircleElement.getAttribute("fill"),
				        svgRectElement.getAttribute("fill"),
				        svgpolygonElement.getAttribute("fill")
				    );
			
//			System.out.println("SVG Color Of Circle "+svgColorOfCircle);
//			System.out.println("SVG Color Of Rectangle "+svgColorOfRectagle);
//			System.out.println("SVG Color Of Polyhon  "+svgColorOfPolyhon);
		}
		
		public void handleScrollingDropDown() {
			js=(JavascriptExecutor)driver1;
			js.executeScript("arguments[0].scrollIntoView(true);", scrollOnScrollingDropDownElement);
			
			scollBoxElement.click();
			// Scrollable dropdown container
			WebElement scrollContainer = driver1.findElement(
			        By.xpath("//div[@id='dropdown']") // update if needed
			);

			int previousSize = 0;

			while (true) {

			    List<WebElement> options = driver1.findElements(
			            By.xpath("//div[@class='option']")
			    );

			    // If 200 is already loaded, click it
			    for (WebElement option : options) {
			        if (option.getText().trim().equalsIgnoreCase("Item 200")) {
			            js.executeScript("arguments[0].scrollIntoView(true);", option);
			            option.click();
			            return;
			        }
			    }

			    // Stop if no new items are loading
			    if (options.size() == previousSize) {
			        throw new RuntimeException("Option Item 200 not found in dropdown");
			    }

			    previousSize = options.size();

			    // Scroll to bottom to load next batch
			    js.executeScript(
			            "arguments[0].scrollTop = arguments[0].scrollHeight",
			            scrollContainer
			    );

			    // Small wait for lazy load
			    try {
			        Thread.sleep(800);
			    } catch (InterruptedException e) {
			        Thread.currentThread().interrupt();
			    }
			}
		}

		public void handleLaptopLink() {
			js=(JavascriptExecutor)driver1;
			js.executeScript("arguments[0].scrollIntoView(true);", scrollOnScrollingDropDownElement);
			
			wait=new WebDriverWait(driver1, Duration.ofSeconds(10));
			List<WebElement> laptopLinkElements= wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@id='laptops']//a")));
			
			for(WebElement link:laptopLinkElements) {
				link.click();
				String urlString= driver1.getCurrentUrl();
				String titleString=driver1.getTitle();
				System.out.println(urlString);
				System.out.println(titleString);
				driver1.navigate().back();
			}
		}
		
		public void brokenLinkWithErrorCode() {
			
			List<WebElement> linksElements=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@id='broken-links']//a")));
			
			for(WebElement link:linksElements) {
				
				link.click();
				
				String urlString= driver1.getCurrentUrl();
				String titleString=driver1.getTitle();
				System.out.println(urlString);
				System.out.println(titleString);
				
				WebElement getErrorMassageString=driver1.findElement(By.xpath("/html/body"));
				
				String errorMassageString=getErrorMassageString.getText();
				System.out.println(errorMassageString);
				driver1.navigate().back();
				
			}
			
		}
	
}
