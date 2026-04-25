package lms;

import java.util.ArrayList;

public class Member extends LibraryEntity {

    private String            email;
    private ArrayList<String> borrowedBookIds;
    private boolean           hasOverdue;
    private int               borrowLimit;
    private boolean           isTrusted;

    private static final int DEFAULT_BORROW_LIMIT  = 3;
    private static final int EXTENDED_BORROW_LIMIT = 5;

    public Member(String id, String name, String email) {
        super(id, name);
        this.email           = email;
        this.borrowedBookIds = new ArrayList<>();
        this.hasOverdue      = false;
        this.borrowLimit     = DEFAULT_BORROW_LIMIT;
        this.isTrusted       = false;
    }

    public String            getEmail()           { return email; }
    public ArrayList<String> getBorrowedBookIds() { return borrowedBookIds; }
    public boolean           hasOverdue()         { return hasOverdue; }
    public int               getBorrowLimit()     { return borrowLimit; }
    public boolean           isTrusted()          { return isTrusted; }

    public void setEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be empty.");
        }
        this.email = email.trim();
    }

    public void setHasOverdue(boolean hasOverdue) { this.hasOverdue = hasOverdue; }
    public void setBorrowLimit(int limit)         { this.borrowLimit = limit; }
    public void setTrusted(boolean trusted)       { this.isTrusted = trusted; }

    public boolean borrowBook(String bookId) {
        if (borrowedBookIds.size() >= borrowLimit) {
            return false;
        }
        if (!borrowedBookIds.contains(bookId)) {
            borrowedBookIds.add(bookId);
        }
        return true;
    }

    public void returnBook(String bookId) {
        borrowedBookIds.remove(bookId);
    }

    public void applyReward() {
        this.borrowLimit = EXTENDED_BORROW_LIMIT;
        this.isTrusted   = true;
    }

    public void applyPenalty() {
        this.hasOverdue  = true;
        this.borrowLimit = DEFAULT_BORROW_LIMIT;
        this.isTrusted   = false;
    }

    @Override
    public String getInfo() {
        String borrowed = borrowedBookIds.isEmpty()
            ? "None"
            : String.join(", ", borrowedBookIds);

        String status = hasOverdue
            ? "OVERDUE (Penalty)"
            : (isTrusted ? "Trusted Member" : "Good Standing");

        return String.format(
            "  [MEMBER] ID: %-6s | Name: %-22s | Email: %-30s | Borrowed: %-14s | Limit: %d | Status: %s",
            getId(), getName(), email, borrowed, borrowLimit, status
        );
    }

    public String toCsv() {
        return String.join(",",
            getId(), getName(), email,
            String.join(";", borrowedBookIds),
            String.valueOf(hasOverdue),
            String.valueOf(borrowLimit),
            String.valueOf(isTrusted)
        );
    }

    public static Member fromCsv(String csvLine) {
        String[] parts = csvLine.split(",", -1);
        if (parts.length < 5) {
            throw new IllegalArgumentException("Invalid member CSV: " + csvLine);
        }

        Member member = new Member(parts[0].trim(), parts[1].trim(), parts[2].trim());

        if (!parts[3].trim().isEmpty()) {
            for (String bookId : parts[3].trim().split(";")) {
                if (!bookId.isEmpty()) {
                    member.borrowedBookIds.add(bookId.trim());
                }
            }
        }

        member.hasOverdue = Boolean.parseBoolean(parts[4].trim());

        if (parts.length > 5 && !parts[5].trim().isEmpty()) {
            try { member.borrowLimit = Integer.parseInt(parts[5].trim()); }
            catch (NumberFormatException e) { member.borrowLimit = 3; }
        }

        if (parts.length > 6 && !parts[6].trim().isEmpty()) {
            member.isTrusted = Boolean.parseBoolean(parts[6].trim());
        }

        return member;
    }
}