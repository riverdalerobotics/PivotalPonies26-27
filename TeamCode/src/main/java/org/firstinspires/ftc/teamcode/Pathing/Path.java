package org.firstinspires.ftc.teamcode.Pathing;

import java.util.ArrayList;
import java.util.List;

public class Path {
    private final List<Pose> waypoints;
    private int currentIndex = 0;

    public Path() {
        this.waypoints = new ArrayList<>();
    }

    public Path add(Pose pose) {
        waypoints.add(pose);
        return this;
    }

    public Pose get(int index) {
        if (index >= 0 && index < waypoints.size()) {
            return waypoints.get(index);
        }
        return null;
    }

    public Pose getCurrentWaypoint() {
        return get(currentIndex);
    }

    public boolean advanceWaypoint() {
        if (currentIndex < waypoints.size() - 1) {
            currentIndex++;
            return true;
        }
        return false;
    }

    public boolean isFinished() {
        return currentIndex >= waypoints.size();
    }

    public boolean isLastWaypoint() {
        return currentIndex >= waypoints.size() - 1;
    }

    public void reset() {
        currentIndex = 0;
    }

    public int size() {
        return waypoints.size();
    }

    public List<Pose> getWaypoints() {
        return waypoints;
    }
}
