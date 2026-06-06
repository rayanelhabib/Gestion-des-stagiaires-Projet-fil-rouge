import { Component, OnInit } from '@angular/core';
import { CategoryService } from '../services/category.service';
import { AuthenticationService } from '../services/authentication.service';
import { Category } from '../models/category';

@Component({
  selector: 'app-filieres',
  templateUrl: './filieres.component.html',
  styleUrls: ['./filieres.component.css'],
})
export class FilieresComponent implements OnInit {
  List: Category[] = [];
  searchText: any;
  p: number = 1;
  count: number = 5;
  pageSize = 0;
  parePage = 3;

  constructor(
    private categoryService: CategoryService,
    public authservices: AuthenticationService
  ) {}

  ngOnInit(): void {
    this.GetCategory();
  }

  GetCategory() {
    this.categoryService.getAll().subscribe((result) => {
      this.List = result;
    });
  }

  DeleteCategory(id: number | undefined) {
    if (id !== undefined) {
      this.categoryService.delete(id).subscribe(() => {
        this.List = this.List.filter((item) => item.id !== id);
      });
    }
  }
}
