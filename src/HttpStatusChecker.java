import java.net.HttpURLConnection;
import java.net.URL;

public class HttpStatusChecker {

    public String getStatusImage(int code) throws Exception {
        String imageUrl = "https://http.cat/" + code + ".jpg";

        HttpURLConnection connection = (HttpURLConnection) new URL(imageUrl).openConnection();
        connection.setRequestMethod("GET");

        int responseCode = connection.getResponseCode();
        connection.disconnect();

        if (responseCode == 404) {
            throw new Exception("There is no image for HTTP status " + code);
        }
        if (responseCode != 200) {
            throw new Exception("Unexpected response code: " + responseCode);
        }

        return imageUrl;
    }
}