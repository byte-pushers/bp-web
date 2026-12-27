package software.bytepushers.bpweb.model.entity;

import lombok.Getter;
import lombok.Setter;
import software.bytepushers.bpweb.model.entity.ValidatorModel.CreateRequest;

import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import javax.validation.constraints.NotEmpty;
import java.util.List;

/**
 * The Address entity which would embedded to some other entity.
 */
@Getter
@Setter
@Entity(name = "T_ADDRESS")
public class Address extends AbstractEntity {

    @ElementCollection
    private List<String> street;

    @Column
    private String city;

    @Column
    private String state;

    @Column
    private String zip;

    @Column
    private String country;

    @Column
    private String county;
}
