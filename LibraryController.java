/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

import java.util.List;

public class LibraryController{
    private LibraryModel model;
    private LibraryView view;
    private LibraryEvent currentEvent;
    private List<LibraryObserver> observers;
    public void borrowMaterial(LibraryMaterial material,Member member){
        this.setEvent(model.borrowMaterial(member, material));   
    }
    public void returnMaterial(Member member){
        // libraryMaterialIterator = model.createLibraryMaterialIterator
        String nameOfReturnedMaterial=view.selectReturnedMaterialMessage(member.getName()/*,libraryMaterialIterator*/); // pass a libraryMaterial iterator as a parameter 
        LibraryMaterial ReturnedMaterial= model.matchNameWithLibraryMaterial(nameOfReturnedMaterial/*,libraryMaterialIterator*/);
        LibraryEvent event = model.returnMaterial(member, ReturnedMaterial);
        this.setEvent(event);
        Member nextPotentialBorrower=model.getTheNextReserver(ReturnedMaterial);
         // ask wether to confirm or cancel reservation and get the response as input 
        String response=view.completeReservationMessage(nextPotentialBorrower.getName(),ReturnedMaterial.getTitle());
        if(response=="yes"){
            this.setEvent(model.completeReservation(nextPotentialBorrower, ReturnedMaterial));
        }
        else{
            this.setEvent(model.cancelReservation(nextPotentialBorrower, ReturnedMaterial));
        }
    }
    public void setEvent(LibraryEvent event){
        this.currentEvent=event;
        this.notifyObserervers();
    }
    public void notifyObserervers(){
        for(LibraryObserver o:observers){
            o.notify(currentEvent);
        }
    }
    
}
