package TestListener;

import TestBase.Test_base;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listener implements ITestListener {
    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("TEST PASSED : " + result.getName());
        Test_base.quitDriver();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("TEST FAILED : " + result.getName());
        Test_base.quitDriver();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("TEST SKIPPED : " + result.getName());
        Test_base.quitDriver();
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("ALL TESTS FINISHED");
    }
}
