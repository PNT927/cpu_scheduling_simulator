import java.util.Properties;
import java.util.*;
import java.util.LinkedList;

/**
 * Feedback Round Robin Scheduler
 * 
 * @version 2017
 */
public class FeedbackRRScheduler extends AbstractScheduler {

  private List<Queue<Process>> queue;
  private int timeQuantum;
  private int levels;

  @Override
  public void initialize(Properties parameters){
    levels = Integer.parseInt(parameters.getProperty("feedbackLevels"));
    timeQuantum = Integer.parseInt(parameters.getProperty("timeQuantum"));

    queue = new ArrayList<>();
    for (int i = 0; i < levels; i++) {
      queue.add(new LinkedList<>());
    }
  }

  @Override
  public int getTimeQuantum(){
    return timeQuantum;
  }

  @Override
  public boolean isPreemptive(){
    return true;
  }
  /**
   * Adds a process to the ready queue.
   * usedFullTimeQuantum is true if process is being moved to ready
   * after having fully used its time quantum.
   */


  public void ready(Process process, boolean usedFullTimeQuantum) {

    int priority = process.getPriority();

    if (usedFullTimeQuantum && priority < levels - 1){
      process.setPriority(priority + 1);
    }
    queue.get(process.getPriority()).offer(process);
  }

  /**
   * Removes the next process to be run from the ready queue 
   * and returns it. 
   * Returns null if there is no process to run.
   */
  public Process schedule() {
    for (int i = 0; i < levels; i++) {
      if (!queue.get(i).isEmpty()) {
        return queue.get(i).poll();
      }
    }
    return null;
  }



}
