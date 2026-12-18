package library.observer;

import library.event.LibraryEvent;

/** Implemented by anything that reacts to library events. */
public interface LibraryObserver {
    // Overloads (does not clash with) Object.notify(), which takes no arguments.
    void notify(LibraryEvent event);
}
