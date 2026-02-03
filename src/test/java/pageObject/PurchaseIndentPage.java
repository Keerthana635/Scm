package pageObject;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PurchaseIndentPage {

	public WebDriver driver;
	public WebDriverWait wait;

	public PurchaseIndentPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[normalize-space()='Inventory']")
	WebElement menuInventory;

	public void clkInventory() {
		wait.until(ExpectedConditions.visibilityOf(menuInventory));
		menuInventory.click();
	}

	@FindBy(xpath = "(//a[normalize-space()='Purchase Indent'])[1]")
	WebElement indentOption;

	public void clkIndentOption() {
		wait.until(ExpectedConditions.visibilityOf(indentOption));
		indentOption.click();

	}

	@FindBy(xpath = "//div[@title='Column Chooser']//div[@class='dx-button-content']")
	WebElement columnchooserBtn;

	public void clkColumnChooser() {
		wait.until(ExpectedConditions.visibilityOf(columnchooserBtn));
		columnchooserBtn.click();
	}

	@FindBy(xpath = "//div[@class='dx-resizable-handle dx-resizable-handle-bottom']")
	WebElement resizeHandle;

	public void expandPopup() {
		Actions actions = new Actions(driver);
		actions.clickAndHold(resizeHandle).moveByOffset(0, 300).release().perform();
	}

	@FindBy(xpath = "//i[@class='dx-icon dx-icon-close']")
	WebElement closeIcon;

	public void clkCloseIcon() {
		wait.until(ExpectedConditions.visibilityOf(closeIcon));
		closeIcon.click();
	}

	@FindBy(xpath = "//div[@aria-label='Display 5 items on page']")
	WebElement fiveItemsOption;

	public void clkFiveItemOption() {
		wait.until(ExpectedConditions.visibilityOf(fiveItemsOption));
		fiveItemsOption.click();
	}

	@FindBy(xpath = "//input[@id='radShowAll']")
	WebElement showAllOption;

	public void clkShowAllTab() {
		wait.until(ExpectedConditions.visibilityOf(showAllOption));
		showAllOption.click();
	}

//	@FindBy(xpath = "//table//th")
//	List<WebElement> headers;
//
//	@FindBy(xpath = "//table//tr")
//	List<WebElement> rows;
//
//	public void checkColumnAndFilter(int columnIndex) {
//		boolean isBlank = true;
//
//		// Loop through rows to get the column cells
//		for (WebElement row : rows) {
//			List<WebElement> cells = row.findElements(By.tagName("td")); // get all cells in the row
//			if (!cells.get(columnIndex - 1).getText().trim().isEmpty()) {
//				isBlank = false;
//				break;
//			}
//		}
//
//		// Click the filter icon if blank
//		if (isBlank) {
//			WebElement filterIcon = headers.get(columnIndex - 1).findElement(By.className("filter-icon"));
//			filterIcon.click();
//		}
//	}

	public void scrollDownByPixels(int pixels) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, " + pixels + ")");
	}

	public void scrollUpByPixels(int pixels) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, -" + pixels + ")");
	}

	@FindBy(tagName = "body")
	WebElement pageBody;

	public void refreshPage() {
		driver.navigate().refresh();
	}

	@FindBy(xpath = "//div[@class='dx-scrollable-scroll']//div[@class='dx-scrollable-scroll-content']")
	private WebElement horizontalScrollbar;

	public void scrollRightByDrag(int pixels) {
		Actions actions = new Actions(driver);
		// Click and hold scrollbar, move right by pixels, then release
		actions.clickAndHold(horizontalScrollbar).moveByOffset(pixels, 0).release().perform();
	}

	@FindBy(xpath = "//li[@aria-label='Department Approved by']//div[@role='checkbox']")
	private WebElement departmentApprovedByCheckbox;

	public void selectDepartmentApprovedBy() {

		String cls = departmentApprovedByCheckbox.getAttribute("class");

//	    // do nothing if disabled
//	    if (cls.contains("dx-state-disabled") || cls.contains("dx-state-readonly")) {
//	        return;
//	    }

		// click only if not already selected
		if (!cls.contains("dx-checkbox-checked")) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", departmentApprovedByCheckbox);
		}

//	    if (!departmentApprovedByCheckbox
//	            .getAttribute("class")
//	            .contains("dx-checkbox-checked")) {
//	        departmentApprovedByCheckbox.click();
//	    }
	}

	@FindBy(xpath = "//li[@aria-label='Department Rejected by']//div[@role='checkbox']")
	private WebElement departmentRejectedByCheckbox;

	public void selectDepartmentRejectedBy() {
		String cls = departmentRejectedByCheckbox.getAttribute("class");

		if (!cls.contains("dx-checkbox-checked")) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", departmentRejectedByCheckbox);
		}
	}

	@FindBy(xpath = "//li[@aria-label='Department Rejected Date']//div[@role='checkbox']")
	private WebElement departmentRejectedDateCheckbox;

	public void selectdepartmentRejectedDate() {

		String cls = departmentRejectedDateCheckbox.getAttribute("class");

		if (!cls.contains("dx-checkbox-checked")) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", departmentRejectedDateCheckbox);
		}

	}

	@FindBy(xpath = "//li[@aria-label='Department Approved Date']//div[@role='checkbox']")
	private WebElement departmentApprovedDateCheckbox;

	public void selectdepartmentApprovedDate() {
		String cls = departmentApprovedDateCheckbox.getAttribute("class");

		if (!cls.contains("dx-checkbox-checked")) {

			((JavascriptExecutor) driver).executeScript("arguments[0].click();", departmentApprovedDateCheckbox);
		}
	}

	@FindBy(xpath = "//button[@id='addButton']")
	WebElement addbtn;

	public void clkAddButton() {
		wait.until(ExpectedConditions.visibilityOf(addbtn));
		addbtn.click();
	}

	@FindBy(xpath = "//table[@id='ddlInventryType']")
	WebElement clkItemType;

	public void selectItemTypefield() {
		wait.until(ExpectedConditions.visibilityOf(clkItemType));
		clkItemType.click();
	}

	@FindBy(id = "ddlInventryType_DDD_L_LBI1T0")
	WebElement nonInventoryOption;

	public void selectNonInventory() {
		wait.until(ExpectedConditions.visibilityOf(nonInventoryOption));
		nonInventoryOption.click();
	}

	@FindBy(xpath = "//span[normalize-space()='New']")
	WebElement newBtn;

	public void clkNewButton() {
		wait.until(ExpectedConditions.visibilityOf(newBtn));
		newBtn.click();
	}

	@FindBy(xpath = "//*[@id=\"purchaseIndentItemViewModel_DXDataRow-1\"]/td[8]")
	WebElement itemCodeCell;

	public void clkItemCode() {
		wait.until(ExpectedConditions.elementToBeClickable(itemCodeCell));
		itemCodeCell.click();
	}

	@FindBy(xpath = "//*[@id=\"ddlItem_I\"]")
	WebElement itemCodeEnter;

	public void enterItemCode() {
		wait.until(ExpectedConditions.elementToBeClickable(itemCodeEnter));
		itemCodeEnter.sendKeys("edp_001");
	}

	@FindBy(xpath = "//*[@id=\"ddlItem_DDD_L_LBI0T0\"]")
	WebElement selectItem;

	public void selectItemCode() {
		wait.until(ExpectedConditions.visibilityOf(selectItem));
		selectItem.click();
	}

	@FindBy(xpath = "//*[@id=\"purchaseIndentItemViewModel_DXDataRow-1\"]/td[9]")
	WebElement descriptionField;

	public void clkDescField() {
		wait.until(ExpectedConditions.visibilityOf(descriptionField));
		descriptionField.click();
	}

//	@FindBy(xpath = "//*[@id=\"purchaseIndentItemViewModel\"]/tbody/tr/td/div[1]")
//	private WebElement itemhorizontalScrollbar;
//
//	public void scrollItemRight(int pixels) {
//		Actions actions = new Actions(driver);
//		actions.clickAndHold(itemhorizontalScrollbar).moveByOffset(pixels, 0).release().perform();
//	}

	@FindBy(xpath = "//*[@id=\"purchaseIndentItemViewModel_DXDataRow-1\"]/td[18]")
	WebElement qtyField;

	public void clkQtyField() {
		wait.until(ExpectedConditions.visibilityOf(qtyField));
		qtyField.click();
	}

	@FindBy(xpath = "//*[@id=\"purchaseIndentItemViewModel_DXEditor17_I\"]")
	WebElement qtyValue;

	public void enterQtyValue() {
		wait.until(ExpectedConditions.visibilityOf(qtyValue));
		qtyValue.sendKeys("100");
	}

	@FindBy(xpath = "//*[@id=\"purchaseIndentItemViewModel_DXDataRow-1\"]/td[19]")
	WebElement devlieryDateField;

	public void clkDeliveryDateField() {
		wait.until(ExpectedConditions.visibilityOf(devlieryDateField));
		devlieryDateField.click();
	}

	@FindBy(xpath = "//*[@id=\"purchaseIndentItemViewModel_DXEditor18_B-1Img\"]")
	WebElement dateIcon;

	public void clkDateIcon() {
		wait.until(ExpectedConditions.visibilityOf(dateIcon));
		dateIcon.click();
	}

	@FindBy(xpath = "//button[@id='purchaseIndentItemViewModel_DXEditor18_DDD_C_BT']")
	WebElement todayDate;

	public void clkTodayDate() {
		wait.until(ExpectedConditions.visibilityOf(todayDate));
		todayDate.click();
	}

	@FindBy(xpath = "//*[@id=\"txtIndentNo_I\"]")
	WebElement clkEnquiryNo;

	public void clkEnquriyNumber() {
		wait.until(ExpectedConditions.visibilityOf(clkEnquiryNo));
		clkEnquiryNo.click();
		clkEnquiryNo.sendKeys(Keys.CONTROL, "a");
		clkEnquiryNo.sendKeys(Keys.CONTROL, "c");
	}

	@FindBy(xpath = "//*[@id=\"btnConfirm\"]")
	WebElement confirmBtn;

	public void clkConfirmBtn() {
		wait.until(ExpectedConditions.visibilityOf(confirmBtn));
		confirmBtn.click();
	}

	@FindBy(xpath = "/html/body/div[5]/div[7]/div/button")
	WebElement yesBtn;

	public void clkYesBtn() {
		wait.until(ExpectedConditions.visibilityOf(yesBtn));
		yesBtn.click();
	}

	@FindBy(xpath = "/html/body/div[5]/div[7]/div")
	WebElement okBtn;

	public void clkOkBtn() {
		wait.until(ExpectedConditions.visibilityOf(okBtn));
		okBtn.click();
	}

	@FindBy(xpath = "//*[@id=\"btnBack\"]")
	WebElement backBtn;

	public void clkBackButton() {
		wait.until(ExpectedConditions.visibilityOf(backBtn));
		backBtn.click();
	}

	@FindBy(xpath = "//*[@id=\"radMyApprovalQueue\"]")
	WebElement myApprovalQueue;

	public void clkMyapprovalQueue() {
		wait.until(ExpectedConditions.visibilityOf(myApprovalQueue));
		myApprovalQueue.click();
	}

	@FindBy(xpath = "//*[@id=\"PurchaseIndentListGrid\"]/div/div[4]/div/div/div[3]/div[3]/div/div/div/input")
	WebElement searchField;

	public void clkSearchField() {
		wait.until(ExpectedConditions.visibilityOf(searchField));
		searchField.click();
		searchField.sendKeys(Keys.CONTROL, "v");
	}

	@FindBy(xpath = "//*[@id=\"PurchaseIndentListGrid\"]/div/div[6]/div/div/div[1]/div/table/tbody/tr[1]/td[1]/div/div")
	WebElement checkBox;

	public void clkCheckBox() {
		wait.until(ExpectedConditions.visibilityOf(checkBox));
		checkBox.click();
	}

	@FindBy(xpath = "//*[@id=\"PurchaseIndentListGrid\"]/div/div[4]/div/div/div[3]/button[1]")
	WebElement completeBtn;

	public void clkCompleteBtn() {
		wait.until(ExpectedConditions.visibilityOf(completeBtn));
		completeBtn.click();
	}

	@FindBy(xpath = "//div[@class='row']//button[@class='WFSubStatusButton_4'][normalize-space()='Complete']")
	WebElement selectComBtn;

	public void clkComButton() {
		wait.until(ExpectedConditions.visibilityOf(selectComBtn));
		selectComBtn.click();
	}

	@FindBy(xpath = "//div[@class='dx-toolbar-after']//button[@class='WFSubStatusButton_1'][normalize-space()='Approve']")
	WebElement selectApprovedBtn;

	public void clkApprovedButton() {
		wait.until(ExpectedConditions.visibilityOf(selectApprovedBtn));
		selectApprovedBtn.click();
	}

	@FindBy(xpath = "//div[@class='row']//button[@class='WFSubStatusButton_1'][normalize-space()='Approve']")
	WebElement clkapproveBtn;

	public void clkApprovedButtonPopup() {
		wait.until(ExpectedConditions.visibilityOf(clkapproveBtn));
		clkapproveBtn.click();
	}

	@FindBy(xpath = "//tr[contains(@class,'dx-data-row')]//td[@aria-colindex='88']")
	List<WebElement> departmentApprovedByColumn;

	public String isAnyDepartmentApprovedByPresent() {
		for (WebElement cell : departmentApprovedByColumn) {
			String value = cell.getText().trim();
			System.out.println("Captured value: [" + value + "]");

			if (!value.isEmpty()) {
				return "Department Approved By column has data for selected PO Indent";
			}
		}
		return "Department Approved By column is empty for selected PO Indent";
	}

	@FindBy(xpath = "//tr[contains(@class,'dx-data-row')]//td[@aria-colindex='89']")
	List<WebElement> departmentApprovedDateColumn;

	public String isAnyDepartmentApprovedDatePresent() {
		for (WebElement cell : departmentApprovedDateColumn) {
			String value = cell.getText().trim();
			System.out.println("Captured value: [" + value + "]");

			if (!value.isEmpty()) {
				return "Department Approved Date column has data for selected PO Indent";
			}
		}
		return "Department Approved Date column is empty for selected PO Indent";
	}

//	@FindBy(xpath = "//tr[contains(@class,'dx-data-row')]//td[@aria-colindex='92']")
//	List<WebElement> departmentRejectedByCells;
//
//	public String verifyRejectedByForFilteredIndent() {
//
//		if (departmentRejectedByCells.isEmpty()) {
//			return "No rows found after filtering PO Indent";
//		}
//
//		for (WebElement cell : departmentRejectedByCells) {
//
//			String value = cell.getText().replace("\u00A0", "") // remove non-breaking space
//					.trim();
//
//			System.out.println("Rejected By value: [" + value + "]");
//
//			if (!value.isEmpty()) {
//				return "Department Rejected By column has data for filtered PO Indent";
//			}
//		}
//
//		return "Department Rejected By column is empty for filtered PO Indent";
//	}

//	@FindBy(xpath = "//*[@id=\"dx-col-277\"]/div[2]")
//	List<WebElement> departmentCells;
//
//	public String checkDepartmentRejectedByColumn() {
//		if (departmentCells == null || departmentCells.isEmpty()) {
//			return "Department Rejected By column UI data is NOT displayed";
//		} else {
//			return "Department Rejected By column UI data is displayed";
//		}
//	}

//	@FindBy(xpath = "//tr[contains(@class,'dx-data-row')]/td[91]")
//	List<WebElement> departmentCells;
//
//	public String checkDepartmentRejectedByColumn() {
//		if (departmentCells == null || departmentCells.isEmpty()) {
//			return "Department Rejected By column UI data is NOT displayed";
//		}
//
//		for (WebElement cell : departmentCells) {
//			String value = cell.getText().trim();
//			if (!value.isEmpty()) {
//				return "Department Rejected By column UI data is displayed";
//			}
//		}
//
//		return "Department Rejected By column UI data is NOT displayed";
//	}

	@FindBy(xpath = "//tr[contains(@class,'dx-data-row')]//td[@aria-colindex='91']")
	List<WebElement> departmentCells;

	public String isAnyDepartmentRajectedByPresent() {
		for (WebElement cell : departmentCells) {
			String value = cell.getText().trim();
			System.out.println("Captured value: [" + value + "]");

			if (!value.isEmpty()) {
				return "Department Rajected By column has data for selected PO Indent";
			}
		}
		return "Department Rajected By column is empty for selected PO Indent";
	}

	@FindBy(xpath = "//tr[contains(@class,'dx-data-row')]//td[@aria-colindex='90']")
	List<WebElement> departmentRajectedDateColumn;

	public String isAnyDepartmentRajectedDatePresent() {
		for (WebElement cell : departmentRajectedDateColumn) {
			String value = cell.getText().trim();
			System.out.println("Captured value: [" + value + "]");

			if (!value.isEmpty()) {
				return "Department Rajected Date column has data for selected PO Indent";
			}
		}
		return "Department Rajected Date column is empty for selected PO Indent";
	}

	@FindBy(xpath = "//div[@class='dx-scrollable-scroll']//div[@class='dx-scrollable-scroll-content']")
	private WebElement lefthorizontalScrollbar;

	public void scrollLeftByDrag(int pixels) {
		Actions actions = new Actions(driver);
		// Click and hold scrollbar, move right by pixels, then release
		actions.clickAndHold(lefthorizontalScrollbar).moveByOffset(-pixels, 0).release().perform();
	}

	@FindBy(xpath = "//*[@id=\"PurchaseIndentListGrid\"]/div/div[4]/div/div/div[3]/button[2]")
	WebElement selectrejectbtn;

	public void clkRejectedButton() {
		wait.until(ExpectedConditions.visibilityOf(selectrejectbtn));
		selectrejectbtn.click();
	}

	@FindBy(xpath = "//textarea[@class='actionComments' and @wfsubstatusid='2']")
	WebElement clkCommand;

	public void clkCommandText() {
	    wait.until(ExpectedConditions.elementToBeClickable(clkCommand));

	    clkCommand.click();
	    clkCommand.clear();
	    clkCommand.sendKeys("Test");
	}


	@FindBy(xpath = "//button[@clickedsubstatus='Reject']")
	WebElement clkReject;

	public void clkRejectButtonPopup() {
		wait.until(ExpectedConditions.visibilityOf(clkReject));
		clkReject.click();
	}

//	@FindBy(xpath = "//*[@id=\"txtRemarks\"]")
//	WebElement remarksField;
//	
//	public void clkremarkValue() {
//		wait.until(ExpectedConditions.visibilityOf(remarksField));
//		remarksField.click();
//	}
//	
//	@FindBy(xpath = "//*[@id=\"txtRemarks_I\"]")
//	WebElement remarkValues;
//	
//	public void enterremarkValue() {
//		wait.until(ExpectedConditions.visibilityOf(remarkValues));
//		remarkValues.sendKeys("test");
//	}
//	

//	@FindBy(xpath = "//tbody/tr/td[89]")   // column cells (example: 5th column)
//	private List<WebElement> departmentApprovedByCells;
//
//	@FindBy(xpath = "//td[@id='dx-col-274']//span[@class='dx-header-filter dx-header-filter-empty']")
//	private WebElement departmentApprovedByFilterIcon;
//	
//	public void clickFilterIfDepartmentApprovedByBlank() {
//
//	    boolean isBlank = true;
//
//	    for (WebElement cell : departmentApprovedByCells) {
//	        if (!cell.getText().trim().isEmpty()) {
//	            isBlank = false;
//	            break;
//	        }
//	    }
//
//	    if (isBlank) {
//	        ((JavascriptExecutor) driver)
//	                .executeScript("arguments[0].click();",
//	                        departmentApprovedByFilterIcon);
//	    }
//	}
//	
	public void zoomOutthePage() throws InterruptedException {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		// Zoom out 3 times (each step reduce 10%)
		double zoomLevel = 1.0; // initial zoom = 100%
		for (int i = 0; i < 2; i++) {
			zoomLevel -= 0.1; // reduce by 10%
			js.executeScript("document.body.style.zoom='" + zoomLevel + "'");
			Thread.sleep(200); // optional pause
		}

//		Actions act = new Actions(driver);
//		for (int i = 0; i < 3; i++) {  // zoom out 3 times
//		    act.keyDown(Keys.CONTROL)
//		           .sendKeys("-")
//		           .keyUp(Keys.CONTROL)
//		           .perform();
//		    Thread.sleep(200); // small pause between zoom steps
//		}
//		Actions act = new Actions(driver);
//		act.keyDown(Keys.CONTROL).sendKeys("-").keyUp(Keys.CONTROL).perform();

		// }

//	public void expandPopup() {
//	    Actions actions = new Actions(driver);
//
//	    // Drag in small steps to expand downward gradually
//	    for (int i = 0; i < 10; i++) { // 10 steps
//	        actions.clickAndHold(resizeHandle)
//	               .moveByOffset(0, 50) // move down 50 pixels each step
//	               .release()
//	               .perform();
//	        try { Thread.sleep(100); } catch (InterruptedException e) {}
//	    }
//	}

	}

}
