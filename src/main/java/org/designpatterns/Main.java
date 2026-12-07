package org.designpatterns;

import org.designpatterns.State.Canvas;
import org.designpatterns.State.EraseTool;
import org.designpatterns.State.abuse.StopWatch;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        //region Memnto Design Pattern
        /**
         * Memento
         */
        //        write your code here ...
        //        var editor = new Editor();
        //        var history = new History();
        //
        //        editor.setContent("a");
        //        history.push(editor.createState());
        //
        //        editor.setContent("b");
        //        history.push(editor.createState());
        //
        //        editor.setContent("c");
        //        editor.restore(history.pop());
        //
        //        System.out.println(editor.getContent());
        //endregion

        //region State Design Pattern
//        var canvas = new Canvas();
//        canvas.setToolTypes(new EraseTool());
//        canvas.mouseUp();
//        canvas.mouseDown();
        var stopWatch = new StopWatch();
        stopWatch.click();
//        stopWatch.click();
//        stopWatch.click();

        //endregion
    }
}
