
/**
 * This is my second java application. It will define the variables x, y,
 * and z. It will assign x the value of 12345.6789e200, y the value of 1/x,
 * and z the value of x*y. 
 *
 * @author Amelia Durand, adurandamador@student.sdccd.edu
 * @since 2/10/2026 (Amelia Durand, vi.0)
 * @version v1.0
 */
public class Imprecision
{
    public static void main(String[] args)
    {
        double x;
        x = 12345.6789e200;
        
        double y;
        y = 1/x;
        
        double z;
        z = x*y;
        
        System.out.println(x);
        System.out.println(y);
        System.out.println("The value of 1 - z is: " + (1 - z));
    }
}