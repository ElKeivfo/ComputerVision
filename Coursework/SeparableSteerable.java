

import java.io.*;
import java.util.*;
//import java.awt.Image;


public class SeparableSteerable {
    public static void main(String[] args)
    throws java.io.IOException
    {
        if (args.length != 2) {
            System.out.println("usage: SeparableSteerable input-image output-image");
            System.exit(-1);
        }

        String fileNameIn =  args[0];
        String fileNameOut = args[1];
        

        Image image  = new Image();
        image.ReadPGM(fileNameIn);
        System.out.println("h: "+image.height+" w:"+image.width);
        //image = Image(image.depth,image.width+2,image.height+2);
        Image result  = new Image();
        result.ReadPGM(fileNameIn);
        //Image result = new Image(image.depth,image.width+12,image.height=12);
      

        for (int y = 0; y < image.height-6; y++)
            for (int x = 0; x < image.width-12; x++){
                if(y == 0 || y == 1 || y == 2 || y == 3 || y == 4 ||y == 5){
                    result.pixels[x+6][y] = image.pixels[x][y];
                    result.pixels[x+6][y+6] = image.pixels[x][y];

                }
                else if(y == image.height-7 || y == image.height-8 || y == image.height-9 || y == image.height-10 || y == image.height-11 ||y == image.height-12){
                    
                   
                    result.pixels[x+6][y] = image.pixels[x][y-6];  
                    
                    result.pixels[x+6][y+6] = image.pixels[x][y-12];
                    System.out.println("x "+x+" y "+y);

                }
                else{
                result.pixels[x+6][y+6] = image.pixels[x][y];}
            }

        for (int y = 0; y < image.height; y++)//image.width
            for (int x = 0; x < image.width; x++){
                if(x == 0 || x == 1 || x == 2 || x == 3 || x == 4 ||x == 5){
                    result.pixels[0][y] = result.pixels[11][y];
                    result.pixels[1][y] = result.pixels[10][y];
                    result.pixels[2][y] = result.pixels[9][y];
                    result.pixels[3][y] = result.pixels[8][y];
                    result.pixels[4][y] = result.pixels[7][y];
                    result.pixels[5][y] = result.pixels[6][y];


                }
                if(x == image.width-6 || x == image.width-5 || x == image.width-4 || x == image.width-3 || x == image.width-4 ||x == image.width-5){
                    result.pixels[image.width-1][y] = result.pixels[image.width-12][y];
                    result.pixels[image.width-2][y] = result.pixels[image.width-11][y];
                    result.pixels[image.width-3][y] = result.pixels[image.width-10][y];
                    result.pixels[image.width-4][y] = result.pixels[image.width-9][y];
                    result.pixels[image.width-5][y] = result.pixels[image.width-8][y];
                    result.pixels[image.width-6][y] = result.pixels[image.width-7][y];


                }
                
            }

       
        result.WritePGM(fileNameOut);
    }    
}
