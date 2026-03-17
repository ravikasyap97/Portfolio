package com.ravi.portfolio.dao.interfaces;

import com.ravi.portfolio.entity.Role;

public interface RoleDAO {
    public Role findRoleByName(String roleName);
}
