package library.observer;

import library.controller.LibraryController;
import library.domain.Member;
import library.event.LibraryEvent;

/** Delivers a message to the one member named in the event. Contains no business rules. */
public class LibraryMemberNotice implements LibraryObserver {
    private final LibraryController subject;

    public LibraryMemberNotice(LibraryController subject) {
        this.subject = subject;
    }

    @Override
    public void notify(LibraryEvent event) {
        if (event == null || event.getEventType() == null) return;
        Member member = event.getMember();
        if (member == null) return; // nobody to address
        System.out.printf("[NOTICE -> %s (%s)] %s: %s%n", member.getName(), member.getMemberId(),
                event.getEventType().getTitle(), event.getDescription());
    }
}
