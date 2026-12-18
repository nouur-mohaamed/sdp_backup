/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

public class Member {
    private String memberId;
    private static int memberIdIterator=0;
    private String name;
    private BorrowingPolicy policy;
    private int numOfCurrentLoans;
    public String getName(){
        return name;
    }
    
    public Member(String name,BorrowingPolicy policy){
        this.memberId=this.generateMemberId();
        this.name=name;
        this.policy=policy;
        this.numOfCurrentLoans=0;
    }
    public boolean canBorrow(){
        return numOfCurrentLoans<policy.getLoanLimit();
    }
    public void setPolicy(BorrowingPolicy policy){
        this.policy=policy;
    }
    
        private String generateMemberId(){
       memberIdIterator++;
       if(memberIdIterator<10){
         return "Member00"+memberIdIterator;  
       }
       else if(memberIdIterator<100){
           return "Member0"+memberIdIterator;  
       }
       else{
           return "Member"+memberIdIterator;  
       }
       
    }
    public String getId(){
        return memberId;
    }
}
