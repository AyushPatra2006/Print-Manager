//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    Print Manager Tester
// Course:   CS 300 Spring 2025
//
// Author:   Ayush Patra
// Email:    apatra8@wisc.edu
// Lecturer:  Mouna Kacem
//
//////////////////////// ASSISTANCE/HELP CITATIONS ////////////////////////////
//
//  ChatGPT helped me contains tester for Queue
//
///////////////////////////////////////////////////////////////////////////////


import java.util.NoSuchElementException;

/**
 * Tester class for testing the functionality of the PrintJobQueue, PrintJobStack, and PrintManager
 * classes.
 */
public class PrintManagerTester {
  // TODO implement each of the tester methods

  /**
   * Test the behavior of adding one or more elements to a PrintJobStack.
   *
   * This tester ensures the correctness of PrintJobStack push, peek, isEmpty, size, and contains
   * operations.
   *
   * @return true if elements are correctly added to the stack, false otherwise
   */
  public static boolean testStackPushPeekIsEmptySizeContains() {
    PrintJobStack stack = new PrintJobStack();
    // test 1: check the isEmpty methode
    {
      if(!stack.isEmpty()){
       return false;
      }
    }
    // test 2: tests push, peek, and size methods
    {
      stack.push(new PrintJob("e1",8));
      stack.push(new PrintJob("e2",5));
      stack.push(new PrintJob("hi",8));
      stack.push(new PrintJob("Hello", 10));
      PrintJob actual = stack.peek(); // to make sure that the value is added to the stack
      PrintJob expected = new PrintJob("Hello", 10);
      if (!actual.equals(expected) || stack.size() != 4) {
        return false;
      }
    }
    // Test 3: checks that Contains methods
    {
      if(!stack.contains(new PrintJob("Hello", 10)) || stack.size() != 4){
        return false;
      }
    }
    return true;
  }

  /**
   * Test the behavior of removing one or more elements from the stack (PrintJobStack.pop)
   *
   * @return true if elements are correctly removed from the stack, false otherwise
   */
  public static boolean testStackPop() {
    // intialize stack object
    PrintJobStack stack = new PrintJobStack();
    // insert values into the stack
    stack.push(new PrintJob("e1",8));
    stack.push(new PrintJob("e2",5));
    stack.push(new PrintJob("e3",9));
    stack.push(new PrintJob("e4",10));
    // use the pop method
    stack.pop();
    PrintJob actual = stack.pop();
    PrintJob expected = new PrintJob("e3",9);
    if(!actual.equals(expected) || stack.size() != 2){
      return false;
    }
    return true;
  }

  /**
   * Test the behavior of getting the list of elements in the stack (PrintJobStack.getList).
   *
   * @return true if this tester verifies a correct functionality, false otherwise.
   */
  public static boolean testGetListStack() {
    // initialize the values
    PrintJob value1 = new PrintJob("e1",10);
    PrintJob value2 = new PrintJob("e2", 4);
    PrintJob value3 = new PrintJob("e3", 17);
    PrintJob value4 = new PrintJob("e4", 18);
    PrintJobStack stack = new PrintJobStack();
    stack.push(value1);
    stack.push(value2);
    stack.push(value3);
    stack.push(value4);
    // get the values to compare
    PrintJob[] actual = stack.getList();
    PrintJob [] expected = {value4,value3,value2,value1};
    // compare values
    for (int i = 0; i< actual.length; i++){
      if(!actual[i].equals(expected[i])){ // if does not equal return false
        return false;
      }
    }
    return true;
  }


  /**
   * Test the behavior of adding one or more elements to the queue (PrintJobQueue.enqueue).
   *
   * @return true if elements are correctly added to the queue, false otherwise
   */
  public static boolean testQueueEnqueue() {
    PrintJob value1 = new PrintJob("e1",10);
    PrintJob value2 = new PrintJob("e2",8);
    PrintJobQueue queue = new PrintJobQueue();
    queue.enqueue(value1);
    queue.enqueue(value2);
    PrintJob[] expected = {value1,value2};
    PrintJob[] actual = queue.getList();
    for (int i = 0; i<actual.length;i++){
      if(!expected[i].equals(actual[i])){
        return false;
      }
    }
    return true;
  }

  /**
   * Test the behavior of PrintJobQueue isEmpty, peek, size, and contains when considering an empty
   * and a non-empty queue.
   *
   * @return true if this tester verifies a correct functionality, false otherwise
   */
  public static boolean testQueueIsEmptyPeekSizeContains() {
    PrintJobQueue queue = new PrintJobQueue();
    // test 1: check whether the queue is empty or not
    if(!queue.isEmpty()){
      return false;
    }
    // test broken implementation of Peek method
    try {
      queue.peek();
      return false;
    }catch (NoSuchElementException e){

    }
    // add values to the queue
    PrintJob value1 = new PrintJob("e1",10);
    PrintJob value2 = new PrintJob("e2",8);
    queue.enqueue(value1);
    queue.enqueue(value2);
    // test size of the queue
    int expectedSize = 2;
    if(expectedSize != queue.size()){
      return false;
    }
    // test peek method
    if(!queue.peek().equals(value1)) {
      return false;
    }
    // test contains method
    if(!queue.contains(value1)){
      return false;
    }
    // test broken implementation of contains
    PrintJob value5 = new PrintJob("e5",12);
    if(queue.contains(value5)){
      return false;
    }
    queue.enqueue(value5);
    if(!queue.contains(value5)){
      return false;
    }
    return true;
  }

  /**
   * Test the behavior of removing one or more elements from the queue. Consider the case of
   * dequeuing from (1) an empty queue, (2) a queue that contains only one element, (3) a queue that
   * contains multiple elements.
   *
   * @return true if elements are correctly removed from the queue, false otherwise
   */
  public static boolean testQueueRemove() {
    // removing a element from an empty queue
    PrintJobQueue queue = new PrintJobQueue();
    try{
      PrintJob value = queue.dequeue();
      return false;
    }catch (NoSuchElementException e){

    }
    // Intialize  PrintJob values
    PrintJob value1 = new PrintJob("e1",10);
    // test removing an element from the queue
    queue.enqueue(value1);

    PrintJob removedValue = queue.dequeue();
    // check if the expected value is removed and queue becomes empty
    if(!removedValue.equals(value1)|| !queue.isEmpty()){
      return false;
    }
    // test remove an element from a queue that contains multiple elements.
    PrintJob value2 = new PrintJob("e2", 4);
    PrintJob value3 = new PrintJob("e3", 17);
    PrintJob value4 = new PrintJob("e4", 18);
    queue.enqueue(value2);
    queue.enqueue(value3);
    queue.enqueue(value4);

    removedValue = queue.dequeue(); // expect value2
    int expectedSize = 2;
    int actualSize = queue.size();
    if(!removedValue.equals(value2)||expectedSize!=actualSize){
      return false;
    }
    return true;
  }

  /**
   * Test the behavior of getting the list of elements in the queue (PrintJobQueue.getList).
   *
   * @return true if this tester verifies a correct functionality, false otherwise.
   */
  public static boolean testGetListQueue() {
    PrintJob value1 = new PrintJob("e1",10);
    PrintJob value2 = new PrintJob("e2", 4);
    PrintJob value3 = new PrintJob("e3", 17);
    PrintJob value4 = new PrintJob("e4", 18);
    // initialize queue and add values
    PrintJobQueue queue = new PrintJobQueue();
    queue.enqueue(value1);
    queue.enqueue(value2);
    queue.enqueue(value3);
    queue.enqueue(value4);

    PrintJob[] expectedValues = {value1,value2,value3,value4};
    PrintJob[] actualValues = queue.getList();
    for(int i = 0; i< actualValues.length;i++){
      if(!expectedValues[i].equals(actualValues[i])){
        return false;
      }
    }

    return true;
  }


  /**
   * Test the submission of one or more new print jobs to the print queue.
   *
   * This tester verifies the correctness of PrintManager submitJob, getJobCount, containsJob, and
   * viewPendingJobs operations.
   *
   * @return true if this tester verifies a correct functionality, false otherwise.
   */
  public static boolean testSubmitJobGetJobCountContainsJobViewPendingJobs() {
    // initialize for the variables
    PrintManager printManager = new PrintManager();
    PrintJob value1 = new PrintJob("e1",10);
    PrintJob value2 = new PrintJob("e2", 4);
    PrintJob value3 = new PrintJob("e3", 17);
    PrintJob value4 = new PrintJob("e4", 18);
    // using submit job method
    printManager.submitJob(value1);
    printManager.submitJob(value2);
    printManager.submitJob(value3);
    printManager.submitJob(value4);
    // check using getJobCount
    int expected = 4;
    if(printManager.getJobCount()!= expected){
      return false;
    }
    if(!printManager.containsJob(value4)){
      return false;
    }
    // test viewPendingJobs methods
    String expectedValues = value1.toString() + "\n"
      + value2.toString() +"\n"
      + value3.toString() +"\n"
      + value4;
    String actualValues = printManager.viewPendingJobs();
    if(!expectedValues.equals(actualValues)){
      return false;
    }
    return true; // default return statement
  }


  /**
   * Test processing and printing the next job in the queue.
   *
   * @return true if the job is successfully printed and added to the history, false otherwise.
   */
  public static boolean testPrintNextJobViewCompletedJobs() {
    // initialize for the variables
    PrintManager printManager = new PrintManager();
    PrintJob value1 = new PrintJob("e1",10);
    PrintJob value2 = new PrintJob("e2", 4);
    PrintJob value3 = new PrintJob("e3", 17);
    PrintJob value4 = new PrintJob("e4", 18);
    // using submit job method
    printManager.submitJob(value1);
    printManager.submitJob(value2);
    printManager.submitJob(value3);
    printManager.submitJob(value4);
    // print the jobs
    PrintJob actual = printManager.printNextJob();
    if(!actual.equals(value1)){
      return false;
    }
    printManager.printNextJob();
    printManager.printNextJob();
    printManager.printNextJob();
    String actualString = printManager.viewCompletedJobs();
    String expectedString = value4 + "\n" + value3 + "\n" + value2 + "\n" + value1;
    if(!actualString.equals(expectedString)){
      return false;
    }

    return true;
  }

  /**
   * Test reprinting the last completed job for a given document type.
   *
   * @return true if the last job is successfully moved back to the print queue, false otherwise.
   */
  public static boolean testReprintLastJob() {
    // test with no values in print history stack
    PrintManager pm = new PrintManager();
    try {
      pm.reprintLastJob();
      return false; // should not reach here it should go straight to the catch statement
    }catch (NoSuchElementException e){

    }
    // test with values in the print history stack
    // add values to the print history stack
    PrintManager printManager = new PrintManager();
    PrintJob value1 = new PrintJob("e1",10);
    PrintJob value2 = new PrintJob("e2", 4);
    PrintJob value3 = new PrintJob("e3", 17);
    PrintJob value4 = new PrintJob("e4", 18);
    printManager.submitJob(value1);
    printManager.submitJob(value2);
    printManager.submitJob(value3);
    printManager.submitJob(value4);
    printManager.printNextJob();
    printManager.printNextJob();
    printManager.printNextJob();
    printManager.printNextJob();
    printManager.reprintLastJob(); // reprint job
    // check reprint properly work
    if(printManager.viewPendingJobs().equals(value4.toString())){
      return true;
    }
    return false;
  }


  /**
   * Test clearing all pending print jobs from the queue.
   *
   * @return true if the print queue is empty after reset, false otherwise.
   */
  public static boolean testResetPrinting() {
    // Test Case 1: No pending print job (empty queue)
    boolean test1 = false;
    PrintManager printManager = new PrintManager();
    printManager.resetPrinting();
    if(printManager.viewPendingJobs().equals("")){
      test1 = true;
    }

    // Test Case 2: clear a non-empty pending print job queue
    boolean test2 = false;
    PrintManager printManager2 = new PrintManager();
    PrintJob value1 = new PrintJob("e1",10);
    PrintJob value2 = new PrintJob("e2", 4);
    PrintJob value3 = new PrintJob("e3", 17);
    PrintJob value4 = new PrintJob("e4", 18);
    printManager2.submitJob(value1);
    printManager2.submitJob(value2);
    printManager2.submitJob(value3);
    printManager2.submitJob(value4);
    printManager2.resetPrinting();
    if(printManager.viewPendingJobs().equals("")){
      test2 = true;
    }
    return test1 && test2; // default return statement
  }

  /**
   * Test clearing the print history for a specific document type.
   *
   * @return true if the history for the given type is successfully cleared, false otherwise.
   */
  public static boolean testClearPrintHistory() {
    // Test Case 1: No print history (empty stack)
    boolean test1 = false;
    PrintManager printManager = new PrintManager();
    printManager.clearPrintHistory();
    if(printManager.viewCompletedJobs().equals("")){
      test1 = true;
    }
    // Test Case 2: clear a non-empty print history stack
    boolean test2 = false;
    // add values to the print history stack
    PrintJob value1 = new PrintJob("e1",10);
    PrintJob value2 = new PrintJob("e2", 4);
    PrintJob value3 = new PrintJob("e3", 17);
    PrintJob value4 = new PrintJob("e4", 18);
    printManager.submitJob(value1);
    printManager.submitJob(value2);
    printManager.submitJob(value3);
    printManager.submitJob(value4);
    printManager.printNextJob();
    printManager.printNextJob();
    printManager.printNextJob();
    printManager.printNextJob();
    // check that they are added
    if(printManager.viewCompletedJobs().equals("")){
      return false;
    }
    printManager.clearPrintHistory(); // clear print history
    // test whether print history is cleared or not
    if(printManager.viewCompletedJobs().equals("")){
      test2 = true;
    }

    return test1 && test2; // default return statement
  }


  /**
   * Main method to run the tester methods
   *
   * @param args list of input arguments if any
   */
  public static void main(String[] args) {
    // Running and printing results for all the tests

    boolean test1 = testStackPushPeekIsEmptySizeContains();
    System.out.println("testStackAdd: " + (test1 ? "PASS" : "FAIL"));

    boolean test2 = testStackPop();
    System.out.println("testStackRemove: " + (test2 ? "PASS" : "FAIL"));

    boolean test3 = testGetListStack();
    System.out.println("testGetListStack: " + (test3 ? "PASS" : "FAIL"));

    boolean test4 = testQueueEnqueue();
    System.out.println("testQueueEnqueue: " + (test4 ? "PASS" : "FAIL"));

    boolean test5 = testQueueIsEmptyPeekSizeContains();
    System.out.println("testQueueIsEmptyPeekSizeContains: " + (test5 ? "PASS" : "FAIL"));

    boolean test6 = testQueueRemove();
    System.out.println("testQueueRemove: " + (test6 ? "PASS" : "FAIL"));

    boolean test7 = testGetListQueue();
    System.out.println("testGetListQueue: " + (test7 ? "PASS" : "FAIL"));

    boolean test8 = testSubmitJobGetJobCountContainsJobViewPendingJobs();
    System.out.println("testSubmitJobGetJobCountContainsJobViewPendingJobs: " + (test8 ? "PASS" : "FAIL"));

    boolean test9 = testPrintNextJobViewCompletedJobs();
    System.out.println("testPrintNextJobViewCompletedJobs: " + (test9 ? "PASS" : "FAIL"));

    boolean test10 = testReprintLastJob();
    System.out.println("testReprintLastJob: " + (test10 ? "PASS" : "FAIL"));

    boolean test11 = testResetPrinting();
    System.out.println("testResetPrinting: " + (test11 ? "PASS" : "FAIL"));

    boolean test12 = testClearPrintHistory();
    System.out.println("testClearHistory: " + (test12 ? "PASS" : "FAIL"));

    System.out.println(
        "ALL TESTS: " + (test1 && test2 && test3 && test4 && test5 && test6 && test7 && test8 && test9 && test10 && test11 && test12 ?
            "PASS" :
            "FAIL"));
  }
}
