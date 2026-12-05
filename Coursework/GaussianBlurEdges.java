

import java.io.*;
import java.util.*;
//import java.awt.Image;


public class GaussianBlurEdges {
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
        double horizontal,vertical;
        double[][] kernel = new double[][] {{1./10,1,1./10}};
        double[][] kernel2 = new double[][] {{1./10},{1},{1./10}};
        System.out.println("h: "+image.height+" w:"+image.width);
        
        Image result = new Image(image.depth,image.width,image.height);
        
        for (int y = 0; y < image.height-2; y++){
            
            for (int x = 0; x < image.width-2; x++) {
                vertical = 0;
                for (int yy = 0; yy < 3; yy++)
                //int xx = 0;
                    for (int xx = 0; xx < 1; xx++)
                        vertical += kernel[xx][yy] * image.pixels[x+xx][y+yy];
                //result.pixels[x+1][y+1] = (int) vertical;
                //horizontal = 0;
                //int yy = 0;
                horizontal = 0;
                for (int yy = 0; yy < 1; yy++){
                    for (int xx = 0; xx < 3; xx++){
                    horizontal += (int)kernel[yy][xx] * image.pixels[x+xx][y+yy];
                //result.pixels[x+1][y+1] = (int) horizontal;
                    }
                }
                //result.pixels[x+1][y+1] = (int)kernel[yy][xx] * image.pixels[x+xx][y+yy];

                result.pixels[x+1][y+1] = (int)Math.sqrt(horizontal*horizontal+vertical*vertical);
            }
        }

        min = max = result.pixels[1][1];
        for (int y = 1; y < image.height-1; y++)
            for (int x = 1; x < image.width-1; x++) {
                min = Math.min(min,result.pixels[x][y]);
                max = Math.max(max,result.pixels[x][y]);
            }
        for (int y = 1; y < image.height-1; y++)
            for (int x = 1; x < image.width-1; x++)
                result.pixels[x][y] = (int)((result.pixels[x][y] - min) * 255 / (max - min));


      
        result.WritePGM(fileNameOut);
    }    
}
