// compute some shape measures from a segmented image - CM3113 lab week 4
// Paul Rosin
// November 2020

import java.io.*;
import java.util.*;

public class Shape {
    public static void main(String[] args)
    throws java.io.IOException
    {
        if (args.length != 1) {
            System.out.println("usage: Shape input-image");
            System.exit(-1);
        }

        String fileNameIn =  args[0];
        int p;
        int label;
        double m00,m01,m10,xMean,yMean;
        double mu00,mu02,mu20,mu11;
        double nu00,nu02,nu20,nu11;
        double phi1,phi2;

        Image image = new Image();
        Image imageBinary = new Image();
        image.ReadPGM(fileNameIn);
        Image result1 = new Image(image.depth,image.width,image.height);

        label = 200;

        m00 = m(0,0,image,label);
        m01 = m(0,1,image,label);
        m10 = m(1,0,image,label);
        xMean = m10 / m00;
        yMean = m01 / m00;
        System.out.println("centroid = ("+xMean+","+yMean+")");
        System.out.println("area = "+m00);

        /* central moments */
        mu00 = mu(0,0,xMean,yMean,image,label);
        mu02 = mu(0,2,xMean,yMean,image,label);
        mu20 = mu(2,0,xMean,yMean,image,label);
        mu11 = mu(1,1,xMean,yMean,image,label);

        /* make scale invariant */
        nu00 = mu00 / Math.pow(m00,(0 + 0) / 2.0 + 1);
        nu11 = mu11 / Math.pow(m00,(1 + 1) / 2.0 + 1);
        nu20 = mu20 / Math.pow(m00,(2 + 0) / 2.0 + 1);
        nu02 = mu02 / Math.pow(m00,(0 + 2) / 2.0 + 1);
    
        /* make rotation invariant */
        phi1 = nu20 + nu02;
        phi2 = Math.pow(nu20 - nu02,2) + 4 * Math.pow(nu11,2);
        System.out.println("Hu moment invariants: "+phi1+" "+phi2);

        // make a binary version of the image for the given label
        imageBinary.width = image.width; imageBinary.height = image.height;
        for (int y = 0; y < image.height; y++)
            for (int x = 0; x < image.width; x++)
                if (image.pixels[x][y] == label)
                    imageBinary.pixels[x][y] = 1;
                else
                    imageBinary.pixels[x][y] = 0;

        p = perimeter(imageBinary);
        System.out.println("perimeter = "+p);
        System.out.println("compactness = "+p*p/m00);
    }    

    public static int perimeter(Image image)
    {
        int x,y;
        int count = 0;
    
        for (y = 0; y < image.height-1; y++)
           for (x = 0; x < image.width-1; x++) {
               if (image.pixels[x][y] != image.pixels[x+1][y])
                   count++;
               if (image.pixels[x][y] != image.pixels[x][y+1])
                   count++;
           }
        return count;
    }

    public static double m(int p, int q, Image image, int label)
    {
        int x,y;
        double r = 0;
    
        for (y = 0; y < image.height; y++)
           for (x = 0; x < image.width; x++)
              if (image.pixels[x][y] == label)
                 r += Math.pow((double)x,(double)p) *
                      Math.pow((double)y,(double)q);
    
        return r;
    }
    
    public static double mu(int p, int q, double xMean, double yMean, Image image, int label)
    {
        int x,y;
        double r = 0;
    
        for (y = 0; y < image.height; y++)
           for (x = 0; x < image.width; x++)
              if (image.pixels[x][y] == label)
                  r += Math.pow((double)(x-xMean),(double)p) *
                       Math.pow((double)(y-yMean),(double)q);
    
        return r;
    }

}
