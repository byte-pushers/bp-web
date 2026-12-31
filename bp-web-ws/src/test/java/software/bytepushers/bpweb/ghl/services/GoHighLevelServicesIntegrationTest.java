package software.bytepushers.bpweb.ghl.services;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.assertEquals;

/*
@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = { ApplicationConfiguration.class })
@WebAppConfiguration(value = "")*/
@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT

)
@AutoConfigureWebTestClient
public class GoHighLevelServicesIntegrationTest {
    @LocalServerPort
    private int port;

    @Autowired
    WebTestClient webTestClient;

    AtomicReference<String> contactIdRef = new AtomicReference<>();

    public String generateNewContactTestData(String guid) {
        String newContactTestDate = """
            {
                "person": {
                    "firstName": "Jack",
                    "lastName": "Reacher",
                    "email": "tonte.pouncil+bp-contact-test-[DATE]-jack.reacher@gmail.com",
                    "gender": "male",
                    "website": null,
                    "timezone": null,
                    "dateOfBirth": "1970-02-28",
                    "phone": {
                        "number": "+[PHONE]",
                        "type": null
                    },
                    "address": {
                        "street": ["123 GreyFriar St", "Apt A"],
                        "city": "Dallas",
                        "state": "TX",
                        "zip": "75238",
                        "country": "US",
                        "county": "Dallas"
                    }
                },
                "goHighLevelInfo": {
                    "locationId": "Ua0wWjHlOay64q6sxvyC",
                    "source": null,
                    "assignedTo": null
                },
                "personInfo": {
                    "companyName": "Abc Inc."
                },
                "customFields": [
                    {
                        "id": "PhVcsvpGnnXmXfOKQAw2",
                        "key": "contact.email_optin",
                        "field_value": "true"
                    },
                    {
                        "id": "yaEk5eQ7gfZekbddIHhC",
                        "key": "contact.email_double_optin",
                        "field_value": "false"
                    }
                ],
                "tags": ["bp | newsletters subscribed"]
            }
        """;

        newContactTestDate = newContactTestDate.replace("[DATE]", this.getTodaysDate());
        newContactTestDate = newContactTestDate.replace("[PHONE]", this.generatePhoneNumber());
        //newContactTestDate = newContactTestDate.replace("[GUID]", this.generateGUI());

        return newContactTestDate;
    }

    private String generatePhoneNumber() {
        return Long.toString(ThreadLocalRandom.current().nextLong(10_000_000_000L, 100_000_000_000L));
    }

    private String generateGUI() {
        UUID uuid = UUID.randomUUID();

        return uuid.toString();
    }

    private String getTodaysDate() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmmssSSS");
        return LocalDateTime.now().format(formatter/*DateTimeFormatter.ISO_LOCAL_DATE_TIME*/);
    }

    @AfterEach
    void tearDownEach() {
        // Runs after EVERY @Test method in this class
        String contactId = contactIdRef.get();

        if (contactId != null) {
            /*webTestClient.delete()
                    .uri("/api/ghl/contacts/{contactId}", contactId)
                    .exchange()
                    .expectStatus().isNoContent() // or .isOk()
                    .expectBody().isEmpty();*/
        }
    }

    @Test
    public void givenUserDoesNotExists_whenNewUserIsCreated_then201IsReceived() {
        assertEquals(8080, port);

        String requestPayload = this.generateNewContactTestData(generateGUI());
        webTestClient.post()
                .uri("/api/ghl/contacts")
                .accept(MediaType.APPLICATION_JSON)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(requestPayload)
                .exchange()
                .expectStatus().isCreated()
                /*.expectHeader().exists("Location")*/
                .expectBody()
                .jsonPath("$.person.id").isNotEmpty()
                .jsonPath("$.person.id").value(id -> contactIdRef.set(id.toString()));


    }
}
