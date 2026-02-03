import org.testng.Assert;
import org.testng.annotations.*;

public class testFeature2 {
    @BeforeSuite
    public void beforeSuite(){
        System.out.println("dieksekusi di before suite");
    }
    @AfterSuite
    public void afterSuite(){
        System.out.println("dieksekusi di after suite");
    }

    @BeforeTest
    public void beforeTest(){
        System.out.println("dieksekusi di before test");
    }
    @AfterTest
    public void afterTest(){
        System.out.println("dieksekusi di after test");
    }

    @BeforeClass
    public void beforeClass(){
        System.out.println("dieksekusi di before class");
    }

    @AfterClass
    public void afterClass(){
        System.out.println("dieksekusi di after class");
    }

    @BeforeMethod
    public void beforeMethod(){
        System.out.println("dieksekusi di before method");
    }

    @AfterMethod
    public void afterMethod(){
        System.out.println("dieksekusi di after method");

    }
    @Test
    public void testPenjumlahan(){
        System.out.println("execute summation");
        Assert.assertEquals(10 + 10, 20);
    }

    @Test
    public void testPengurangan(){
        System.out.println("execute subtraction");
        Assert.assertEquals(14, 20 - 6);
    }
}
