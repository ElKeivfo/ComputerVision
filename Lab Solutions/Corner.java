// CM0311 lab week 5
// Paul Rosin
// March 2011

import java.io.*;
import java.util.*;

public class Corner {
    public static void main(String[] args)
    throws java.io.IOException
    {
        if (args.length != 3) {
            System.out.println("usage: Corner input-image output-image window-size");
            System.exit(-1);
        }

        String fileNameIn =  args[0];
        String fileNameOut = args[1];
        int window = Integer.parseInt(args[2]);
        int window2 = window / 2;
        int [] data = new int[window*window];
        int i;
        double min,max;

        Image image  = new Image();
        image.ReadPGM(fileNameIn);
        Image result = new Image(image.depth,image.width,image.height);
  
        // median filter
        for (int y = 0; y < image.height-window+1; y++)
            for (int x = 0; x < image.width-window+1; x++) {
                i = 0;
                for (int yy = 0; yy < window; yy++)
                    for (int xx = 0; xx < window; xx++)
                        data[i++] = image.pixels[x+xx][y+yy];
                Arrays.sort(data);
                result.pixels[x+window2][y+window2] = data[window*window/2];
            }

        // compute raw cornerity values
        for (int y = window2; y < image.height-window2; y++)
            for (int x = window2; x < image.width-window2; x++)
                result.pixels[x][y] = Math.abs(image.pixels[x][y] - result.pixels[x][y]);

        // rescale to [0,255]
        min = max = result.pixels[window2][window2];
        for (int y = window2; y < image.height-window2; y++)
            for (int x = window2; x < image.width-window2; x++) {
                min = Math.min(min,result.pixels[x][y]);
                max = Math.max(max,result.pixels[x][y]);
            }
        for (int y = 0; y < image.height; y++)
            for (int x = 0; x < image.width; x++)
                result.pixels[x][y] = (int)((result.pixels[x][y] - min) * 255 / (max - min));

        result.WritePGM(fileNameOut);
    }    
}
