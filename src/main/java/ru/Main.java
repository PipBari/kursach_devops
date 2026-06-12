package ru;

import com.sun.net.httpserver.HttpServer;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/", exchange -> {
            String html = """
                    <!DOCTYPE html>
                    <html lang="ru">
                    <head>
                        <meta charset="UTF-8">
                        <title>Курсовая работа</title>
                        <style>
                            body {
                                margin: 0;
                                min-height: 100vh;
                                display: flex;
                                justify-content: center;
                                align-items: center;
                                background: #f2f4f8;
                                font-family: Arial, sans-serif;
                            }

                            .card {
                                width: 520px;
                                padding: 40px;
                                background: white;
                                border-radius: 18px;
                                box-shadow: 0 12px 30px rgba(0, 0, 0, 0.12);
                                text-align: center;
                            }

                            h1 {
                                margin: 0 0 24px;
                                font-size: 28px;
                                color: #1f2937;
                            }

                            p {
                                margin: 0;
                                font-size: 20px;
                                color: #374151;
                                line-height: 1.5;
                            }
                        </style>
                    </head>
                    <body>
                        <div class="card">
                            <h1>Курсовая работа Управление IT-инфраструктурой</h1>
                            <p>Выполнил Фетисов Дмитрий Алексеевич</p>
                            <p>Группа УВП-171</p>
                        </div>
                    </body>
                    </html>
                    """;

            byte[] response = html.getBytes(StandardCharsets.UTF_8);

            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
            exchange.sendResponseHeaders(200, response.length);

            try (OutputStream outputStream = exchange.getResponseBody()) {
                outputStream.write(response);
            }
        });

        server.start();
        System.out.println("Приложение запущено: http://localhost:8080");
    }
}