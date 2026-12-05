//import java.awt.Image;

public class GaussianBlurAttempted5x {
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
       // double sigma = 3.0;
        //int kernelSize = 5;
        Image result = new Image(image.depth,image.width,image.height);
        Image result2 = new Image(image.depth,image.width,image.height);
        
        //int size = 2 * radius + 1; 
        int size = 5;

        double sigma= 5;
        int radius = (int) Math.ceil(3 * sigma); 
        float[] kernel = new float[size]; 
        float sum = 0; 
        int mid = (int) size/2;
        mid = mid * -1;
        for (int i = 0; i < size; i++) { 
            //float x = i - radius; 
            double p1 =  (1/(sigma*Math.sqrt(2*Math.PI)));
            double p2 = (1/(Math.exp((i*i)/(2*sigma*sigma))));
            kernel[i]  = (float) p1* (float) p2; 
            sum += Math.abs(kernel[i]); 
            mid+=1;
        }

        //float sum2 = 0;
        for(int i=0; i < size ;i++){
            kernel[i] = kernel[i]/sum;
            //sum2 += kernel[i]/sum;

        }

        
        //System.out.println(sum2);

        //for (int i = 0; i < size; i++) { 
            //float x = i - radius; 
        //    kernel[i] = (float) (-x * Math.exp(-0.5 * (x * x) / (sigma * sigma))); 
        //    sum += Math.abs(kernel[i]); 
        //}




       // for (int i = 0; i < size; i++) {
        //    kernel[i] /= sum; } 

       // for (int y = 0; y < image.height-1; y++)
       //     for (int x = 0; x < image.width-size; x++) {
       //         sum = 0;
       //         for (int xx = 0; xx < size; xx++)
       //                 sum += kernel[xx] * image.pixels[x+xx][y];
        //        result.pixels[x+1][y+1] = (int)sum;
        //    }

        
        //for (int y = 0; y < image.height; y++){ 
        //    for (int x = 0; x < image.width; x++){ 
        //        float newValue = 0; 
        //        for (int k = -size; k <= size; k++) { 
        //            int pixelX = Math.min(Math.max(x + k, 0), image.width - 1); 
        //            int gray = image.pixels[pixelX][y];
        //            newValue += gray * kernel[k + radius]; 
        //        } 
        //        result.pixels[x][y] = Math.min(Math.max((int) newValue, 0), 255);              
        //      } }


             // for (int y = size/2; y < image.height-(size/2); y++) {
              //  for (int x = size/2; x < image.width - (size/2); x++) {
             //       float sum2 = 0;
             //       int i = -1;
              //      for (int k = -size/2; k <= size/2; k++) {
              //          //System.out.println(k+""+x);
              //          int pixel = image.pixels[x + k][y];
              //          sum2 += pixel * kernel[i + 1];
              //          i += 1;
              //      }
              //      double newPixel = sum2 / size;
              //      //System.out.println(newPixel);
                    //int newPixel = Math.min(Math.max((int) sum2, 0), 255);
               //     result.pixels[x][y] = (int) newPixel;
                    //System.out.println(result.pixels[x][y]);
             //   }
            //}
    
            // Apply kernel to columns
            //for (int x = 0; x < image.width; x++) {
            //    for (int y = 1; y < image.height - 1; y++) {
            //        float sum2 = 0;
            //        for (int k = -1; k <= 1; k++) {
            //            int pixel = image.pixels[x][ y + k];
            //            sum2 += pixel * kernel[k + 1];
            //        }
            //        int newPixel = Math.min(Math.max((int) sum2, 0), 255);
            //        result.pixels[x][y] = newPixel;
            //    }
            //}
            
            int r = (int)Math.ceil(radius);
            int rows = r*2+1;
            float[] matrix = new float[rows];
            float sigma1= radius/3;
            float sigma22 = 2*sigma1*sigma1;
            double sigmaPi2 = 2*Math.PI*sigma1;
            float sqrtSigmaPi2 = (float)Math.sqrt(sigmaPi2);
            float radius2 = radius*radius;
            float total = 0;
            int index = 0;

            for (int row = -r; row <= r; row++) {
                float distance = row*row;
                if (distance > radius2)
                    matrix[index] = 0;
                else
                    matrix[index] = (float)Math.exp(-(distance)/sigma22) / sqrtSigmaPi2;
                total += matrix[index];
                index++;
            }
            for (int i = 0; i < rows; i++)
                matrix[i] /= total;
        float sum2 = 0;        
    
        //for (int i = 0; i < matrix.length; i++) {
        //    System.out.println(matrix[i]);
        //    sum2 += matrix[i];
        //    
       // }
        //System.out.println(sum2);


        for (int y = 0; y < image.height; y++){ 
            for (int x = 0; x < image.width; x++){ 
                float newValue = 0; 
                for (int k = -size; k <= size; k++) { 
                    int pixelX = Math.min(Math.max(x + k, 0), image.width - 1); 
                    int gray = image.pixels[pixelX][y];
                    newValue += gray * matrix[k + radius]; 
                  } 
                    result.pixels[x][y] = Math.min(Math.max((int) newValue, 0), 255);              
                } }
        
    
    
        
        //for (int yy = 0; yy < result.height; yy++) { 
            for (int xx = 0; xx < result.width; xx++) { 
                if(result.pixels[xx][yy] == 0){
                    result.pixels[xx][yy] = 128;
                }
            }
        }
    
                
        
        

        


        

       

        
        

      
        result.WritePGM(fileNameOut);
    
        
    }
        
}












































