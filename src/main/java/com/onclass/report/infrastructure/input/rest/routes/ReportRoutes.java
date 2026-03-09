package com.onclass.report.infrastructure.input.rest.routes;

public final class ReportRoutes {

    public static final String BASE_PATH = "/api/v1/reports/bootcamps";
    public static final String TOP_BY_PERSONS_PATH = BASE_PATH + "/top-by-persons";
    public static final String SYNC_PARTICIPANTS_PATH = BASE_PATH + "/{bootcampId}/participants";

    private ReportRoutes() {
        // Evita instanciacion.
    }
}
