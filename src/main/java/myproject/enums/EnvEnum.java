package myproject.enums;

/**
 * Environments the suite can point at.
 * Each constant also carries a human-readable name, e.g.
 * {@code EnvEnum.QA.getFullName()} returns "Quality Assurance".
 */
public enum EnvEnum {
    QA("Quality Assurance"),
    UAT("User Acceptance Testing");

    // Extra data stored on each enum constant.
    private final String fullName;

    EnvEnum(String fullName) {
        this.fullName = fullName;
    }

    public String getFullName() {
        return this.fullName;
    }
}




