package tn.esprit.examen.nomPrenomClasseExamen.services;

import tn.esprit.examen.nomPrenomClasseExamen.entities.*;

import java.util.List;
import java.util.Optional;

public interface IServices {

    // === USER ===
    User add(User user);
    List<User> getAllUsers();
    Optional<User> getUserById(Long id);
    void deleteUser(Long id);

    // === HEALTH PROFILE ===
    HealthProfile saveHealthProfile(HealthProfile profile);
    Optional<HealthProfile> getHealthProfileByUserId(Long userId);
    void deleteHealthProfile(Long id);

    // === ACTIVITY ===
    Activity saveActivity(Activity activity);
    List<Activity> getActivitiesByUser(Long userId);
    void deleteActivity(Long id);

    // === MEAL PLAN ===
    MealPlan createMealPlan(MealPlan plan, Long coachId);


    List<MealPlan> getMealPlansByCoach(Long coachId);
    void deleteMealPlan(Long id);

    // === WORKOUT PLAN ===
    WorkoutPlan createWorkoutPlan(WorkoutPlan plan, Long coachId);
    List<WorkoutPlan> getWorkoutPlansByCoach(Long coachId);
    void deleteWorkoutPlan(Long id);



    // === (Optional) For test/demo purpose ===
    void test();
}
