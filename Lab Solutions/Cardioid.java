// CM0311 lab week 7
// Paul Rosin
// March 2011

import java.io.*;
import java.util.*;

public class Cardioid {
    public static void main(String[] args)
    throws java.io.IOException
    {
        if (args.length != 3) {
            System.out.println("usage: Cardioid input-image output-image output-accumulator");
            System.exit(-1);
        }

        String fileNameIn =  args[0];
        String fileNameOut1 = args[1];
        String fileNameOut2 = args[2];

        double theta,theta_step = 2 * Math.PI / 400.0;
        double a = 69;
        double factor = 0.99;
        double threshold,sum,max;
        int i,x,y,xx,yy,xc,yc;
        boolean flag;

        Image image  = new Image();
        image.ReadPGM(fileNameIn);
        Image result = new Image(image.depth,image.width,image.height);

        double[][] accumulator = new double[image.width][image.height];
        double[][] accumulator2 = new double[image.width][image.height];

        // accumulate votes
        for (y = 0; y < image.height; y++)
            for (x = 0; x < image.width; x++)
                if (image.pixels[x][y] == 0) {
                    for (theta = 0; theta < 2*Math.PI; theta += theta_step) {
                        xc = (int)(x - 2*a*Math.cos(theta) + a*Math.cos(2*theta));
                        yc = (int)(y - 2*a*Math.sin(theta) + a*Math.sin(2*theta));
                        if ((xc >= 0) && (xc < image.width))
                            if ((yc >= 0) && (yc < image.height))
                                accumulator[xc][yc]++;
                    }
                }

        // smooth accumulator - an optional extra
        /*
        for (y = 1; y < image.height-1; y++)
            for (x = 1; x < image.width-1; x++) {
                sum = 0;
                for (yy = -1; yy <= 1; yy++)
                    for (xx = -1; xx <= 1; xx++)
                        sum += accumulator[x+xx][y+yy];
                accumulator2[x][y] = sum / 9.0;
            }
        for (y = 1; y < image.height-1; y++)
            for (x = 1; x < image.width-1; x++) {
                sum = 0;
                for (yy = -1; yy <= 1; yy++)
                    for (xx = -1; xx <= 1; xx++)
                        sum += accumulator2[x+xx][y+yy];
                accumulator[x][y] = sum / 9.0;
            }
        */

        // find maximum value in accumulator
        // and use the to set the threshold
        max = 0;
        for (y = 1; y < image.height-1; y++)
            for (x = 1; x < image.width-1; x++)
                max = Math.max(max,accumulator[x][y]);
        threshold = max * factor;
        //System.out.println("max "+max+" threshold "+threshold);

        /* peak detection */
        for (y = 1; y < image.height-1; y++)
            for (x = 1; x < image.width-1; x++) {
                // only consider above threshold bins
                if (accumulator[x][y] > threshold) {
                    flag = true;
                    for (yy = -1; yy <= 1; yy++)
                        for (xx = -1; xx <= 1; xx++)
                            if ((xx != 0) || (yy != 0))
                                if (accumulator[x+xx][y+yy] > accumulator[x][y])
                                    flag = false;
                    if (flag) {
                        // draw cardioid
                        System.out.println("plotting cardioid at ("+x+","+y+")");
                        for (theta = 0; theta < 2*Math.PI; theta += theta_step/10) {
                            xx = (int)(x + 2*a*Math.cos(theta) - a*Math.cos(2*theta));
                            yy = (int)(y + 2*a*Math.sin(theta) - a*Math.sin(2*theta));
                            if ((xx >= 0) && (xx < image.width))
                                if ((yy >= 0) && (yy < image.height))
                                    image.pixels[xx][yy] = 128;
                        }
                    }
                }
            }

        // rescale accumulator for output
        for (y = 0; y < image.height; y++)
            for (x = 0; x < image.width; x++)
                result.pixels[x][y] = (int)(accumulator[x][y] * 255 / max);

        image.WritePGM(fileNameOut1);
        result.WritePGM(fileNameOut2);
    }
}
