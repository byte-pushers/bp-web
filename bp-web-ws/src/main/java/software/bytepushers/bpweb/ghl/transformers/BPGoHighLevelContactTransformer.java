package software.bytepushers.bpweb.ghl.transformers;

import software.bytepushers.bpweb.ghl.model.*;
import software.bytepushers.bpweb.model.PersonInfo;
import software.bytepushers.bpweb.model.entity.Address;
import software.bytepushers.bpweb.model.entity.Person;
import software.bytepushers.bpweb.model.entity.Phone;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class BPGoHighLevelContactTransformer {
    private static volatile BPGoHighLevelContactTransformer instance;

    private BPGoHighLevelContactTransformer() {
    }

    public static BPGoHighLevelContactTransformer getInstance() {
        // First check (no locking)
        if (instance == null) {
            synchronized (BPGoHighLevelContactTransformer.class) {
                // Second check (with locking)
                if (instance == null) {
                    instance = new BPGoHighLevelContactTransformer();
                }
            }
        }
        return instance;
    }

    public GoHighLevelContactResponseBody transformCreateContactRequestBody(BPGoHighLevelContactRequestBody bpGoHighLevelContactRequestBody) {
        GoHighLevelContactResponseBody goHighLevelContactResponseBody = new GoHighLevelContactResponseBody();

        if (bpGoHighLevelContactRequestBody != null) {
            Person person = bpGoHighLevelContactRequestBody.getPerson();

            if (person != null) {
                goHighLevelContactResponseBody.setFirstName(person.getFirstName());
                goHighLevelContactResponseBody.setLastName(person.getLastName());
                goHighLevelContactResponseBody.setName(person.getFirstName() + " " + person.getLastName());
                goHighLevelContactResponseBody.setGender(person.getGender());
                goHighLevelContactResponseBody.setEmail(person.getEmail());
                goHighLevelContactResponseBody.setWebsite(person.getWebsite());
                goHighLevelContactResponseBody.setTimezone(person.getTimezone());
                goHighLevelContactResponseBody.setDateOfBirth(person.getDateOfBirth().format(DateTimeFormatter.ofPattern("MM-dd-yyyy")));
                if (person.getPhone() != null) goHighLevelContactResponseBody.setPhone(person.getPhone().getNumber());
                if (person.getAddress() != null) {
                    Address address = person.getAddress();

                    goHighLevelContactResponseBody.setAddress1(String.join("", address.getStreet()));
                    goHighLevelContactResponseBody.setCity(address.getCity());
                    goHighLevelContactResponseBody.setState(address.getState());
                    goHighLevelContactResponseBody.setPostalCode(address.getZip());
                    goHighLevelContactResponseBody.setCountry(address.getCountry());
                }
            }

            GoHighLevelInfo goHighLevelInfo = bpGoHighLevelContactRequestBody.getGoHighLevelInfo();

            if (goHighLevelInfo != null) {
                goHighLevelContactResponseBody.setLocationId(goHighLevelInfo.getLocationId());
                goHighLevelContactResponseBody.setSource(goHighLevelInfo.getSource());
                goHighLevelContactResponseBody.setAssignedTo(goHighLevelInfo.getAssignedTo());
            }

            List<GoHighLevelCustomField> goHighLevelCustomField = bpGoHighLevelContactRequestBody.getCustomFields().stream()
                    .map(customField ->
                            new GoHighLevelCustomField(customField.getId(), customField.getId(), customField.getValue())).collect(Collectors.toList());

            if (!goHighLevelCustomField.isEmpty()) goHighLevelContactResponseBody.setCustomFields(goHighLevelCustomField);

            PersonInfo personInfo = bpGoHighLevelContactRequestBody.getPersonInfo();

            if (personInfo != null) goHighLevelContactResponseBody.setCompanyName(personInfo.getCompanyName());

            goHighLevelContactResponseBody.setTags(bpGoHighLevelContactRequestBody.getTags());
        }

        return goHighLevelContactResponseBody;
    }

    public BPGoHighLevelContactResponseBody transformCreateContactResponseBody(GoHighLevelContactResponseBody goHighLevelContactResponseBody) {
        Person person = new Person();
        GoHighLevelInfo goHighLevelInfo = new GoHighLevelInfo();
        PersonInfo personInfo = new PersonInfo();

        if (goHighLevelContactResponseBody != null) {
            person.setId(goHighLevelContactResponseBody.getId());
            person.setFirstName(goHighLevelContactResponseBody.getFirstName());
            person.setLastName(goHighLevelContactResponseBody.getLastName());
            person.setGender(goHighLevelContactResponseBody.getGender());
            person.setEmail(goHighLevelContactResponseBody.getEmail());
            person.setWebsite(goHighLevelContactResponseBody.getWebsite());
            person.setTimezone(goHighLevelContactResponseBody.getTimezone());

            if (goHighLevelContactResponseBody.getDateOfBirth() != null) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
                LocalDate localDate = LocalDate.parse(goHighLevelContactResponseBody.getDateOfBirth(), formatter);
                person.setDateOfBirth(localDate);
            }

            if (goHighLevelContactResponseBody.getPhone() != null) {
                Phone phone = new Phone();
                phone.setNumber(goHighLevelContactResponseBody.getPhone());
                person.setPhone(phone);
            }

            Address address = person.getAddress();
            if (address != null) {
                if (goHighLevelContactResponseBody.getAddress1() != null)
                    address.setStreet(Arrays.asList(goHighLevelContactResponseBody.getAddress1().split("")));

                address.setCity(goHighLevelContactResponseBody.getCity());
                address.setState(goHighLevelContactResponseBody.getState());
                address.setZip(goHighLevelContactResponseBody.getPostalCode());
                address.setCountry(goHighLevelContactResponseBody.getCountry());
            }

            goHighLevelContactResponseBody.setLocationId(goHighLevelInfo.getLocationId());
            goHighLevelContactResponseBody.setSource(goHighLevelInfo.getSource());
            goHighLevelContactResponseBody.setAssignedTo(goHighLevelInfo.getAssignedTo());

            personInfo.setCompanyName(goHighLevelContactResponseBody.getCompanyName());
        }

        BPGoHighLevelContactResponseBody responseBody = new BPGoHighLevelContactResponseBody();
        responseBody.setPersonInfo(personInfo);
        responseBody.setGoHighLevelInfo(goHighLevelInfo);
        responseBody.setPerson(person);

        return responseBody;
    }
}
