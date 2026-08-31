package com.florianmski.suncalc.models;

import java.util.Calendar;

/**
 * Phases of the Sun for a particular day, with dates resolved for a given day.
 */
public class SunPhaseDay
{
    private final SunPhase.Name name;
    private final double startAngle, endAngle;
    private final boolean startRise, endRise;
    private final Calendar startDate, endDate;

    public SunPhaseDay(SunPhase.Name name, double startAngle, double endAngle, boolean startRise, boolean endRise,
                       Calendar startDate, Calendar endDate)
    {
        this.name = name;
        this.startAngle = startAngle;
        this.endAngle = endAngle;
        this.startRise = startRise;
        this.endRise = endRise;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public SunPhase.Name getName()
    {
        return name;
    }

    public boolean isStartRise()
    {
        return startRise;
    }

    public boolean isEndRise()
    {
        return endRise;
    }

    public double getStartAngle()
    {
        return startAngle;
    }

    public double getEndAngle()
    {
        return endAngle;
    }

    public Calendar getStartDate()
    {
        return startDate;
    }

    public Calendar getEndDate()
    {
        return endDate;
    }

    @Override
    public String toString() {
        return "SunPhaseDay{" +
                "name=" + name +
                ", startAngle=" + startAngle +
                ", endAngle=" + endAngle +
                ", startRise=" + startRise +
                ", endRise=" + endRise +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                '}';
    }
}
