import { Component, OnInit } from '@angular/core';
import { Organization } from '../models/organization';
import { OrganizationService } from '../services/organization.service';

@Component({
  selector: 'app-organizations',
  templateUrl: './organizations.component.html',
  styleUrls: ['./organizations.component.css']
})
export class OrganizationsComponent implements OnInit {
  organizations: Organization[] = [];
  newOrganization: Organization = { name: '', domain: '' };

  constructor(private organizationService: OrganizationService) { }

  ngOnInit(): void {
    this.loadOrganizations();
  }

  loadOrganizations() {
    this.organizationService.getAll().subscribe(data => {
      this.organizations = data;
    });
  }

  addOrganization() {
    if (this.newOrganization.name) {
      this.organizationService.create(this.newOrganization).subscribe(() => {
        this.loadOrganizations();
        this.newOrganization = { name: '', domain: '' };
      });
    }
  }

  deleteOrganization(id: number | undefined) {
    if (id) {
      this.organizationService.delete(id).subscribe(() => {
        this.loadOrganizations();
      });
    }
  }
}
