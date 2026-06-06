import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { ResourceService } from '../services/resource.service';
import { CategoryService } from '../services/category.service';
import { Resource } from '../models/resource';
import { Category } from '../models/category';

@Component({
  selector: 'app-add-stagiaire',
  templateUrl: './add-stagiaire.component.html',
  styleUrls: ['./add-stagiaire.component.css'],
})
export class AddStagiaireComponent implements OnInit {
  resource: Resource = {
    name: '',
    photoUrl: '',
    category: { id: 0, name: '', description: '' },
    customData: {}
  };
  
  categories: Category[] = [];
  selectedCategory: Category | null = null;
  schemaFields: any[] = [];
  categoryId: number | null = null;

  constructor(
    private resourceService: ResourceService,
    private categoryService: CategoryService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.categoryService.getAll().subscribe((cats) => {
      this.categories = cats;
    });
  }

  onCategoryChange() {
    this.selectedCategory = this.categories.find(c => c.id == this.categoryId) || null;
    this.schemaFields = [];
    this.resource.customData = {}; // reset custom data
    
    if (this.selectedCategory && this.selectedCategory.formSchema) {
      try {
        this.schemaFields = JSON.parse(this.selectedCategory.formSchema);
      } catch (e) {
        console.error("Erreur de parsing du schéma JSON", e);
      }
    }
  }

  PostResource() {
    if (this.categoryId) {
       this.resource.category = { id: this.categoryId, name: '', description: '' };
    } else {
       delete this.resource.category;
    }

    this.resourceService.create(this.resource).subscribe(() => {
      this.router.navigate(['admin/stagiaire']);
    });
  }
}
