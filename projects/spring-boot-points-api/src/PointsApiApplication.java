import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.*;
import java.net.InetSocketAddress;
import java.util.*;

public class PointsApiApplication {

 private static List<Transaction> transactions = new ArrayList<>();
 private static Map<String, Integer> pointsByPayer = new HashMap<>();

 private static class Transaction {
 private String payer;
 private int points;
 private String timestamp;

 public Transaction(String payer, int points, String timestamp) {
 this.payer = payer;
 this.points = points;
 this.timestamp = timestamp;
 }

 public String getPayer() {
 return payer;
 }

 public int getPoints() {
 return points;
 }

 public String getTimestamp() {
 return timestamp;
 }
 }

 public static void main(String[] args) throws IOException {
 int port = 8000;
 HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);

 server.createContext("/add", new AddHandler());
 server.createContext("/spend", new SpendHandler());
 server.createContext("/balance", new BalanceHandler());

 server.setExecutor(null);
 server.start();
 }

 private static class AddHandler implements HttpHandler {
 @Override
 public void handle(HttpExchange exchange) throws IOException {
 if (exchange.getRequestMethod().equalsIgnoreCase("POST")) {
 InputStreamReader isr = new InputStreamReader(exchange.getRequestBody(), "utf-8");
 BufferedReader br = new BufferedReader(isr);
 String body = br.readLine();
 String[] parts = body.split(",");
 String payer = parts[0].split(":")[1].trim().replaceAll("\"", "");
 int points = Integer.parseInt(parts[1].split(":")[1].trim());
 String timestamp = parts[2].split(":")[1].trim().replaceAll("\"", "");

 transactions.add(new Transaction(payer, points, timestamp));

 pointsByPayer.put(payer, pointsByPayer.getOrDefault(payer, 0) + points);

 exchange.sendResponseHeaders(200, 0);
 OutputStream os = exchange.getResponseBody();
 os.close();
 } else {
 exchange.sendResponseHeaders(405, -1); // Method Not Allowed
 }
 }
 }

 private static class SpendHandler implements HttpHandler {
 @Override
 public void handle(HttpExchange exchange) throws IOException {
 if (exchange.getRequestMethod().equalsIgnoreCase("POST")) {
 InputStreamReader isr = new InputStreamReader(exchange.getRequestBody(), "utf-8");
 BufferedReader br = new BufferedReader(isr);
 String body = br.readLine();
 int pointsToSpend = Integer.parseInt(body.split(":")[1].trim());

 List<TransactionResponse> result = new ArrayList<>();

 transactions.sort(Comparator.comparing(Transaction::getTimestamp));

 for (Transaction transaction : transactions) {
 String payer = transaction.getPayer();
 int points = transaction.getPoints();

 if (pointsToSpend >= 0) {
 break;
 }

 if (pointsByPayer.get(payer) >= Math.abs(points)) {
 int spentPoints = Math.min(Math.abs(points), -pointsToSpend);
 pointsByPayer.put(payer, pointsByPayer.get(payer) - spentPoints);
 result.add(new TransactionResponse(payer, -spentPoints));
 pointsToSpend += spentPoints;
 }
 }

 String response = "[" + String.join(", ", result.toString()) + "]";

 exchange.sendResponseHeaders(200, response.length());
 OutputStream os = exchange.getResponseBody();
 os.write(response.getBytes());
 os.close();
 } else {
 exchange.sendResponseHeaders(405, -1); // Method Not Allowed
 }
 }
 }

 private static class BalanceHandler implements HttpHandler {
 @Override
 public void handle(HttpExchange exchange) throws IOException {
 if (exchange.getRequestMethod().equalsIgnoreCase("GET")) {
 String response = pointsByPayer.toString();
 exchange.sendResponseHeaders(200, response.length());
 OutputStream os = exchange.getResponseBody();
 os.write(response.getBytes());
 os.close();
 } else {
 exchange.sendResponseHeaders(405, -1); // Method Not Allowed
 }
 }
 }

 private static class TransactionResponse {
 private String payer;
 private int points;

 public TransactionResponse(String payer, int points) {
 this.payer = payer;
 this.points = points;
 }

 @Override
 public String toString() {
 return "{\"payer\":\"" + payer + "\",\"points\":" + points + "}";
 }
 }
}

