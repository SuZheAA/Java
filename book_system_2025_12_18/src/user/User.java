package user;

import book.BookList;
import ioperations.IOperation;

public abstract class User {
    protected String name;
    protected IOperation[] iOperations;

    public User(String name) {
        this.name = name;
    }

    public abstract int menu();
    public void doIOperation(int choice, BookList bookList){
        if(choice < 0 || choice >= iOperations.length){
            System.out.println("没有这个选项，请重新输入");
            return;
        }
        iOperations[choice].work(bookList);
    }
}
