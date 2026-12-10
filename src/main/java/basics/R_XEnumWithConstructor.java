package basics;

/**
 * Enums with state: each constant ({@code IT("Sumit","Manager")}) is constructed with the
 * private enum constructor and carries its own name/role fields exposed via getters. Enum
 * constants are singletons, so this is a clean way to associate fixed data with a value.
 */
public class R_XEnumWithConstructor {

    public static void main(String[] args) {
        Personnel personel= Personnel.IT;
        System.out.println(personel.getName());
        System.out.println(personel.getRole());
    }
}

enum Personnel {

    IT("Sumit","Manager"),
    CS("Amit","Architect");
    String name,role;

    Personnel(String name, String role){
        this.name=name;
        this.role=role;
    }

    public String getName() {
        return name;
    }
    public String getRole() {
        return role;
    }
}
