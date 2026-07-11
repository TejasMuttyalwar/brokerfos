package com.brokerfos.auth.security;

import com.brokerfos.auth.entity.User;

public interface CurrentUserProvider {

    User getCurrentUser();
}