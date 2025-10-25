package com.aditya.imageprocessing;

import org.opencv.core.*;
import org.opencv.imgproc.Imgproc;
import org.opencv.highgui.HighGui;

public class Thresholding {

    public static void applyAll(Mat gray) {
        binaryThreshold(gray);
        otsuThreshold(gray);
        adaptiveThreshold(gray);
    }

    private static void binaryThreshold(Mat gray) {
        Mat dst = new Mat();
        Imgproc.threshold(gray, dst, 127, 255, Imgproc.THRESH_BINARY);
        HighGui.imshow("Binary Threshold", dst);
    }

    private static void otsuThreshold(Mat gray) {
        Mat dst = new Mat();
        Imgproc.threshold(gray, dst, 0, 255, Imgproc.THRESH_BINARY + Imgproc.THRESH_OTSU);
        HighGui.imshow("Otsu Threshold", dst);
    }

    private static void adaptiveThreshold(Mat gray) {
        Mat dst = new Mat();
        Imgproc.adaptiveThreshold(
                gray, dst, 255,
                Imgproc.ADAPTIVE_THRESH_GAUSSIAN_C,
                Imgproc.THRESH_BINARY,
                11, 2
        );
        HighGui.imshow("Adaptive Threshold", dst);
    }
}
