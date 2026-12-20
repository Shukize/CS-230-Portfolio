package com.gamingroom.gameauth.auth;

import io.dropwizard.auth.Authorizer;

public class GameAuthorizer implements Authorizer<GameUser> 
{
    @Override
    public boolean authorize(GameUser user, String role) {
    	
        // the user is only authorized if they have roles and one of
        // those roles matches the role required by the endpoint
        return user.getRoles() != null && user.getRoles().contains(role);
    }
}