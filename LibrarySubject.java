package library.observer;

/** Implemented by the object that publishes library events. */
public interface LibrarySubject {
    void addObserver(LibraryObserver o);
    void removeObserver(LibraryObserver o);
    void notifyObservers();
}
