package com.appium.automation.pages;

	import io.restassured.RestAssured;
	import io.restassured.response.Response;

 
public class CallOpenAlAPI {
	    public static String getLocatorFromAI(String failedLocator, String pageSource) {

	        String requestBody = "{\n" +
	                "  \"model\": \"gpt-4.1\",\n" +
	                "  \"messages\": [\n" +
	                "    {\n" +
	                "      \"role\": \"user\",\n" +
	                "      \"content\": \"Locator failed: " + failedLocator + 
	                ". Page source: " + pageSource + 
	                ". Suggest new XPath.\"\n" +
	                "    }\n" +
	                "  ]\n" +
	                "}";

	        Response response = RestAssured.given()
	                .header("Authorization", "Bearer YOUR_API_KEY")
	                .header("Content-Type", "application/json")
	                .body(requestBody)
	                .post("https://api.openai.com/v1/chat/completions");

	        return response.jsonPath()
	                .getString("choices[0].message.content");
	    }
	}
/*
 * public void clickWithHealing(By locator) {
    try {
        driver.findElement(locator).click();
    } catch (Exception e) {

        String pageSource = driver.getPageSource();

        String newLocator = AIHelper.getLocatorFromAI(
            locator.toString(), pageSource
        );

        driver.findElement(By.xpath(newLocator)).click();
    }
}*/
