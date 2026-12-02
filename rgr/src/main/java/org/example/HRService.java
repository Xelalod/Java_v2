package org.example;

import java.util.*;
import java.util.stream.Collectors;

public class HRService {

    private final List<Vacancy> vacancies;
    private final List<Application> applications;

    public HRService(HRData data) {
        this.vacancies = data.getVacancies();
        this.applications = data.getApplications();
    }

    // Общее количество откликов
    public int getTotalApplications() {
        return applications.size();
    }

    // Количество откликов для каждой вакансии
    public Map<Vacancy, Long> getApplicationsCount() {

        return applications.stream()
                .collect(Collectors.groupingBy(
                        Application::getVacancy,
                        Collectors.counting()
                ));
    }

    // Топ вакансий по количеству откликов
    public List<Map.Entry<Vacancy, Long>> getTopVacancies(int limit) {

        return getApplicationsCount()
                .entrySet()
                .stream()
                .sorted(
                        Map.Entry.<Vacancy, Long>comparingByValue()
                                .reversed()
                                .thenComparing(
                                        entry -> entry.getKey().getTitle()
                                )
                )
                .limit(limit)
                .collect(Collectors.toList());
    }

    // Количество откликов, дошедших до каждого этапа
    public Map<ApplicationStatus, Long> getStatusCounts() {

        Map<ApplicationStatus, Long> result =
                new EnumMap<>(ApplicationStatus.class);

        for (ApplicationStatus status : ApplicationStatus.values()) {
            result.put(status, 0L);
        }

        for (Application application : applications) {

            for (ApplicationStatus status : ApplicationStatus.values()) {

                if (application.hasPassedStage(status)) {

                    result.put(
                            status,
                            result.get(status) + 1
                    );
                }
            }
        }

        return result;
    }

    // Процент откликов, дошедших до определённого этапа
    public double getStatusPercentage(ApplicationStatus status) {

        int total = getTotalApplications();

        if (total == 0) {
            return 0;
        }

        long count = getStatusCounts().get(status);

        return count * 100.0 / total;
    }

    // Конверсия в трудоустройство
    public double getHiringConversion() {

        return getStatusPercentage(ApplicationStatus.HIRED);
    }

    public List<Vacancy> getVacancies() {
        return vacancies;
    }

    public List<Application> getApplications() {
        return applications;
    }
}
