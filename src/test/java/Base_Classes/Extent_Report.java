package Base_Classes;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Extent_Report {
	
	
	public static ExtentReports getReport() {
		String reportPath= System.getProperty("user.dir")+ "/target/Test Report/report.html";
		ExtentSparkReporter reporter= new ExtentSparkReporter(reportPath);
		reporter.config().setReportName("test sample report");
		reporter.config().setDocumentTitle("test report title");
		ExtentReports extent= new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Software Test Engineer", "Vijay Bisth");
		return extent;
	}

}
