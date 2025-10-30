package com.tnsif.OnlineShopping.services;



import com.tnsif.OnlineShopping.entities.Admin;

import java.util.*;

public class AdminService {
    private final Map<Integer, Admin> admins = new LinkedHashMap<>();

    public boolean createAdmin(Admin admin) {
        if (admins.containsKey(admin.getUserId())) return false;
        admins.put(admin.getUserId(), admin);
        return true;
    }

    public Collection<Admin> listAdmins() {
        return Collections.unmodifiableCollection(admins.values());
    }
}