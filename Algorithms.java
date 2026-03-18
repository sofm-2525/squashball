
//6441753 PID
public class Algorithms {

    public static int isPointInSet(Rectangle [] rectArray, Point p){
        // Loop through all rectangles in the array
        for (int i = 0; i < rectArray.length; i++)
        {
            // Check if current rectangle contains the point
            if (rectArray[i].contains(p))
            {
                return i; // Return the index of the rectangle
            }
        }

        // Point is not inside any rectangle
        return -1;
    }
}
