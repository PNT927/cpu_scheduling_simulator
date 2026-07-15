import java.util.Properties;
import java.util.*;
import java.util.PriorityQueue;
import java.util.Comparator;

/*
 picks process with hsortest predicted next CPU burst
 tn = actual length of nth CUP burst
 t n+ 1 = predicted value fort he next one
 */


/**
 * Shortest Job First Scheduler
 * 
 * @version 2017
 */
public class SJFScheduler extends AbstractScheduler {

  private Map<Process, Double> burstEstimates;
  private double alphaBurstEstimate;
  private double initialBurstEstimate;
  private PriorityQueue<Process> queue;


  @Override
  public boolean isPreemptive() {
    return false;
  }

  @Override
  public void initialize(Properties parameters) {
    burstEstimates = new HashMap<>();
    alphaBurstEstimate = Double.parseDouble(parameters.getProperty("alphaBurstEstimate"));
    initialBurstEstimate = Double.parseDouble(parameters.getProperty("initialBurstEstimate"));

    // Create priority queue based on burst estimate
    queue = new PriorityQueue<>(Comparator.comparingDouble(p -> burstEstimates.getOrDefault(p, initialBurstEstimate) ));
    //queue = new PriorityQueue<>((Process p1, Process p2) -> (int) (predictNextBurst(p1) - predictNextBurst(p2)));
  }

  /**
   * Adds a process to the ready queue.
   * usedFullTimeQuantum is true if process is being moved to ready
   * after having fully used its time quantum.
   */
  public void ready(Process process, boolean usedFullTimeQuantum) {
    burstEstimates.putIfAbsent(process, initialBurstEstimate);

    if (process.getRecentBurst() > 0) {
      double previousEstimate = burstEstimates.get(process);
      //the exponential averaging formula
      double newEstimate = alphaBurstEstimate * process.getRecentBurst() + (1 - alphaBurstEstimate) * previousEstimate;
      burstEstimates.put(process, newEstimate);
    }
    /*chekcing of the process has completed one CPU busrt
      if its first time we skip due to nothing being updated

     */

    queue.add(process);
    //added for future scheduling

  }

  /**
   * Removes the next process to be run from the ready queue 
   * and returns it. 
   * Returns null if there is no process to run.
   */
  public Process schedule() {



    return queue.poll();
  }
}
