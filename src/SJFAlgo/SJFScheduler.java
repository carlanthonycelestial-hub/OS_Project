/*
 * Non-Preemptive Shortest Job First (SJF) Scheduler
 * Owner: Zach
 * Course: ICS26012 - Operating Systems
 *
 * Selects the available process with the shortest burst time; ties break by arrival time, then input order.
 *
 */

package src.SJFAlgo;

import src.Scheduler.CPUScheduler;
import src.Scheduler.CPUScheduler.Block;
import src.Scheduler.CPUScheduler.Job;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Non-preemptive Shortest Job First (SJF) Scheduler.
 */
public final class SJFScheduler implements CPUScheduler {

    @Override
    public String name() {
        return "SJF";
    }

    // Compare by shortest burst time first, then arrival time, then input order
    private static final Comparator<Job> SHORTEST_FIRST = Comparator.comparingInt((Job j) -> j.burst)
            .thenComparingInt(j -> j.arrival)
            .thenComparingInt(j -> j.index);

    public static List<Block> schedule(List<Job> jobs) {
        List<Block> blocks = new ArrayList<>();
        List<Job> pending = new ArrayList<>(jobs);
        int time = 0;

        while (!pending.isEmpty()) {
            // Find the shortest arrived job and track the earliest future arrival
            Job next = null;
            int earliestArrival = Integer.MAX_VALUE;
            for (Job j : pending) {
                earliestArrival = Math.min(earliestArrival, j.arrival);
                if (j.arrival <= time && (next == null || SHORTEST_FIRST.compare(j, next) < 0)) {
                    next = j;
                }
            }

            // If no job has arrived yet, add an IDLE block up to the next arrival
            if (next == null) {
                blocks.add(new Block("IDLE", time, earliestArrival, true));
                time = earliestArrival;
                continue;
            }

            // Execute the selected job to completion (non-preemptive) and record metrics
            next.completion = time + next.burst;
            next.turnaround = next.completion - next.arrival;
            next.waiting = next.turnaround - next.burst;
            blocks.add(new Block(next.pid, time, next.completion, false));
            time = next.completion;
            pending.remove(next);
        }
        return blocks;
    }

    public static double[] averages(List<Job> jobs) {
        // Delegate average metric calculation to shared helper
        return CPUScheduler.averages(jobs);
    }
}
