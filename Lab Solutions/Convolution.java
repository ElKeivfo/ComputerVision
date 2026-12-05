// CM0311 lab week 3
// Paul Rosin
// March 2011

import java.io.*;
import java.util.*;

public class Convolution {
    public static void main(String[] args)
    throws java.io.IOException
    {
        if (args.length != 2) {
            System.out.println("usage: Convolution input-image output-image");
            System.exit(-1);
        }

        String fileNameIn =  args[0];
        String fileNameOut = args[1];
        double[][] kernel = new double[][] {{1./9,1./9,1./9},{1./9,1./9,1./9},{1./9,1./9,1./9}};
        double sum;

        Image image  = new Image();
        image.ReadPGM(fileNameIn);
        Image result = new Image(image.depth,image.width,image.height);
  
        for (int y = 0; y < image.height-2; y++)
            for (int x = 0; x < image.width-2; x++) {
                sum = 0;
                for (int yy = 0; yy < 3; yy++)
                    for (int xx = 0; xx < 3; xx++)
                        sum += kernel[xx][yy] * image.pixels[x+xx][y+yy];
                result.pixels[x+1][y+1] = (int)sum;
            }

        result.WritePGM(fileNameOut);
    }    
}
