//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    Print Manager
// Course:   CS 300 Spring 2025
//
// Author:   Ayush Patra
// Email:    apatra8@wisc.edu
// Lecturer:  Mouna Kacem
//
//////////////////////// ASSISTANCE/HELP CITATIONS ////////////////////////////
//
//  ChatGPT helped me understand what was wrong with my equalsTo method
//
///////////////////////////////////////////////////////////////////////////////

import java.util.NoSuchElementException;

/**
 * This class manages the submission, printing, and history tracking
 * of print jobs using a queue and a stack.
 */
public class PrintManager extends Object {

  private PrintJobQueue printQueue;          // queue to manage pending print jobs
  private PrintJobStack printHistoryStack;   // stack to track completed print jobs

  /**
   * Constructs a new PrintManager instance, initializing the print queue and print history stack.
   */
  public PrintManager() {
    printQueue = new PrintJobQueue();
    printHistoryStack = new PrintJobStack();
  }

  /**
   * Submits a new print job to the pending print queue.
   *
   * @param print the print job to be submitted.
   * @return {@code true} if the print job is successfully submitted to the pending print queue,
   *         or {@code false} if a match with the print job already exists in the print queue.
   */
  public boolean submitJob(PrintJob print) {
    if (printQueue.contains(print)) {
      return false; // prevent duplicate print jobs
    } else {
      printQueue.enqueue(print);
      return true;
    }
  }

  /**
   * Returns the count of pending print jobs in the print queue.
   *
   * @return the number of pending print jobs in the queue
   */
  public int getJobCount() {
    return printQueue.size();
  }

  /**
   * Processes and prints the next job in the print queue.
   * Also, adds it to the print history stack, and returns the {@code PrintJob} that was printed.
   *
   * @return the {@code PrintJob} that was printed from the queue.
   * @throws NoSuchElementException if the queue is empty
   */
  public PrintJob printNextJob() {
    if (printQueue.isEmpty()) {
      throw new NoSuchElementException("Print Queue is empty");
    }
    PrintJob value = printQueue.dequeue(); // remove job from front of queue
    printHistoryStack.push(value);         // add job to history stack
    return value;
  }

  /**
   * Reprints the last job.
   * This method retrieves the most recent {@code PrintJob} from the print history stack,
   * removes it from the history stack, and places it back in the print queue for reprinting.
   *
   * @throws NoSuchElementException if the print history stack is empty
   */
  public void reprintLastJob() {
    if (printHistoryStack.isEmpty()) {
      throw new NoSuchElementException("History is empty");
    }
    PrintJob value = printHistoryStack.pop(); // remove last completed job
    printQueue.enqueue(value);                // enqueue it again
  }

  /**
   * Removes all files from the pending print queue.
   */
  public void resetPrinting() {
    printQueue.clear(); // clear queue
  }

  /**
   * Removes all files from the print history.
   */
  public void clearPrintHistory() {
    printHistoryStack.clear(); // clear history
  }

  /**
   * Searches for a specific print job in the pending print queue.
   *
   * @param print the {@code PrintJob} to search for.
   * @return {@code true} if the print queue contains a match with the argument {@code print},
   * {@code false} otherwise.
   * @throws IllegalArgumentException if the argument {@code print} is {@code null}
   */
  public boolean containsJob(PrintJob print) {
    if (print == null) {
      throw new IllegalArgumentException("Please input a valid input");
    }
    return printQueue.contains(print);
  }

  /**
   * Returns a string representation of all pending print jobs in the print queue.
   * This method iterates through all the pending print jobs in the queue, with each job
   * represented on a separate line. The returned string does NOT contain a trailing newline.
   *
   * @return a string representation of all the pending print jobs in the print queue.
   *         If the print queue is empty, the method returns an empty string {@code ""}.
   */
  public String viewPendingJobs() {
    if (printQueue.isEmpty()) {
      return "";
    }
    PrintJob[] values = printQueue.getList(); // get jobs in queue order
    StringBuilder stringBuilder = new StringBuilder();
    int counter = 0;
    for (PrintJob value : values) {
      stringBuilder.append(value); // append job to string
      if (counter < values.length - 1) {
        stringBuilder.append("\n"); // separate jobs with newlines
      }
      counter++;
    }
    return stringBuilder.toString();
  }

  /**
   * Returns a String representation of the history of completed print jobs.
   * This method iterates through all the print jobs in the print history stack,
   * with each job represented on a separate line. The returned String does NOT
   * contain a trailing newline.
   *
   * @return a string representation of the history of completed print jobs,
   *         with each job on a separate line. If the print history stack is
   *         empty, the method returns an empty string.
   */
  public String viewCompletedJobs() {
    if (printHistoryStack.isEmpty()) {
      return "";
    }
    PrintJob[] values = printHistoryStack.getList(); // get jobs in stack order
    StringBuilder stringBuilder = new StringBuilder();
    int counter = 0;
    for (PrintJob value : values) {
      stringBuilder.append(value); // append job to string
      if (counter < values.length - 1) {
        stringBuilder.append("\n"); // separate jobs with newlines
      }
      counter++;
    }
    return stringBuilder.toString();
  }
}
