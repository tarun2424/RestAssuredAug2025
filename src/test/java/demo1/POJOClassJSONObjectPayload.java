package demo1;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

/*Create a POJO class to generate 
{
	"badmintonBrand":"Yonex",
	"racketName":"Voltric 50 E-tune"
}*/

public class POJOClassJSONObjectPayload {
	private String badmintonBrand;
	private String racketName;
	
	public String getBadmintonBrand() {
		return badmintonBrand;
	}
	public void setBadmintonBrand(String badmintonBrand) {
		this.badmintonBrand = badmintonBrand;
	}
	public String getRacketName() {
		return racketName;
	}
	public void setRacketName(String racketName) {
		this.racketName = racketName;
	}
	
	//using Data Provider
	@DataProvider(name="badminton")
	public Object[][] createTestData(){
		return new Object[][] {
			{"Yonex","Voltric 50 E-tune"},
			{"Victor","Woods 20"}
		};
	}
	
	@Test(dataProvider="badminton")
	public void BadmintonTest(String a, String b) throws JsonProcessingException {
		//create an object of this class
		POJOClassJSONObjectPayload objpojo = new POJOClassJSONObjectPayload();
		
		//set values
		objpojo.setBadmintonBrand(a);
		objpojo.setRacketName(b);
		
		//class object --> String  JSON Object Payload -- Serialization
		ObjectMapper objectMapper = new ObjectMapper();
		String objPojoJSON = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(objpojo);
		System.out.println(objPojoJSON);
		
		//String(JSON Object Payload) --> class Object -- Deserialization
		POJOClassJSONObjectPayload objPojo2 = objectMapper.readValue(objPojoJSON,POJOClassJSONObjectPayload.class);
		System.out.println("BadmintonBrand: "+objPojo2.getBadmintonBrand());
		System.out.println("RacketName: "+objPojo2.getRacketName());
		
	}
}
