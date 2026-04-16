package com.project.model;

import java.util.ArrayList;
import java.util.List;

public class DocumentInfo {

    private final String fileName;
    private int frequency;
    private final List<Integer> positions;

    public DocumentInfo(String fileName) {
        this.fileName = fileName;
        this.frequency = 0;
        this.positions = new ArrayList<>();
    }

    public String getFileName() {
        return fileName;
    }

    public int getFrequency() {
        return frequency;
    }

    public List<Integer> getPositions() {
        return List.copyOf(positions);
    }

    public void addPosition(int position) {
        positions.add(position);
        frequency++;
    }
}
