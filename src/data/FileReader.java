package data;

import java.io.*;
import java.time.LocalDate;
import java.util.Scanner;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class FileReader {
	String name;
	String Tier;
	boolean won;
	String gamemode;
	public static void readFile(int ID) { 
		File reader = new File(ID + ".txt");
		try (Scanner line = new Scanner(reader)){
			while (line.hasNextLine()) {
				String data = line.nextLine();
				System.out.println(data); //I add this in an array. I can then use that to do stuff
			}
		} catch (IOException e ){
			e.printStackTrace();
		}
	}
	
//	public static void newDay() {
//		File newDay = new File(currentDate);
//	}
	
	public static void moveData(String gamemode, String ID) throws IOException {
		//move to the gamemode
		Path file = Paths.get(ID);
		Path folder = Paths.get(gamemode);
		
		if (!Files.exists(folder)) {
            if (!Files.exists(Paths.get("gamemodes.txt"))) {
                File gamemodeCreator = new File("gamemodes.txt");
                //checks if gamemodes exists. If it doesnt exist, the code will creat the file. This prevents the file from being preinstalled (doesnt really matter lowkey
            }
            FileWriter gamemodeWritier = new FileWriter("gamemodes.txt",true);
            gamemodeWritier.write("\n" + gamemode);
            gamemodeWritier.close();
			Files.createDirectories(folder);
		}
		
		Path targetFolder = folder.resolve(file.getFileName());
		//move the file into SMP
		
		
		//move to the date
		String currentDate = "" + LocalDate.now();
//		Path dateFolder = Paths.get(currentDate);
		Path dateFolder = Paths.get(currentDate);

		Path targetDateFolder = folder.resolve(dateFolder.getFileName());

		if (!Files.exists(targetDateFolder)) {
			Files.createDirectories(dateFolder);
			Files.move(dateFolder, targetDateFolder, StandardCopyOption.REPLACE_EXISTING);
		}
				
		Path targetFileFolder = folder.resolve(dateFolder.resolve(file.getFileName()));
		//targetFileFolder.normalize();
		
		//move the file into gamemode
		Files.move(file, targetFolder, StandardCopyOption.REPLACE_EXISTING);
		//move the date folder into the gamemode folder (if it exists)
		//move the file into the date file
		Files.move(targetFolder, targetFileFolder, StandardCopyOption.REPLACE_EXISTING);
	}
}
