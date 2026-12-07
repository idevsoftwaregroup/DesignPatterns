package org.designpatterns.State.abuse;

public class StopWatch {
    private State currentState;

    public void click() {
        currentState.click();
    }

    public State getCurrentState() {
        return currentState;
    }

    public void setCurrentState(State currentState) {
        this.currentState = currentState;
    }
}
