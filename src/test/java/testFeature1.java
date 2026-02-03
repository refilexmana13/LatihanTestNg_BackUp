import org.testng.Assert;
import org.testng.annotations.*;

public class testFeature1 {
    @BeforeSuite
    public void beforeSuite(){
        System.out.println("dieksekusi di before suite 1");
    }
    @AfterSuite
    public void afterSuite(){
        System.out.println("dieksekusi di after suite 1");
    }

    @BeforeTest
    public void beforeTest(){
        System.out.println("dieksekusi di before test 1");
    }
    @AfterTest
    public void afterTest(){
        System.out.println("dieksekusi di after test 1");
    }

    @BeforeClass
    public void beforeClass(){
        System.out.println("dieksekusi di before class 1");
    }

    @AfterClass
    public void afterClass(){
        System.out.println("dieksekusi di after class 1");
    }

    @BeforeMethod
    public void beforeMethod(){
        System.out.println("dieksekusi di before method 1");
    }

    @AfterMethod
    public void afterMethod(){
        System.out.println("dieksekusi di after method 1");

    }
    @Test
    public void testPenjumlahan() throws InterruptedException {
        Thread.sleep(4000);
        System.out.println("execute summation");
        Assert.assertEquals(10 + 10, 20);
    }

    @Test
    public void testPengurangan() throws InterruptedException {
        Thread.sleep(3000);
        System.out.println("execute subtraction");
        Assert.assertEquals(14, 20 - 6);
    }
}
