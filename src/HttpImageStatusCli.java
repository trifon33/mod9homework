import java.util.Scanner;

public class HttpImageStatusCli {

    public void askStatus() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter HTTP status code");
        String input = scanner.nextLine().trim();

        int code;
        try {
            code = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Please enter valid number");
            return;
        }

        HttpStatusImageDownloader downloader = new HttpStatusImageDownloader();
        try {
            downloader.downloadStatusImage(code);
            System.out.println("Image saved: " + code + ".jpg");
        } catch (Exception e) {
            System.out.println("There is not image for HTTP status " + code);
        }
    }
}