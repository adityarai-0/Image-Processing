package com.aditya.imageprocessing;

import org.opencv.core.*;
import org.opencv.imgproc.Imgproc;
import org.opencv.highgui.HighGui;

public class CornerDetection {

    public static void detectCorners(Mat gray, Mat color) {

        // Parameters
        int maxCorners = 100;
        double qualityLevel = 0.01;
        double minDistance = 10;
        int blockSize = 3;
        boolean useHarrisDetector = false;
        double k = 0.04;

        // Output corners
        MatOfPoint corners = new MatOfPoint();

        // Run corner detection
        Imgproc.goodFeaturesToTrack(
                gray,
                corners,
                maxCorners,
                qualityLevel,
                minDistance,
                new Mat(),
                blockSize,
                useHarrisDetector,
                k
        );

        // Convert to points and draw
        for (Point p : corners.toArray()) {
            Imgproc.circle(color, p, 5, new Scalar(0, 0, 255), 2);
        }

        HighGui.imshow("Detected Corners", color);
        HighGui.waitKey(0);
    }
}
