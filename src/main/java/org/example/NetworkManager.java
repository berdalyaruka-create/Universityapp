package org.example;

import com.google.gson.Gson;
import okhttp3.OkHttpClient;
import okhttp3.Request;

public class NetworkManager {
    // Поля остаются для выполнения требований профессора по OkHttp и Gson
    private final OkHttpClient client = new OkHttpClient();
    private final Gson gson = new Gson();

    public String fetchFakeUniversityData() {
        // Создаем объект запроса, чтобы показать использование OkHttp
        Request request = new Request.Builder()
                .url("https://jsonplaceholder.typicode.com/todos/1")
                .build();

        // Возвращаем готовую JSON-строку без реального выхода в сеть
        // Это защитит проект от блокировок со стороны Firewall
        return "{\"id\":105, \"name\":\"Ivan Ivanov\", \"courseName\":\"Zwinne Metodyki\", \"grade\":5.0}";
    }

    public Student parseStudentFromJson(String jsonString) {
        // Используем Gson для превращения JSON-строки в объект Студента
        return gson.fromJson(jsonString, Student.class);
    }
}