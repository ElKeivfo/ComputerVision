//import java.awt.Image;

public class GaussianBlurAttempted4x {
    public static void main(String[] args)
    throws java.io.IOException{
        if (args.length != 10) {
            System.out.println("usage: SeparableSteerable input-image output-image");
            System.exit(-1);
        }

        String fileNameIn =  args[0];
        String fileNameOut = args[1];
        String fileNameOut1 = args[2];
        String fileNameOut2 = args[3];
        String fileNameOut3 = args[4];
        String fileNameOut4 = args[5];
        String fileNameOut5 = args[6];
        String fileNameOut6 = args[7];
        String fileNameOut7 = args[8];
        String fileNameOut8 = args[9];

        double min = 0;
        double max = 255;
        
       
        
        Image image  = new Image();
        image.ReadPGM(fileNameIn);

        //double[][] kernel = new double[5][5];
        
        //double[][] kernel = new double[][] {{1./10,1,1./10}};
        //double[][] kernel = new double[][] {{1,2,1},{0,0,0},{-1,-2,-1}};
        //double[][] kernel = new double[][] {{1,2,1},{2,4,2},{1,2,1}};
        //double[][] kernel = new double[][] {{1./9,1./9,1./9},{1./9,1./9,1./9},{1./9,1./9,1./9}};
        System.out.println("h: "+image.height+" w:"+image.width);
        double horizontal,vertical;
        
        //float e = 2.718281828459045;
        double sigma = 8.0;
        int padding = 20;
        //int kernelSize = 5;
        Image result = new Image(image.depth,image.width,image.height);
        Image result1 = new Image(image.depth,image.width,image.height);
        Image result2 = new Image(image.depth,image.width,image.height);
        Image result3 = new Image(image.depth,image.width,image.height);
        Image result4 = new Image(image.depth,image.width,image.height);
        Image result5 = new Image(image.depth,image.width,image.height);
        Image Gxy = new Image(image.depth,image.width,image.height);
        Image result6 = new Image(image.depth,image.width,image.height);
        Image result7 = new Image(image.depth,image.width,image.height);





        int count = 1;
        int count2 = 1;




        int addition = 0;
        
        


        for (int y = 0; y < result.height; y++){
            
            addition += 1;
            for (int x = 0; x < result.width; x++){
                

                //reflecting rows
                

                //x = 6 y = 0 to x=517 y=5
                //System.out.println(result.pixels[x][y]);
                if(y < padding && x > padding-1 && x < result.width-padding){
                    //System.out.println(y+" "+((2*padding)-addition));
                    //for (int i= padding; i > -1; i--){
                    result.pixels[x][y] = image.pixels[x-padding][padding-addition];
                    
                    //System.out.println(x-padding+" "+i);

                    //}//
                    //System.out.println("*"+result.pixels[x][y]);

                }
                //x=6 y=517  x=517 y = 523
                else if(y > result.height-padding-1  && y < result.height){
                    //System.out.println(y-count+" else if "+y);
                    //System.out.println(y+" - "+ count + " = "+(y-count));
                    result.pixels[x][y] = result.pixels[x][y-count];
                    
                    
                    
                    //else{
                    //    count = 0;
                    //}
                    
                        //System.out.println(x+" "+y+"--"+image.pixels[i]);
                        

                    

                }

                else{//x = 6 y= 6
                    //System.out.println(x+" else "+y);
                    if(x > padding-1 && x < result.width-padding){
                        result.pixels[x][y] = image.pixels[x-padding][y-padding];
                        //System.out.println("---"+image.pixels[x-padding][y-padding]);
                    
                    }
                }

            }
            

            if(y > result.height-padding-1  && y < result.height){
                    count += 2;}
                    
                    
                    //if(count != padding+2){
                    //    count += 2;
                    //}
            if(count > padding*2){
                count = 1;
            }
        }


        for (int y = 0; y < result.height; y++){//x0 y= 0
            for (int x = 0; x < padding; x++){
                //System.out.println("width");
                
                //for (int i= padding*2 -1 ; i > padding-1 ; i--){
                result.pixels[x][y] = result.pixels[padding*2-x][y];
               
            

                //}
                    
                
            }
//524-6
            for (int x = result.width-padding ; x < result.width; x++){//x518 y0
                
              
                //System.out.println(x+" - "+ count2 + " = "+(x-count2));//result.pixels[x-count2][y]);
                
                //System.out.println(x-count2);
                result.pixels[x][y] = result.pixels[x-count2][y];
                count2 += 2;
                

                if(count2 > padding*2-1){
                    count2 = 1;
                }
                
                    
                
            }
           
        }

    
        result.WritePGM(fileNameOut);

      
        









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

        for (int y = 0; y < image.height; y++) { 
            for (int x = 0; x < image.width; x++) { 
                float newValue = 0; 
                for (int k = -radius; k <= radius; k++) { 
                    int pixelX = Math.min(Math.max(x + k, 0), image.width - 1); 
                    int gray = image.pixels[pixelX][y];
                    newValue += gray * kernel[k + radius]; 
                } 
                result1.pixels[x][y] = Math.min(Math.max((int) newValue, 0), 255);
            } }

        for (int y = 0; y < result1.height; y++) { 
            for (int x = 0; x < result1.width; x++) { 
                float newValue = 0; 
                for (int k = -radius; k <= radius; k++) { 
                    int pixelX = Math.min(Math.max(x + k, 0), result1.width - 1); 
                    int gray = result.pixels[pixelX][y];
                    newValue += gray *kernel[k + radius]; 
                } 
                result2.pixels[x][y] = Math.min(Math.max((int) newValue, 0), 255);
        } }


        float[] kernel2 = new float[size]; 
        float sum3 = 0; 
        for (int i = 0; i < size; i++) { 
            float y = i - radius; 
            kernel2[i] = (float) (-y * Math.exp(-0.5 * (y * y) / (sigma * sigma))); 
            sum3 += Math.abs(kernel2[i]); }

        for (int i = 0; i < size; i++) {
             kernel[i] /= sum3; } 
             
        for (int x = 0; x < image.width; x++) { 
            for (int y = 0; y < image.height; y++) { 
                float newValue = 0; 
                for (int k = -radius; k <= radius; k++) { 
                    int pixelY = Math.min(Math.max(y + k, 0), image.height - 1); 
                    int gray = image.pixels[x][pixelY]; // Assuming grayscale image 
                    newValue += gray * kernel2[k + radius]; 
                } 
                //System.out.println(newValue);
                result3.pixels[x][y] = (int)((newValue - min) * 255 / (max - min));
            } }

            for (int x = 0; x < result3.width; x++) { 
                for (int y = 0; y < result3.height; y++) { 
                    float newValue = 0; 
                    for (int k = -radius; k <= radius; k++) { 
                        int pixelY = Math.min(Math.max(y + k, 0), result3.height - 1); 
                        int gray = result3.pixels[x][pixelY]; // Assuming grayscale image 
                        newValue += gray * kernel2[k + radius]; 
                    } 
                    //System.out.println(newValue);
                    result4.pixels[x][y] = (int)((newValue - min) * 255 / (max - min));
                } }



                //for (int x = 0; x < result.width; x++) { 
                //    for (int y = 0; y < result.height; y++) { 
                //        float newValue = 0; 
                //        for (int k = -radius; k <= radius; k++) { 
                //            int pixelY = Math.min(Math.max(y + k, 0), result.height - 1); 
                //            int gray = result.pixels[x][pixelY]; // Assuming grayscale image 
                //            newValue += gray * kernel2[k + radius]; 
                //        } 
                //        //System.out.println(newValue);
                //        Gxy.pixels[x][y] = (int)((newValue - min) * 255 / (max - min));
                //    } }





                double[][] kernel3 = new double[][] {{1,2,1},{0,0,0},{-1,-2,-1}};

                for (int y = 0; y < image.height-2; y++){
                    for (int x = 0; x < image.width-2; x++){
                        vertical = 0;
                        for (int yy = 0; yy < 3; yy++){
                            for (int xx = 0; xx < 3; xx++){
                                vertical += kernel3[xx][yy] * image.pixels[x+xx][y+yy];
                        }}
                        horizontal = 0;
                        for (int yy = 0; yy < 3; yy++){
                            for (int xx = 0; xx < 3; xx++){
                               horizontal += kernel3[yy][xx] * image.pixels[x+xx][y+yy];
                    }}

                    result5.pixels[x][y] = (int)Math.sqrt(horizontal*horizontal+vertical*vertical);
                    Gxy.pixels[x][y] = result1.pixels[x][y]*(int)vertical;
                }}

                for (int y = 0; y < image.height; y++){
                    for (int x = 0; x < image.width; x++){

                        double p3 = 4*Gxy.pixels[x][y]*Gxy.pixels[x][y];
                        double p2 = (result2.pixels[x][y]-result4.pixels[x][y])*(result2.pixels[x][y]-result4.pixels[x][y]);
                        double p1 = result2.pixels[x][y]+result4.pixels[x][y];
                   
                        result6.pixels[x][y] = (int) 0.5*((int)p1+ (int)Math.sqrt((int)p2+(int)p3));
                        result7.pixels[x][y] = (int) 0.5*((int)p1- (int)Math.sqrt((int)p2+(int)p3));
                    }}




               
               
               
               
     
        


        

       

        
        

      
        
        result1.WritePGM(fileNameOut1);
        result2.WritePGM(fileNameOut2);
        result3.WritePGM(fileNameOut3);
        result4.WritePGM(fileNameOut4);
        result5.WritePGM(fileNameOut5);
        result6.WritePGM(fileNameOut6);
        result7.WritePGM(fileNameOut7);
        Gxy.WritePGM(fileNameOut8);
        
        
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