package software.bytepushers.bpweb.ghl.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
// @JsonInclude(NON_NULL)
public class GoHighLevelCreateContactResponseBody {
    private GoHighLevelContactResponseBody contact;
    private String traceId;
}
