# OS/cp - Anomaly Detection (MVTec AD)

This repository contains a notebook-centric anomaly detection pipeline for MVTec AD in PyTorch. It is designed for unsupervised defect detection and localization with minimal label usage.

## Overview

- Main notebooks:
  - `2_anomaly.ipynb` - primary pipeline (data preparation, model, inference, evaluation)
  - `03_unsupervised_no_labels.ipynb` - unsupervised experiments
  - `ins.ipynb` - exploratory analysis / tooling
- Supporting script:
  - `test.py` - test/inference helper
- Dataset:
  - `archive/mvtec_anomaly_detection/` (MVTec dataset structure)

## Goals

1. Train on `train/good` images only.
2. Measure image-level and pixel-level anomaly detection metrics.
3. Create per-category evaluation (AUROC, AUPR, F1 for anomaly maps).
4. Generate visualization overlays for anomalous regions.

## Project Structure

- `2_anomaly.ipynb`: core workflow.
- `03_unsupervised_no_labels.ipynb`: approaches without labels.
- `ins.ipynb`: dataset inspection and debugging.
- `test.py`: CLI/testing script.
- `archive/mvtec_anomaly_detection`: dataset with categories and masks.

## Dataset

Dataset layout inside MVTec package (present in this repo):

- `archive/mvtec_anomaly_detection/<class>/train/good/*.png`
- `archive/mvtec_anomaly_detection/<class>/test/good/*.png`
- `archive/mvtec_anomaly_detection/<class>/test/<anomaly_type>/*.png`
- `archive/mvtec_anomaly_detection/<class>/ground_truth/<anomaly_type>/*.png`

Included categories:
- bottle, cable, capsule, carpet, grid, hazelnut, leather, metal_nut, pill, screw, tile, toothbrush, transistor, wood, zipper.

## Setup

Activate your environment (as in your context):

```bash
source /home/doctor/mlcore/bin/activate
pip install -U pip
pip install -r requirements.txt
```

If no `requirements.txt`, install core libs:

```bash
pip install numpy scipy matplotlib pandas scikit-learn scikit-image opencv-python torch torchvision tqdm seaborn jupyterlab
```

Start Jupyter:

```bash
cd /home/doctor/OS/cp
jupyter lab
```

## Usage

1. Set base path in notebook:

```python
DATA_ROOT = "archive/mvtec_anomaly_detection"
```

2. Run the pipeline cells in `2_anomaly.ipynb`:
  - load data
  - define model/feature extractor
  - train on `train/good`
  - infer anomaly score maps on test data
  - compute metrics (image/pixel AUROC, precision, recall)
  - show visualizations

3. Compare against ground truth masks in `ground_truth` to evaluate localization.

## Metrics

- Image-level AUROC
- Pixel-level AUROC
- AUPR (image/pixel)
- Precision, recall, F1 at threshold
- Mean IoU vs ground truth masks

## Reproducibility

- Seed all RNGs:

```python
import random, numpy as np, torch
random.seed(42)
np.random.seed(42)
torch.manual_seed(42)
if torch.cuda.is_available(): torch.cuda.manual_seed_all(42)
```

- Use GPU when available.

## Commands

If adding a CLI wrapper in future:

```bash
python test.py --data_root archive/mvtec_anomaly_detection --category carpet --batch 16 --mode eval
```

## Extensions

- Add `requirements.txt` or `environment.yml`.
- Add `scripts/` for dataset preprocessing, metric aggregation, and visualization.
- Add `models/` for checkpointing.
- Add tests (`tests/test_dataset.py`, `tests/test_metrics.py`, `tests/test_pipeline.py`).

## Troubleshooting

- If files not found: ensure `archive/mvtec_anomaly_detection/<category>` exists.
- If CUDA error: set `CUDA_VISIBLE_DEVICES=0` or use `device='cpu'`.
- If Pillow/OpenCV fail: reinstall `opencv-python-headless`.




