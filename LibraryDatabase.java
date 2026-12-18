/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LibraryDatabase {
    private static LibraryDatabase database;
    private Map<String,LibraryMaterial> materials;
    private Map<String,Member> members;
    private Map<String,Loan> loans;
    private Map<LoanKey,Loan> activeLoans;
    private LibraryDatabase(){
        materials=new HashMap<>();
        members=new HashMap<>();
        loans=new HashMap<>();
        activeLoans=new HashMap<>();
    }
    static synchronized LibraryDatabase getdatabase(){
        if(database==null){
            database=new LibraryDatabase();
        }
        return database;
    }


    
    public void insertMaterial(String materialId,LibraryMaterial material){ 
        if(!this.materials.containsKey(materialId)){
        this.materials.put(materialId, material);
        }
        else{
            throw new IllegalStateException("Material already exists.");
        }
    }
    public void insertMember(String memberId,Member member){
          if(!this.members.containsKey(memberId)){
        this.members.put(memberId, member);
        }
        else{
            throw new IllegalStateException("Member already exists.");
        }
    }
    public void insertLoan(String loanId,Loan loan){
          if(!this.loans.containsKey(loanId)){
        this.loans.put(loanId, loan);
        }
        else{
            throw new IllegalStateException("Loan already exists.");
        }
    }
    public void insertActiveLoan(LoanKey loanKey,Loan loan){
        if(!this.activeLoans.containsKey(loanKey)){
             this.activeLoans.put(loanKey, loan);
        }
    }
    public Member getMember(String memberId ){
        return this.members.get(memberId);
    }
    public LibraryMaterial getMaterial(String materialId ){
        return this.materials.get(materialId);
    }
    public Loan getLoan(String loanId ){
        return this.loans.get(loanId);
    }
    public void removeActiveLoan(LoanKey loanKey){
        if(this.activeLoans.containsKey(loanKey)){
            this.activeLoans.remove(loanKey);
        }
    }
    public Map<LoanKey,Loan> listActiveLoans(){
        return this.activeLoans;
    }
    public boolean isInActiveLoans(LoanKey loanKey){
        return this.activeLoans.containsKey(loanKey);
    }
    public Map<String,LibraryMaterial> listMaterials(){
        return this.materials;
    }
    
   
}
