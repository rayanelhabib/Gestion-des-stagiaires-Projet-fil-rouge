import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { ResourceService } from '../services/resource.service';
import { CategoryService } from '../services/category.service';
import { Resource } from '../models/resource';
import { Category } from '../models/category';

@Component({
  selector: 'app-editer',
  templateUrl: './editer.component.html',
  styleUrls: ['./editer.component.css'],
})
export class EditerComponent implements OnInit {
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
  curr_id!: number;

  constructor(
    private resourceService: ResourceService,
    private categoryService: CategoryService,
    private router: Router,
    private route: ActivatedRoute
  ) {}

  ngOnInit(): void {
    this.route.params.subscribe((params) => {
      this.curr_id = params['id'];
    });

    this.categoryService.getAll().subscribe((cats) => {
      this.categories = cats;
      this.loadResource();
    });
  }

  loadResource() {
    this.resourceService.getById(this.curr_id).subscribe({
      next: (resource) => {
        this.resource = resource;
        this.categoryId = resource.category ? resource.category.id || null : null;
        this.onCategoryChange(false);
      },
      error: (e) => {
        this.router.navigate(['admin/stagiaire']);
        console.error(e);
      },
    });
  }

  onCategoryChange(resetCustomData: boolean = true) {
    this.selectedCategory = this.categories.find(c => c.id == this.categoryId) || null;
    this.schemaFields = [];
    if (resetCustomData) {
       this.resource.customData = {}; // reset custom data only if changed by user
    }
    
    if (this.selectedCategory && this.selectedCategory.formSchema) {
      try {
        this.schemaFields = JSON.parse(this.selectedCategory.formSchema);
      } catch (e) {
        console.error("Erreur de parsing du schéma JSON", e);
      }
    }
  }

  PutMethodee() {
    if (this.categoryId) {
       this.resource.category = { id: this.categoryId, name: '', description: '' };
    } else {
       delete this.resource.category;
    }

    if(this.resource.id) {
        this.resourceService.update(this.resource.id, this.resource).subscribe(() => {
          this.router.navigate(['admin/stagiaire']);
        });
    }
  }
}
