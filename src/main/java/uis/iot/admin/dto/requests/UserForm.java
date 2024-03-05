package uis.iot.admin.dto.requests;


import jakarta.annotation.Nonnull;
import lombok.Data;
import lombok.NoArgsConstructor;
import uis.iot.admin.models.User;

@Data
@NoArgsConstructor
public class UserForm {

    @Nonnull
    private String userName;

    @Nonnull
    private int userPin;

    public void setEntity(User user){
        user.setUserName(userName);
        user.setUserPin(userPin);
    }

    public User getEntity(){
        User user = new User();
        setEntity(user);
        return user;
    }    
}
