package org.designpatterns.State.abuse;

public class RunState implements State {
    private StopWatch stopWatch;

    public RunState(StopWatch stopWatch) {
        this.stopWatch = stopWatch;
    }

    @Override
    public void click() {
        stopWatch.setCurrentState(new StopState(stopWatch));
        System.out.println("Stopped.");
    }
}
