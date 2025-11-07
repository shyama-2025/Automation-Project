package junitpkg;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

public class AnnotationsPgm 
{
   @BeforeClass
    public static void method1()
   {
	   System.out.println("Before class annotation");
   }
   
   @Before
   public void method2()
   {
	   System.out.println("@befor annotation");
   }
   
   @Test
   public void method3()
   {
	   System.out.println("@Test 1");
   }
   
   @Test
   public void method4()
   {
	   System.out.println("@Test 2");
   }
   
   @After
   public void method5()
   {
	   System.out.println("@After annotation");
   }
   
   @AfterClass
   public static void method6()
   {
	   System.out.println("@AfterCLass annotation");
   }

}
