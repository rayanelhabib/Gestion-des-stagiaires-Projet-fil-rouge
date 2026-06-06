import { Organization } from './organization';

export interface Role {
  id?: number;
  name: string;
  organization?: Organization;
  permissions?: any[];
}
