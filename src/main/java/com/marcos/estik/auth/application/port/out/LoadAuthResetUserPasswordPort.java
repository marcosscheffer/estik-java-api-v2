package com.marcos.estik.auth.application.port.out;

import java.util.UUID;

public interface LoadAuthResetUserPasswordPort {
    
    void execute(UUID userId, String newPassword);

}
