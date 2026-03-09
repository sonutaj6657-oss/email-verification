import java.lang.annotation.*;
import java.lang.reflect.Field;

// Custom Annotation
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface EmailValidation {
    String message() default "Invalid Email Address";
}
class User {

    @EmailValidation
    String email;

    User(String email) {
        this.email = email;
    }
}
public class EmailValidationDemo {

    public static void validate(Object obj) {

        Field[] fields = obj.getClass().getDeclaredFields();

        for (Field field : fields) {

            if (field.isAnnotationPresent(EmailValidation.class)) {

                try {
                    field.setAccessible(true);
                    String value = (String) field.get(obj);

                    if (value.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                        System.out.println(value + " is a Valid Email");
                    } else {
                        EmailValidation annotation = field.getAnnotation(EmailValidation.class);
                        System.out.println(value + " -> " + annotation.message());
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void main(String[] args) {

        User u1 = new User("sam@gmail.com");
        User u2 = new User("samgmail.com");

        validate(u1);
        validate(u2);
    }
}

    

