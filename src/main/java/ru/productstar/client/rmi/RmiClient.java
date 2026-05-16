package ru.productstar.client.rmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RmiClient {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            BookServiceRmi bookService = (BookServiceRmi) registry.lookup("BookRemoteService");

            // Пример использования RMI сервиса
            List<BookRMI> books = bookService.getAllBooks(0, 100);
            books.forEach(book -> System.out.println(book.getTitle()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
