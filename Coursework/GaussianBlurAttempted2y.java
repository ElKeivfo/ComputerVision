


public class GaussianBlurAttempted2y {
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
        //double[][] kernel = new double[][] {{1./9,1./9,1./9},{1./9,1./9,1./9},{1./9,1./9,1./9}};
        System.out.println("h: "+image.height+" w:"+image.width);
        //float e = 2.718281828459045;
        double sigma = 2.0;
        int kernelSize = 5;
        
        Image result = new Image(image.depth,image.width,image.height);
        //Image result = new Image(image.depth,image.width,image.height);
        for (int y = 0; y < image.height-2; y++){
            for (int x = 0; x < image.width-2; x++) {
            double p2 = 1 / (Math.sqrt(2 * Math.PI )* sigma) * Math.exp(-(y * y) / (2 * sigma * sigma));
                //double p2 = -y*y / (sigma * sigma) * p1;
                //double p2 = -2*y*Math.exp(-1*(x*x +y*y));
                //System.out.println(image.pixels[x][y]+" "+p2);
            result.pixels[x+1][y+1] = image.pixels[x][y]*(int) p2;
            }
        }

       // for (int y = 1; y < image.height-1; y++)
        //    for (int x = 1; x < image.width-1; x++)
        //        if(result.pixels[x][y]== 0){
       //             result.pixels[x][y] =128;
        //        }
        //        else if(result.pixels[x][y] < 0){
        //            result.pixels[x][y] = (result.pixels[x][y]*-1)/2;
        //        }
        //        else{
        //            result.pixels[x][y] = (result.pixels[x][y]/2)+128 ;
         //       }


        

        

       

        
        

      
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