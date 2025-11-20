package application;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class Submit  implements EventHandler<ActionEvent> {
    @Override
    public void handle (ActionEvent arg0) {
        System.out.println("Application sent");

    }
}