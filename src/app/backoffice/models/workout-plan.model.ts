import { User } from '../models/user.model';  // note the lowercase 'user.model'


export class WorkoutPlan {
  id?: number;
  title!: string;
  description?: string;
  coach?: User;
}
