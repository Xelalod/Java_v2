
package org.example;

import java.io.IOException;
import java.nio.file.Path;
import java.util.logging.Logger;

public class Main {

    private static final Logger logger =
            Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {

        logger.info("Запуск HR System");

        try {

            // 1. Указываем папку с исходными CSV-файлами
            Path sourceDirectory = Path.of("data", "sources");

            // 2. Создаём парсер и читаем данные
            FileParser parser = new FileParser();

            HRData data = parser.parseDirectory(sourceDirectory);

            // 3. Создаём сервис для анализа данных
            HRService hrService = new HRService(data);

            // 4. Создаём сервис для формирования отчёта
            ReportService reportService = new ReportService();

            // 5. Формируем отчёт
            String report = reportService.generateReport(hrService);

            // 6. Выводим отчёт в консоль
            System.out.println(report);

            // 7. Указываем путь для сохранения отчёта
            Path reportPath = Path.of(
                    "data",
                    "reports",
                    "hr_report.txt"
            );

            // 8. Сохраняем отчёт в файл
            reportService.saveReport(report, reportPath);

            logger.info("Отчёт успешно сохранён: " + reportPath);

        } catch (IOException e) {

            logger.severe(
                    "Ошибка при обработке файлов: " + e.getMessage()
            );

        }

        logger.info("Завершение работы HR System");
    }
}
