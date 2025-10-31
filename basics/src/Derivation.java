public class Derivation {
    public static float[] derivative(float[] data, float dx ){
        float[] f_data = new float[data.length];
        for ( int i = 1; i < data.length -1; i ++){
            f_data[i] += (data[i+1]-data[i-1])/dx;
        }
        return f_data;
    };
    
}