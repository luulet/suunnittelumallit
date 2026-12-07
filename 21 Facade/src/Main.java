import facade.ApiFacade;

import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        ApiFacade api = new ApiFacade();

        try {
            System.out.println("Joke: " + api.getAttributeValueFromJson(
                    "https://api.chucknorris.io/jokes/random", "value"));
        } catch (Exception e) {
            System.out.println("Joke failed: " + e);
        }

        try {
            System.out.println("Base: " + api.getAttributeValueFromJson(
                    "https://api.fxratesapi.com/latest", "base"));
            System.out.println("USD rate: " + api.getAttributeValueFromJson(
                    "https://api.fxratesapi.com/latest", "USD"));
        } catch (Exception e) {
            System.out.println("FX failed: " + e);
        }

        // Error handling demos
        try {
            api.getAttributeValueFromJson("https://api.chucknorris.io/jokes/random", "nonexistent");
        } catch (IllegalArgumentException e) {
            System.out.println("Missing attribute -> IllegalArgumentException: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Unexpected IOException: " + e);
        }

        try {
            api.getAttributeValueFromJson("not a valid url", "value");
        } catch (IOException e) {
            System.out.println("Invalid URL -> IOException: " + e.getMessage());
        }

        try {
            api.getAttributeValueFromJson("https://api.chucknorris.io/jokes/nonexistent/path", "value");
        } catch (IOException e) {
            System.out.println("HTTP failure -> IOException: " + e.getMessage());
        }
    }
}