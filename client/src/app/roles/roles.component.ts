import { Component, OnInit } from '@angular/core';
import { Role } from '../models/role';
import { RoleService } from '../services/role.service';
import { Organization } from '../models/organization';
import { OrganizationService } from '../services/organization.service';

@Component({
  selector: 'app-roles',
  templateUrl: './roles.component.html',
  styleUrls: ['./roles.component.css']
})
export class RolesComponent implements OnInit {
  roles: Role[] = [];
  organizations: Organization[] = [];
  newRole: Role = { name: '' };
  selectedOrgId: number | null = null;

  constructor(
    private roleService: RoleService,
    private orgService: OrganizationService
  ) { }

  ngOnInit(): void {
    this.loadOrganizations();
    this.loadRoles();
  }

  loadOrganizations() {
    this.orgService.getAll().subscribe(data => {
      this.organizations = data;
    });
  }

  loadRoles() {
    this.roleService.getAll().subscribe(data => {
      this.roles = data;
    });
  }

  addRole() {
    if (this.newRole.name && this.selectedOrgId) {
      this.newRole.organization = { id: this.selectedOrgId, name: '', domain: '' };
      this.roleService.create(this.newRole).subscribe(() => {
        this.loadRoles();
        this.newRole = { name: '' };
      });
    }
  }

  deleteRole(id: number | undefined) {
    if (id) {
      this.roleService.delete(id).subscribe(() => {
        this.loadRoles();
      });
    }
  }
}
