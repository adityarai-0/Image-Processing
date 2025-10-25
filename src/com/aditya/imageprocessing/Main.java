package com.aditya.imageprocessing;

import org.opencv.core.*;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;
import org.opencv.highgui.HighGui;


public class Main {
    static {
        System.loadLibrary(Core.NATIVE_LIBRARY_NAME);
    }

    public static void main(String[] args) {

        // ✅ Load image safely
        Mat src = Imgcodecs.imread("C:\\Users\\adity\\IdeaProjects\\ImageProcessing\\src\\resources\\images\\sample.jpg");

        if (src.empty()) {
            System.err.println("⚠️ Image not found! Please check the path: resources/images/sample.jpg");
            return;
        }

        // ✅ Convert to grayscale for intensity-based operations
        Mat gray = new Mat();
        Imgproc.cvtColor(src, gray, Imgproc.COLOR_BGR2GRAY);

        // ✅ Apply image processing modules
        Filters.applyAll(src.clone());                 // classical filtering
        Thresholding.applyAll(gray.clone());           // thresholding techniques
        EdgeDetection.detectAll(gray.clone());         // edge detection
        CornerDetection.detectCorners(gray.clone(), src.clone()); // corner detection
        TextureAnalysis.analyzeTexture(gray.clone());  // texture analysis

        // ✅ Keep windows open until user closes them
        HighGui.waitKey(0);
        HighGui.destroyAllWindows();

        System.exit(0);
    }
}
