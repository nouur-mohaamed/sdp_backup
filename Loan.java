/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

/**
 *
 * @author nouur_mohaamed
 */
import java.time.LocalDateTime;

public class Loan {
    private String loanId;
    private LocalDateTime borrowDate;
    private LocalDateTime dueDate;
    private String borrowerId;
    private String borrowedId;
    private String status;
    private static int loanIdIterator=0;

    public Loan(LocalDateTime borrowDate, LocalDateTime dueDate, String borrowerId, String borrowedId, String status) {
        this.loanId = generateLoanId();
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.borrowerId = borrowerId;
        this.borrowedId = borrowedId;
        this.status = status;
    }
        private String generateLoanId(){
        loanIdIterator++;
       if(loanIdIterator<10){
         return "Loan00"+loanIdIterator;  
       }
       else if(loanIdIterator<100){
           return "Loan0"+loanIdIterator;  
       }
       else{
           return "Loan"+loanIdIterator;  
       }
    }

    public String getLoanId() {
        return loanId;
    }


    public LocalDateTime getBorrowDate() {
        return borrowDate;
    }


    public LocalDateTime getDueDate() {
        return dueDate;
    }

    public String getBorrowerId() {
        return borrowerId;
    }

    public String getBorrowedId() {
        return borrowedId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Loan{" +
                "loanId='" + loanId + '\'' +
                ", borrowDate=" + borrowDate +
                ", dueDate=" + dueDate +
                ", borrowerId='" + borrowerId + '\'' +
                ", borrowedId='" + borrowedId + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
