package pgdp.artemis.domain;

public class User {
    private final String login;
    private final String firstName;
    private final String lastName;
    private final String email;
    private final String imageUrl;

    public User(String login, String firstName, String lastName, String email, String imageUrl) {
        this.login = login;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.imageUrl = imageUrl;
    }

    public String getLogin() {
        return login;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    @Override
    public String toString() {
        return login;
    }
}
