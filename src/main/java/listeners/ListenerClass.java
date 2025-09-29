package listeners;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
public class ListenerClass implements ITestListener
{

        @Override
        public void onTestStart(ITestResult result) {
            System.out.println("TestingDocs>> onTestStart ::" + result.getMethod().getMethodName());
        }

        @Override
        public void onTestSuccess(ITestResult result) {
            System.out.println("TestingDocs>> onTestSuccess ::" + result.getMethod()
                    .getMethodName());
        }

        @Override
        public void onTestFailure(ITestResult result) {
            System.out.println("TestingDocs>> onTestFailure ::" + result.getMethod()
                    .getMethodName());
        }

        @Override
        public void onTestSkipped(ITestResult result) {
            System.out.println("TestingDocs>> onTestSkipped ::" + result.getMethod()
                    .getMethodName());
        }

        @Override
        public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
            System.out.println("TestingDocs>> onTestFailedButWithinSuccessPercentage ::" + result.getMethod()
                    .getMethodName());
        }

        @Override
        public void onStart(ITestContext context) {
            System.out.println("TestingDocs>> OnStart ::" + context.getName());
        }

        @Override
        public void onFinish(ITestContext context) {
            System.out.println("****************TestRun Report Header ********************" );
            System.out.println("Total Passed" + context.getPassedTests());
            System.out.println("Total Failed" + context.getFailedTests());
            System.out.println("Total Skipped" + context.getSkippedTests());
            System.out.println("*****************TestRun Report Footer ********************" );
        }
    }

