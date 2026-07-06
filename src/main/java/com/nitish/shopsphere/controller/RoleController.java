package com.nitish.shopsphere.controller;


import com.nitish.shopsphere.entity.Role;
import com.nitish.shopsphere.enums.RoleName;
import com.nitish.shopsphere.service.RoleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/roles")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService){
        this.roleService = roleService;
    }

    @PostMapping
    public ResponseEntity<Role> createRole(@RequestBody Role role){
        Role savedRole = roleService.createRole(role);
        return new ResponseEntity<>(savedRole, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Role>> getAllRoles(){
        return ResponseEntity.ok(roleService.getAllRoles());
    }

    @GetMapping("/{roleName}")
    public  ResponseEntity<Role> getRoleByName(@PathVariable RoleName roleName){
        return ResponseEntity.ok(roleService.getRoleByName(roleName));
    }

}
