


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
        double horizontal,vertical;
        //double[][] kernel = new double[][] {{1./10,1,1./10}};
        double[][] kernel = new double[][] {{1,2,1},{0,0,0},{-1,-2,-1}};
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
        /*for (int y = 0; y < image.height-2; y++){
            
            for (int x = 0; x < image.width-2; x++) {
                double newx = (-2*x*Math.exp(-1*((x*x)+(y*y))))*Math.cos(ang);
                double newy = (-2*y*Math.exp(-1*((x*x)+(y*y))))*Math.sin(ang);
                result.pixels[x+1][y+1] = image.pixels[(int) newx][(int) newy];
            }
        }*/

/* 
        for (int y = 0; y < image.height-2; y++)
            for (int x = 0; x < image.width-2; x++) {
                sum = 0;
                //for (int yy = 0; yy < 3; yy++)
                ang = image.pixels[x][y];
                double newx = (-2*x*Math.exp(-1*((x*x)+(y*y))))*Math.cos(ang);
                double newy = (-2*y*Math.exp(-1*((x*x)+(y*y))))*Math.sin(ang);
                //sum += kernel[0][yy] * image.pixels[x][y];
                    //for (int xx = 0; xx < 3; xx++)
                        //sum += kernel[xx][yy] * image.pixels[x+xx][y+yy];
                result.pixels[x+1][y+1] = (int) newx + (int) newy;
            }*/
        
        /*for (int y = 0; y < image.height-2; y++){
            vertical = 0;
            for (int x = 0; x < image.width-2; x++) {
                
                //for (int yy = 0; yy < 1; yy++)
                int xx = 0;
                for (int yy = 0; yy < 3; yy++)
                    vertical += kernel[xx][yy] * image.pixels[x+xx][y+yy];
                result.pixels[x+1][y+1] = (int) vertical;
                //horizontal = 0;
               // for (int yy = 0; yy < 1; yy++)
               //     for (int xx = 0; xx < 3; xx++)
               //         result.pixels[x+1][y+1] = (int)kernel[yy][xx] * image.pixels[x+xx][y+yy];

                //result.pixels[x+1][y+1] = (int)Math.sqrt(horizontal*horizontal+vertical*vertical);
            }
        }
        

        min = max = result.pixels[1][1];
        for (int y = 1; y < image.height-1; y++)
            for (int x = 1; x < image.width-1; x++) {
                min = Math.min(min,result.pixels[2x][y]);
                max = Math.max(max,result.pixels[x][y]);
            }
        for (int y = 1; y < image.height-1; y++)
            for (int x = 1; x < i2mage.width-1; x++)
                result.pixels[x][y] = (int)((result.pixels[x][y] - min) * 255 / (max - min));*/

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

                double newx = (-2*horizontal*Math.exp(-1*((horizontal*horizontal)+(vertical*vertical))));
    
                result.pixels[x+1][y+1] = (int)horizontal;//(int) newx;(int)horizontal;//(int) Math.cos(ang)* (int)horizontal;
                result2.pixels[x+1][y+1] = (int)vertical;//(int) Math.cos(ang)*(int)vertical + (int) Math.sin(ang)* (int)horizontal;
                //result3.pixels[x+1][y+1] =  (2int) Math.cos(ang)*(int)vertical + (int) Math.sin(ang)*(int) horizontal;
                result5.pixels[x+1][y+1] = (int)Math.sqrt(horizontal*horizontal+vertical*vertical);
                
                
                //x and y first derivative
                //(int) Math.cos(Math.toRadians(ang))*(int)horizontal + (int) Math.sin(Math.toRadians(ang))*(int) vertical;
                
                //(int)Math.sqrt(horizontal*horizontal+vertical*vertical);//(int) Math.cos(ang)*(int)vertical + (int) Math.sin(ang)*(int) horizontal;
                //(int)Math.sqrt(horizontal*horizontal+vertical*vertical);
        }






        for (int y = 0; y < result2.height-2; y++)
            for (int x = 0; x < result2.width-2; x++) {
                vertical = 0;
                for (int yy = 0; yy < 3; yy++)
                    for (int xx = 0; xx < 3; xx++)
                        vertical += kernel[xx][yy] * result2.pixels[x+xx][y+yy];
    
                horizontal = 0;
                for (int yy = 0; yy < 3; yy++)
                    for (int xx = 0; xx < 3; xx++)
                        horizontal += kernel[yy][xx] * result2.pixels[x+xx][y+yy];

                //double newx = (-2*horizontal*Math.exp(-1*((horizontal*horizontal)+(vertical*vertical))));
    
                
                result3.pixels[x+1][y+1] =  (int)vertical;

                result4.pixels[x+1][y+1] = (int) vertical;


                
                
        }
        for (int y = 0; y < result.height-2; y++)
            for (int x = 0; x < result.width-2; x++) {
                vertical = 0;
                for (int yy = 0; yy < 3; yy++)
                    for (int xx = 0; xx < 3; xx++)
                        vertical += kernel[xx][yy] * result.pixels[x+xx][y+yy];
    
                horizontal = 0;
                for (int yy = 0; yy < 3; yy++)
                    for (int xx = 0; xx < 3; xx++)
                        horizontal += kernel[yy][xx] * result.pixels[x+xx][y+yy];

                //double newx = (-2*horizontal*Math.exp(-1*((horizontal*horizontal)+(vertical*vertical))));
    
                
                //result3.pixels[x+1][y+1] =  (int)vertical;

                result4.pixels[x+1][y+1] = (int) horizontal;
                //result6.pixels[x+1][y+1] = (int) Math.cos(Math.toRadians(ang))*(int)horizontal + (int) Math.sin(Math.toRadians(ang))*(int) vertical;


                
                
        }
        








 
        min = max = result.pixels[1][1];
        for (int y = 1; y < image.height-1; y++)
            for (int x = 1; x < image.width-1; x++) {
                min = Math.min(min,result.pixels[x][y]);
                max = Math.max(max,result.pixels[x][y]);
            }
        for (int y = 1; y < image.height-1; y++)
            for (int x = 1; x < image.width-1; x++)
                if(result.pixels[x][y]== 0){
                    result.pixels[x][y] =128;
                }
                else{result.pixels[x][y] = (int)((result.pixels[x][y] - min) * 255 / (max - min));   }   
                
        min = max = result2.pixels[1][1];
        for (int y = 1; y < image.height-1; y++)
            for (int x = 1; x < image.width-1; x++) {
                min = Math.min(min,result2.pixels[x][y]);
                max = Math.max(max,result2.pixels[x][y]);
            }
        for (int y = 1; y < image.height-1; y++)
            for (int x = 1; x < image.width-1; x++)
            if(result2.pixels[x][y]== 0){
                result2.pixels[x][y] =128;
            }
            else{result2.pixels[x][y] = (int)((result2.pixels[x][y] - min) * 255 / (max - min)); }


        min = max = result3.pixels[1][1];
        for (int y = 1; y < image.height-1; y++)
            for (int x = 1; x < image.width-1; x++) {
                min = Math.min(min,result3.pixels[x][y]);
                max = Math.max(max,result3.pixels[x][y]);
            }
        for (int y = 1; y < image.height-1; y++)
            for (int x = 1; x < image.width-1; x++)
            if(result3.pixels[x][y]== 0){
                result3.pixels[x][y] =128;
            }
            else{result3.pixels[x][y] = (int)((result3.pixels[x][y] - min) * 255 / (max - min)); }


        min = max = result4.pixels[1][1];
        for (int y = 1; y < image.height-1; y++)
            for (int x = 1; x < image.width-1; x++) {
                min = Math.min(min,result4.pixels[x][y]);
                max = Math.max(max,result4.pixels[x][y]);
            }
        for (int y = 1; y < image.height-1; y++)
            for (int x = 1; x < image.width-1; x++)
                if(result4.pixels[x][y]== 0){
                    result4.pixels[x][y] =128;
                }
            else{result4.pixels[x][y] = (int)((result4.pixels[x][y] - min) * 255 / (max - min)); }

                
        min = max = result5.pixels[1][1];
        for (int y = 1; y < image.height-1; y++)
            for (int x = 1; x < image.width-1; x++) {
                min = Math.min(min,result5.pixels[x][y]);
                max = Math.max(max,result5.pixels[x][y]);
                }
        for (int y = 1; y < image.height-1; y++)
            for (int x = 1; x < image.width-1; x++)
            //if(result3.pixels[x][y]== 0){
            //    result3.pixels[x][y] =128;
            //}
            //else{
            result5.pixels[x][y] = (int)((result5.pixels[x][y] - min) * 255 / (max - min)); //}








        for (int y = 0; y < result3.height-2; y++)
            for (int x = 0; x < result3.width-2; x++) {
                result6.pixels[x][y] = (int)Math.sqrt(result3.pixels[x][y]*result3.pixels[x][y]+result4.pixels[x][y]*result4.pixels[x][y]);//result3.pixels[x][y]+ result4.pixels[x][y];//(int) Math.cos(Math.toRadians(ang))*result3.pixels[x][y] + (int) Math.sin(Math.toRadians(ang))*result4.pixels[x][y];

            }

        min = max = result6.pixels[1][1];
        for (int y = 1; y < image.height-1; y++)
            for (int x = 1; x < image.width-1; x++) {
                min = Math.min(min,result6.pixels[x][y]);
                max = Math.max(max,result6.pixels[x][y]);
                }
        for (int y = 1; y < image.height-1; y++)
            for (int x = 1; x < image.width-1; x++)
                if(result6.pixels[x][y]== 0){
                    result6.pixels[x][y] =128;
                    }
                else{result6.pixels[x][y] = (int)((result6.pixels[x][y] - min) * 255 / (max - min)); }

               
        
                
        

      
        result.WritePGM(fileNameOut);
        result2.WritePGM(fileNameOut2);
        result3.WritePGM(fileNameOut3);
        result4.WritePGM(fileNameOut4);
        result5.WritePGM(fileNameOut5);
        result6.WritePGM(fileNameOut6);
    }    
}
