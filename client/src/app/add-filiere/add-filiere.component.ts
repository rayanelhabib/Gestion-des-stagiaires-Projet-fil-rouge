import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { CategoryService } from '../services/category.service';
import { Category } from '../models/category';

@Component({
  selector: 'app-add-filiere',
  templateUrl: './add-filiere.component.html',
  styleUrls: ['./add-filiere.component.css'],
})
export class AddFiliereComponent implements OnInit {
  category: Category = {
    name: '',
    description: '',
  };

  constructor(private categoryService: CategoryService, private router: Router) {}

  ngOnInit(): void {}

  PostMethod() {
    this.categoryService.create(this.category).subscribe(() => {
      this.router.navigate(['admin/filieres']);
    });
  }
}
