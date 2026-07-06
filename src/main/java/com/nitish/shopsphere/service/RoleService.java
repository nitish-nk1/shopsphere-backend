package com.nitish.shopsphere.service;

import com.nitish.shopsphere.entity.Role;
import com.nitish.shopsphere.enums.RoleName;

import java.util.List;

public interface RoleService {
    Role createRole(Role role);
    List<Role> getAllRoles();
    Role getRoleByName(RoleName roleName);
}
