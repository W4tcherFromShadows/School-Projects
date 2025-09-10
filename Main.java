import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
        public static void main(String[] args) {

            //create a new File object pointed at the input file
            //note that the name must be complete and case sensitive
            File file = new File("src/input.txt");

            System.out.println("Reading the file as strings:");
            //must use a try-catch block to handle the potential exceptions
            //associate with using a Scanner to open and read a file
            try {

                //create the Scanner object pointed to the File object
                Scanner scan = new Scanner(file);

                //basic read loop for a file - continue until the end of file
                while (scan.hasNextLine()) {

                    //you have a variety of Scanner method available to read the entire
                    //line or one item at a time.
                    String s = scan.nextLine();

                    //notice in the output that it looks exactly like the input,
                    //blank spaces and blank lines included.  This is because of our use of the
                    //nextLine method call.
                    System.out.println(s);
                }

                //important to close the Scanner when you are done.
                scan.close();
            }
            //catch block to handle the exception generated if the file is not found
            catch (FileNotFoundException e) {
                e.printStackTrace();
            }


            }
        }

