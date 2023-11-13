package be.kdg.integration3.spinealign.model.dataprocessing;

import java.util.Arrays;

public class Graph {
    private int graphID;
    private PostureData[] postureData;

    public Graph(int graphID, PostureData[] postureData) {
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

    public PostureData[] getPostureData() {
        return postureData;
    }

    public void setPostureData(PostureData[] postureData) {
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
