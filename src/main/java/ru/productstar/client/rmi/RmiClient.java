package ru.productstar.client.rmi;

import ru.productstar.shared.rmi.service.BookServiceRmi;
import ru.productstar.shared.rmi.dto.BookRmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;

public class RmiClient {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            BookServiceRmi bookService = (BookServiceRmi) registry.lookup("BookRemoteService");

            // Пример использования RMI сервиса
            List<BookRmi> books = bookService.getAllBooks();
            books.forEach(book -> System.out.println(book.getTitle()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
