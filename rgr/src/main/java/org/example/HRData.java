package org.example;

import java.util.List;

public class HRData {

    private List<Vacancy> vacancies;
    private List<Application> applications;

    public HRData(List<Vacancy> vacancies,
                  List<Application> applications) {
        this.vacancies = vacancies;
        this.applications = applications;
    }

    public List<Vacancy> getVacancies() {
        return vacancies;
    }

    public List<Application> getApplications() {
        return applications;
    }
}
