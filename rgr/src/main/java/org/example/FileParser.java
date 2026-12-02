
package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import java.util.stream.Stream;

public class FileParser {

    private static final Logger logger =
            Logger.getLogger(FileParser.class.getName());

    public HRData parseDirectory(Path directory) throws IOException {

        // Проверяем, существует ли папка
        if (!Files.exists(directory) || !Files.isDirectory(directory)) {
            throw new IOException("Папка не найдена: " + directory);
        }

        // Собираем все CSV-файлы из папки
        List<Path> files;

        try (Stream<Path> stream = Files.list(directory)) {
            files = stream
                    .filter(Files::isRegularFile)
                    .filter(path -> path.toString().toLowerCase().endsWith(".csv"))
                    .sorted(Comparator.comparing(path -> path.getFileName().toString()))
                    .toList();
        }

        logger.info("Количество файлов для обработки: " + files.size());

        // Сохраняем все строки из файлов
        List<String[]> rows = new ArrayList<>();

        for (Path file : files) {

            logger.info("Обработка файла: " + file.getFileName());

            List<String> lines = Files.readAllLines(file);

            for (int i = 0; i < lines.size(); i++) {

                String line = lines.get(i).trim();

                if (line.isEmpty()) {
                    continue;
                }

                rows.add(new String[]{
                        line,
                        file.getFileName().toString(),
                        String.valueOf(i + 1)
                });
            }
        }

        // Храним вакансии по уникальному ключу
        Map<String, Vacancy> vacancies = new LinkedHashMap<>();

        // Список откликов
        List<Application> applications = new ArrayList<>();

        // =====================================================
        // ПЕРВЫЙ ПРОХОД: ЧТЕНИЕ ВАКАНСИЙ
        // =====================================================

        for (String[] row : rows) {

            String line = row[0];

            String[] parts = line.split(";", -1);

            if (parts[0].equals("V")) {

                if (parts.length != 3) {
                    logInvalid(row, "Неверный формат вакансии");
                    continue;
                }

                String title = parts[1].trim();
                String department = parts[2].trim();

                if (title.isEmpty() || department.isEmpty()) {
                    logInvalid(row, "Название вакансии или отдел не указаны");
                    continue;
                }

                Vacancy vacancy = new Vacancy(title, department);

                // Добавляем вакансию, если её ещё нет
                vacancies.putIfAbsent(vacancy.getKey(), vacancy);
            }
        }

        // =====================================================
        // ВТОРОЙ ПРОХОД: ЧТЕНИЕ ОТКЛИКОВ
        // =====================================================

        for (String[] row : rows) {

            String line = row[0];

            String[] parts = line.split(";", -1);

            if (parts[0].equals("A")) {

                // Проверяем количество полей
                if (parts.length != 9) {
                    logInvalid(row, "Неверное количество полей отклика");
                    continue;
                }

                // Получаем данные из CSV
                String vacancyTitle = parts[1].trim();
                String department = parts[2].trim();

                String candidateId = parts[3].trim();
                String candidateName = parts[4].trim();
                String phone = parts[5].trim();
                String email = parts[6].trim();
                String ageText = parts[7].trim();
                String stagesText = parts[8].trim();

                // Проверяем обязательные поля
                if (vacancyTitle.isEmpty()
                        || department.isEmpty()
                        || candidateId.isEmpty()
                        || candidateName.isEmpty()
                        || phone.isEmpty()
                        || email.isEmpty()
                        || ageText.isEmpty()
                        || stagesText.isEmpty()) {

                    logInvalid(row, "Одно или несколько полей не заполнены");
                    continue;
                }

                // Проверяем телефон
                if (!phone.matches("\\+?[0-9]{10,15}")) {
                    logInvalid(row, "Некорректный номер телефона");
                    continue;
                }

                // Проверяем электронную почту
                if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
                    logInvalid(row, "Некорректный адрес электронной почты");
                    continue;
                }

                // Проверяем возраст
                int age;

                try {
                    age = Integer.parseInt(ageText);
                } catch (NumberFormatException e) {
                    logInvalid(row, "Возраст должен быть числом");
                    continue;
                }

                if (age < 18 || age > 100) {
                    logInvalid(row, "Возраст должен быть от 18 до 100");
                    continue;
                }

                // Ищем соответствующую вакансию
                String vacancyKey = vacancyTitle + "|" + department;

                Vacancy vacancy = vacancies.get(vacancyKey);

                if (vacancy == null) {
                    logInvalid(row, "Указанная вакансия не найдена");
                    continue;
                }

                // Создаём кандидата
                Candidate candidate = new Candidate(
                        candidateId,
                        candidateName,
                        phone,
                        email,
                        age
                );

                // Читаем историю этапов
                List<ApplicationStatus> stages = new ArrayList<>();

                try {

                    String[] stageNames = stagesText.split(">");

                    for (String stageName : stageNames) {

                        String trimmedStage = stageName.trim();

                        ApplicationStatus status =
                                ApplicationStatus.valueOf(trimmedStage);

                        stages.add(status);
                    }

                } catch (IllegalArgumentException e) {

                    logInvalid(row, "Неизвестный этап отклика");
                    continue;
                }

                if (stages.isEmpty()) {
                    logInvalid(row, "История этапов отклика пуста");
                    continue;
                }

                // Создаём отклик
                Application application = new Application(
                        vacancy,
                        candidate,
                        stages
                );

                applications.add(application);
            }
        }

        logger.info("Количество найденных вакансий: " + vacancies.size());
        logger.info("Количество обработанных откликов: " + applications.size());

        // Возвращаем результат обработки файлов
        return new HRData(
                new ArrayList<>(vacancies.values()),
                applications
        );
    }

    // Записывает информацию о некорректной строке
    private void logInvalid(String[] row, String reason) {

        logger.warning(
                "Файл: " + row[1]
                        + ", строка: " + row[2]
                        + ". Причина: " + reason
                        + ". Данные: " + row[0]
        );
    }
}
