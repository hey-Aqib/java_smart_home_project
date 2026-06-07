import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

public class SmartHomeAppTest {

    @Test
    public void testSmartLight_DefaultStatus_IsOff() {
        SmartLight light = new SmartLight("Test Light");
        assertFalse("New light should be OFF by default", light.isOn());
        assertEquals("Default status string should be OFF", "OFF", light.getStatus());
    }

    @Test
    public void testSmartLight_DefaultBrightness_IsFifty() {
        SmartLight light = new SmartLight("Test Light");
        assertEquals("Default brightness should be 50", 50, light.getBrightness());
    }

    @Test
    public void testSmartLight_TurnOn_SetsStatusOn() {
        SmartLight light = new SmartLight("Test Light");
        light.turnOn();
        assertTrue("Light should be ON after turnOn()", light.isOn());
        assertEquals("Status string should be ON", "ON", light.getStatus());
    }

    @Test
    public void testSmartLight_TurnOff_SetsStatusOff() {
        SmartLight light = new SmartLight("Test Light");
        light.turnOn();
        light.turnOff();
        assertFalse("Light should be OFF after turnOff()", light.isOn());
    }

    @Test
    public void testSmartLight_SetBrightness_ValidValue() {
        SmartLight light = new SmartLight("Test Light");
        light.setBrightness(75);
        assertEquals("Brightness should be 75", 75, light.getBrightness());
    }

    @Test
    public void testSmartLight_SetBrightness_Zero_IsValid() {
        SmartLight light = new SmartLight("Test Light");
        light.setBrightness(0);
        assertEquals("Brightness of 0 should be accepted", 0, light.getBrightness());
    }

    @Test
    public void testSmartLight_SetBrightness_OneHundred_IsValid() {
        SmartLight light = new SmartLight("Test Light");
        light.setBrightness(100);
        assertEquals("Brightness of 100 should be accepted", 100, light.getBrightness());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSmartLight_SetBrightness_TooLow_ThrowsException() {
        SmartLight light = new SmartLight("Test Light");
        light.setBrightness(-1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSmartLight_SetBrightness_TooHigh_ThrowsException() {
        SmartLight light = new SmartLight("Test Light");
        light.setBrightness(101);
    }

    @Test
    public void testSmartLight_GetDetails_ContainsName() {
        SmartLight light = new SmartLight("Study Light");
        String details = light.getDetails();
        assertNotNull("getDetails() should not return null", details);
        assertFalse("getDetails() should not be empty", details.isEmpty());
        assertTrue("Details should contain device name", details.contains("Study Light"));
    }

    @Test
    public void testSmartColoredLight_DefaultColor_IsWhite() {
        SmartColoredLight light = new SmartColoredLight("Bedroom Light");
        assertEquals("Default color should be White", "White", light.getColor());
    }

    @Test
    public void testSmartColoredLight_SetColor_ValidHex() {
        SmartColoredLight light = new SmartColoredLight("Bedroom Light");
        light.setColor("#FF5733");
        assertEquals("Color should be set to #FF5733", "#FF5733", light.getColor());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSmartColoredLight_SetColor_Null_ThrowsException() {
        SmartColoredLight light = new SmartColoredLight("Bedroom Light");
        light.setColor(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSmartColoredLight_SetColor_Empty_ThrowsException() {
        SmartColoredLight light = new SmartColoredLight("Bedroom Light");
        light.setColor("   ");
    }

    @Test
    public void testSmartColoredLight_InheritsBrightnessFromSmartLight() {
        SmartColoredLight light = new SmartColoredLight("Bedroom Light");
        light.setBrightness(60);
        assertEquals("Colored light should inherit setBrightness from SmartLight", 60, light.getBrightness());
    }

    @Test
    public void testSmartColoredLight_GetDetails_ContainsColor() {
        SmartColoredLight light = new SmartColoredLight("Bedroom Light", "#4287F5");
        assertTrue("Details should contain color value", light.getDetails().contains("#4287F5"));
    }

    @Test
    public void testSmartAC_DefaultTemperature_Is24() {
        SmartAirConditioner ac = new SmartAirConditioner("Living Room AC");
        assertEquals("Default temperature should be 24\u00b0C", 24, ac.getTemperature());
    }

    @Test
    public void testSmartAC_SetTemperature_ValidValue() {
        SmartAirConditioner ac = new SmartAirConditioner("Living Room AC");
        ac.setTemperature(22);
        assertEquals("Temperature should be 22\u00b0C", 22, ac.getTemperature());
    }

    @Test
    public void testSmartAC_SetTemperature_MinBoundary_IsValid() {
        SmartAirConditioner ac = new SmartAirConditioner("Living Room AC");
        ac.setTemperature(16);
        assertEquals("Min temperature of 16\u00b0C should be accepted", 16, ac.getTemperature());
    }

    @Test
    public void testSmartAC_SetTemperature_MaxBoundary_IsValid() {
        SmartAirConditioner ac = new SmartAirConditioner("Living Room AC");
        ac.setTemperature(30);
        assertEquals("Max temperature of 30\u00b0C should be accepted", 30, ac.getTemperature());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSmartAC_SetTemperature_TooLow_ThrowsException() {
        SmartAirConditioner ac = new SmartAirConditioner("Living Room AC");
        ac.setTemperature(15);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSmartAC_SetTemperature_TooHigh_ThrowsException() {
        SmartAirConditioner ac = new SmartAirConditioner("Living Room AC");
        ac.setTemperature(31);
    }

    @Test
    public void testSmartAC_GetDetails_IsNotEmpty() {
        SmartAirConditioner ac = new SmartAirConditioner("Study AC");
        String details = ac.getDetails();
        assertNotNull("getDetails() should not be null", details);
        assertFalse("getDetails() should not be empty", details.isEmpty());
        assertTrue("Details should contain device name", details.contains("Study AC"));
    }

    @Test
    public void testSmartCooler_DefaultFanSpeed_IsThree() {
        SmartCooler cooler = new SmartCooler("Kitchen Cooler");
        assertEquals("Default fan speed should be 3", 3, cooler.getFanSpeed());
    }

    @Test
    public void testSmartCooler_SetFanSpeed_ValidValue() {
        SmartCooler cooler = new SmartCooler("Kitchen Cooler");
        cooler.setFanSpeed(5);
        assertEquals("Fan speed should be 5", 5, cooler.getFanSpeed());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSmartCooler_SetFanSpeed_TooLow_ThrowsException() {
        SmartCooler cooler = new SmartCooler("Kitchen Cooler");
        cooler.setFanSpeed(0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSmartCooler_SetFanSpeed_TooHigh_ThrowsException() {
        SmartCooler cooler = new SmartCooler("Kitchen Cooler");
        cooler.setFanSpeed(6);
    }

    @Test
    public void testSmartCooler_GetDetails_ContainsFanSpeed() {
        SmartCooler cooler = new SmartCooler("Kitchen Cooler");
        cooler.setFanSpeed(4);
        assertTrue("Details should mention fan speed", cooler.getDetails().contains("4"));
    }

    @Test
    public void testRoom_GetName_ReturnsCorrectName() {
        Room room = new Room("Living Room");
        assertEquals("Room name should be Living Room", "Living Room", room.getName());
    }

    @Test
    public void testRoom_AddDevice_IncreasesCount() {
        Room room = new Room("Study");
        assertEquals("Empty room should have 0 devices", 0, room.getDevices().size());
        room.addDevice(new SmartLight("Study Light"));
        assertEquals("Room should have 1 device after addDevice()", 1, room.getDevices().size());
    }

    @Test
    public void testRoom_AddMultipleDevices_CountIsCorrect() {
        Room room = new Room("Living Room");
        room.addDevice(new SmartLight("Light"));
        room.addDevice(new SmartAirConditioner("AC"));
        room.addDevice(new SmartCooler("Cooler"));
        assertEquals("Room should have 3 devices", 3, room.getDevices().size());
    }

    @Test
    public void testRoom_GetDevices_ContainsAddedDevice() {
        Room room = new Room("Bedroom");
        SmartLight light = new SmartLight("Bedroom Light");
        room.addDevice(light);
        assertTrue("Devices list should contain the added device", room.getDevices().contains(light));
    }

    @Test
    public void testInternetConnection_DefaultState_IsDisconnected() {
        InternetConnection conn = new InternetConnection();
        assertFalse("New connection should be disconnected by default", conn.isConnected());
    }

    @Test
    public void testInternetConnection_Connect_SetsConnected() {
        InternetConnection conn = new InternetConnection();
        conn.connect();
        assertTrue("Connection should be connected after connect()", conn.isConnected());
    }

    @Test
    public void testInternetConnection_Disconnect_SetsDisconnected() {
        InternetConnection conn = new InternetConnection(true);
        conn.disconnect();
        assertFalse("Connection should be disconnected after disconnect()", conn.isConnected());
    }

}
