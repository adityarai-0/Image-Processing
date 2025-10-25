package com.aditya.imageprocessing;

import org.opencv.core.*;
import org.opencv.imgproc.Imgproc;

public class TextureAnalysis {

    public static void analyzeTexture(Mat gray) {
        Mat gradX = new Mat(), gradY = new Mat(), magnitude = new Mat();
        Imgproc.Sobel(gray, gradX, CvType.CV_64F, 1, 0);
        Imgproc.Sobel(gray, gradY, CvType.CV_64F, 0, 1);
        Core.magnitude(gradX, gradY, magnitude);
        Scalar meanGrad = Core.mean(magnitude);
        System.out.println("Average texture magnitude: " + meanGrad.val[0]);
    }
}
