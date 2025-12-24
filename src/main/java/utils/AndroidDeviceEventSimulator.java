package utils;

public class AndroidDeviceEventSimulator {

    public static void main(String[] args) {
        AndroidDeviceEventSimulator simulator = new AndroidDeviceEventSimulator();
        simulator.simulateIncomingSms("+1234567890", "Test message for contact update");
    }

    public void simulateIncomingSms(String phoneNumber, String message) {
        System.out.println("Simulate incoming SMS from " + phoneNumber + ": " + message);
    }


    public void simulateIncomingCall(String phoneNumber) {
        System.out.println("Simulate incoming call from " + phoneNumber);
    }

    public void simulateAlarmTrigger(String alarmName) {
        System.out.println("Simulate alarm triggered: " + alarmName);
    }

    public void simulatePushNotification(String title, String message) {
        System.out.println("Simulate push notification: " + title + " - " + message);
    }

    public void simulateBatteryLow() {
        System.out.println("Simulate battery low");
    }

    public void simulateAppBackground() {
        System.out.println("Simulate app going to background");
    }

    public void simulateNetworkChange(String networkType) {
        System.out.println("Simulate network change to: " + networkType);
    }

    public void simulateDeviceRotation(String orientation) {
        System.out.println("Simulate device rotation to: " + orientation);
    }
}
