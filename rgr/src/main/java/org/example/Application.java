
package org.example;

import java.util.List;

public class Application {

    private Vacancy vacancy;
    private Candidate candidate;
    private List<ApplicationStatus> stages;

    public Application(
            Vacancy vacancy,
            Candidate candidate,
            List<ApplicationStatus> stages
    ) {
        this.vacancy = vacancy;
        this.candidate = candidate;
        this.stages = List.copyOf(stages);
    }

    public Vacancy getVacancy() {
        return vacancy;
    }

    public Candidate getCandidate() {
        return candidate;
    }

    public List<ApplicationStatus> getStages() {
        return stages;
    }

    // Возвращает последний пройденный этап
    public ApplicationStatus getCurrentStatus() {
        return stages.get(stages.size() - 1);
    }

    // Проверяет, проходил ли кандидат определённый этап
    public boolean hasPassedStage(ApplicationStatus status) {
        return stages.contains(status);
    }
}
