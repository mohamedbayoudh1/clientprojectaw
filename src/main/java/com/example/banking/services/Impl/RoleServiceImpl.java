package com.example.banking.services.Impl;

import com.example.banking.entities.Roleentitie;
import com.example.banking.entities.Privilege;
import com.example.banking.repository.RoleRepository;
import com.example.banking.repository.PrivilegeRepository;
import com.example.banking.services.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoleServiceImpl implements RoleService {
    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PrivilegeRepository privilegeRepository;

    @Override
    public Roleentitie createRole(Roleentitie roleentitie) {
        return roleRepository.save(roleentitie);
    }

    @Override
    public Roleentitie updateRole(Long id, Roleentitie updatedRoleentitie) {
        Roleentitie existingRoleentitie = roleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Role not found."));
        existingRoleentitie.setName(updatedRoleentitie.getName());
        existingRoleentitie.setDescription(updatedRoleentitie.getDescription());
        existingRoleentitie.setPrivileges(updatedRoleentitie.getPrivileges());
        return roleRepository.save(existingRoleentitie);
    }

    @Override
    public void deleteRole(Long id) {
        roleRepository.deleteById(id);
    }

    @Override
    public List<Roleentitie> getAllRoles() {
        return roleRepository.findAll();
    }

    @Override
    public Roleentitie addPrivilegeToRole(Long roleId, Privilege privilege) {
        Roleentitie roleentitie = roleRepository.findById(roleId)
                .orElseThrow(() -> new IllegalArgumentException("Role not found."));
        Privilege existingPrivilege = privilegeRepository.findByName(privilege.getName());
        if (existingPrivilege == null) {
            existingPrivilege = privilegeRepository.save(privilege);
        }
        roleentitie.getPrivileges().add(existingPrivilege);
        return roleRepository.save(roleentitie);
    }


    public List<Privilege> getAllPrivileges() {
        return privilegeRepository.findAll();
    }


    public Roleentitie removePrivilegeFromRole(Long roleId, Long privilegeId) {
        Optional<Roleentitie> roleOptional = roleRepository.findById(roleId);
        Optional<Privilege> privilegeOptional = privilegeRepository.findById(privilegeId);

        if (roleOptional.isPresent() && privilegeOptional.isPresent()) {
            Roleentitie role = roleOptional.get();
            Privilege privilege = privilegeOptional.get();

            role.getPrivileges().remove(privilege);
            return roleRepository.save(role);
        } else {
            throw new RuntimeException("Role or Privilege not found");
        }
    }

    public void updateRolePrivileges(Long roleId, Long privilegeId, boolean hasPrivilege) {
        if (hasPrivilege) {
            removePrivilegeFromRole(roleId, privilegeId);
        } else {
            Privilege privilege = privilegeRepository.findById(privilegeId)
                    .orElseThrow(() -> new IllegalArgumentException("Privilege not found."));
            addPrivilegeToRole(roleId, privilege);
        }
    }

    @Override
    public Optional<Roleentitie> findRoleById(Long id) {
        return Optional.empty();
    }
}
