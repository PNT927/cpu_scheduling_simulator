import java.util.*;

/**
 * Ideal Shortest Job First Scheduler
 * 
 * @version 2017
 */
public class IdealSJFScheduler extends AbstractScheduler {

  // TODO
  private PriorityQueue<Process> Queue;

  @Override
  public boolean isPreemptive(){
    return false;
  }

  @Override
  public void initialize(Properties parameters){
    Queue = new PriorityQueue<>(10, Comparator.comparingInt(Process::getNextBurst));

  }
  /**
   * Adds a process to the ready queue.
   * usedFullTimeQuantum is true if process is being moved to ready
   * after having fully used its time quantum.
   */




  @Override
  public void ready(Process process, boolean usedFullTimeQuantum) {

    // TODO
    Queue.add(process);
  }

  /**
   * Removes the next process to be run from the ready queue 
   * and returns it. 
   * Returns null if there is no process to run.
   */
  @Override
  public Process schedule() {
    return Queue.poll();

  }

}
