import { Category } from './category';

export interface Resource {
  id?: number;
  name: string;
  photoUrl?: string;
  category?: Category;
  customData: { [key: string]: any };
}
