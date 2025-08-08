package demo1;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AnnotationsExample {

@Test(priority=2)
public void tc1() {
	System.out.println("Test Case 1");
}

@Test
public void tc2() {
	System.out.println("Test Case 2");
}

@Test(priority=1)
public void tc3() {
	System.out.println("Test Case 3");
}

@BeforeMethod
public void openBrowser() {
	System.out.println("Open Browser");
}


@AfterMethod
public void closeBrowser() {
	System.out.println("Close Browser");
}

@BeforeTest
public void open() {
	System.out.println("Open");
}

@AfterTest
public void close() {
	System.out.println("close");
}
}
