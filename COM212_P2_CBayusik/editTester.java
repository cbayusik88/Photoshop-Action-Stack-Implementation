import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
public class editTester
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        editManager manager = new editManager();
        manager.Stack();

        // Command-line loop for user interaction
        while (true) 
        {
            System.out.print("Enter command: ");
            String input = sc.nextLine();
            manager.push(input);
            //manager.displayHistory();  // Display undo history after each operation
        }
    }
}

