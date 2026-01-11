package com.polis.utils;

import com.polis.base.BaseTest;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("Test Failed: " + result.getName());

        // marrim objektin e klases ku po ekzekutohet testi
        Object currentClass = result.getInstance();

        // kontrollojme nese klasa eshte femije i BaseTest qe te mund te therrasim metoden captureScreenshot
        if (currentClass instanceof BaseTest) {
            ((BaseTest) currentClass).captureScreenshot(result.getName());
        }
    }
}
