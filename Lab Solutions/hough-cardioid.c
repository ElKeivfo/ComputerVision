/* simple version of Hough transform for cardioid detection
 * (I assume cusp is on right hand size)
 *
 * input = binary edge map (PGM format)
 *
 * written for CM3113 lab
 *
 * Paul Rosin
 * February 2003
 */

#include <stdio.h>
#include <stdlib.h>
#include <math.h>

#ifndef FALSE
#define FALSE 0
#define TRUE (!FALSE)
#endif

#define MAX(a,b)     (((a) > (b)) ? (a) : (b))

#define MAX_SIZE 1000

#define PI 3.1415926

#include "pgmio.h"

unsigned char image[MAX_SIZE][MAX_SIZE];
double accumulator[MAX_SIZE][MAX_SIZE];
double accumulator2[MAX_SIZE][MAX_SIZE];
unsigned char tmp[MAX_SIZE][MAX_SIZE];
int height,width,depth;

double theta,theta_step;
double a = 69;

main(argc,argv)
int argc;
char **argv;
{
    int x,y,xx,yy,i,j,k;
    int flag;
    double factor = 0.99;
    double thresh,sum,max;
    int max_iter = 0;
    int xc,yc;
    int count = 0;

    if (argc == 5) {
        factor = atof(argv[4]);
        printf("factor = %f\n",factor);
    }
    else if (argc != 4) {
        printf("usage: %s input_image accumulator output_image [ threshold factor = [0,1] ]\n",argv[0]);
        exit(-1);
    }

    read_pgm(image,argv[1],&width,&height,&depth);

    theta_step = 2 * PI / 400.0;

    for (y = 0; y < height; y++)
        for (x = 0; x < width; x++)
            accumulator[x][y] = 0;

    for (y = 0; y < height; y++)
        for (x = 0; x < width; x++)
            if (image[x][y] == 0) {
                for (theta = 0; theta < 2*PI; theta += theta_step) {
                    xc = x - 2*a*cos(theta) + a*cos(2*theta);
                    yc = y - 2*a*sin(theta) + a*sin(2*theta);
                    if ((xc >= 0) && (xc < width))
                        if ((yc >= 0) && (yc < height))
                            accumulator[xc][yc]++;
                }
            }

    /* smooth accumulator */
    for (y = 0; y < height; y++)
        for (x = 0; x < width; x++)
            accumulator2[x][y] = accumulator[x][y];
    for (i = 0; i < max_iter; i++) {
        for (y = 1; y < height-1; y++)
            for (x = 1; x < width-1; x++) {
                sum = 0;
                for (yy = -1; yy <= 1; yy++)
                    for (xx = -1; xx <= 1; xx++)
                        sum += accumulator[x+xx][y+yy];
                accumulator2[x][y] = sum / 9.0;
            }
        for (y = 1; y < height-1; y++)
            for (x = 1; x < width-1; x++) {
                sum = 0;
                for (yy = -1; yy <= 1; yy++)
                    for (xx = -1; xx <= 1; xx++)
                        sum += accumulator2[x+xx][y+yy];
                accumulator[x][y] = sum / 9.0;
            }
    }

    max = 0;
    for (y = 1; y < height-1; y++)
        for (x = 1; x < width-1; x++)
            max = MAX(max,accumulator[x][y]);
    thresh = max * factor;
    printf("max %f  thresh %f\n",max,thresh);

    /* peak detection */
    for (y = 1; y < height-1; y++)
        for (x = 1; x < width-1; x++) {
            if (accumulator[x][y] > thresh) {
                flag = TRUE;
                for (yy = -1; yy <= 1; yy++)
                    for (xx = -1; xx <= 1; xx++)
                        if ((xx != 0) || (yy != 0))
                            if (accumulator[x+xx][y+yy] > accumulator[x][y])
                                flag = FALSE;
                if (flag) {
                    draw(x,y);
                    count++;
                }
            }
        }

    printf("found %d cardioids\n",count);
    
    for (y = 0; y < height; y++)
        for (x = 0; x < width; x++)
            tmp[x][y] = accumulator[x][y] * 255 / max;
    write_pgm(tmp,argv[2],width,height);
    write_pgm(image,argv[3],width,height);
}

draw(xc,yc)
int xc,yc;
{
    int x,y;

    for (theta = 0; theta < 2*PI; theta += theta_step) {
        x = xc + 2*a*cos(theta) - a*cos(2*theta);
        y = yc + 2*a*sin(theta) - a*sin(2*theta);
        if ((x >= 0) && (x < width))
            if ((y >= 0) && (y < height))
                image[x][y] = 128;
    }
}
