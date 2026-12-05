// CM0311 lab week 3
// Paul Rosin
// March 2011

import java.util.*;

public class Median {
    public static void main(String[] args)
    throws java.io.IOException
    {
        if (args.length != 2) {
            System.out.println("usage: Median input-image output-image");
            System.exit(-1);
        }

        String fileNameIn =  args[0];
        String fileNameOut = args[1];
        int [] data = new int[9];
        int i;

        Image image  = new Image();
        image.ReadPGM(fileNameIn);
        Image result = new Image(image.depth,image.width,image.height);
  
        for (int y = 0; y < image.height-2; y++)
            for (int x = 0; x < image.width-2; x++) {
                i = 0;
                for (int yy = 0; yy < 3; yy++)
                    for (int xx = 0; xx < 3; xx++)
                        data[i++] = image.pixels[x+xx][y+yy];
                Arrays.sort(data);
                result.pixels[x+1][y+1] = data[4];
            }

        result.WritePGM(fileNameOut);
    }    
}
