package ioperations;

import book.Book;
import book.BookList;

import java.util.Scanner;

public class DelOperation implements IOperation {
    @Override
    public void work(BookList bookList) {
        System.out.println("删除图书...");
        System.out.println("请输入您想要删除的书的名字： ");
        Scanner scanner =  new Scanner(System.in);
        String name = scanner.nextLine();
        int currentSize = bookList.getUsedSize();
        int pos = -1;
        for (int i = 0; i < currentSize; i++) {
            Book book = bookList.getBook(i);
            if (book.getName().equals(name)) {
                System.out.println("找到了这本书");
                pos = i;
                break;
            }
        }
        if (pos == -1) {
            System.out.println("没有要删的这本书");
        }else{
            for(int i = pos; i < currentSize - 1; i++){
                Book book = bookList.getBook(i + 1);
                bookList.setBook(i, book);
            }
            bookList.setBook(currentSize - 1, null);
            bookList.setUsedSize(currentSize - 1);
            System.out.println("删除成功");
        }
    }
}
