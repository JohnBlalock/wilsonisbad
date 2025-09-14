import javafx.scene.shape.Circle;

import java.util.ArrayList;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //distanceTest();
        //testClosestPoint();
        FindPoints();
        //testBottomClosestPoint();
    }
    public static void FindPoints()
    {
        ArrayList<Double> test = CircleTest.findx();
        System.out.println(test.getFirst());
        System.out.println(test.getLast());
        System.out.print(test.size());
    }
    //BottomClosetPointWorks
    public static void testBottomClosestPoint()
    {
        double[] value = new double[]{.5,0};
        var closePoint= CircleTest.Bottomclosestpoint(value);
        System.out.println("x: " + closePoint[0] + " y: " + closePoint[1]);
    }
    //ClosestPoint works
    public static void testClosestPoint()
    {
        double[] value = new double[]{.5,0};
        var closePoint= CircleTest.topclosestpoint(value);
        System.out.println("x: " + closePoint[0] + " y: " + closePoint[1]);

    }
    //Distance Test works
    public static void distanceTest()
    {
        double[][] test = new double[10][2];
        for(int x = 0; x< test.length; x++)
        {
            test[x][0] = x;
            test[x][1] = Math.random()*10;
        }
        double[] orgin = new double[]{0,0};
        for(int x = 0; x< test.length; x++)
        {
            System.out.println("x: " + x + " y: " + test[x][1]);
            var distanceFromOrgin = CircleTest.distanceBetweenPoints(orgin,test[x]);
            System.out.println("The Distance from the orgin is " + distanceFromOrgin);
        }
    }
}