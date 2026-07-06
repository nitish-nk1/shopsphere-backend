package com.nitish.shopsphere.service.impl;

import com.nitish.shopsphere.entity.Role;
import com.nitish.shopsphere.enums.RoleName;
import com.nitish.shopsphere.repository.RoleRepository;
import com.nitish.shopsphere.service.RoleService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {
    private final RoleRepository roleRepository;

    public RoleServiceImpl(RoleRepository roleRepository){
        this.roleRepository=roleRepository;
    }


    @Override
    public Role createRole(Role role) {
        return null;
    }

    @Override
    public List<Role> getAllRoles() {
        return List.of();
    }

    @Override
    public Role getRoleByName(RoleName roleName) {
        return null;
    }
}
