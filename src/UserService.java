import java.util.*;
public class UserService {
    //we need to count no.of users as well as we need to map details to the respective user;
    //the below line is for map the users based in their names john->{name: john, password: johndoe ,fullname: johnDoe ,contact:3534353635;
    private Map<String,User> userMap = new HashMap<>();
    private User currentUser= null;


    public boolean registerUser(String username,String password,String fullName,String contact){
       if(userMap.containsKey(username)){
           System.out.println("Username already taken, Please choose another one");
           return false;
       }
       User user = new User(username,password,fullName,contact);
       userMap.put(username,user);
       System.out.println("Registration successful");
       return true;
    }

    public boolean loginUser(String username,String password){
        if(!userMap.containsKey(username)){
            System.out.println("Username not found");
            return false;
        }
        User user = userMap.get(username);//it fetches the User object stored against the given username.
        // returns the User object of Naveen (with password, fullname, contact).
        if(!user.getPassword().equals(password)){
            System.out.println("Wrong password");
            return false;
        }
        currentUser = user;
        System.out.println("Welcome : "+currentUser.getFullname());
        return true;
    }

    public void logoutUser(){
        if(currentUser != null){
            System.out.println("Logout successful"+currentUser.getFullname());

        }
        currentUser = null;
    }

    public User getCurrentUser(){
        return currentUser;
    }
    public boolean isLoggedIn(){
        return currentUser != null;
    }
}
