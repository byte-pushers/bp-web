package software.bytepushers.bpweb.ghl.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class GoHighLevelDnDStatus {
    private String status;
    private String message;
    private String code;
}
