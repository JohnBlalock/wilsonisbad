import java.util.ArrayList;

public class CircleTest {
    static double epsilon = .00000000001;


    public static ArrayList<Double> findx()
    {
        ArrayList<Double> returnValues = new ArrayList<>();
        for(double i = .666817d; i < .667d; i += .00000000001)
        {

            var current = new double[]{i,0};
            var topPoint = topclosestpoint(current);
            var bottomPoint = Bottomclosestpoint(current);
            var topdistance = distanceBetweenPoints(current,topPoint);
            var bottomdistance = distanceBetweenPoints(current,bottomPoint);
            if(Math.abs(topdistance-bottomdistance) <= epsilon)
            {
                returnValues.add((Double) i);
                System.out.println("x: " + i );
                System.out.println("The r is " + topdistance+" and should equal "+ bottomdistance );
                System.out.println("r average: " + (topdistance+bottomdistance)/2 );
            }
        }
        return returnValues;
    }

    //top bound for the equation of the tangent line

    public static double[] topEquations(double x)
    {
        return new double[]{x , Math.pow(x,2)};
    }
    //bottom bound for the equation of the tangent line
    public static double[] botEquation(double x)
    {
        return new double[]{x , x*x - 1};
    }
    //finds the offset of the center of the circle h
    public static double findH(double x, double y,double r)
    {
        double b = -2*x;
        double c = (r*r) -(x*x)-(y*y);
        return quadraticEquation(1,b,c)[0];
    }
    //returns the values of x for the equation ax^2 +bx+c = 0.
    public static double[] quadraticEquation(double a,double b, double c)
    {
        double v = Math.sqrt((b * b) - (4 * a * c));
        double PostivereturnValue = ((-b)+ (double) v)/(2*a);
        double NegativereturnValue = ((-b)- (double) v)/(2*a);
        return new double[]{PostivereturnValue,NegativereturnValue};
    }
    //returns the x and y value for the closest point between some quadratic equation and point x,y
    //works Because I am goated

    public static double[] topclosestpoint(double[] point)
    {
        var min = 0d;
        double offsetx = .5;
        var searching = true;
        var mid = point[0];
        var next = topClosestPointHelper(point,offsetx,mid);
        var current = next;
        while(searching)
        {
                offsetx = offsetx/1.01;

            mid = next[0];
            current = topClosestPointHelper(point,offsetx,mid);
//            System.out.println("x: " + current[0]+ " y: "+ current[1]);
//            System.out.println("Y Should be " + current[0]*current[0]);
//            System.out.println(next[0]-current[0]);
            if (Math.abs(next[0]-current[0]) <= epsilon)
            {
                searching = false;
                return current;
            }
            next = current;

        }
        return  current;
    }
    //find the points on the top equation finds whether greater or less than
    public static double[] topClosestPointHelper(double[] point, double xoffset,double center)
    {
        var greaterPoint = topEquations(center + xoffset);
        var lesserPoint = topEquations(center - xoffset);
        var greater = distanceBetweenPoints(point,greaterPoint);
        var lesser = distanceBetweenPoints(point,lesserPoint);
        if(greater > lesser)
        {
            return lesserPoint;
        }
        else
        {
            return greaterPoint;
        }
    }
    public static double[] Bottomclosestpoint(double[] point)
    {
        var min = 0d;
        double offsetx = .5;
        var searching = true;
        var mid = point[0];
        var next = BottomClosestPointHelper(point,offsetx,mid);
        var current = next;
        while(searching)
        {
            offsetx = offsetx/1.01;

            mid = next[0];
            current = BottomClosestPointHelper(point,offsetx,mid);
//            System.out.println("x: " + current[0]+ " y: "+ current[1]);
//            System.out.println("Y Should be " + current[0]*current[0]);
//            System.out.println(next[0]-current[0]);
            if (Math.abs(next[0]-current[0]) <= epsilon)
            {
                searching = false;
                return current;
            }
            next = current;

        }
        return  current;
    }
    public static double[] BottomClosestPointHelper(double[] point, double xoffset,double center)
    {
        var greaterPoint = botEquation(center + xoffset);
        var lesserPoint = botEquation(center - xoffset);
        var greater = distanceBetweenPoints(point,greaterPoint);
        var lesser = distanceBetweenPoints(point,lesserPoint);
        if(greater > lesser)
        {
            return lesserPoint;
        }
        else
        {
            return greaterPoint;
        }
    }

    public static double distanceBetweenPoints(double[] one,double[] two)
    {
        double Xoffset = two[0] - one[0];
        double Yoffset = two[1] - one[1];
        double distance = Math.sqrt(Xoffset*Xoffset + Yoffset*Yoffset);
        return distance;
    }
}
