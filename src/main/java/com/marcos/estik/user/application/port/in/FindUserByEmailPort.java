package com.marcos.estik.user.application.port.in;

import com.marcos.estik.user.application.view.UserView;

public interface FindUserByEmailPort {
    
    UserView execute(String email);

}
