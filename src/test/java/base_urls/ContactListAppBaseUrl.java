package base_urls;

import io.cucumber.java.Before;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import utilities.ConfigReader;

public class ContactListAppBaseUrl {

    public static RequestSpecification spec;

    static {//Static Block bu class yüklendiğinde her şeyden önce sadece bir kez çalışır. Böylelikle spec hiçbir zaman null kalmayacak.
        spec = new RequestSpecBuilder()
                .setBaseUri(ConfigReader.getProperty("base_url"))
                .setContentType(ContentType.JSON)
                .build();
    }


}

