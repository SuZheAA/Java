package ioperations;

import book.Book;
import book.BookList;

import java.util.Scanner;

public class AddOperation implements IOperation {
    @Override
    public void work(BookList bookList) {
        System.out.println("增加图书...");
        int currentSize = bookList.getUsedSize();
        if(currentSize == bookList.getBooks().length){
            System.out.println("书架满了");
            return;
        }
        Scanner scanner=new Scanner(System.in);
        System.out.println("请输入图书的名字： ");
        String name = scanner.nextLine();
        System.out.println("请输入图书的作者： ");
        String author = scanner.nextLine();
        System.out.println("请输入图书的价格： ");
        int price = scanner.nextInt();
        scanner.nextLine();
        System.out.println("请输入图书的种类： ");
        String type = scanner.nextLine();
        Book newbook = new Book(name, author, price, type);
        for(int i = 0; i < currentSize; i++){
            Book book = bookList.getBook(i);
            if(book.getName().equals(name)){
                System.out.println("架上已有这本书，不可插入");
                System.out.println(book);
                return;
            }
        }
        bookList.setBook(currentSize, newbook);
        bookList.setUsedSize(currentSize + 1);
        System.out.println("插入图书成功");
    }
}
