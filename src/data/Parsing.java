package data;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.fasterxml.jackson.databind.*;


public class Parsing {

    private static Object mapper;

    public static void getUsername(String UUID) throws IOException, InterruptedException {
		HttpClient client = HttpClient.newHttpClient();
		
		HttpRequest request = HttpRequest.newBuilder()
				.uri(URI.create("https://api.mojang.com/user/profile/" + UUID))
				.GET()
				.build();
	    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
	    
	    System.out.println(response.body());
	}
	
	public static String getTier(String UUID, String gamemode) throws IOException, InterruptedException {
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://mctiers.com/api/v2/profile/" + UUID + ""))
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        String UserStatus = "" + response;
        boolean valid = status("" + UserStatus);

        System.out.println(response.body());
        if (valid) { //reads the JSON file
            ObjectMapper mapper = new ObjectMapper();
            JsonNode rootNode = mapper.readTree(response.body());
            String BigTier = rootNode.get("rankings").get(gamemode).get("tier").asText(); //returns the number (so your tier)
            String LittleTier = LevelTier(rootNode.get("rankings").get(gamemode).get("pos").asText()); // returns whether you are high tier or low tier
            return LittleTier + BigTier;
        } else {
            return "N/A";
        }
	}
	public static void getHead(String UUID) throws IOException, InterruptedException {
		HttpClient client = HttpClient.newHttpClient();
		
		HttpRequest request = HttpRequest.newBuilder()
				.uri(URI.create("https://tabavatars.net/avatar/?uuid=" + UUID))
				.GET()
				.build();
	    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
	    
	    System.out.println(response.body());
	}

    public static boolean status(String status) {
        int cutoff = status.indexOf(')') + 2; // +1 is needed cuz when it gets checked i dont want to include the space, nor )
        String mainStatus = status.substring(cutoff);
        //System.out.println(mainStatus);
        if (!(mainStatus.equals("200"))) {
            return false;
        } else {
            return true;
        }
    }
    public static String LevelTier(String a) {
        if (a.equals("1")) {
            return "LT";
        } else {
            return "HT";
        }
    }
}
