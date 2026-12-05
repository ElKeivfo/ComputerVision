import java.lang.Math;


public class GaussianBlurAttempted3 {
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
        
        //double[][] kernel = new double[][] {{1./10,1,1./10}};
        //double[][] kernel = new double[][] {{1,2,1},{0,0,0},{-1,-2,-1}};
        //double[][] kernel = new double[][] {{1,2,1},{2,4,2},{1,2,1}};
        double[][] kernel = new double[][] {{1./9,1./9,1./9},{1./9,1./9,1./9},{1./9,1./9,1./9}};
        System.out.println("h: "+image.height+" w:"+image.width);
        //float e = 2.718281828459045;
        double sigma = 8.0;
        int kernelSize = 5;
        double horizontal,vertical;
        int ang = 30;
        double sum;
        Image result = new Image(image.depth,image.width,image.height);
        //Image result = new Image(image.depth,image.width,image.height);


        for (int y = 0; y < image.height-2; y++)
            for (int x = 0; x < image.width-2; x++) {
                vertical = 0;
                for (int yy = 0; yy < 3; yy++)
                    for (int xx = 0; xx < 3; xx++)
                        vertical += kernel[xx][yy] * image.pixels[x+xx][y+yy];

                horizontal = 0;
                for (int yy = 0; yy < 3; yy++)
                    for (int xx = 0; xx < 3; xx++)
                        horizontal += kernel[yy][xx] * image.pixels[x+xx][y+yy];

                result.pixels[x+1][y+1] = (int) Math.cos(Math.toRadians(ang))*(int)horizontal+ (int) Math.sin(Math.toRadians(ang));
                //+Math.sin(Math.toRadians(ang))*(int)vertical;
                //horizontal+vertical*vertical);
            }

        



        //cos(θ)Gx + sin(θ)Gy


























      /* 
        double[] kernel = new double[kernelSize];
        double sum = 0.0;
        int halfSize = kernelSize / 2;
        for (int i = 0; i < kernelSize; i++) {
            int x = i - halfSize;
            kernel[i] = Math.exp(-(x * x) / (2 * sigma * sigma));
            sum += kernel[i];
        }
        // Normalize the kernel
        for (int i = 0; i < kernelSize; i++) {
            kernel[i] /= sum;
        }*/
        
        


       /*  int halfSize2 = kernel.length / 2;

        for (int yy = 0; yy < image.height; yy++) {
            for (int xx = 0; xx < image.width; xx++) {
                double sum2 = 0.0;
                for (int k = -halfSize2; k <= halfSize2; k++) {
                    int pixelX = Math.min(Math.max(xx + k, 0), image.width - 1);
                    sum2 += image.pixels[yy][pixelX] * kernel[k + halfSize2];
                }
                result.pixels[yy][xx] = (int) Math.round(sum2);
            }
        }*/
       // min = max = result.pixels[1][1];
        /*for(int x = 0; x < result.width; x++){
            for(int y = 0; y < result.height; y++){
                min = Math.min(min,result.pixels[x][y]);
                max = Math.max(max,result.pixels[x][y]);
                
            }
        }
        for (int y = 1; y < image.height-1; y++){
            for (int x = 1; x < image.width-1; x++){
                if(result.pixels[x][y]== 0){
                    result.pixels[x][y] = 128;
                }
                if(result.pixels[x][y] > 255){
                    System.out.println(result.pixels[x][y]);
                    result.pixels[x][y] = 255; 
                }
                if(result.pixels[x][y] < 0){
                    System.out.println(result.pixels[x][y]);
                    result.pixels[x][y] = 0;
                }
                //result.pixels[x][y] = (int)((result.pixels[x][y] - min) * 255 / (max - min)); 
            }
        }*/
        //min = max = result.pixels[1][1];
        //for (int y = 1; y < image.height-1; y++)
        //    for (int x = 1; x < image.width-1; x++) {
        //        min = Math.min(min,result.pixels[x][y]);
         //       max = Math.max(max,result.pixels[x][y]);
         //   }
        //for (int y = 1; y < image.height-1; y++)
          //  for (int x = 1; x < image.width-1; x++)
            //    if(result.pixels[x][y]== 0){
           //         result.pixels[x][y] =128;
            //    }
             //   else{result.pixels[x][y] = (int)((result.pixels[x][y] - min) * 255 / (max - min));   }   
                


        
    
        

       

        
        

      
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