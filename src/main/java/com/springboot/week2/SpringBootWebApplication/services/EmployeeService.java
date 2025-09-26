package com.springboot.week2.SpringBootWebApplication.services;

import com.springboot.week2.SpringBootWebApplication.dto.EmployeeDTO;
import com.springboot.week2.SpringBootWebApplication.entities.EmployeeEntity;
import com.springboot.week2.SpringBootWebApplication.exceptions.ResourceNotFoundException;
import com.springboot.week2.SpringBootWebApplication.repositiries.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final ModelMapper modelMapper;
    public EmployeeService(EmployeeRepository employeeRepository,ModelMapper modelMapper){
        this.employeeRepository=employeeRepository;
        this.modelMapper=modelMapper;
    }
    public Optional<EmployeeDTO> getEmployeebyID(Long id) {
        return employeeRepository.findById(id).map(employeeEntity -> modelMapper.map(employeeEntity,EmployeeDTO.class));
    }

    public List<EmployeeDTO> getAllEmployees() {
        List<EmployeeEntity> employeeEntities=employeeRepository.findAll();
        return employeeEntities
                .stream()
                .map(employeeEntity ->modelMapper.map(employeeEntity,EmployeeDTO.class))
                .collect(Collectors.toList());

    }

    public EmployeeDTO createEmployee(EmployeeDTO inputEmployee) {
        EmployeeEntity toSaveEntity=modelMapper.map(inputEmployee,EmployeeEntity.class);
        EmployeeEntity savedemployeeEntity=employeeRepository.save(toSaveEntity);
        return modelMapper.map(savedemployeeEntity,EmployeeDTO.class);
    }

    public EmployeeDTO updateEmployeeById(Long employeeId,EmployeeDTO employeeDTO) {
      isExistsByEmployeeId(employeeId);
        EmployeeEntity existing = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        modelMapper.map(employeeDTO, existing); // update fields in the existing entity
        EmployeeEntity updated = employeeRepository.save(existing);
        return modelMapper.map(updated, EmployeeDTO.class);

    }
    public void isExistsByEmployeeId(Long employeeId){
        boolean exists=employeeRepository.existsById((employeeId));
        if(!exists) throw new ResourceNotFoundException("Employee not found with id:"+employeeId);
    }

    public boolean deleteEmployeeById(Long employeeId) {
        boolean exists=employeeRepository.existsById((employeeId));
        if(!exists) throw new ResourceNotFoundException("Employee not found with id:"+employeeId);
        employeeRepository.deleteById(employeeId);
        return true;
    }

    public EmployeeDTO partialupdate(Map<String, Object> updates, Long employeeId) {
        isExistsByEmployeeId(employeeId);
        EmployeeEntity employeeEntity=employeeRepository.findById(employeeId).get();
        updates.forEach((field,value)->{
            Field fieldToBeUpdated= ReflectionUtils.findField(EmployeeEntity.class,field);
            assert fieldToBeUpdated != null;
            fieldToBeUpdated.setAccessible(true);
            ReflectionUtils.setField(fieldToBeUpdated,employeeEntity,value);
        });
        return modelMapper.map(employeeRepository.save(employeeEntity),EmployeeDTO.class);


    }
}
