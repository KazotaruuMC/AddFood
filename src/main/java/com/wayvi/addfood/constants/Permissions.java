package com.wayvi.addfood.constants;

/**
 * Enum representing the various permissions used in the WFly plugin.
 * Each constant corresponds to a specific permission node for different functionalities in the plugin.
 */
public enum Permissions {


    ADD_FOOD("addfood.give");


    private final String permission;

    Permissions(String permission) {
        this.permission = permission;
    }


    public String getPermission() {
        return permission;
    }
}
