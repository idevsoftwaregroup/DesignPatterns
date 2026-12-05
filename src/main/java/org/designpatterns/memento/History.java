package org.designpatterns.memento;

import java.util.ArrayList;
import java.util.List;

public class History {
    /**
     * Field history
     * @type List<EditorState>
     */
    private List<EditorState> states = new ArrayList<>();

    /**
     * @type Method
     * @action push(states)
     * @description: collect and insert list of states into the stack list
     */
    public void push(EditorState state) {
        states.add(state);
    }

    /**
     * @type Method
     * @action pop()
     * @description: removes states from the stack list
     */
    public EditorState pop() {
        var lastIndex = states.size() - 1;
        var lastState = states.get(lastIndex);
        states.remove(lastIndex);

        return lastState;
    }
}
