import java.util.*;

public class editManager {
    String[] myStack;  // Stack for holding history of commands (undo stack)
    String[] myStack2; // Stack for holding undone commands (redo stack)
    int maxSize, currSize, currRedoSize;

    public void Stack() {
        maxSize = 20;
        myStack = new String[maxSize];
        myStack2 = new String[maxSize];
        currSize = 0;
        currRedoSize = 0;
    }

    // Push new command into history
    public void push(String input) {
        // Quit the program
        if (input.equals("quit")) 
        {
            System.out.println("Have a great day");
            System.exit(0);
        }
        // Undo last command
        else if (input.equals("undo")) 
        {
            if (currSize > 0) 
            {
                // Move the last command from undo stack to redo stack
                currRedoSize++;
                myStack2[currRedoSize - 1] = myStack[currSize - 1];
                currSize--;  // Remove last command from undo stack
                System.out.println("Undo: " + myStack2[currRedoSize - 1]);
            } 
            else 
            {
                System.out.println("Nothing to undo");
            }
        }
        // Redo last undone command
        else if (input.equals("redo")) 
        {
            if (currRedoSize > 0) 
            {
                // Move the last command from redo stack back to undo stack
                currSize++;
                myStack[currSize - 1] = myStack2[currRedoSize - 1];
                currRedoSize--;  // Remove last command from redo stack
                System.out.println("Redo: " + myStack[currSize - 1]);
            } 
            else 
            {
                System.out.println("Nothing to redo");
            }
        }
        // Handle new edit commands
        else 
        {
            // Clear redo stack because new commands break the redo chain
            currRedoSize = 0;

            // Add new command to undo stack
            if (currSize < maxSize) 
            {
                myStack[currSize] = input;
                currSize++;
            } 
            else 
            {
                // If undo stack is full, shift elements to the left
                for (int x = 0; x < maxSize - 1; x++) 
                {
                    myStack[x] = myStack[x + 1];
                }
                myStack[maxSize - 1] = input;
            }
            System.out.println("Added: " + input);
        }
    }

    // Pop the last command (used by undo)
    public String pop() {
        if (isEmpty()) 
        {
            return "Error, nothing has been inputted";
        } 
        else 
        {
            String returnVal = myStack[currSize - 1];
            currSize--;
            return returnVal;
        }
    }

    // Check if the undo stack is empty
    public boolean isEmpty() 
    {
        return currSize == 0;
    }

    // Get the size of the undo stack
    public int size() 
    {
        return currSize;
    }

    // Peek the top of the undo stack
    public String top() 
    {
        if (isEmpty()) 
        {
            return "Error, nothing has been inputted";
        } 
        else 
        {
            return myStack[currSize - 1];
        }
    }

    // Display the contents of the undo stack (for debugging purposes)
    //public void displayHistory() 
    {
        //    System.out.print("Undo Stack: ");
        //    for (int i = 0; i < currSize; i++) 
        //    {
        //        System.out.print(myStack[i] + " ");
        //    }
        //    System.out.println();
    }
}