package com.workout_zone_springboot;

import com.workout_zone_springboot.service.ICustomerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import static com.workout_zone_springboot.cli.menu.MainMenu.displayMainMenu;
import static com.workout_zone_springboot.cli.menu.Menu.executeOption;
import static com.workout_zone_springboot.cli.menu.Menu.ERROR_DISPLAY_MENU;

import java.util.Scanner;

// This Lombok annotation flags this class as the entry-point for the 'Spring Boot Application'
@SpringBootApplication
public class WorkoutZoneSpringboot implements CommandLineRunner {
	// Dependency Injection from 'Service' layer into 'Presentation' layer
	@Autowired
	private ICustomerService customerService;

	// App Attributes
		// Software Version
		private final static String SOFTWARE_VERSION = "1.0";
		// System Variables
		private static boolean END_OF_DATA = false;


	/*
		Since we're using Spring Framework to develop the app, we can no longer use the System.out.println() method
		to return feedback to the user from the terminal. For that purpose, we're going to be using what's called a
		'Logger' which is a private final static attribute that's going to fulfill that goal. This property must be
		set in the main Spring's project main class (in this case WorkoutZoneSpringboot), using its interface also
		named 'Logger'. To create the instance of the Logger, we'll be implementing the 'LoggerFactory' class and
		using the .getLogger() method, passing the name of the expected main class.
	 */
	private static final Logger logger = LoggerFactory.getLogger(WorkoutZoneSpringboot.class);

	public static void main(String[] args) {
		/*
			Before executing the application for the first time, the database configuration has to be set before,
			among other types of settings within the 'application.properties' file, located in the 'resources' package.
			If we don't set the database-related information correctly, the 'EntityManagerFactory' won't be able to
			init the app. The 'EntityManagerFactory' is going to be in charged to create the necessary objects for
			the Spring application to work, taking advantage of all the dependency injections we'd made.

			Finally, if we execute the Spring Boot application for the first time, and we get an 'exit code' equal to
			zero, we know for sure the app is working as expected, finishing in a rol course of action.
		 */

		// This line initiates the Spring's Object Factory to run the app
		SpringApplication.run(WorkoutZoneSpringboot.class, args);

		/*
			Using a method to execute the CLI menu from our application, only after the 'Object Factory' is available
			in memory. For that, we'll make the main Spring application class to implement the 'CommandLineRunner'
			interface. It's going to request to us to override the .run() method.
		 */


		// Example on how to log an info feedback type to the terminal using Spring Framework
		logger.info("Closing System!");
	}

	@Override
	public void run(String... args) throws Exception {
		/*
			Since we're working with Spring Framework, the .run() method is going to work like the .main() method
			we're used to. From now on, the .main() method won't be used anymore. Here we'll be adding all the logic
			needed.
		 */
		Scanner input = new Scanner(System.in);

		while(!WorkoutZoneSpringboot.END_OF_DATA){
			try {
				displayMainMenu(SOFTWARE_VERSION);
				END_OF_DATA = executeOption(input, customerService);
			} catch (Exception menuOptionsException) {
				System.err.println(ERROR_DISPLAY_MENU);
				System.err.println(menuOptionsException.getMessage());
			}
			// After each requested operation, we leave a blank space representing a line break
			System.out.println();
		}
		input.close();
	}
}
