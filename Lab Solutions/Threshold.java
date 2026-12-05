// extract two sets of text in the underwriting example from CM0311 lab week 4
// Paul Rosin
// March 2011

import java.io.*;
import java.util.*;

public class Threshold {
    public static void main(String[] args)
    throws java.io.IOException
    {
        if (args.length != 3) {
            System.out.println("usage: Threshold input-image output-image1 output-image2");
            System.exit(-1);
        }

        String fileNameIn =  args[0];
        String fileNameOut1 = args[1];
        String fileNameOut2 = args[2];
        double [] histogram = new double[256];
        double [] histogram2 = new double[256];
        double [] peakValue = new double[3];
        int [] peakLocation = new int[3];
        int threshold1,threshold2;

        Image image = new Image();
        image.ReadPGM(fileNameIn);
        Image result1 = new Image(image.depth,image.width,image.height);
        Image result2 = new Image(image.depth,image.width,image.height);
  
        // construct histogram
        for (int y = 0; y < image.height; y++)
            for (int x = 0; x < image.width; x++)
                histogram[image.pixels[x][y]]++;

        // smooth histogram
        for (int i = 1; i < 255; i++)
            histogram2[i] = histogram[i-1] + histogram[i] + histogram[i+1] / 3;
        for (int i = 1; i < 255; i++)
            histogram[i] = histogram2[i-1] + histogram2[i] + histogram2[i+1] / 3;

        // non-maximal supression
        for (int i = 1; i < 255; i++)
            if ((histogram[i] < histogram[i-1]) || (histogram[i] < histogram[i+1]))
                histogram2[i] = 0;
            else
                histogram2[i] = histogram[i];

        // find 1st main peak
        peakValue[0] = 0; peakLocation[0] = -1;
        for (int i = 1; i < 255; i++)
            if (histogram2[i] > peakValue[0]) {
                peakValue[0] = histogram2[i];
                peakLocation[0] = i;
            }

        // find 2nd main peak
        histogram2[peakLocation[0]] = 0;
        peakValue[1] = 0; peakLocation[1] = -1;
        for (int i = 1; i < 255; i++)
            if (histogram2[i] > peakValue[1]) {
                peakValue[1] = histogram2[i];
                peakLocation[1] = i;
            }

        // find 3rd main peak
        histogram2[peakLocation[1]] = 0;
        peakValue[2] = 0; peakLocation[2] = -1;
        for (int i = 1; i < 255; i++)
            if (histogram2[i] > peakValue[2]) {
                peakValue[2] = histogram2[i];
                peakLocation[2] = i;
            }

        // sort peak locations
        Arrays.sort(peakLocation);

        System.out.println("peak locations at intensities: "
            +peakLocation[0]+", "+peakLocation[1]+", "+peakLocation[2]);

        // set thresholds
        threshold1 = (peakLocation[0] + peakLocation[1]) / 2;
        threshold2 = (peakLocation[1] + peakLocation[2]) / 2;

        // threshold image
        for (int y = 0; y < image.height; y++)
            for (int x = 0; x < image.width; x++) {
                // first set of text
                if (image.pixels[x][y] < threshold1)
                    result1.pixels[x][y] = 0;
                else
                    result1.pixels[x][y] = 255;

                // second set of text
                if ((image.pixels[x][y] < threshold2) &&(image.pixels[x][y] >= threshold1))
                    result2.pixels[x][y] = 0;
                else
                    result2.pixels[x][y] = 255;
            }

        result1.WritePGM(fileNameOut1);
        result2.WritePGM(fileNameOut2);
    }    
}
