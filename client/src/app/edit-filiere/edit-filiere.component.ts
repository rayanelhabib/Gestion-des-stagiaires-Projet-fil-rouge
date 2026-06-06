import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { CategoryService } from '../services/category.service';
import { Category } from '../models/category';

@Component({
  selector: 'app-edit-filiere',
  templateUrl: './edit-filiere.component.html',
  styleUrls: ['./edit-filiere.component.css'],
})
export class EditFiliereComponent implements OnInit {
  category: Category = {
    name: '',
    description: '',
  };
  curr_id!: number;

  constructor(
    private categoryService: CategoryService,
    private router: Router,
    private route: ActivatedRoute
  ) {}

  ngOnInit(): void {
    this.route.params.subscribe((params) => {
      this.curr_id = params['id'];
    });

    this.categoryService.getById(this.curr_id).subscribe({
      next: (category) => {
        this.category = category;
      },
      error: (e) => {
        this.router.navigate(['admin/filieres']);
        console.error(e);
      },
    });
  }

  PutMethod() {
    if (this.category.id) {
      this.categoryService.update(this.category.id, this.category).subscribe(() => {
        this.router.navigate(['admin/filieres']);
      });
    }
  }
}
