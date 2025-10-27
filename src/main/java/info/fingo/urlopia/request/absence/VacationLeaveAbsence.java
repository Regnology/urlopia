package info.fingo.urlopia.request.absence;

import java.time.LocalDate;

public record VacationLeaveAbsence(
        Long requesterId,
        LocalDate startDate,
        LocalDate endDate
) {
}
