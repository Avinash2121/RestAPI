package Resource;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import java.io.*;
import java.util.Properties;

public class Util {
    RequestSpecification ReqSp;
    ResponseSpecification ResSp;
    public RequestSpecification ReqSpec() throws IOException {

        PrintStream log=new PrintStream(new FileOutputStream("logger.txt"));
        ReqSp=new RequestSpecBuilder().setBaseUri(GetGlobalVariable("BaseUri").toString())
                .addQueryParam("key","qaclick123")
                .setContentType(ContentType.JSON)
                .addFilter(RequestLoggingFilter.logRequestTo(log))
                .addFilter(ResponseLoggingFilter.logResponseTo(log)).build();
        return ReqSp;
    }

    public ResponseSpecification ResSpec()
    {
        ResSp=new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
        return ResSp;
    }

    public String GetGlobalVariable(String key) throws IOException {
        Properties p = new Properties();
        FileInputStream fis = new FileInputStream("C:\\Users\\avina\\IdeaProjects\\FinalRestAPI\\src\\main\\java\\Resource\\config.properties");
        p.load(fis);
        return p.getProperty(key);



    }
}
