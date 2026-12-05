//import java.awt.Image;

public class GaussianBlurAttempted4y {
    public static void main(String[] args)
    throws java.io.IOException
    {
        if (args.length != 2) {
            System.out.println("usage: SeparableSteerable input-image output-image");
            System.exit(-1);
        }

        String fileNameIn =  args[0];
        String fileNameOut = args[1];

        double min,max;
        
       
        
        Image image  = new Image();
        image.ReadPGM(fileNameIn);

        //double[][] kernel = new double[5][5];
        
        //double[][] kernel = new double[][] {{1./10,1,1./10}};
        //double[][] kernel = new double[][] {{1,2,1},{0,0,0},{-1,-2,-1}};
        //double[][] kernel = new double[][] {{1,2,1},{2,4,2},{1,2,1}};
        //double[][] kernel = new double[][] {{1./9,1./9,1./9},{1./9,1./9,1./9},{1./9,1./9,1./9}};
        System.out.println("h: "+image.height+" w:"+image.width);
        
        //float e = 2.718281828459045;
        double sigma = 5.0;
        //int kernelSize = 5;
        Image result = new Image(image.depth,image.width,image.height);
        int radius = (int) Math.ceil(3 * sigma); 
        int size = 2 * radius + 1; 
        float[] kernel = new float[size]; 
        float sum = 0; 
        for (int i = 0; i < size; i++) { 
            float y = i - radius; 
            kernel[i] = (float) (-y * Math.exp(-0.5 * (y * y) / (sigma * sigma))); 
            sum += Math.abs(kernel[i]); }

        for (int i = 0; i < size; i++) {
             kernel[i] /= sum; } 
             
        for (int x = 0; x < image.width; x++) { 
            for (int y = 0; y < image.height; y++) { 
                float newValue = 0; 
                for (int k = -radius; k <= radius; k++) { 
                    int pixelY = Math.min(Math.max(y + k, 0), image.height - 1); 
                    int gray = image.pixels[x][pixelY]; // Assuming grayscale image 
                    newValue += gray * kernel[k + radius]; 
                } 
                result.pixels[x][y] = Math.min(Math.max((int) newValue, 0), 255);
            } }



        

        


        

       

        
        

      
        result.WritePGM(fileNameOut);
        
    }    
}































































































































































/*
 * 
 *  int size = image.width;
        int sigma = 2;
        //float new_x;

        for(int y = 0; y <image.height -1; y++){
            for(int x = 0; x <image.width -1; x++){

                //System.out.println(image.pixels[x][y]);

                //float new_x = 2*Math.PI;//*sigma**2;
                //double x1 = sigma*(2*Math.PI)*(2*Math.PI);
                //double x2 = Math.exp(-(x*x +y*y)/(2*sigma*sigma));
                //double g_x = 1/(Math.sqrt(2*Math.PI*sigma*sigma))*Math.exp(-1*((x*x)/(2*sigma*sigma)));

                //float new_x = 1/(Math.sqrt(2*Math.PI*sigma**2))*Math.exp(-x**2/2*sigma**2);
                double g = 1/(Math.sqrt(2*Math.PI)*sigma)*Math.exp(-1*(x*x+y*y)/2*sigma*sigma);
                //System.out.println(g+" "+(int) g);
                temp.pixels[x][y] = (int) g;//(1/(int) x1)* (int) x2;//(int) g_x;
            }
        }

        for(int y = 0; y <image.height -1; y++){
            for(int x = 0; x <image.width -1; x++){
                result.pixels[x][y] = image.pixels[x][y]*temp.pixels[x][y];

            }
        }

 */