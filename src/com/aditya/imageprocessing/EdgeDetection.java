package com.aditya.imageprocessing;

import org.opencv.core.*;
import org.opencv.imgproc.Imgproc;
import org.opencv.highgui.HighGui;

public class EdgeDetection {

    public static void detectAll(Mat gray) {
        cannyEdges(gray);
        sobelEdges(gray);
    }

    private static void cannyEdges(Mat gray) {
        Mat edges = new Mat();
        Imgproc.Canny(gray, edges, 100, 200);
        HighGui.imshow("Canny Edges", edges);
    }

    private static void sobelEdges(Mat gray) {
        Mat gradX = new Mat(), gradY = new Mat(), absGrad = new Mat();
        Imgproc.Sobel(gray, gradX, CvType.CV_16S, 1, 0);
        Imgproc.Sobel(gray, gradY, CvType.CV_16S, 0, 1);
        Core.convertScaleAbs(gradX, gradX);
        Core.convertScaleAbs(gradY, gradY);
        Core.addWeighted(gradX, 0.5, gradY, 0.5, 0, absGrad);
        HighGui.imshow("Sobel Gradient", absGrad);
    }
}
