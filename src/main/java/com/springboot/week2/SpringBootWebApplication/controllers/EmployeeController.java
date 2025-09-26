package com.springboot.week2.SpringBootWebApplication.controllers;

import com.springboot.week2.SpringBootWebApplication.dto.EmployeeDTO;
import com.springboot.week2.SpringBootWebApplication.exceptions.ResourceNotFoundException;
import com.springboot.week2.SpringBootWebApplication.services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

@RestController
@RequestMapping(path="/employees")
public class EmployeeController {
    private final EmployeeService employeeService;
   public EmployeeController(EmployeeService employeeService){
       this.employeeService=employeeService;
   }

//    @GetMapping(path = "/getSecretMessage")
//    public String getmysecretmessage(){
//        return "Secret message:yw8e8ue8w";
    @GetMapping("/{employeeID}")
    public ResponseEntity<EmployeeDTO> getEmployeebyID(@PathVariable(name="employeeID") Long id){
        Optional<EmployeeDTO> employeeDTO=employeeService.getEmployeebyID(id);
        return employeeDTO
                .map(employeeDTO1 -> ResponseEntity.ok(employeeDTO1))
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: "+id));

    }

    @GetMapping
    public List<EmployeeDTO> getAllEmployees(@RequestParam(required = false) Integer age,
                                                @RequestParam(required=false) String sortBy){
        return employeeService.getAllEmployees();
    }
    @PostMapping
    public EmployeeDTO createEmployee(@RequestBody @Valid EmployeeDTO inputEmployee){

        return employeeService.createEmployee(inputEmployee);
    }
    @PutMapping("/{employeeId}")
    public EmployeeDTO updateEmployeeById(@RequestBody @Valid EmployeeDTO employeeDTO, @PathVariable Long employeeId){
        return employeeService.updateEmployeeById(employeeId,employeeDTO);
    }
    @DeleteMapping(path="/{employeeId}")
    public boolean deleteeEmployeeById(@PathVariable Long employeeId){
       return employeeService.deleteEmployeeById(employeeId);
    }
    @PatchMapping(path="/{employeeId}")
    public EmployeeDTO partialupdate(@RequestBody Map<String,Object> updates,@PathVariable Long employeeId){
       return employeeService.partialupdate(updates,employeeId);
    }

}
