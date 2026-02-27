package com.day16;

import org.json.JSONObject;

public class UpdateJson {

	public static <JSONArray> void main(String[] args) {
		
	String jsonPayload ="{\r\n"
			+ "  \"employees\": [\r\n"
			+ "    {\r\n"
			+ "      \"firstName\": \"John\",\r\n"
			+ "      \"lastName\": \"Doe\"\r\n"
			+ "    },\r\n"
			+ "    {\r\n"
			+ "      \"firstName\": \"Anna\",\r\n"
			+ "      \"lastName\": \"Smith\"\r\n"
			+ "    },\r\n"
			+ "    {\r\n"
			+ "      \"firstName\": \"Peter\",\r\n"
			+ "      \"lastName\": \"Jones\"\r\n"
			+ "    }\r\n"
			+ "  ]\r\n"
			+ "}";
	
	JSONObject jsonObject = new JSONObject(jsonPayload);
	

	System.out.println(jsonObject.toString(2));
	System.out.println(jsonObject.getJSONArray("employees"));
	org.json.JSONArray employeeArray = jsonObject.getJSONArray("employees");
	System.out.println("Before :" +employeeArray.toString(2));
			System.out.println("changes "+employeeArray.getJSONObject(1).
					put("lastName", "somasani"));
	System.out.println("After : "+ employeeArray.toString(2));
	
	//uppdated comments

	}

}
