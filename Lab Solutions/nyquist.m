% apply Nyquist–Shannon sampling theorem

clear all
close all

factor = 8;

a = imread('lines.pgm');
a = im2double(a);
[nr nc] = size(a);

tiledlayout(2,4,"TileSpacing","Compact","Padding","Compact");

nexttile
imshow(a); title('source image');

A = fft2(a);
nexttile
imshow(log(abs( fftshift(A) )),[]); title('Fourier transform');

% create low pass filter to avoid aliasing
% Nyquist: bandwidth should be no more than half the sample rate
% since I am reducing the sampling to a quarter in each dimension
% maximum frequency is nr/2
limit = nr / (2 * 2 * factor);
H = zeros(nr,nc);
% box car filter
% H(256-limit:256+limit,256-limit:256+limit) = 1;
% replaced by disk
midr = nr/2+1;
midc = nc/2+1;
radius2 = limit^2;
for c = 1:nc
	for r = 1:nr
		d2 = (c - midc)^2 + (r - midr)^2;
		if (d2 <= radius2)
			H(r,c) = 1;
		end
	end
end

% the above was quicker than this vectorised version
%H = zeros(nr,nc);
%[R,C] = meshgrid(-nr/2:nr/2-1,-nc/2:nc/2-1);
%d2 = R.^2 + C.^2;
%H(d2 <= radius2) = 1;

% a little blurring to reduce ringing; just a quick hack
H = conv2(H,ones(3)/3^2,"same");

% H is already shifted with the DC at the centre, so this shifts it back
H = fftshift(H);

A = A.*H;
nexttile
imshow(log(abs( fftshift(A) )),[]); title('filtered frequency domain');

b = ifft2(A);
b = real(b);
nexttile
imshow(b); title('filtered image');

c = b(1:factor:end,1:factor:end);
nexttile
imshow(c); title('subsampled filtered image');

d = a(1:factor:end,1:factor:end);
nexttile
imshow(d); title('subsampled unfiltered image');

e = imresize(a,1/factor);
nexttile
imshow(e); title('Matlab imresize');

E = fft2(e);
nexttile
imshow(log(abs( fftshift(E) )),[]); title('Fourier transform of imresize');
