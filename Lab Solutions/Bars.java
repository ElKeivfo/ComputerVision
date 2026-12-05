// CM0311 lab week 5
// Paul Rosin
// March 2011

import java.io.*;
import java.util.*;

public class Bars {
    public static void main(String[] args)
    throws java.io.IOException
    {
        if (args.length != 2) {
            System.out.println("usage: Bars input-image output-image");
            System.exit(-1);
        }

        String fileNameIn =  args[0];
        String fileNameOut = args[1];
        double[][] kernel = new double[][] {{1,2,1},{-2,-4,-2},{1,2,1}};
        double horizontal,vertical;
        double min,max,factor;

        Image image  = new Image();
        image.ReadPGM(fileNameIn);
        Image result = new Image(image.depth,image.width,image.height);
  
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

                result.pixels[x+1][y+1] = (int)Math.sqrt(horizontal*horizontal+vertical*vertical);
            }

        // rescale to [0,255]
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
