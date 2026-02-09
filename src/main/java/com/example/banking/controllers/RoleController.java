package com.example.banking.controllers;

import com.example.banking.entities.Roleentitie;
import com.example.banking.entities.Privilege;
import com.example.banking.services.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")

@RequestMapping("/roles")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @PostMapping
    public Roleentitie createRole(@RequestBody Roleentitie roleentitie) {
        return roleService.createRole(roleentitie);
    }

    @PutMapping("/{id}")
    public Roleentitie updateRole(@PathVariable Long id, @RequestBody Roleentitie roleentitie) {
        return roleService.updateRole(id, roleentitie);
    }

    @DeleteMapping("/{id}")
    public void deleteRole(@PathVariable Long id) {
        roleService.deleteRole(id);
    }

    @GetMapping
    public List<Roleentitie> getAllRoles() {
        return roleService.getAllRoles();
    }

    @GetMapping("/privileges")
    public List<Privilege>getAllPrivileges(){return roleService.getAllPrivileges();}

    @PostMapping("/{id}/privileges")
    public Roleentitie addPrivilegeToRole(@PathVariable Long id, @RequestBody Privilege privilege) {
        return roleService.addPrivilegeToRole(id, privilege);
    }

    @PostMapping("/{roleId}/privileges/{privilegeId}")
    public ResponseEntity<String> updateRolePrivileges(
            @PathVariable Long roleId,
            @PathVariable Long privilegeId,
            @RequestParam(name = "hasPrivilege", required = true) boolean hasPrivilege // Ensure the parameter is required
    ) {
        try {
            roleService.updateRolePrivileges(roleId, privilegeId, hasPrivilege);
            String message = hasPrivilege
                    ? "Privilege removed successfully from the role."
                    : "Privilege added successfully to the role.";
            return ResponseEntity.ok(message);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("An error occurred: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("An unexpected error occurred.");
        }
    }


    @DeleteMapping("/{roleId}/privileges/{privilegeId}")
    public Roleentitie removePrivilegeFromRole(@PathVariable Long roleId, @PathVariable Long privilegeId) {
        return roleService.removePrivilegeFromRole(roleId, privilegeId);
    }

}
