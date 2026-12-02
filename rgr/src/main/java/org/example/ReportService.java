package org.example;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class ReportService {

    public String generateReport(HRService service) {

        StringBuilder report = new StringBuilder();

        report.append("========== HR SYSTEM ==========\n\n");

        report.append("ОБЩАЯ ИНФОРМАЦИЯ\n");
        report.append("------------------------------\n");

        report.append("Всего вакансий: ")
                .append(service.getVacancies().size())
                .append("\n");

        report.append("Всего откликов: ")
                .append(service.getTotalApplications())
                .append("\n\n");

        // Отклики по вакансиям
        report.append("ОТКЛИКИ ПО ВАКАНСИЯМ\n");
        report.append("------------------------------\n");

        Map<Vacancy, Long> counts =
                service.getApplicationsCount();

        for (Vacancy vacancy : service.getVacancies()) {

            long count = counts.getOrDefault(vacancy, 0L);

            report.append(vacancy.getTitle())
                    .append(" (")
                    .append(vacancy.getDepartment())
                    .append("): ")
                    .append(count)
                    .append("\n");
        }

        // Топ-5
        report.append("\nТОП-5 ВАКАНСИЙ\n");
        report.append("------------------------------\n");

        List<Map.Entry<Vacancy, Long>> top =
                service.getTopVacancies(5);

        if (top.isEmpty()) {
            report.append("Нет данных\n");
        }

        int position = 1;

        for (Map.Entry<Vacancy, Long> entry : top) {

            report.append(position++)
                    .append(". ")
                    .append(entry.getKey().getTitle())
                    .append(" — ")
                    .append(entry.getValue())
                    .append(" откликов\n");
        }

        // Статистика по этапам
        report.append("\nКОНВЕРСИЯ ПО ЭТАПАМ\n");
        report.append("------------------------------\n");

        for (ApplicationStatus status : ApplicationStatus.values()) {

            long count = service.getStatusCounts().get(status);
            double percentage =
                    service.getStatusPercentage(status);

            report.append(status)
                    .append(": ")
                    .append(count)
                    .append(" (")
                    .append(String.format(Locale.US, "%.2f", percentage))
                    .append("%)\n");
        }

        report.append("\nКонверсия в трудоустройство: ")
                .append(String.format(
                        Locale.US,
                        "%.2f",
                        service.getHiringConversion()
                ))
                .append("%\n");

        report.append("\n========== КОНЕЦ ОТЧЁТА ==========\n");

        return report.toString();
    }

    public void saveReport(String report, Path path)
            throws IOException {

        Files.createDirectories(path.getParent());

        Files.writeString(
                path,
                report,
                StandardCharsets.UTF_8
        );
    }
}
