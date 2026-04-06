package com.example.demo.security;

import java.util.Set;

import static com.example.demo.security.Permissions.*;

public enum Role {
    VIEWER(Set.of(READ)),
    ANALYST(Set.of(READ,WRITE)),
    ADMIN(Set.of(READ,WRITE,DELETE));

    private final Set<Permissions> permissions;

    Role(Set<Permissions> permissions) {
        this.permissions = permissions;
    }

    public Set<Permissions> getPermissions() {
        return permissions;
    }
}
