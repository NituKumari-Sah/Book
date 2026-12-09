package com.example.Book.Entity;

import java.util.Set;

public enum Role {
    ADMIN(Set.of(Permissions.BOOK_READ,Permissions.BOOK_WRITE,Permissions.BOOK_DELETE)),
    USER(Set.of(Permissions.BOOK_READ));

    private final Set<Permissions> permissions;

    Role(Set<Permissions> permissions) {
        this.permissions = permissions;
    }

    public Set<Permissions> getPermissions() {
        return permissions;
    }
}
