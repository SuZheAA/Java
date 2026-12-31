package ioperations;

import book.BookList;

import java.util.Scanner;

public class BorrowOperation implements IOperation {
    @Override
    public void work(BookList bookList) {
        System.out.println("借阅图书...");
        System.out.println("请输入您要借阅的书的名字： ");
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
        int currentSize = bookList.getUsedSize();
        for(int i = 0; i < currentSize; i++){
            // 先确认是要借的那本书，再判断它是否已被借出
            if(bookList.getBook(i).getName().equals(name)){
                System.out.println("找到了这本书");
                if(bookList.getBook(i).isBorrowed()){
                    System.out.println("此书已被借阅");
                    return;
                }
                bookList.getBook(i).setBorrowed(true);
                System.out.println("借阅成功");
                return;
            }
        }
        System.out.println("没有你要找的这本书");
    }
}
