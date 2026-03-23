import java.util.Random;
import java.util.Scanner;

public class ArrayStuff {
    static void main() {
        boolean numFound = false;
        int total = 0;
        int [] dataPoints = new int[100];
        Scanner in = new Scanner(System.in);
        Random random = new Random();
        for (int i = 0; i< dataPoints.length;i++){
            dataPoints[i]=random.nextInt(100)+1;
        }
        for(int i=0; i<dataPoints.length; i++){
            System.out.print(dataPoints[i]);
            System.out.print(" | ");
        }
        for(int i=0; i< dataPoints.length;i++){
            total += dataPoints[i];
        }
        System.out.println();
        int average = total / dataPoints.length;
        System.out.println("The total of the array is "+ total);
        System.out.println("The average of the array is "+average);
        int repeat = 0;
        int num = SafeInput.getRangedInt(in,"Enter an integer",1,100);
        for(int i=0; i<dataPoints.length; i++){
            if(dataPoints[i] == num){
                repeat++;
            }
            else
                continue;
        }
        System.out.println("The number "+ num + " appears "+ repeat + " time[s] in the array!");

        int positionNum = SafeInput.getRangedInt(in, "Enter an int", 1,100);
        int position = 0;

        for(int i=0; i<dataPoints.length; i++){
            if(dataPoints[i] == positionNum){
                position = i+1;
                System.out.println("The number "+positionNum+" was found at array index " + position);
                numFound = true;
                break;
            }
        }
        if (!numFound){
            System.out.println("The number you entered was not in the array");
        }
        int min=dataPoints[0];
        int max=dataPoints[0];


        for(int i = 0; i<dataPoints.length;i++ ){
            if(dataPoints[i]< min){
                min = dataPoints[i];
            } else if (dataPoints[i]>max) {
                max = dataPoints[i];
            }else
                continue;
        }
        System.out.println("The max of the array is "+max+" and the min of the array is " +min);

       double theAverage = getAverage(dataPoints);
        System.out.println("The average of the array is "+theAverage);
    }
    public static double getAverage(int values[]){
       double sum = 0;
       for (int i=0; i<values.length;i++){
           sum += values[i];

       }
       return sum / values.length;

    }
}

