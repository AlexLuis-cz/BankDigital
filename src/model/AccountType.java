package model;

public enum AccountType {
    INDIVIDUAL_ACCOUNT("Individual", 1),
    LEGAL_ENTITY_ACCOUNT("Legal entity", 2);

    private final String displayName;
    private final int typeNumber;


    AccountType(String displayName, int typeNumber) {
        this.displayName = displayName;
        this.typeNumber = typeNumber;
    }

    public int getTypeNumber() {
        return typeNumber;
    }

    public String getDisplayName() {
        return this.displayName;
    }
}
