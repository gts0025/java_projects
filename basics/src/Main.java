



import java.util.Arrays;
public class Main {
    public static void main ( String[] args ){

        
        System.out.println("hello world");

        float[] test = new float[]{1.0f, 2.0f ,1.0f,1.01f};
        float dx = 1.0f;
        float[] ddx = Derivation.derivative(test,dx);
        
        System.out.println(Arrays.toString(ddx));
    }

    
}
