package com.trainticket.domain;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Journey {

    public static class Leg {
        private final Schedule schedule;
        private final Station from;
        private final Station to;

        public Leg(Schedule schedule, Station from, Station to) {
            this.schedule = schedule;
            this.from = from;
            this.to = to;
        }

        public Schedule getSchedule() { return schedule; }
        public Station getFrom() { return from; }
        public Station getTo() { return to; }

        @Override
        public String toString() {
            return String.format("  %-22s | %-18s -> %-18s | %s -> %s",
                    schedule.getTrain().getName(),
                    from.getName(), to.getName(),
                    schedule.getDepartureTime(), schedule.getArrivalTime());
        }
    }

    private final List<Leg> legs = new ArrayList<>();

    public void addLeg(Leg leg) { legs.add(leg); }
    public List<Leg> getLegs() { return Collections.unmodifiableList(legs); }
    public boolean isDirect() { return legs.size() == 1; }
    public Station getOrigin() { return legs.get(0).getFrom(); }
    public Station getDestination() { return legs.get(legs.size() - 1).getTo(); }
    public LocalTime getDepartureTime() { return legs.get(0).getSchedule().getDepartureTime(); }
    public LocalTime getArrivalTime() { return legs.get(legs.size() - 1).getSchedule().getArrivalTime(); }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getOrigin().getName()).append(" -> ").append(getDestination().getName());
        sb.append(isDirect() ? " (Direct)\n" : " (Transfer required)\n");
        legs.forEach(l -> sb.append(l).append("\n"));
        return sb.toString().trim();
    }
}
