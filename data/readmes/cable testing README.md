# Cable Testing and Visual Inspection Suite

## Overview

This repository is a computer vision-based cable inspection toolkit. It is built around a single core script in `tesing_for arc length_measurement/singlecamnew copy.py` (and nearby variants), which performs real-time cable detection, code/marker detection, and length estimation from live camera frames.

## Core Algorithm

The pipeline is composed of the following stages:

1. `safe_load_config()`
   - Reloads parameters from config file (`config_cam.txt`) every `CONFIG_REFRESH` frames.
   - Supports numeric parsing (int/float) and string fallback.

2. `get_roi(frame, cfg)`
   - Extracts ROI from source frame using relative parameters:
     - `ROI_WIDTH_RATIO`, `ROI_HEIGHT`, `ROI_CENTER_X`, `ROI_CENTER_Y`.
   - Limits ROI to image bounds.

3. `detect_white(roi, cfg)`
   - Downsamples ROI for speed.
   - Converts ROI to HSV and computes:
     - white mask = low saturation + high value
     - green mask = expected background/unwanted marker removal
   - Output: binary mask where white cable markers are found.

4. `detect_black(roi, cfg)`
   - Converts ROI to HSV and computes dark area mask for cable body:
     - `BLACK_V_MAX`, `BLACK_S_MAX`, `GREEN_H_MIN`, `GREEN_H_MAX` thresholds.

5. `compute_length(stack, cfg)`
   - Morphological closing + contour extraction.
   - Selects largest contour representing cable.
   - Uses `astar()` graph search on binary mask to get farthest path.
   - Converts pixel length to mm using `SCALE_PX_PER_MM`.

6. `astar(mask, start, end)`
   - A* pathfinding with 8-neighbor connectivity and Euclidean heuristics.
   - Ensures smooth distance estimation even for curved cable segments.

7. `draw_status_panel(h, state)`
   - In-window telemetry for current cable, codes, start/end timestamps.

## Real-time Live Camera Feed Support

The main loop uses OpenCV `VideoCapture`:

- `VIDEO_PATH` set from config, default `0` as first camera.
- `cap.set(cv2.CAP_PROP_FPS, TARGET_PROCESS_FPS)` attempts to set camera FPS.
- Frames are processed continuously with `cv2.imshow` and `q` to quit.
- The pipeline supports USB / external IP / industrial cameras by adjusting `VIDEO_PATH` to device index or URL.


### Code and Cable State Logic

- White run detection tracks sustained white segments (`WHITE_FRAMES_REQUIRED`) to declare a code active.
- Black detection tracks cable presence and triggers `compute_length()` after a gap longer than `BLACK_GAP_FRAMES_REQUIRED`.
- `cable_stack` accumulates black masks during active cable state to compute aggregate length metrics.

## How to Run

1. Activate your Python environment:

```bash
python -m venv .venv
source .venv/bin/activate
pip install opencv-python numpy
```

2. Copy `config_cam.txt` template and adjust thresholds:

```ini
VIDEO_PATH=0
ROI_WIDTH_RATIO=0.3
ROI_HEIGHT=200
ROI_CENTER_X=0.5
ROI_CENTER_Y=0.5
GREEN_H_LOW=40
GREEN_H_HIGH=80
WHITE_S_MAX=40
WHITE_V_MIN=200
BLACK_V_MAX=60
BLACK_S_MAX=60
SCALE_PX_PER_MM=1.8
WHITE_FRAMES_REQUIRED=5
BLACK_GAP_FRAMES_REQUIRED=10
WINDOW_SIZE=30
```

3. Run main script:

```bash
python "tesing_for arc length_measurement/singlecamnew copy.py"
```

4. Quit with `q` key in the display window.

## Folder structure

- `tesing_for arc length_measurement/` - primary live algorithm.
- `inspection_results/` - output archives for cable runs.
- `test2/basler_single_cam.py` - Basler camera-specific adapter.
- `config_cam*.txt` - camera and algorithm tuning.

## Notes

- This repository is a prototype that can be extended for production.
- Tune ROI threshold values per lighting and cable color.
- For higher throughput, set `TARGET_PROCESS_FPS` as needed and adjust `WINDOW_SIZE`.

