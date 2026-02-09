package com.example.banking.services;

import com.example.banking.entities.Roleentitie;
import com.example.banking.entities.Privilege;

import java.util.List;
import java.util.Optional;

public interface RoleService {
    Roleentitie createRole(Roleentitie roleentitie);

    Roleentitie updateRole(Long id, Roleentitie updatedRoleentitie);

    void deleteRole(Long id);

    List<Roleentitie> getAllRoles();

    Roleentitie addPrivilegeToRole(Long roleId, Privilege privilege);


    List<Privilege> getAllPrivileges();


    Roleentitie removePrivilegeFromRole(Long roleId, Long privilegeId);

    Optional<Roleentitie> findRoleById(Long id);


    void updateRolePrivileges(Long roleId, Long privilegeId, boolean hasPrivilege);
}
