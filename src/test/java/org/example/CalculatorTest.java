package org.example;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.condition.EnabledOnJre;
import org.junit.jupiter.api.condition.EnabledOnOs;
import org.junit.jupiter.api.condition.JRE;
import org.junit.jupiter.api.condition.OS;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

@DisplayName("testing arithmetic operations")
@TestInstance(TestInstance.Lifecycle.PER_METHOD)
//By default for every method , it creates instances of CalculatorTest for every method,
//if i have 100 test methods, then it will create 100 CalculatorTest instance
public class CalculatorTest {
    static Calculator cal;
    @BeforeAll
    static void setUp(){
        cal=new Calculator();
        System.out.println("Created");
    }
    @BeforeEach
    void beforeEveryMethod(){
        System.out.println("Beofre every method");
    }

    @Test
    @Tag("math")
    public void testAdd(){
        int a=40;
        int b=30;
     int res=cal.add(a,b);
     assertEquals(70,res,"the sum of"+a+" "+b +"not resulting in" );
       // assertEquals(70,50+,"the sum of"+a+" "+b +"not resulting in" );


    }

    @Test
    @Tag("math")
    public void testSubtract(){
        int a=40;
        int b=30;
        int res=cal.subtract(a,b);
        assertEquals(10,res,"the sum of"+a+" "+b +"not resulting in" );
        // assertEquals(70,50+,"the sum of"+a+" "+b +"not resulting in" );

    }
    @Test
    public void testDiv(){
        assertThrows(ArithmeticException.class,()->cal.div(4,0));
    }

    @AfterEach
    void afterEachMethod(){
        System.out.println("after every method");
    }

    @AfterAll
    static void setDown(){
      cal=null;
        System.out.println("Cleared");
    }

    @Test
    @Disabled
    void test(){
        System.out.println("this will be in report but not executed");
    }

    @Test
    public void testForMultiple(){
        assertAll(
                ()->cal.add(3,4)

        );
        System.out.println("if one fails in between , it will not effect other, it will continue to run other tests");
    }

    @Test
    @EnabledOnOs(OS.WINDOWS)
    public void testDLL(){

    }

    @Test
    @EnabledOnOs({OS.MAC,OS.LINUX})
    public void testShellFile(){
        System.out.println("for certain OS we need to run the test");
    }

    @Test
    @Tag("os")
    @EnabledOnJre(JRE.JAVA_10)
    public void testLambda(){
        System.out.println("For certain version we need to run the test");
    }

    @Test
    public void testPartial(){
        assumeTrue(true);
    }

    //Executable type is a lambda function


}
