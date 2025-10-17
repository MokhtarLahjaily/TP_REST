package ma.emsi.lahjaily.tp_rest.service;

import ma.emsi.lahjaily.tp_rest.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class UserService {
    private List<User> userList;

    public UserService(){
        userList = new ArrayList<>();
        User user1= new User(1,"Mohamed","mohamed@gmail.com");
        User user2= new User(2,"Mokhtar","mokhtar@gmail.com");
        User user3= new User(3,"Sanaa","sanaa@gmail.com");
        User user4= new User(4,"Driss","driss@gmail.com");
        userList.addAll(Arrays.asList(user1,user2,user3,user4));
    }
    public User getUser(int id){
        for(User user: userList){
            if(user.getId() == id){
                return user;
            }
        }
        return null;
    }
    public void delete(int id){
        userList.removeIf(user -> user.getId() == id);
    }
    public List<User> getUsers(){
        return userList;
    }
    public String addUser(User user){
        userList.add(user);
        return String.format("l'utilisateur %s a été ajouté avec succès", user.getId());
    }

    public String updateUser(User user, int id){
        for(int i=0; i<userList.size(); i++){
            if(userList.get(i).getId() == id){
                userList.set(i, user);
                return String.format("l'utilisateur %s a été modifié avec succès", user.getId());
            }
        }
        return "Utilisateur non trouvé";
    }

}

