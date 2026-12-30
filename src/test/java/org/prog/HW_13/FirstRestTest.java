package org.prog.HW_13;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.List;

// TODO: add location and login to request
// TODO: validate that street name and number are not null
// TODO: validate that sha256 has 64 symbols

public class FirstRestTest {

    @Test
    public void testRestRequest() {
        RequestSpecification requestSpecification = RestAssured.given();
        requestSpecification.baseUri("https://randomuser.me/");
        requestSpecification.basePath("/api");
        requestSpecification.queryParam("inc", "gender,name,nat,location,login");
        requestSpecification.queryParam("noinfo");
        requestSpecification.queryParam("results", 3);

        Response response = requestSpecification.get();
        Assert.assertEquals(response.statusCode(), 200, "Wrong status code");

        response.prettyPrint();

        List<String> streetNames = response.body().path("results[*].location.street.name");

        List<Integer> streetNumbers = response.body().path("results[*].location.street.number");

        List<String> sha256List = response.body().path("results[*].login.sha256");



        System.out.println(streetNames);
        System.out.println(streetNumbers);
        System.out.println(sha256List);

        Assert.assertNotNull(streetNames,"List of street names is null");
        Assert.assertNotNull(streetNumbers,"List of street numbers is null");
        Assert.assertNotNull(sha256List,"List of sha256 is null");

        Assert.assertEquals(streetNames.size(), 3, "Street names list size is not 3 ");
        Assert.assertEquals(streetNumbers.size(), 3, "Street numbers list size is not 3 ");
        Assert.assertEquals(sha256List.size(), 3, "Sha256 list size is not 3 ");

        for (String streetName: streetNames) {
            Assert.assertNotNull(streetName,"Street name is null");
            Assert.assertFalse(streetName.isBlank(), "Street name is blank");
        }

        for (Integer streetNumber: streetNumbers) {
            Assert.assertNotNull(streetNumber,"Street Number is null");

        }
        for (String sha256: sha256List) {
            Assert.assertNotNull(sha256, "Sha256 is null");
            Assert.assertEquals(sha256.length(), 64, "Sha256 doesn't have 64 symbols");

        }

    }

}
