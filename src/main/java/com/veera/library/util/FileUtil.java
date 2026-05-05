package com.veera.library.util;

import com.veera.library.model.Book;

import java.io.*;
import java.util.*;

public class FileUtil {

    private static final String FILE = "books.txt";

    public static void saveBooks(List<Book> books) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(FILE));

        for (Book b : books) {
            writer.write(b.getId() + "," + b.getTitle() + "," + b.getAuthor());
            writer.newLine();
        }

        writer.close();
    }

    public static List<String> loadBooks() throws IOException {
        List<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader(FILE));

        String line;
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }

        reader.close();
        return list;
    }
}