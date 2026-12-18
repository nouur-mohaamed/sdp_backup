package library.observer;

import java.time.format.DateTimeFormatter;
import library.controller.LibraryController;
import library.domain.LibraryMaterial;
import library.domain.Member;
import library.event.LibraryEvent;

/** Records every event in the console. */
public class LibraryActivityLog implements LibraryObserver {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private final LibraryController subject;

    public LibraryActivityLog(LibraryController subject) {
        this.subject = subject;
    }

    @Override
    public void notify(LibraryEvent event) {
        if (event == null) return;
        Member m = event.getMember();
        LibraryMaterial mat = event.getMaterial();
        System.out.printf("[LOG] %s | %s | %-19s | member: %s | material: %s | %s%n",
                event.getTimestamp().format(FORMAT), event.getEventId(), event.getEventType(),
                m == null ? "-" : m.getName() + " (" + m.getMemberId() + ")",
                mat == null ? "-" : mat.getName() + " (" + mat.getMaterialId() + ")",
                event.getDescription());
    }
}
