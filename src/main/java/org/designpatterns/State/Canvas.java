package org.designpatterns.State;

public class Canvas {

    private Tool currentTool;

    public void mouseUp() {
        currentTool.mouseUp();
    }
    public void mouseDown() {
        currentTool.mouseDown();
    }

    public Tool getToolTypes() {
        return currentTool;
    }

    public void setToolTypes(Tool toolTypes) {
        this.currentTool = toolTypes;
    }
}
