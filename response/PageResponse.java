package response;

import lombok.*;

import java.util.List;

@Builder
public class PageResponse<T>
{
    private List<T> items;
    private int page;
    private int size;
    private Long totalItems;
    private int totalPages;
    private Boolean isLast;
}
