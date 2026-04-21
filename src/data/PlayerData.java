package data;

import java.io.*;
//I will just use an ID system to do it. originally I wanted to do the day, but you could do 100 fights in 1 day
public class PlayerData {
	static int ID = 0; //this will start at 1 and go up. This number will reset everyday. IDC about this rn though
	static String name;
	static String Tier;
	static boolean won;
	static String gamemode;
	
	public boolean getwon() {
		return won;
	}
	public String getTier() {
		return Tier;
	}
	public String getname() {
		return name;
	}
	
//	public PlayerData (boolean win, String Thegamemode, String Theirname, String WhatTier) {
//		won = win;
//		Tier = WhatTier;
//		gamemode = Thegamemode;
//		name = Theirname;
//	}
//	public PlayerData (boolean win, String Thegamemode, String Theirname) {
//		won = win;
//		Tier = "UnTested";
//		gamemode = Thegamemode;
//		name = Theirname;
//	}
//sorry the 	
	public static void UpdateData (boolean win, String Thegamemode, String Theirname, String WhatTier) {
		ID++;
		won = win;
		Tier = WhatTier;
		gamemode = Thegamemode;
		name = Theirname;
	}
	
	public void resetID() {
		ID = 0;
	}
	
	public static void recordData() {
		String tempName = "Marlowww";
		String tempTier = "HT4";
		String tempgamemode = "Sword";
		boolean tempwin = false;
		UpdateData(tempwin, tempgamemode, tempName, tempTier);
		String fileName = ID + ".txt";
		try (FileWriter writer = new FileWriter(fileName)) {
			writer.write(name + "\n" + Tier + "\n" + won + "\n" + gamemode);
			writer.close(); //this need to happen otherwise
			FileReader.moveData(tempgamemode, fileName);
		} catch (IOException e) {
			 e.printStackTrace();
		}
		
	}
}
