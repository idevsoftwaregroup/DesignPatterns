package org.designpatterns.Memento;

public class EditorState {

    // Fields
    private final String content;

    /**
     * Constructor
     * @param content
     */
    public EditorState(String content) {
        this.content = content;
    }

    /**
     * getContent() Method
     * @return nothing but content
     */
    public String getContent() {
        return content;
    }
}
