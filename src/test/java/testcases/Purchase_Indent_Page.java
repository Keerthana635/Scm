package testcases;

import java.time.Duration;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import base.BaseClass;
import pageObject.PurchaseIndentPage;

public class Purchase_Indent_Page extends BaseClass {

	PurchaseIndentPage Purchaseindent;

	@Test
	public void PurchaseIndentPage() throws InterruptedException {

		performLogin();

		Purchaseindent = new PurchaseIndentPage(driver);
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Purchaseindent.clkInventory();
		Thread.sleep(3000);
		Purchaseindent.clkIndentOption();
		Thread.sleep(3000);
//		Purchaseindent.clkColumnChooser();
//		Thread.sleep(3000);
		Purchaseindent.scrollDownByPixels(300);
		Thread.sleep(3000);
//		Purchaseindent.expandPopup();		
//		Thread.sleep(3000);
//		Purchaseindent.clkCloseIcon();
//		Thread.sleep(3000);
		Purchaseindent.scrollDownByPixels(300);
		Thread.sleep(3000);
		Purchaseindent.clkFiveItemOption();
//		Thread.sleep(3000);
//		Purchaseindent.zoomOutthePage();
		Thread.sleep(3000);
		Purchaseindent.scrollUpByPixels(1000);
		Thread.sleep(3000);
		Purchaseindent.clkShowAllTab();
		Thread.sleep(3000);
		Purchaseindent.refreshPage();
		Thread.sleep(3000);
		Purchaseindent.scrollRightByDrag(1500);
		Thread.sleep(3000);
		Purchaseindent.clkColumnChooser();
		Thread.sleep(3000);
		Purchaseindent.selectDepartmentApprovedBy();
		Thread.sleep(3000);
		Purchaseindent.selectDepartmentRejectedBy();
		Thread.sleep(3000);
		Purchaseindent.selectdepartmentRejectedDate();
		Thread.sleep(3000);
		Purchaseindent.selectdepartmentApprovedDate();
		Thread.sleep(3000);
		Purchaseindent.clkCloseIcon();
		Thread.sleep(3000);
		Purchaseindent.clkAddButton();
		Thread.sleep(3000);
//		Purchaseindent.zoomOutthePage();
//		Thread.sleep(3000);
		Purchaseindent.selectItemTypefield();
		Thread.sleep(3000);
		Purchaseindent.selectNonInventory();
		Thread.sleep(3000);
		Purchaseindent.clkNewButton();
		Thread.sleep(3000);
		Purchaseindent.clkItemCode();
		Thread.sleep(3000);
		Purchaseindent.enterItemCode();
		Thread.sleep(3000);
		Purchaseindent.selectItemCode();
		Thread.sleep(3000);
		Purchaseindent.clkDescField();
//		Thread.sleep(3000);
//		Purchaseindent.scrollItemRight(500);
//		Thread.sleep(3000);
//		Purchaseindent.scrollDownByPixels(300);
//		Thread.sleep(3000);
//		Purchaseindent.clkremarkValue();
//		Thread.sleep(3000);
//		Purchaseindent.enterremarkValue();
		Thread.sleep(3000);
		Purchaseindent.clkQtyField();
		Thread.sleep(3000);
		Purchaseindent.enterQtyValue();
		Thread.sleep(3000);
		Purchaseindent.clkDeliveryDateField();
		Thread.sleep(3000);
		Purchaseindent.clkDateIcon();
		Thread.sleep(3000);
		Purchaseindent.clkTodayDate();
		Thread.sleep(3000);
		Purchaseindent.clkEnquriyNumber();
		Thread.sleep(3000);
		Purchaseindent.scrollDownByPixels(300);
		Thread.sleep(3000);
		Purchaseindent.clkConfirmBtn();
		Thread.sleep(3000);
		Purchaseindent.clkYesBtn();
		Thread.sleep(8000);
		Purchaseindent.clkOkBtn();
		Thread.sleep(3000);
		Purchaseindent.scrollDownByPixels(300);
		Thread.sleep(3000);
		Purchaseindent.clkBackButton();
		Thread.sleep(3000);
		Purchaseindent.clkMyapprovalQueue();
		Thread.sleep(3000);
		Purchaseindent.clkSearchField();
		Thread.sleep(3000);
		Purchaseindent.scrollRightByDrag(1500);
		Thread.sleep(3000);
		PurchaseIndentPage purchaseIndentPage = new PurchaseIndentPage(driver);
		String message = purchaseIndentPage.isAnyDepartmentApprovedByPresent();
		System.out.println(message);
		Thread.sleep(3000);
		PurchaseIndentPage purchaseIndentPage1 = new PurchaseIndentPage(driver);
		String message1 = purchaseIndentPage1.isAnyDepartmentApprovedDatePresent();
		System.out.println(message1);
		Thread.sleep(3000);
		Purchaseindent.scrollLeftByDrag(1500);
		Thread.sleep(3000);
		Purchaseindent.clkCheckBox();
		Thread.sleep(3000);
		Purchaseindent.clkCompleteBtn();
		Thread.sleep(3000);
		Purchaseindent.clkComButton();
		Thread.sleep(3000);
		Purchaseindent.clkCheckBox();
		Thread.sleep(3000);
		Purchaseindent.clkApprovedButton();
		Thread.sleep(3000);
		Purchaseindent.clkApprovedButtonPopup();
		Thread.sleep(3000);
		Purchaseindent.scrollRightByDrag(1500);
		Thread.sleep(3000);
		PurchaseIndentPage purchaseIndentPage2 = new PurchaseIndentPage(driver);
		String message2 = purchaseIndentPage2.isAnyDepartmentApprovedByPresent();
		System.out.println(message2);
		
		PurchaseIndentPage purchaseIndentPage3 = new PurchaseIndentPage(driver);
		String message3 = purchaseIndentPage3.isAnyDepartmentApprovedDatePresent();
		System.out.println(message3);

		PurchaseIndentPage purchaseIndentPage4 = new PurchaseIndentPage(driver);
		String message4 = purchaseIndentPage4.isAnyDepartmentRajectedByPresent();
		System.out.println(message4);
		
		PurchaseIndentPage purchaseIndentPage5 = new PurchaseIndentPage(driver);
		String message5 = purchaseIndentPage5.isAnyDepartmentRajectedDatePresent();
		System.out.println(message5);
		Thread.sleep(3000);
		Purchaseindent.scrollLeftByDrag(1500);
		Thread.sleep(3000);
		Purchaseindent.clkCheckBox();
		Thread.sleep(3000);
		Purchaseindent.clkRejectedButton();
		Thread.sleep(3000);
		Purchaseindent.scrollDownByPixels(300);
		Thread.sleep(3000);
		Purchaseindent.clkCommandText();
		Thread.sleep(3000);
		Purchaseindent.clkRejectButtonPopup();		
		Thread.sleep(3000);
		Purchaseindent.clkCheckBox();
		Thread.sleep(3000);
		Purchaseindent.clkRejectedButton();
		Thread.sleep(3000);
		Purchaseindent.clkCommandText();
		Thread.sleep(3000);
		Purchaseindent.clkRejectButtonPopup();
		Thread.sleep(3000);
		Purchaseindent.scrollRightByDrag(1500);
		PurchaseIndentPage purchaseIndentPage6 = new PurchaseIndentPage(driver);
		String message6 = purchaseIndentPage6.isAnyDepartmentRajectedByPresent();
		System.out.println(message6);
		
		PurchaseIndentPage purchaseIndentPage7 = new PurchaseIndentPage(driver);
		String message7 = purchaseIndentPage7.isAnyDepartmentRajectedDatePresent();
		System.out.println(message7);

	}

}
