package com.akshay.bookmystay.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.tags.Tag;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAPIConfiguration {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI().addServersItem(new Server().url("http://localhost:8080").description("Development Server")).addServersItem(new Server().url("http://api.hotelbooking.com").description("Production Server"))

                .addTagsItem(new Tag().name("Hotel Management").description("Operations related to hotels")).addTagsItem(new Tag().name("Room Management").description("Operations related to hotel rooms")).addTagsItem(new Tag().name("Booking Management").description("Operations related to bookings"))

                .info(new Info().title("BookMyStay API").version("1.0.0").description("# BookMyStay REST API\n\n" + "A RESTful backend application built using Spring Boot for managing hotels, rooms, and bookings.\n\n" +

                                "## Features\n" + "- Hotel Management\n" + "- Room Management\n" + "- Booking Management\n" + "- Input Validation\n" + "- Global Exception Handling\n" + "- Spring Data JPA with MySQL\n\n" +

                                "## Architecture\n" + "- Controller → Service → Repository → Entity\n" + "- DTO-based API design\n" + "- RESTful architecture\n\n" +

                                "## Available Resources\n" + "| Resource | Endpoints |\n" + "|----------|-----------|\n" + "| Hotels | Create, Retrieve |\n" + "| Rooms | Create, Retrieve |\n" + "| Bookings | Create, Retrieve |\n\n" +

                                "This API is documented using OpenAPI 3 and can be explored through Swagger UI.")

                        .contact(new Contact().name("Akshay Kumar").email("dipdeveloper.connect@gmail.com").url("https://github.com/TheDipDeveloper"))

                        .license(new License().name("Apache License 2.0").url("https://www.apache.org/licenses/LICENSE-2.0.html")));
    }
}