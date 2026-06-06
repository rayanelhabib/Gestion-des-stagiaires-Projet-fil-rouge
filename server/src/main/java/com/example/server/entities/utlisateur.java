package com.example.server.entities;

import javax.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class utlisateur {
		@Id 
		private String username;
		
		private String password;
		
		@ManyToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "role_id")
		private Role role;
		
		@ManyToOne(fetch = FetchType.LAZY)
		@JoinColumn(name = "organization_id")
		@JsonIgnore
		private Organization organization;

        public utlisateur() {}

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
        public Role getRole() { return role; }
        public void setRole(Role role) { this.role = role; }
        public Organization getOrganization() { return organization; }
        public void setOrganization(Organization organization) { this.organization = organization; }
}
