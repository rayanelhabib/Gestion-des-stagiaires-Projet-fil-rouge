import { Component, OnInit } from '@angular/core';
import { ResourceService } from '../services/resource.service';
import { AuthenticationService } from '../services/authentication.service';
import { Resource } from '../models/resource';

@Component({
  selector: 'app-stagiaires',
  templateUrl: './stagiaires.component.html',
  styleUrls: ['./stagiaires.component.css'],
})
export class StagiairesComponent implements OnInit {
  List: Resource[] = [];
  searchText: any;
  searchSelect: any;

  p: number = 1;
  count: number = 5;

  pageSize = 0;
  parePage = 3;

  constructor(
    private resourceService: ResourceService,
    public authservices: AuthenticationService
  ) {}

  ngOnInit(): void {
    this.Get();
  }

  Get() {
    this.resourceService.getAll().subscribe((result) => {
      this.List = result;
      console.log(result);
    });
  }

  DeleteResource(id: number | undefined) {
    if (id !== undefined) {
      this.resourceService.delete(id).subscribe(() => {
        this.List = this.List.filter((item) => item.id !== id);
        alert('Êtes-vous sûr de vouloir supprimer cette ressource ?');
      });
    }
  }
}
