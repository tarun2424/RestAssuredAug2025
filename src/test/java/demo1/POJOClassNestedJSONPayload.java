package demo1;

/*{
	"governingBody":"BWF",
	"hostingCity": "Tokyo",
	"sponsers":"TotalEnergies",
	"elitePlayers":{
	 "ms": "LIN DAN",
	 "ws": "P V SINDHU"
	}
}*/

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class POJOClassNestedJSONPayload {
	public class ElitePlayers{
		private String ms;
		private String ws;
		
		public String getMs() {
			return ms;
		}
		public void setMs(String ms) {
			this.ms = ms;
		}
		public String getWs() {
			return ws;
		}
		public void setWs(String ws) {
			this.ws = ws;
		}
	}

	private String governingBody;
	private String hostingCity;
	private String sponsers;
	ElitePlayers elitePlayers;
	
	public String getGoverningBody() {
		return governingBody;
	}
	public void setGoverningBody(String governingBody) {
		this.governingBody = governingBody;
	}
	public String getHostingCity() {
		return hostingCity;
	}
	public void setHostingCity(String hostingCity) {
		this.hostingCity = hostingCity;
	}
	public String getSponsers() {
		return sponsers;
	}
	public void setSponsers(String sponsers) {
		this.sponsers = sponsers;
	}
	public ElitePlayers getElitePlayers() {
		return elitePlayers;
	}
	public void setElitePlayers(ElitePlayers elitePlayers) {
		this.elitePlayers = elitePlayers;
	}
	
public class CreateNestedJSONFromPOJOClassses{
	@Test
	public void function() throws JsonProcessingException {
		POJOClassNestedJSONPayload nestedPOJO = new POJOClassNestedJSONPayload();
		nestedPOJO.setGoverningBody("BWF");
		nestedPOJO.setHostingCity("Tokyo");
		nestedPOJO.setSponsers("TotalEnergies");
		ElitePlayers elitePlayer = new ElitePlayers();
		elitePlayer.setMs("LIN DAN");
		elitePlayer.setWs("P V SINDHU");
		nestedPOJO.setElitePlayers(elitePlayer);
		
		//class Object --> String (Nested JSON Payload)
		ObjectMapper objMapper3 = new ObjectMapper();
		String nestedJSONPayload = objMapper3.writerWithDefaultPrettyPrinter().writeValueAsString(nestedPOJO);
		System.out.println(nestedJSONPayload);
		
		//String nested JSON Payload --> Class Object
		POJOClassNestedJSONPayload nestedPOJO2 = objMapper3.readValue(nestedJSONPayload, POJOClassNestedJSONPayload.class);
		System.out.println("Elite Player [WS]: "+ nestedPOJO2.getElitePlayers().getWs());
	}
}

}
