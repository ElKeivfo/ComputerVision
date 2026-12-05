/* basic optical flow/stereo using template matching with correlation
 *
 * assumes input images are identical in size
 *
 * input = binary edge map (PGM format)
 *
 * written for CM3113 lab
 *
 * Paul Rosin
 * December 2012
 */

#include <stdio.h>
#include <stdlib.h>
#include <math.h>

#ifndef FALSE
# define FALSE 0
# define TRUE (!FALSE)
#endif

#define MAX_SIZE 4000

#include "pgmio.h"

#define MAX(a,b)        (((a) > (b)) ? (a) : (b) )
#define MIN(a,b)        (((a) < (b)) ? (a) : (b) )
#define SQR(x)          ((x)*(x))

unsigned char image1[MAX_SIZE][MAX_SIZE];
unsigned char image2[MAX_SIZE][MAX_SIZE];
unsigned char image3[MAX_SIZE][MAX_SIZE];
unsigned char image4[MAX_SIZE][MAX_SIZE];
double correlations[MAX_SIZE][MAX_SIZE];
double disparities[MAX_SIZE][MAX_SIZE];

double data1[MAX_SIZE*MAX_SIZE];
double data2[MAX_SIZE*MAX_SIZE];

int height,width,depth;
int window = 10;
int max_shift = 10;
int inc = 1;
double disparity_limit = 9999;

double correlation();

main(argc,argv)
int argc;
char *argv[];
{
    int x,y,xx,yy,xo,yo,i;
    double rho,min_rho,max_rho,this_max_rho;
    double disparity,min_disparity,max_disparity,tmp;
    char *infile,*infile2,*disparity_file,*correlation_file;
    int count;

    infile = infile2 = disparity_file = correlation_file = NULL;

    /* parse command line */
    for(i = 1; i < argc; i++) {
        if (argv[i][0] == '-') {
            switch(argv[i][1]) {
                case 'i':
                    i++;
                    infile = argv[i];
                    i++;
                    infile2 = argv[i];
                    break;
                case 'c':
                    i++;
                    correlation_file = argv[i];
                    break;
                case 'd':
                    i++;
                    disparity_file = argv[i];
                    break;
                case 'I':
                    i++;
                    inc = atoi(argv[i]);
                    break;
                case 's':
                    i++;
                    window = atoi(argv[i]);
                    window = window;
                    break;
                case 'm':
                    i++;
                    disparity_limit = atoi(argv[i]);
                    break;
                default:
                    printf("unknown option %s\n",argv[i]);
                    options(argv[0]);
            }
        }
        else {
            printf("unknown option %s\n",argv[i]);
            options(argv[0]);
        }
    }

    if ((infile == NULL) || (infile2 == NULL)) {
        printf("require input files\n");
        options(argv[0]);
    }

    if (disparity_file == NULL) {
        printf("require disparity output file\n");
        options(argv[0]);
    }

    read_pgm(image1,infile,&width,&height,&depth);
    read_pgm(image2,infile2,&width,&height,&depth);

    if ((width <= window) || (height <= window)) {
        printf("window must be smaller than image\n");
        exit(-1);
    }

    min_rho = 1; max_rho = -1;
    min_disparity = 9e9; max_disparity = -9e9;
    for (y = 0; y < height-window; y += inc) {
        for (x = 0; x < width-window; x += inc) {

            // get window from first image
            count = 0;
            for (yy = 0; yy < window; yy += 1)
                for (xx = 0; xx < window; xx += 1) {
                    data1[count] = image1[x+xx][y+yy];
                    count++;
                }

            // get window from second image - try various displacements
            disparity = -1;
            this_max_rho = -1;
            for (yo = -max_shift; yo < max_shift; yo += inc)
                for (xo = -max_shift; xo < max_shift; xo += inc) {
                    if ((x+xo >= 0) && (y+yo >= 0) &&
                        (x+xo < width-window) && (y+yo < height-window))
                    {
                        count = 0;
                        for (yy = 0; yy < window; yy += 1)
                            for (xx = 0; xx < window; xx += 1) {
                                data2[count] = image2[x+xx+xo][y+yy+yo];
                                count++;
                            }
                    }

                    rho = correlation(data1,data2,count);

                    if (rho > this_max_rho) {
                        this_max_rho = rho;
                        tmp = sqrt(SQR(xo)+SQR(yo));
                        if (tmp < disparity_limit)
                            disparity = tmp;
                        else
                            disparity = disparity_limit;
                    }
                }

            // currently just reset to zero
            if (disparity == -1)
                disparity = 0;

            correlations[x][y] = this_max_rho;
            disparities[x][y] = disparity;

            max_rho = MAX(correlations[x][y],max_rho);
            min_rho = MIN(correlations[x][y],min_rho);

            max_disparity = MAX(disparities[x][y],max_disparity);
            min_disparity = MIN(disparities[x][y],min_disparity);
        }
    }

    printf("max/min error: %f %f\n",max_rho,min_rho);
    printf("max/min disparity: %f %f\n",max_disparity,min_disparity);

    if (correlation_file != NULL) {
        for (y = 0; y < height-window; y += inc)
            for (x = 0; x < width-window; x += inc)
                image3[x+window/2][y+window/2] = (correlations[x][y] - min_rho) * 255 / (max_rho - min_rho);
        write_pgm(image3,correlation_file,width,height);
    }

    for (y = 0; y < height-window; y += inc)
        for (x = 0; x < width-window; x += inc)
            image4[x+window/2][y+window/2] = (disparities[x][y] - min_disparity) * 255 / (max_disparity - min_disparity);

    write_pgm(image4,disparity_file,width,height);
}

/* Pearson's correlation coefficient */
double correlation(data1,data2,n)
double data1[],data2[];
int n;
{
    int i;
    double mean_x,mean_y,t,xd2,yd2,rho;

    /* perform correlation */
    mean_x = mean_y = 0;
    for (i = 0; i < n; i++) {
        mean_x += data1[i];
        mean_y += data2[i];
    }
    mean_x /= (double)n;
    mean_y /= (double)n;

    t = xd2 = yd2 = 0;
    for (i = 0; i < n; i++) {
        t += (data1[i] - mean_x) * (data2[i] - mean_y);
        xd2 += SQR(mean_x - data1[i]);
        yd2 += SQR(mean_y - data2[i]);
    }

    rho = t / sqrt(xd2 * yd2);

    return(rho);
}

options(progname)
char *progname;
{
    printf("usage: %s [options]\n",progname);
    printf("     -i file1 file2    input image\n");
    printf("     -d file           output disparity image\n");
    printf("     -c file           output correlation image\n");
    printf("     -m int            maximum disparity limit (default: %.1f)\n",disparity_limit);
    printf("     -I int            correlation window increment (default: %d)\n", inc);
    printf("     -s int            size of correlation window (default: %d)\n", window);
    exit(-1);
}
