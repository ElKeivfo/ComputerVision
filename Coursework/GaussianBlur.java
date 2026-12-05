

import java.io.*;
import java.util.*;
//import java.awt.Image;


public class GaussianBlur {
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
        
        Image result = new Image(image.depth,image.width-2,image.height-2);
        
        for(int y=0; y<result.height;y++){
            for(int x=0; x<result.width;x++){
                result.pixels[x][y] = (4*image.pixels[x+1][y+1]
                + 2*image.pixels[x+1][y]
                + 2*image.pixels[x+1][y+2]
                + 2*image.pixels[x][y+1]
                + 2*image.pixels[x+2][y+1]
                + image.pixels[x][y]
                + image.pixels[x][y+2]
                + image.pixels[x+2][y]
                + image.pixels[x+2][y+2])/16;
            }
        }
        

      
        result.WritePGM(fileNameOut);
    }    
}
