package ru.productstar.client.rmi;

import ru.productstar.shared.rmi.service.BookServiceRmi;
import ru.productstar.shared.rmi.dto.BookRmi;

import javax.rmi.ssl.SslRMIClientSocketFactory;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;

public class RmiClient {
    public static void main(String[] args) {
        try {
            SSLConfig.setupCientSSL();

            SslRMIClientSocketFactory csf = new SslRMIClientSocketFactory();
            Registry registry = LocateRegistry.getRegistry("127.0.0.1", 1099, csf);

            BookServiceRmi bookService = (BookServiceRmi) registry.lookup("BookServiceRmi");

            // Пример использования RMI сервиса
            List<BookRmi> books = bookService.getAllBooks();
            books.forEach(book -> System.out.println(book.getTitle()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
