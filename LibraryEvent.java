/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;
import java.time.LocalDateTime;
/**
 *
 * @author nouur_mohaamed
 */
public class LibraryEvent {
 

    private String eventId;
    private EventType eventType;
    private LocalDateTime timestamp;

    private Member member;
    private LibraryMaterial material;

    private String description;
    private static int libraryEventIterator=0; 

    public LibraryEvent(EventType eventType,
                        Member member, LibraryMaterial material,
                        String description) {

        this.eventId = generateEventId();
        this.eventType = eventType;
        this.member = member;
        this.material = material;
        this.description = description;
        this.timestamp = LocalDateTime.now();
    }
      private String generateEventId(){
        libraryEventIterator++;
       if(libraryEventIterator<10){
         return "Event00"+libraryEventIterator;  
       }
       else if(libraryEventIterator<100){
           return "Event0"+libraryEventIterator;  
       }
       else{
           return "Event"+libraryEventIterator;  
       }
    }

    // Getters


}
