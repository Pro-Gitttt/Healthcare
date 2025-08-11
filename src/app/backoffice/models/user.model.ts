import { Role } from './role';
import { HealthProfile } from './health-profile.model';
import { Activity } from './activity.model';
import { MealPlan } from './meal-plan.model';
import { WorkoutPlan } from './workout-plan.model';

export class User {
  id?: number;
  username!: string;
  password?: string;
  role!: Role;
  healthProfile?: HealthProfile;
  activities?: Activity[];
  mealPlans?: MealPlan[];
  workoutPlans?: WorkoutPlan[];
}
