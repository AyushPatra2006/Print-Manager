//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    Print Job Queue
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
 * A queue implementation for {@code PrintJob} objects using a singly-linked list.
 */
public class PrintJobQueue extends Object implements QueueADT<PrintJob> {

  private LinkedNode<PrintJob> front; // Reference to the front of the queue
  private LinkedNode<PrintJob> back;  // Reference to the back of the queue
  private int size;                   // Number of elements in the queue

  /**
   * Initializes an empty print job queue.
   */
  public PrintJobQueue() {
    this.front = null;
    this.back = null;
    this.size = 0;
  }

  /**
   * Checks whether the queue is empty.
   *
   * @return true if the queue contains no elements, false otherwise
   */
  @Override
  public boolean isEmpty() {
    return size == 0;
  }

  /**
   * Returns the number of elements currently in the queue.
   *
   * @return the size of the queue
   */
  @Override
  public int size() {
    return size;
  }

  /**
   * Adds a new {@code PrintJob} to the back of the queue.
   *
   * @param value the {@code PrintJob} to enqueue
   * @throws NullPointerException if the given value is null
   */
  @Override
  public void enqueue(PrintJob value) {
    if (value == null) {
      throw new NullPointerException("Please give a valid value");
    }
    LinkedNode<PrintJob> node = new LinkedNode<>(value, null);
    if (isEmpty()) { // Queue is empty; new node becomes both front and back
      front = node;
      back = node;
    } else {
      back.setNext(node); // Link current back to the new node
      back = node;        // Update the back pointer
    }
    size++;
  }

  /**
   * Removes and returns the {@code PrintJob} that has been in the queue the longest.
   *
   * @return the front {@code PrintJob} in the queue
   * @throws NoSuchElementException if the queue is empty
   */
  @Override
  public PrintJob dequeue() {
    if (isEmpty()) {
      throw new NoSuchElementException("No elements to remove");
    }
    PrintJob value = front.getData(); // Get data from the front node
    if (size == 1) { // If only one element, reset front and back
      front = null;
      back = null;
    } else {
      front = front.getNext(); // Advance front to next node
    }
    size--;
    return value;
  }

  /**
   * Returns, without removing, the {@code PrintJob} at the front of the queue.
   *
   * @return the front {@code PrintJob}
   * @throws NoSuchElementException if the queue is empty
   */
  @Override
  public PrintJob peek() {
    if (isEmpty()) {
      throw new NoSuchElementException("The queue is empty");
    }
    return front.getData();
  }

  /**
   * Clears all elements from the queue, resetting it to empty.
   */
  @Override
  public void clear() {
    front = null;
    back = null;
    size = 0;
  }

  /**
   * Checks if a given {@code PrintJob} is in the queue.
   *
   * @param value the {@code PrintJob} to search for
   * @return true if the value exists in the queue, false otherwise
   */
  @Override
  public boolean contains(PrintJob value) {
    LinkedNode current = front;
    while (current != null) {
      if (current.getData().equals(value)) {
        return true;
      }
      current = current.getNext(); // Move to the next node
    }
    return false;
  }

  /**
   * Returns an array of all {@code PrintJob}s in the queue in order.
   *
   * @return a fully populated array of {@code PrintJob} elements in queue order
   */
  public PrintJob[] getList() {
    PrintJob[] values = new PrintJob[size()];
    LinkedNode current = front;
    for (int i = 0; i < size(); i++) {
      values[i] = (PrintJob) current.getData(); // Cast to PrintJob and store
      current = current.getNext();              // Move to the next node
    }
    return values;
  }

  /**
   * Deeply compares this queue to another based on the given front node,
   * back node, and size.
   *
   * @param head the front node of the other queue
   * @param back the back node of the other queue
   * @param size the size of the other queue
   * @return true if both queues match in structure and contents, false otherwise
   */
  protected boolean equalsTo(LinkedNode<PrintJob> head, LinkedNode<PrintJob> back, int size) {
    // If one queue has a back node and the other doesn't, they can't be equal
    if (this.back == null && back != null || this.back != null && back == null) {
      return false;
    }

    // Check if sizes match
    if (this.size != size) {
      return false;
    }

    // Compare nodes one-by-one
    LinkedNode otherCurrentNode = head;
    LinkedNode thisCurrentNode = front;
    while (otherCurrentNode != null) {
      if (!otherCurrentNode.equals(thisCurrentNode)) {
        return false;
      }
      otherCurrentNode = otherCurrentNode.getNext();
      thisCurrentNode = thisCurrentNode.getNext();
    }

    return true;
  }
}