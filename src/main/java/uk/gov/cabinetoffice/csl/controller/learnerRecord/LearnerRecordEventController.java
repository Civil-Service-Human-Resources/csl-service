package uk.gov.cabinetoffice.csl.controller.learnerRecord;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uk.gov.cabinetoffice.csl.domain.learnerrecord.record.LearnerRecordEventPagedResponse;
import uk.gov.cabinetoffice.csl.domain.learnerrecord.record.LearnerRecordEventQuery;
import uk.gov.cabinetoffice.csl.service.LearnerRecordService;

@RestController
@RequestMapping("/learner-record-events")
class LearnerRecordEventController {

    private final LearnerRecordService learnerRecordService;

    LearnerRecordEventController(LearnerRecordService learnerRecordService) {
        this.learnerRecordService = learnerRecordService;
    }

    @PostMapping("/query")
    public LearnerRecordEventPagedResponse query(@RequestBody LearnerRecordEventQuery learnerRecordEventQuery,
                                                 @PageableDefault(size = 20, direction = Sort.Direction.ASC) Pageable pageableParams) {
        return learnerRecordService.queryLearnerRecordEvents(learnerRecordEventQuery, pageableParams);
    }
}
