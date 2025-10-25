package com.aditya.imageprocessing;

import org.opencv.core.*;
import org.opencv.imgproc.Imgproc;
import org.opencv.highgui.HighGui;

public class Filters {

    public static void applyAll(Mat src) {
        gaussian(src);
        median(src);
        bilateral(src);
    }

    private static void gaussian(Mat src) {
        Mat dst = new Mat();
        Imgproc.GaussianBlur(src, dst, new Size(5, 5), 0);
        HighGui.imshow("Gaussian Blur", dst);
    }

    private static void median(Mat src) {
        Mat dst = new Mat();
        Imgproc.medianBlur(src, dst, 5);
        HighGui.imshow("Median Blur", dst);
    }

    private static void bilateral(Mat src) {
        Mat dst = new Mat();
        Imgproc.bilateralFilter(src, dst, 9, 75, 75);
        HighGui.imshow("Bilateral Filter", dst);
    }
}
