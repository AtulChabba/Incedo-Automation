package utils;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class Retry implements IRetryAnalyzer {

    int count = 0;
    int maxTry = 2;   // 🔥 total retries (2 = 3 attempts total)

    @Override
    public boolean retry(ITestResult result) {

        if (count < maxTry) {
            count++;
            return true;   // retry again
        }
        return false;      // stop retry
    }
}