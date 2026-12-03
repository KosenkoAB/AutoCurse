package Common;

import org.aeonbits.owner.Config;


//@Config.Sources("classpath:Common/config.properties")
@Config.Sources("file:src/test/java/Common/config.properties")

public interface TestConfig extends Config {

    @Key("base.url")
    String baseUrl();

    @Key("admin.login")
    String adminLogin();

    @Key("admin.password")
    String adminPassword();

    @Key("product.name")
    String productName();

    @Key("product.price")
    String productPrice();

    @Key("timeout")
    int timeOut();

}
