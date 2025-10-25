package com.guidancepro.model;

/**
 * Model class representing a Report.
 * Contains summary data for reports.
 */
public class Report {
    private int totalSessions;
    private int openCases;
    private int closedCases;
    private int upcomingWorkshops;

    public Report() {}

    public Report(int totalSessions, int openCases, int closedCases, int upcomingWorkshops) {
        this.totalSessions = totalSessions;
        this.openCases = openCases;
        this.closedCases = closedCases;
        this.upcomingWorkshops = upcomingWorkshops;
    }

    // Getters and Setters
    public int getTotalSessions() { return totalSessions; }
    public void setTotalSessions(int totalSessions) { this.totalSessions = totalSessions; }

    public int getOpenCases() { return openCases; }
    public void setOpenCases(int openCases) { this.openCases = openCases; }

    public int getClosedCases() { return closedCases; }
    public void setClosedCases(int closedCases) { this.closedCases = closedCases; }

    public int getUpcomingWorkshops() { return upcomingWorkshops; }
    public void setUpcomingWorkshops(int upcomingWorkshops) { this.upcomingWorkshops = upcomingWorkshops; }

    @Override
    public String toString() {
        return "Report: Sessions=" + totalSessions + ", Open Cases=" + openCases + ", Closed Cases=" + closedCases + ", Upcoming Workshops=" + upcomingWorkshops;
    }
}
