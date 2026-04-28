package org.example.employeemanagementsystem.Controller;
import jakarta.validation.Valid;
import org.example.employeemanagementsystem.Api.ApiResponse;
import org.example.employeemanagementsystem.Model.EmployeeModel;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    ArrayList<EmployeeModel> empArr = new ArrayList<>();

    @GetMapping("/get")
    public ResponseEntity<?> getAllEmployee() {
        return ResponseEntity.status(200).body(empArr);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addEmployee(@RequestBody @Valid EmployeeModel emp, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getAllErrors().get(0).getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        empArr.add(emp);
        return ResponseEntity.status(200).body(new ApiResponse("Success adding employee"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable String id, @RequestBody @Valid EmployeeModel emp, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getAllErrors().get(0).getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        for (int i = 0; i < empArr.size(); i++) {
            if (empArr.get(i).getId().equals(id)) {
                empArr.set(i, emp);
                return ResponseEntity.status(200).body(new ApiResponse("Employee success updated"));
            }
        } return ResponseEntity.status(400).body(new ApiResponse("Cant find employee"));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable String id) {
        for (int i = 0; i < empArr.size(); i++) {
            if (empArr.get(i).getId().equals(id)) {
                empArr.remove(i);
                return ResponseEntity.status(200).body(new ApiResponse("Success delete employee"));
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("Cant find employee"));
    }

    @GetMapping("/search-position/{position}")
    public ResponseEntity<?> searchByPosition(@PathVariable String position) {
        ArrayList<EmployeeModel> result = new ArrayList<>();

        for (EmployeeModel emp : empArr) {
            if (emp.getPosition().equalsIgnoreCase(position))
                result.add(emp);
        }
        return ResponseEntity.status(200).body(result);
    }

    @GetMapping("/get-by-ages/{min}/{max}")
    public ResponseEntity<?> getByAges(@PathVariable int min, @PathVariable int max) {
        ArrayList<EmployeeModel> employeeAges = new ArrayList<>();
        for (EmployeeModel emp : empArr) {
            if (emp.getAge() >= min && emp.getAge() <= max) employeeAges.add(emp);
        }
        return ResponseEntity.status(200).body(employeeAges);
    }


    @PutMapping("/apply-leave/{id}")
    public ResponseEntity<?> applyAnnual(@PathVariable String id) {
        for (EmployeeModel emp : empArr) {
            if (emp.getId().equals(id)) {
                if (emp.isOnLeave()) return ResponseEntity.status(400).body(new ApiResponse("Already on leave"));
                if (emp.getAnnualLeave() <= 0) return ResponseEntity.status(400).body(new ApiResponse("No annual leave left"));
                emp.setOnLeave(true);
                emp.setAnnualLeave(emp.getAnnualLeave() - 1);
                return ResponseEntity.status(200).body(new ApiResponse("Leave applied successfully"));
            }
        }return ResponseEntity.status(404).body(new ApiResponse("Not found"));
    }

    @GetMapping("/no-leave")
    public ResponseEntity<?> getAllEmployeesWithNoAnnualLeave() {
        ArrayList<EmployeeModel> empNo = new ArrayList<>();
        for (EmployeeModel emp : empArr) {
            if (emp.getAnnualLeave() == 0) empNo.add(emp);
        }
        return ResponseEntity.status(200).body(empNo);
    }
    @PutMapping("/promote/{supId}/{empId}")
    public ResponseEntity<?> promote(@PathVariable String supId, @PathVariable String empId) {

        for (EmployeeModel supervisor : empArr) {
            if (supervisor.getId().equals(supId)) {
                if (!supervisor.getPosition().equalsIgnoreCase("supervisor")) {
                    return ResponseEntity.status(400).body(new ApiResponse("ID found but person is not a supervisor"));
                }
                for (EmployeeModel employee : empArr) {
                    if (employee.getId().equals(empId)) {
                        if (employee.getAge() < 30 || employee.isOnLeave()) {
                            return ResponseEntity.status(400).body(new ApiResponse("Criteria not met Age < 30 or On Leave"));
                        }
                        employee.setPosition("supervisor");
                        return ResponseEntity.status(200).body(new ApiResponse("Employee promoted successfully"));
                    }
                }return ResponseEntity.status(404).body(new ApiResponse("Employee to be promoted not found"));
            }
        }return ResponseEntity.status(400).body(new ApiResponse("Invalid supervisor ID"));
    }

}