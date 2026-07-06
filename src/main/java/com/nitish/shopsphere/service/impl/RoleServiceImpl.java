package com.nitish.shopsphere.service.impl;

import com.nitish.shopsphere.entity.Role;
import com.nitish.shopsphere.enums.RoleName;
import com.nitish.shopsphere.exception.DuplicateResourceException;
import com.nitish.shopsphere.exception.ResourceNotFoundException;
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
        if(roleRepository.existsByRoleName(role.getRoleName())){
            throw new DuplicateResourceException("Role already exists");
        }
        return roleRepository.save(role);
    }

    @Override
    public List<Role> getAllRoles() {
        List<Role> roles = roleRepository.findAll();
        if(roles.isEmpty()){
            throw new ResourceNotFoundException("No role found");
        }
        return roles;

    }

    @Override
    public Role getRoleByName(RoleName roleName) {
        return roleRepository.findByRoleName(roleName)
                .orElseThrow(()->
                        new ResourceNotFoundException("Role Not found"));

    }
}
