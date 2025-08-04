package tn.esprit.examen.nomPrenomClasseExamen.services;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.examen.nomPrenomClasseExamen.entities.*;
import tn.esprit.examen.nomPrenomClasseExamen.repositories.*;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class FitLifeService {

    @Autowired private UserRepository userRepository;
    @Autowired private HealthProfileRepository healthProfileRepository;
    @Autowired private ActivityRepository activityRepository;
    @Autowired private MealPlanRepository mealPlanRepository;
    @Autowired private WorkoutPlanRepository workoutPlanRepository;


    // === USERS ===
    public User createUser(User user) {
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    // === HEALTH PROFILE ===
    public HealthProfile saveHealthProfile(HealthProfile profile) {
        return healthProfileRepository.save(profile);
    }

    public Optional<HealthProfile> getHealthProfileByUserId(Long userId) {
        return healthProfileRepository.findByUserId(userId);
    }

    public void deleteHealthProfile(Long id) {
        healthProfileRepository.deleteById(id);
    }

    // === ACTIVITY ===
    public Activity saveActivity(Activity activity) {
        return activityRepository.save(activity);
    }

    public List<Activity> getActivitiesByUser(Long userId) {
        return activityRepository.findByUserId(userId);
    }

    public void deleteActivity(Long id) {
        activityRepository.deleteById(id);
    }

    // === MEAL PLAN ===
    public MealPlan saveMealPlan(MealPlan plan) {
        return mealPlanRepository.save(plan);
    }

    public MealPlan createMealPlan(MealPlan plan, Long coachId) {
        Optional<User> coachOpt = userRepository.findById(coachId);
        if (coachOpt.isPresent()) {
            plan.setCoach(coachOpt.get());
            return mealPlanRepository.save(plan);
        }
        throw new RuntimeException("Coach not found with id: " + coachId);
    }

    public List<MealPlan> getMealPlansByCoach(Long coachId) {
        return mealPlanRepository.findByCoachId(coachId);
    }

    public WorkoutPlan createWorkoutPlan(WorkoutPlan plan, Long coachId) {
        Optional<User> coachOpt = userRepository.findById(coachId);
        if (coachOpt.isEmpty()) {
            throw new RuntimeException("User not found with id: " + coachId);
        }

        User user = coachOpt.get();
        if (user.getRole() != Role.ROLE_COACH) {
            throw new RuntimeException("User with id " + coachId + " is not a COACH");
        }

        plan.setCoach(user); // Associe le coach à ce plan
        return workoutPlanRepository.save(plan);
    }

    public void deleteMealPlan(Long id) {
        mealPlanRepository.deleteById(id);
    }

    // === WORKOUT PLAN ===
    public WorkoutPlan saveWorkoutPlan(WorkoutPlan plan) {
        return workoutPlanRepository.save(plan);
    }

    public List<WorkoutPlan> getWorkoutPlansByCoach(Long coachId) {
        return workoutPlanRepository.findByCoachId(coachId);
    }

    public void deleteWorkoutPlan(Long id) {
        workoutPlanRepository.deleteById(id);
    }


}
