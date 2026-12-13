class Car{
    public void start(){
        System.out.println("CAr Started");
    }
    public int add(int a,int b){
        int sum=a+b;
        return sum;
    }
    void depositeAmount(int amount){
        System.out.println(amount);
    }
    void displayCustomer(){
        String customerName="Taher";
        int no=125478963;
        System.out.println(customerName);
     System.out.println(no);   
    }
}


class Main {
    public static void main(String[] args) {
        Car c=new Car();
        c.start();
      System.out.println(c.add(4,5));
      c.displayCustomer();
      c.depositeAmount(5000);
    }
}
