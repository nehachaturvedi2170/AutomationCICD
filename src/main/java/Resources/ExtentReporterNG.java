package Resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.io.File;

public class ExtentReporterNG {

        public static ExtentReports getReportObject(){
            //need extentreport and ExtentSparkReporter object
            String path = System.getProperty("user.dir")+ File.separator+"reports"+File.separator+"index.html";
            ExtentSparkReporter reporter = new ExtentSparkReporter(path);
            reporter.config().setReportName("Web Automation Results ");
            reporter.config().setDocumentTitle("Test Results");

           ExtentReports extent = new ExtentReports();
            extent.attachReporter(reporter);
            extent.setSystemInfo("Tester" , "Neha Sharma");
           return extent;
        }

    }

