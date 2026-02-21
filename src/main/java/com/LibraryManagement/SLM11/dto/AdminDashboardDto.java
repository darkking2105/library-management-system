package com.LibraryManagement.SLM11.dto;

import java.util.List;

public class AdminDashboardDto {
    private long totalBooks;
    private long totalBorrowed;
    private List<BorrowerDetailDto> borrowerDetails;

    public AdminDashboardDto(long totalBooks, long totalBorrowed, List<BorrowerDetailDto> borrowerDetails) {
        this.totalBooks = totalBooks;
        this.totalBorrowed = totalBorrowed;
        this.borrowerDetails = borrowerDetails;
    }

    public long getTotalBooks() { return totalBooks; }
    public long getTotalBorrowed() { return totalBorrowed; }
    public List<BorrowerDetailDto> getBorrowerDetails() { return borrowerDetails; }
}
