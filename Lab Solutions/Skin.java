// CM0311 lab week 11
// Paul Rosin
// March 2011

import java.io.*;
import java.util.*;

public class Skin
{
    public static void main(String[] args)
    throws java.io.IOException
    {
        if (args.length != 2) {
            System.out.println("usage: Skin input-image output-image");
            System.exit(-1);
        }

        String fileNameIn = args[0];
        String fileNameOut = args[1];
        int sum;
        int [] mean = {300, 234, 230};     // I measured mean skin rgb values (*255)
        int [] sd = {24, 14, 17};          // and standard deviations on faces.ppm
        boolean skin;
        int [] differences = new int[3];

        ImagePPM image = new ImagePPM();
        image.ReadPPM(fileNameIn);
        ImagePPM rgb = new ImagePPM(image.depth,image.width,image.height);

        // compute normalised colours
        for (int y = 0; y < image.height; y++)
            for (int x = 0; x < image.width; x++) {
                sum = (image.pixels[0][x][y] + image.pixels[1][x][y] + image.pixels[2][x][y]) / 3;
                for (int i = 0; i < 3; i++)
                    rgb.pixels[i][x][y] = image.pixels[i][x][y] * 255 / sum;
            }

        // compare independent rgb colour channels to mean & standard deviation
        // this is a very crude model of skin colour!
        for (int y = 0; y < image.height; y++)
            for (int x = 0; x < image.width; x++) {
                for (int i = 0; i < 3; i++)
                    differences[i] = Math.abs(rgb.pixels[i][x][y] - mean[i]);

                // label as skin if each of r,g,b is within 3 standard deviations of mean
                skin = true;
                for (int i = 0; i < 3; i++)
                    if (differences[i] > 3 * sd[i])
                        skin = false;

                if (skin)
                    for (int i = 0; i < 3; i++)
                        image.pixels[i][x][y] = 255;
            }

        image.WritePPM(fileNameOut);
    }
}
