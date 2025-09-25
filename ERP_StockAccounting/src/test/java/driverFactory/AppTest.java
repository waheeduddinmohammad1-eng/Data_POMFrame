package driverFactory;

import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.pageClasses.AddCustomer;
import com.pageClasses.AddSupplier;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import utils.AppUtil;
import utils.ExcelFileUtil;

public class AppTest extends AppUtil{

	String fileInputpath ="./DataTables/ERPData.xlsx";
	String supplierResults ="./DataTables/Supplier.xlsx";
	String customerResults ="./DataTables/Customer.xlsx";
	
	ExtentReports  reports;
	ExtentTest    logger;
		ExcelFileUtil xl;
	
	@Test(priority = 0,enabled = true)
	
	public void verify_Supplier() throws Throwable
	{
		//generate Extent reports
		reports = new ExtentReports ("./target/ExtentReports/supplier.html");
		xl = new ExcelFileUtil(fileInputpath);
		
		int rc = xl.rowCount("SupplierData");
		Reporter.log("No of rows in supplier sheet "+ rc,true);
		for(int i=1; i<=rc;i++)
		{
			logger = reports.startTest("Verify Supplier");
			logger.assignAuthor("Waheed");
			
			
			String sname =xl.getCelldata("SupplierData", i, 0);
			String address =xl.getCelldata("SupplierData", i, 1);
			String city =xl.getCelldata("SupplierData", i, 2);
			String country =xl.getCelldata("SupplierData", i, 3);
			String cperson =xl.getCelldata("SupplierData", i, 4);
			String pnumber =xl.getCelldata("SupplierData", i, 5);
			String email =xl.getCelldata("SupplierData", i, 6);
			String mnumber =xl.getCelldata("SupplierData", i, 7);
			String notes =xl.getCelldata("SupplierData", i, 8);
			
			AddSupplier sup = PageFactory.initElements(driver, AddSupplier.class);
			
			boolean res = sup.validate_supplier(sname, address, city, country, cperson, pnumber, email, mnumber, notes);
		
			logger.log(LogStatus.INFO,sname+"      "+address+"   "+city+"    "+country+"  "+cperson+"      "+pnumber+"  "+pnumber+"         "+email+"      "+mnumber+"          "+notes);
			if(res)
			{
				logger.log(LogStatus.PASS, "Add supplier Succes");
				xl.setCelldata("SupplierData",  i, 9, "Pass", supplierResults);
			}
			else
			{
				logger.log(LogStatus.FAIL, "Add Supplier UnSucces");
				xl.setCelldata("SupplierData",  i, 9, "Fail", supplierResults);
			}

			
			reports.endTest(logger);
			reports.flush();
			
						
		}
	}
	
	@Test(priority = 1,enabled = true)

	public void verifyCustomer() throws Throwable
	{
		//generate Extent reports
				reports = new ExtentReports ("./target/ExtentReports/customer.html");
		xl = new ExcelFileUtil(fileInputpath);
		int rc= xl.rowCount("CustomerData");
		Reporter.log("No of rows in customer sheet "+rc, true);
		for(int i=1; i<=rc; i++)
		{
			
			logger =reports.startTest("Verify Customer");
			logger.assignAuthor("Waheed");
			
			String cname =xl.getCelldata("CustomerData", i, 0);
			String address =xl.getCelldata("CustomerData", i, 1);
			String city =xl.getCelldata("CustomerData", i, 2);
			String country =xl.getCelldata("CustomerData", i, 3);
			String cperson =xl.getCelldata("CustomerData", i, 4);
			String pnumber =xl.getCelldata("CustomerData", i, 5);
			String email =xl.getCelldata("CustomerData", i, 6);
			String mnumber =xl.getCelldata("CustomerData", i, 7);
			String notes =xl.getCelldata("CustomerData", i, 8);
			
			AddCustomer cus = PageFactory.initElements(driver,AddCustomer.class);
			boolean res = cus.vaidate_customer(cname, address, city, country, cperson, pnumber, email, mnumber, notes);
			logger.log(LogStatus.INFO,cname+"   "+address+"  "+city+"   "+country+"   "+cperson+"   "+pnumber+"   "+email+"  "+mnumber+"   "+notes);

			if(res)
			{
				logger.log(LogStatus.PASS, "Add Customer Succes");
				xl.setCelldata("CustomerData",  i, 9, "Pass",customerResults);
			}
			else
			{
				logger.log(LogStatus.FAIL, "Add Customer UnSucces");
				xl.setCelldata("CustomerData",  i, 9, "Fail",customerResults);
			}

			
			reports.endTest(logger);
			reports.flush();
		}
		
	}
}
	
	
	
	
	
	
	
	
	
	
	

