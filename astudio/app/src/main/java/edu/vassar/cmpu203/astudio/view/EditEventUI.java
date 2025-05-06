package edu.vassar.cmpu203.astudio.view;

import edu.vassar.cmpu203.astudio.model.Event;

public interface EditEventUI {
    interface Listener {
        void onConfirmEdit(Event originalEvent, Event updatedEvent);
        void onCancelEdit();

        void onDeleteEvent(Event event);
    }
}
