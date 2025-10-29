# 🖼️ Image Processing  

A comprehensive collection of image processing algorithms, utilities, and example implementations built using **Python**, **OpenCV**, and **NumPy**.  
Created and maintained by **Aditya Rai**.

---

## 📘 Overview  

This repository serves as a learning and experimentation hub for computer vision and digital image processing techniques.  
It demonstrates both fundamental and advanced operations—ranging from basic filtering and enhancement to edge detection and morphological transformations.

Whether you’re a beginner exploring image processing or a developer building your own vision applications, this repository provides a clear, modular, and well-documented foundation.

---

## 🚀 Features  

✅ Image I/O and Visualization  
✅ Grayscale, Binary, and Color Transformations  
✅ Filtering — Gaussian, Median, Bilateral, and Sharpening  
✅ Edge Detection — Sobel, Canny, Laplacian  
✅ Histogram Equalization and CLAHE  
✅ Morphological Operations — Erosion, Dilation, Opening, Closing  
✅ Contour Detection and Object Boundaries  
✅ Noise Reduction and Thresholding Techniques  
✅ Image Blending and Masking  
✅ Interactive Demos and Tutorials  

---

## 🗂️ Project Structure  

Image-Processing/
│
├── src/
│ ├── filters.py # Blur, sharpen, smooth filters
│ ├── edges.py # Sobel, Canny, Laplacian operators
│ ├── morphology.py # Erosion, dilation, opening, closing
│ ├── histogram.py # Equalization, CLAHE, contrast ops
│ ├── utils.py # Common helper functions (load/save images)
│ └── main.py # Example usage / main runner script
│
├── data/
│ ├── input/ # Sample input images
│ └── output/ # Processed output images
│
├── demos/
│ ├── edge_demo.py # Demonstration of edge detection
│ ├── filter_demo.py # Comparison of filter effects
│ └── morph_demo.py # Morphological transformations
│
├── requirements.txt # Python dependencies
├── LICENSE
└── README.md


---

## ⚙️ Installation  

### Step 1 — Clone the Repository  
```bash
git clone https://github.com/adityarai-0/Image-Processing.git
cd Image-Processing

Step 2 — Set Up a Virtual Environment (Recommended)

python -m venv venv
source venv/bin/activate  # for Linux/Mac
venv\Scripts\activate     # for Windows

Step 3 — Install Dependencies

pip install -r requirements.txt

requirements.txt example:

opencv-python
numpy
matplotlib

🧠 Usage
1️⃣ Run a Demo

To visualize the effects of various filters or transformations:

python demos/filter_demo.py

2️⃣ Run a Custom Script

Example usage:

from src.filters import apply_gaussian_blur
from src.utils import load_image, show_image, save_image

# Load and process image
img = load_image("data/input/sample.jpg")
blurred = apply_gaussian_blur(img, kernel_size=(7,7))

# Display and save output
show_image("Blurred Image", blurred)
save_image("data/output/blurred_sample.jpg", blurred)

🧩 Example Results
Operation	Input	Output
Gaussian Blur	
	
Edge Detection	
	
Morphology	
	

(You can replace these with your actual image links or local images later.)
💡 Learning Topics Covered

    Image Representations (Grayscale, RGB, HSV)

    Filtering and Convolution Kernels

    Edge Detection Theory

    Morphological Operations

    Thresholding and Segmentation

    Histogram-Based Enhancement

    Practical OpenCV Implementations

🧰 Tools and Technologies
Tool	Purpose
Python 3.11	Programming language
OpenCV	Image processing operations
NumPy	Array manipulation and matrix operations
Matplotlib	Visualization and plotting
📈 Future Enhancements

🔹 Integrate Deep Learning-based image enhancement models
🔹 Add GUI for interactive image editing
🔹 Implement real-time webcam processing
🔹 Add benchmark comparisons between algorithms
👨‍💻 Contributing

Contributions are always welcome!
To contribute:

    Fork this repo

    Create a new branch

git checkout -b feature-name

Commit your changes

    git commit -m "Added new filter module"

    Push and open a Pull Request

Make sure your code follows PEP8 guidelines and includes comments/documentation.
