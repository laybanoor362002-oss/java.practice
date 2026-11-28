class Book {
    String title;
    int price;
    Book(){
    title="at the age of 20";
    price=120;
    }
    Book( String t,int p){
    title=t;
    price=p;
    }
    void show(){
        System.out.println(title+", "+price);
    }
    
    public static void main(String[] args) {
Book b1=new Book();
        Book b2=new Book("a young thought",120);
        b1.show();
        b2.show();
    

    }
}