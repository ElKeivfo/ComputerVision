import java.io.*;
import java.util.*;

public class Flip {
    public static void main(String[] args)
    throws java.io.IOException
    {
        String fileNameIn =  args[0];
        String fileNameOut = args[1];
        Image image = new Image();
		int tmp;

        image.ReadPGM(fileNameIn);
  
        for (int y = 0; y < image.height/2; y++)
            for (int x = 0; x < image.width; x++) {
               // if the pixel is directly swapped then the bottom half of the image will be overwritten and duplicated!
               tmp = image.pixels[x][y];
               image.pixels[x][y] = image.pixels[x][image.height-y-1];
               image.pixels[x][image.height-y-1] = tmp;
			}

        image.WritePGM(fileNameOut);
    }    
}
