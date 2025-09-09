public class TicketMachine
{
    // instance variables - replace the example below with your own
    private int ticket_price;
    private int total_money;
    private int customer_balance;
    
    public TicketMachine(int price) {
        this.ticket_price = price;
        this.total_money = 0;
        this.customer_balance = 0;
    }
    
    public int getTotalMoney() {
        return total_money;
    }
    
    public int getTicketPrice() {
        return ticket_price;
    }
    
    public int getCustomerBalance() {
        return customer_balance;
    }
    
    public void insertMoney(int money) {
        if (money < 0) {
            System.out.println("Cant be negative");
        }
        else {
            customer_balance += money;
        }
    }
    
    public void processTicket() {
        if (customer_balance < ticket_price) {
            System.out.println("Not enough, please insert at least " + (ticket_price  - customer_balance) + " more");
        } else {
            total_money += ticket_price;
            customer_balance -= ticket_price;
            System.out.println("Success!");
        }
    }
    
    public int refund() {
        if (customer_balance < 0) {
            System.out.println("Not eligible for refund!");
            return 0;
        } else {
            int refund_amount = customer_balance;
            System.out.println("Refunding " + (this.customer_balance) + " amount");
            customer_balance = 0;
            return refund_amount;
        }
        
    }
}
