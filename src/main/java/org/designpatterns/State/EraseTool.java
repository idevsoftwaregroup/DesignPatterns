package org.designpatterns.State;

public class EraseTool implements Tool {
    @Override
    public void mouseUp() {
        System.out.println("Erase icon");
    }

    @Override
    public void mouseDown() {
        System.out.println("Erase sth");
    }
}
