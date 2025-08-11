package creational.builder;

public class User {
    //mendatory fields
    private String firstName;
    private String lastName;
    private String email;
    //optional fields
    private int age;
    private String address;

    private User(UserBuilder user){
        this.firstName=user.firstName;
        this.lastName=user.lastName;
        this.email=user.email;
        this.age=user.age;
        this.address=user.address;
    }

    @Override
    public String toString(){
        return "User: " + firstName + " " + lastName +
                ", Age: " + age +
                ", Email: " + email +
                ", Phone: " + address;
    }

    public static class UserBuilder{
        //mendatory fields
        private String firstName;
        private String lastName;
        private String email;
        //optional fields
        private int age;
        private String address;

        public UserBuilder(String firstName,String lastName,String email){
            this.firstName=firstName;
            this.lastName=lastName;
            this.email=email;
        }

        public UserBuilder setAge(int age){
            this.age=age;
            return this;
        }
        public UserBuilder setAddress(String address){
            this.address=address;
            return this;
        }
        public User build(){
           return new User(this);
        }
    }

}
