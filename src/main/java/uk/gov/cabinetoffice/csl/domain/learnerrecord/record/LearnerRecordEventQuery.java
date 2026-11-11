package uk.gov.cabinetoffice.csl.domain.learnerrecord.record;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Builder
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LearnerRecordEventQuery {
    List<String> eventTypes;
    Integer eventSource;
    List<String> userIds;
    List<String> resourceIds;
    LocalDateTime before;
    LocalDateTime after;

    @SuppressWarnings("unused")
    public static class LearnerRecordEventQueryBuilder {
        public LearnerRecordEventQueryBuilder userId(String userId) {
            return this.userIds(List.of(userId));
        }
    }
}
