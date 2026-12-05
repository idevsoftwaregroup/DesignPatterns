package org.designpatterns;

public class SendMail {
    public void sendMail() {
        connect("New Connection String ...");
        authenticate();
        // sendMail();
        disconnect();
    }

    // Connect
    private void connect(String connectionString) {
        System.out.println("Connect to server");
    }
    private void disconnect() {
        System.out.println("Disconnect from server");
    }
    private void authenticate() {
        System.out.println("Authenticate to server");
    }
}
