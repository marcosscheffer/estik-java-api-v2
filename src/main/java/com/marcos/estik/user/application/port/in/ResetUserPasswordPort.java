package com.marcos.estik.user.application.port.in;

import java.util.UUID;

public interface ResetUserPasswordPort {
    
    void execute(UUID userId,String password);

}
