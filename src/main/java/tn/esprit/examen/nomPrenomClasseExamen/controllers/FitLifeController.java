package tn.esprit.examen.nomPrenomClasseExamen.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.examen.nomPrenomClasseExamen.entities.*;
import tn.esprit.examen.nomPrenomClasseExamen.services.FitLifeService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class FitLifeController {

    @Autowired
    private FitLifeService service;

    // === USER ===
    @PostMapping("/users")
    public ResponseEntity<User> addUser(@RequestBody User user) {
        return ResponseEntity.ok(service.createUser(user));
    }

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return service.getAllUsers();
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        return service.getUserById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/users/{id}")
    public void deleteUser(@PathVariable Long id) {
        service.deleteUser(id);
    }

    // === HEALTH PROFILE ===
    @PostMapping("/health")
    public ResponseEntity<HealthProfile> addHealthProfile(@RequestBody HealthProfile profile) {
        return ResponseEntity.ok(service.saveHealthProfile(profile));
    }

    @GetMapping("/health/user/{userId}")
    public ResponseEntity<HealthProfile> getHealthProfile(@PathVariable Long userId) {
        return service.getHealthProfileByUserId(userId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/health/{id}")
    public void deleteHealthProfile(@PathVariable Long id) {
        service.deleteHealthProfile(id);
    }

    // === ACTIVITY ===
    @PostMapping("/activities")
    public ResponseEntity<Activity> addActivity(@RequestBody Activity activity) {
        return ResponseEntity.ok(service.saveActivity(activity));
    }

    @GetMapping("/activities/user/{userId}")
    public List<Activity> getUserActivities(@PathVariable Long userId) {
        return service.getActivitiesByUser(userId);
    }

    @DeleteMapping("/activities/{id}")
    public void deleteActivity(@PathVariable Long id) {
        service.deleteActivity(id);
    }

    // === MEAL PLAN ===
    @PostMapping("/mealplans/coach/{coachId}")
    public ResponseEntity<MealPlan> addMealPlan(@PathVariable Long coachId, @RequestBody MealPlan plan) {
        return ResponseEntity.ok(service.createMealPlan(plan, coachId));
    }

    @GetMapping("/mealplans/coach/{coachId}")
    public List<MealPlan> getCoachMealPlans(@PathVariable Long coachId) {
        return service.getMealPlansByCoach(coachId);
    }

    @DeleteMapping("/mealplans/{id}")
    public void deleteMealPlan(@PathVariable Long id) {
        service.deleteMealPlan(id);
    }

    // === WORKOUT PLAN ===
    @PostMapping("/workoutplans/coach/{coachId}")
    public ResponseEntity<WorkoutPlan> addWorkoutPlan(@PathVariable Long coachId, @RequestBody WorkoutPlan plan) {
        return ResponseEntity.ok(service.createWorkoutPlan(plan, coachId));
    }

    @GetMapping("/workoutplans/coach/{coachId}")
    public List<WorkoutPlan> getCoachWorkoutPlans(@PathVariable Long coachId) {
        return service.getWorkoutPlansByCoach(coachId);
    }

    @DeleteMapping("/workoutplans/{id}")
    public void deleteWorkoutPlan(@PathVariable Long id) {
        service.deleteWorkoutPlan(id);
    }


}
