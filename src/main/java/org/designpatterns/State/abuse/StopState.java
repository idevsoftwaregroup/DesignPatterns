package org.designpatterns.State.abuse;

public class StopState implements State {

    private StopWatch  stopWatch;
    public StopState(StopWatch stopWatch) {
        this.stopWatch = stopWatch;
    }

    @Override
    public void click() {
        stopWatch.setCurrentState(new RunState(stopWatch));
        System.out.println("Stopped.");
    }
}
