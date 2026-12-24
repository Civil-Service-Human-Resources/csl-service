package uk.gov.cabinetoffice.csl.controller.admin;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import uk.gov.cabinetoffice.csl.controller.admin.model.AdminCourseOverview;
import uk.gov.cabinetoffice.csl.controller.admin.model.EventOverview;
import uk.gov.cabinetoffice.csl.controller.course.model.CreateCourseDto;
import uk.gov.cabinetoffice.csl.service.admin.CourseManagementService;
import uk.gov.cabinetoffice.csl.service.admin.EventManagementService;

@AllArgsConstructor
@RestController
@RequestMapping("admin/management")
public class AdminManagementController {

    private final EventManagementService eventManagementService;
    private final CourseManagementService courseManagementService;

    @ResponseBody
    @GetMapping(path = "/courses/{courseId}/modules/{moduleId}/events/{eventId}/overview", produces = "application/json")
    public EventOverview getEventOverview(@PathVariable("courseId") String courseId,
                                          @PathVariable("moduleId") String moduleId,
                                          @PathVariable("eventId") String eventId) {
        return eventManagementService.getOverview(courseId, moduleId, eventId);
    }

    @ResponseBody
    @GetMapping("/courses/{courseId}/overview")
    public AdminCourseOverview getAdminCourseOverview(@PathVariable("courseId") String courseId) {
        return courseManagementService.getOverview(courseId);
    }

    @ResponseBody
    @PostMapping("/courses")
    @ResponseStatus(HttpStatus.CREATED)
    public AdminCourseOverview createCourse(@RequestBody @Valid CreateCourseDto model) {
        return courseManagementService.createCourse(model);
    }

}
