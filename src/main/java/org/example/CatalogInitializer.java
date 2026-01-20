package org.example;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.util.concurrent.ConcurrentHashMap;

@WebListener
public class CatalogInitializer implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ConcurrentHashMap<Integer, Product> catalog = new ConcurrentHashMap<>();
        catalog.put(1, new Product(1, "Телефон", 50000d, 10));
        catalog.put(2, new Product(2, "Ноутбук", 80000d, 5));
        catalog.put(3, new Product(3, "Планшет", 30000d, 15));
        catalog.put(4, new Product(4, "Монитор", 15000d, 20));
        catalog.put(5, new Product(5, "Колонки", 5000d, 30));

        sce.getServletContext().setAttribute("catalog", catalog);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        sce.getServletContext().removeAttribute("catalog");
    }
}