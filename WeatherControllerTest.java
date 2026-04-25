package sit707_week5;

import org.junit.Assert;
import org.junit.Test;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class WeatherControllerTest {

	@Test
	public void testStudentIdentity() {
		String studentId = "s224808755"; 
		Assert.assertNotNull("Student ID is null", studentId);
	}

	@Test
	public void testStudentName() {
		String studentName = "Ankush Kumar"; 
		Assert.assertNotNull("Student name is null", studentName);
	}

	// COMMENTED OUT as per task instruction
	/*
	@Test
	public void testTemperatureMin() {
		System.out.println("+++ testTemperatureMin +++");
		
		WeatherController wController = WeatherController.getInstance();
		int nHours = wController.getTotalHours();
		double minTemperature = 1000;
		for (int i=0; i<nHours; i++) {
			double temperatureVal = wController.getTemperatureForHour(i+1); 
			if (minTemperature > temperatureVal) {
				minTemperature = temperatureVal;
			}
		}
		Assert.assertTrue(wController.getTemperatureMinFromCache() == minTemperature);
		wController.close();		
	}
	*/

	// COMMENTED OUT as per task instruction
	/*
	@Test
	public void testTemperatureMax() {
		System.out.println("+++ testTemperatureMax +++");
		
		WeatherController wController = WeatherController.getInstance();
		int nHours = wController.getTotalHours();
		double maxTemperature = -1;
		for (int i=0; i<nHours; i++) {
			double temperatureVal = wController.getTemperatureForHour(i+1); 
			if (maxTemperature < temperatureVal) {
				maxTemperature = temperatureVal;
			}
		}
		Assert.assertTrue(wController.getTemperatureMaxFromCache() == maxTemperature);
		wController.close();
	}
	*/

	// COMMENTED OUT as per task instruction
	/*
	@Test
	public void testTemperatureAverage() {
		System.out.println("+++ testTemperatureAverage +++");
		
		WeatherController wController = WeatherController.getInstance();
		int nHours = wController.getTotalHours();
		double sumTemp = 0;
		for (int i=0; i<nHours; i++) {
			double temperatureVal = wController.getTemperatureForHour(i+1); 
			sumTemp += temperatureVal;
		}
		double averageTemp = sumTemp / nHours;
		Assert.assertTrue(wController.getTemperatureAverageFromCache() == averageTemp);
		wController.close();
	}
	*/
	
	@Test
	public void testTemperaturePersist() {
		System.out.println("+++ testTemperaturePersist +++");
		
		LocalDateTime fixedLocalDateTime = LocalDateTime.of(2024, 5, 10, 14, 30, 0);
		Instant fixedInstant = fixedLocalDateTime.atZone(ZoneId.systemDefault()).toInstant();
		Clock fixedClock = Clock.fixed(fixedInstant, ZoneId.systemDefault());
		
		WeatherController wController = new WeatherController(fixedClock);
		
		int testHour = 10;
		double testTemperature = 19.5;
		String persistTime = wController.persistTemperature(testHour, testTemperature);
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("H:m:s");
		String expectedTime = fixedLocalDateTime.format(formatter);
		
		System.out.println("Persist time: " + persistTime + ", Expected time: " + expectedTime);
		
		Assert.assertEquals("Persisted time should match the clock time", expectedTime, persistTime);
		
		wController.close();
	}
}