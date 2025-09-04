//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    Print Job Stack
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

public class PrintJobStack extends Object implements StackADT<PrintJob> {
  private LinkedNode<PrintJob> top; // reference to the top node in the stack
  private int size; // number of elements in the stack

  /**
   * Initializes the stack with an empty top and size 0.
   */
  public PrintJobStack() {
    top = null;
    size = 0;
  }

  /**
   * Checks whether this stack is empty.
   *
   * @return {@code true} if the stack is empty, {@code false} otherwise
   */
  @Override
  public boolean isEmpty() {
    return size == 0 && top == null;
  }

  /**
   * Returns the number of elements in the stack.
   *
   * @return the number of elements in the stack
   */
  @Override
  public int size() {
    return size;
  }

  /**
   * Adds a new {@code PrintJob} to the top of this stack.
   *
   * @param value the {@code PrintJob} to add to the stack
   * @throws NullPointerException if the {@code value} is null
   */
  @Override
  public void push(PrintJob value) {
    if (value == null) {
      throw new NullPointerException("Please input a valid value");
    }
    LinkedNode node = new LinkedNode<>(value); // create a new node with the value
    if (isEmpty()) {
      top = node; // if stack is empty, new node is the top
    } else {
      node.setNext(top); // point new node to current top
      top = node; // update top to new node
    }
    size++; // increment size
  }

  /**
   * Removes and returns the {@code PrintJob} at the top of the stack.
   *
   * @return the most-recently added {@code PrintJob}
   * @throws NoSuchElementException if the stack is empty
   */
  @Override
  public PrintJob pop() {
    if (isEmpty()) {
      throw new NoSuchElementException("Stack is empty");
    }
    PrintJob value = top.getData(); // get the data at the top
    top = top.getNext(); // update top to next node
    size--; // decrement size
    return value;
  }

  /**
   * Returns, without removing, the {@code PrintJob} at the top of the stack.
   *
   * @return the most recently added {@code PrintJob}, or {@code null} if empty
   */
  @Override
  public PrintJob peek() {
    if (isEmpty()) {
      return null;
    }
    return top.getData(); // return data at the top
  }

  /**
   * Clears all elements from the stack.
   */
  @Override
  public void clear() {
    size = 0;
    top = null; // setting top to null breaks link to all nodes
  }

  /**
   * Checks if the stack contains a specific {@code PrintJob}.
   *
   * @param value the value to check for
   * @return {@code true} if found, {@code false} otherwise
   */
  @Override
  public boolean contains(PrintJob value) {
    LinkedNode current = top;
    while (current != null) {
      if (current.getData().equals(value)) {
        return true;
      }
      current = current.getNext(); // move to next node
    }
    return false; // reached end without finding match
  }

  /**
   * Returns an array containing all elements of the stack in order from top to bottom.
   *
   * @return an array of {@code PrintJob} objects in stack order
   */
  public PrintJob[] getList() {
    PrintJob[] values = new PrintJob[size]; // create array of appropriate size
    LinkedNode current = top;
    for (int i = 0; i < size; i++) {
      values[i] = (PrintJob) current.getData(); // store data in array
      current = current.getNext(); // move to next node
    }
    return values;
  }
}
