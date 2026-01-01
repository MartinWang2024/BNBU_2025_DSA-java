import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class SMS{
	
	public static void main(String[] args){
		AVLTree tree = new AVLTree();

		// 1. read from file and build the tree
		try {
			File file = new File("studentList.txt");
			Scanner fileScanner = new Scanner(file);

			fileScanner.useDelimiter("[,\r\n]+"); // This text file uses commas as separators.

			while (fileScanner.hasNext()) {
				String firstName = fileScanner.next(); // load first name
				String surName = fileScanner.next(); // load surname
				String gender = fileScanner.next(); // load gender
				int id = fileScanner.nextInt(); // load id
				int age = fileScanner.nextInt(); // load age

				Student s = new Student(firstName, surName, gender, id, age);
				tree.insertNode(s); // insert student into the tree

//				System.out.println("Enrolled: " + s.toString());
			}
			fileScanner.close();

		} catch (FileNotFoundException e) {
			System.out.println("File not found: studentList.txt");
			return;
		}


		// 2. UI
		Scanner sc = new Scanner(System.in);
		boolean running = true;

		// title
		System.out.println("----------- EPU Student Management System -----------");

		while (running) {
			// hint
			System.out.print("Input a command: ");

			// check if there is a next line
			if (!sc.hasNextLine()) {
				break;
			}

			String line = sc.nextLine().trim(); // read the whole line and trim spaces

			if (line.isEmpty()){ // if the line is empty, continue to next iteration
				continue;
			}

			String command = line.substring(0, 1); // get the first character as command

			if (command.equals("e")) {
				System.out.println("Goodbye!");
				running = false;
			}
			else if (command.equals("q")) {
				try {
					int id = Integer.parseInt(line.substring(1)); // get the id after 'q'
					Node result = tree.findNode(id); // search for the node
					if (result != null) { // if found
						System.out.println(result.getStudent().toString());
					} else { // not found
						System.out.println("No records found.");
					}
				} catch (Exception e) {
					// ignore
				}
			}
			else if (command.equals("u")) {
				try {
					int id = Integer.parseInt(line.substring(1));	// get the id after 'u'
					Node result = tree.findNode(id); // search for the node
					if (result != null) { // if found
						System.out.println(result.getStudent().toUnenrollString()); // print unenroll string
						tree.deleteNode(id); // unenroll the student
					} else { // not found
						System.out.println("No records found.");
					}
				} catch (Exception e) {
					// ignore
				}
			}
		}

		sc.close();
	}
}