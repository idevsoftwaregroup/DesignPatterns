package org.designpatterns.memento;

public class Editor {
    /**
     * content
     */
    private String content;

    /**
     * Methods
     * @return content
     */
    public EditorState createState() {
        return new EditorState(content);
    }
    public void restore(EditorState state) {
        content = state.getContent();
    }

    /**
     * Getter & Setter
     * @return content
     */
    public String getContent() { return content; }
    public void setContent(String content) {
        this.content = content;
    }

}
