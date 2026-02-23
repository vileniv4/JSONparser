import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Читаем содержимое JSON файла (слайд 41)
        String json = readString("data.json");

        // Парсим строку и конвертируем в список объектов Employee (слайды 37-40, 42-44)
        List<Employee> employees = jsonToList(json);

        // Выводим список в консоль
        for (Employee employee : employees) {
            System.out.println(employee);
        }
    }

    // Чтение файла в строку (слайд 41)
    public static String readString(String fileName) {
        StringBuilder content = new StringBuilder();

        try (FileReader reader = new FileReader(fileName);
             BufferedReader bufferedReader = new BufferedReader(reader)) {

            String line;
            // Читаем файл построчно
            while ((line = bufferedReader.readLine()) != null) {
                content.append(line);
            }

        } catch (IOException e) {
            System.out.println("Ошибка чтения файла '" + fileName + "': " + e.getMessage());
        }

        return content.toString();
    }

    // Парсинг JSON, List<Employee> (слайды 37-40, 42-44)
    public static List<Employee> jsonToList(String json) {
        List<Employee> employees = new ArrayList<>();

        try {
            // Создаём парсер JSON (слайд 39)
            JSONParser parser = new JSONParser();

            // Парсим строку, получаем массив объектов (слайд 39)
            JSONArray jsonArray = (JSONArray) parser.parse(json);

            // Создаём Gson для конвертации (слайд 42)
            GsonBuilder builder = new GsonBuilder();
            Gson gson = builder.create();

            // Проходим по всем элементам массива (слайд 38)
            for (Object obj : jsonArray) {
                // Каждый элемент это объект (слайд 38)
                JSONObject jsonObject = (JSONObject) obj;

                // Конвертируем объект в класс Employee (слайд 44)
                Employee employee = gson.fromJson(jsonObject.toJSONString(), Employee.class);

                // Добавляем в список
                employees.add(employee);
            }

        } catch (ParseException e) {
            System.out.println("Ошибка парсинга JSON: " + e.getMessage());
        }

        return employees;
    }
}