package BasicTest;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;

import org.junit.jupiter.api.*;

import Basic.Calculator;

public class CalculatorTest {

    Calculator calculator;

    @BeforeEach
    public void setUp() {
    	
        calculator = new Calculator();
        
    }

    
    
    @Disabled
    @DisplayName("Testing Add Method (Disabled Example)")
    @Test
    public void testAdd() {
    	
        int result = calculator.add(2, 5);
        
        assertEquals(7, result, "Addition should return 7");
        
    }
    

   
    @DisplayName("Testing Subtraction Method")
    @Test
    public void subTest() {
    	
        int actualResult = calculator.subtract(2, 1);
        
        int expectedResult = 1;
        

        assertEquals(expectedResult, actualResult);
        
    }
    
    

    
    @DisplayName("Testing Not Equals Assertion")
    @Test
    public void testNotEquals() {
    	
        int result = calculator.add(2, 2);
        
        assertNotEquals(10, result, "Result should not be 10");
        
    }
    

    
    @DisplayName("Testing True/False Conditions")
    @Test
    public void testTrueFalse() {
    	
        assertTrue(calculator.add(1, 1) == 2, "Should be true");
        
        assertFalse(calculator.subtract(5, 10) > 0, "Should be false");
        
    }

    
    
    @DisplayName("Testing Null & Not Null")
    @Test
    public void testNullChecks() {
    	
        assertNotNull(calculator, "Calculator object should not be null");

        calculator = null;
        
        assertNull(calculator, "Now calculator should be null");
        
    }

    
    @DisplayName("Testing Exception Throwing")
    @Test
    public void testThrows() {
    	
        
        assertThrows(ArithmeticException.class,
                () -> calculator.divide(10, 0),
                "Should throw ArithmeticException");
        
    }

    
    @DisplayName("Testing Multiple Assertions Together")
    @Test
    public void testAssertAll() {
    	
        assertAll("Multiple Calculator Tests",

                // Grouped assertions
                () -> assertEquals(4, calculator.add(2, 2)),
                () -> assertEquals(0, calculator.subtract(2, 2)),
                () -> assertTrue(calculator.add(3, 3) == 6),
                () -> assertNotEquals(5, calculator.add(3, 3))
        );
        
    }

    
    @DisplayName("Testing Timeout Method")
    @Test
    public void testTimeout() {

    	
        assertTimeout(Duration.ofMillis(200), () -> {
            // Simulate light work, OR call a slow method if exists
            Thread.sleep(100);
        }, "Should complete within 200ms");
        
    }

    @AfterEach
    public void cleanUp() {
        calculator = null;
    }
}
