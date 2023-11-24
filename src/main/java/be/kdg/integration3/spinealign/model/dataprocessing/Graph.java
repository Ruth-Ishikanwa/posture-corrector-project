package be.kdg.integration3.spinealign.model.dataprocessing;

import java.util.Arrays;

public class Graph {
    private int graphID;
    private Measurement[] postureData;

    public Graph(int graphID, Measurement[] postureData) {
        this.graphID = graphID;
        this.postureData = postureData;
    }

    public void drawGraph(){

    }

    public int getGraphID() {
        return graphID;
    }

    public void setGraphID(int graphID) {
        this.graphID = graphID;
    }

    public Measurement[] getPostureData() {
        return postureData;
    }

    public void setPostureData(Measurement[] postureData) {
        this.postureData = postureData;
    }

    @Override
    public String toString() {
        return "Graph{" +
                "graphID=" + graphID +
                ", postureData=" + Arrays.toString(postureData) +
                '}';
    }
}
