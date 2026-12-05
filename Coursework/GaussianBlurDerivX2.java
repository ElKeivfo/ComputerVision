


public class GaussianBlurDerivX2 {
    public static void main(String[] args)
    throws java.io.IOException
    {
        if (args.length != 7) {
            System.out.println("usage: SeparableSteerable input-image output-image");
            System.exit(-1);
        }

        String fileNameIn =  args[0];
        String fileNameOut = args[1];
        String fileNameOut2 = args[2];
        String fileNameOut3 = args[3];
        String fileNameOut4 = args[4];
        String fileNameOut5 = args[5];
        String fileNameOut6 = args[6];
        double min,max;
        
        Image image  = new Image();
        image.ReadPGM(fileNameIn);
        double horizontal;
        double vertical;
        //double[][] kernel = new double[][] {{1./10,1,1./10}};
        //double[][] kernel = new double[][] {{1,2,1},{0,0,0},{-1,-2,-1}};
        //double[][] kernel = new double[][] {{1,2,1},{2,4,2},{1,2,1}};
        System.out.println("h: "+image.height+" w:"+image.width);
        //float e = 2.718281828459045;
        Image result = new Image(image.depth,image.width,image.height);
        Image result2 = new Image(image.depth,image.width,image.height);
        Image result3 = new Image(image.depth,image.width,image.height);
        Image result4 = new Image(image.depth,image.width,image.height);
        Image result5 = new Image(image.depth,image.width,image.height);
        Image result6 = new Image(image.depth,image.width,image.height);
        int ang = 23;



        double sigma = 3.0;
        //int kernelSize = 5;
        //Image result = new Image(image.depth,image.width,image.height);
        int radius = (int) Math.ceil(3 * sigma); 
        int size = 2 * radius + 1; 
        float[] kernel = new float[size]; 
        float sum = 0; 
        for (int i = 0; i < size; i++) { 
            float x = i - radius; 
            kernel[i] = (float) (-x * Math.exp(-0.5 * (x * x) / (sigma * sigma))); 
            sum += Math.abs(kernel[i]); }

        for (int i = 0; i < size; i++) {
            kernel[i] /= sum; } 

       





        for (int y = 0; y < image.height-2; y++){
            for (int x = 0; x < image.width-2; x++){
                vertical = 0;
                for (int yy = 0; yy < 1; yy++){
                    for (int xx = 0; xx < 3; xx++){
                        vertical +=  kernel[xx] * image.pixels[x+xx][y+yy];
                    }}
                horizontal = 0;
                for (int yy = 0; yy < 1; yy++){
                    for (int xx = 0; xx < 3; xx++){
                        horizontal += kernel[xx] * image.pixels[x+xx][y+yy];
                }}
                //double newx = (-2*horizontal*Math.exp(-1*((horizontal*horizontal)+(vertical*vertical))));
    
                result.pixels[x+1][y+1] = (int) horizontal;
                result2.pixels[x+1][y+1] = (int) vertical;
                
        }}
        min = max = result.pixels[1][1];
        for (int y1 = 1; y1 < image.height-1; y1++){
            for (int x1 = 1; x1 < image.width-1; x1++) {
                min = Math.min(min,result.pixels[x1][y1]);
                max = Math.max(max,result.pixels[x1][y1]);
            }
        }
        for (int y2 = 1; y2 < image.height-1; y2++){
            for (int x2 = 1; x2 < image.width-1; x2++){
                if(result.pixels[x2][y2]== 0){
                    result.pixels[x2][y2] =128;
                }
                else{result.pixels[x2][y2] = (int)((result.pixels[x2][y2] - min) * 255 / (max - min));   }   
            }
        }    
       

      
        result.WritePGM(fileNameOut);
        result2.WritePGM(fileNameOut2);
        result3.WritePGM(fileNameOut3);
        result4.WritePGM(fileNameOut4);
        result5.WritePGM(fileNameOut5);
        result6.WritePGM(fileNameOut6);
    }    
}

