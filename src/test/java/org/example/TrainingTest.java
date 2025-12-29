package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

@DisplayName("Assignment tests")
public class TrainingTest {

    @DisplayName("Test for void returnType")
    @Test
    public void testVoidMethod(){
        Training trainingMock=mock(Training.class);
        trainingMock.abc();
        verify(trainingMock).abc();

    }

    @Test
    public void testMethodCallCount(){
   Training trainingMock=mock(Training.class);
   for(int i=1;i<=5;i++){
       trainingMock.abc();
   }
   verify(trainingMock,times(5)).abc();


    }
}
