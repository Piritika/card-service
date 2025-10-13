package ru.tearose.cardservice.model.dto;

import lombok.Data;
import org.springframework.data.domain.Page;

@Data
public class PaginationInfo {
    private int currentPage;
    private int totalPages;
    private long totalElements;
    private int pageSize;
    private boolean first;
    private boolean last;

    public static PaginationInfo of(Page<?> page) {
        PaginationInfo info = new PaginationInfo();
        info.setCurrentPage(page.getNumber());
        info.setTotalPages(page.getTotalPages());
        info.setTotalElements(page.getTotalElements());
        info.setPageSize(page.getSize());
        info.setFirst(page.isFirst());
        info.setLast(page.isLast());
        return info;
    }
}
