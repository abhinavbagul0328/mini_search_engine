# Arc Length Measurement

## Overview

This repository contains Python scripts for measuring arc/contour lengths and analyzing 2D image objects using OpenCV and NumPy. The project focuses on image processing techniques such as contour extraction, center line computation, and ROI-based length measurement useful for cable/sheath inspection and inspection automation.

## Key Scripts

- `arclength.py`: Example script that reads an image (`image.png`), finds contours, computes arc lengths, and visualizes contour points and heuristic total length.
- `ISC_ArcLength_Measurement.py`: Core utility module exposing
  - `preprocessImage(image)` - binarizes and dilates image
  - `getContourCenterLine(img)` - calculates contour center points across rows
  - `measureArcLength(image, scale, ROI, direction, widthrange)` - computes length for target width range in ROI
- `test_ArcLength_Measurement.py`: Usage demo based on `ISC_ArcLength_Measurement` showing how to measure length on a sample image. 

## Setup

### Requirements

- Python 3.8+
- OpenCV (`opencv-python`)
- NumPy
- Matplotlib (optional, used in visualization)
- pandas (optional, used in some helper code)

Install via pip:

```bash
pip install opencv-python numpy matplotlib pandas
```

## Usage

### Run the main pipeline

1. Place an input image named `image.png` or adjust script to load your own file.
2. Run:

```bash
python arclength.py
```

### Use the measurement module

```bash
python test_ArcLength_Measurement.py
```

The script will display intermediate images and print approximated length values.

### Function API

From `ISC_ArcLength_Measurement.py`:

- `preprocessImage(image)` -> binarized image
- `measureArcLength(image, scale, ROI, direction, widthrange)` -> `(image_with_center, length_mm)`

Example:

```python
import cv2
import ISC_ArcLength_Measurement as ArcLength

img = cv2.imread('assets/arc-yy8.png')
scale = 4.66
ROI = ((0,130),(200,780))
widthrange = (15, 70)
processed, length = ArcLength.measureArcLength(img, scale, ROI, 'UpDown', widthrange)
print('Measured length (mm):', length)
cv2.imshow('result', processed)
cv2.waitKey(0)
cv2.destroyAllWindows()
```

## Notes

- If you get no contours, adjust threshold values in `preprocessImage`.
- The code is currently a mix of prototype and proof-of-concept logic; consider refactoring for production use.
- `arclength.py` currently runs with hardcoded display loops and output; adjust to batch processing for headless execution.

## Tests

No formal unit tests included in this repository. Use the sample demo script for manual validation.

## License

Add your own license details here (e.g., MIT, Apache 2.0) as needed.
