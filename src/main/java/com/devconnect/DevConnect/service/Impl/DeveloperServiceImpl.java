
package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.developer.*;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Skill;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.SkillRepository;
import com.devconnect.DevConnect.service.DeveloperService;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class DeveloperServiceImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;
    private final SkillRepository skillRepository;

    public DeveloperServiceImpl(
            DeveloperRepository developerRepository,
            SkillRepository skillRepository) {
        this.developerRepository = developerRepository;
        this.skillRepository = skillRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<DeveloperResponseDTO> getAllDevelopers() {
        return developerRepository.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public DeveloperResponseDTO getDeveloperByID(Long developerId) {
        Developer developer = developerRepository.findById(developerId)
                .orElse(null);

        return developer == null ? null : convertToResponseDTO(developer);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DeveloperResponseDTO> getDevelopersBySkill(String skill) {
        return developerRepository.findDevelopersBySkill(skill)
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    @Override
    @Transactional
    public DeveloperResponseDTO addDeveloper(CreateDeveloperRequestDTO requestDTO) {

        if (developerRepository.findByEmailOrPhoneNumber(
                requestDTO.getEmail(),
                requestDTO.getPhoneNumber()).isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Email or phone number already exists");
        }

        Developer developer = new Developer();

        developer.setName(requestDTO.getName());
        developer.setEmail(requestDTO.getEmail());
        developer.setPhoneNumber(requestDTO.getPhoneNumber());
        developer.setBio(requestDTO.getBio());
        developer.setYearsOfExperience(
                requestDTO.getYearsOfExperience().doubleValue());
        developer.setGithubInURL(requestDTO.getGitHubUrl());
        developer.setLinkedInURL(requestDTO.getLinkedInUrl());

        List<Skill> skills = requestDTO.getSkills().stream()
                .filter(name -> name != null && !name.isBlank())
                .map(name -> skillRepository.findByNameIgnoreCase(name.trim())
                        .orElseGet(() -> {
                            Skill skill = new Skill();
                            skill.setName(name.trim());
                            skill.setCategory("GENERAL");
                            return skillRepository.save(skill);
                        }))
                .toList();

        developer.setSkills(skills);

        Developer savedDeveloper = developerRepository.save(developer);

        return convertToResponseDTO(savedDeveloper);
    }

    @Override
    @Transactional
    public DeveloperResponseDTO replaceDeveloper(
            Long developerId,
            UpdateDeveloperRequestDTO requestDTO) {

        Developer existingDeveloper = developerRepository.findById(developerId)
                .orElse(null);

        if (existingDeveloper == null) {
            return null;
        }

        checkDuplicateDetails(
                requestDTO.getEmail(),
                requestDTO.getPhoneNumber(),
                developerId);

        existingDeveloper.setName(requestDTO.getName());
        existingDeveloper.setEmail(requestDTO.getEmail());
        existingDeveloper.setPhoneNumber(requestDTO.getPhoneNumber());
        existingDeveloper.setBio(requestDTO.getBio());
        existingDeveloper.setCity(requestDTO.getCity());
        existingDeveloper.setYearsOfExperience(
                requestDTO.getYearsOfExperience());
        existingDeveloper.setGithubInURL(requestDTO.getGitHubUrl());
        existingDeveloper.setLinkedInURL(requestDTO.getLinkedInUrl());

        return convertToResponseDTO(
                developerRepository.save(existingDeveloper));
    }

    @Override
    @Transactional
    public DeveloperResponseDTO updateDeveloper(
            Long developerId,
            PatchDeveloperRequestDTO requestDTO) {

        Developer existingDeveloper = developerRepository.findById(developerId)
                .orElse(null);

        if (existingDeveloper == null) {
            return null;
        }

        if (requestDTO.getEmail() != null) {
            checkDuplicateDetails(requestDTO.getEmail(), null, developerId);
            existingDeveloper.setEmail(requestDTO.getEmail());
        }

        if (requestDTO.getPhoneNumber() != null) {
            checkDuplicateDetails(null, requestDTO.getPhoneNumber(), developerId);
            existingDeveloper.setPhoneNumber(requestDTO.getPhoneNumber());
        }

        if (requestDTO.getName() != null) {
            existingDeveloper.setName(requestDTO.getName());
        }

        if (requestDTO.getBio() != null) {
            existingDeveloper.setBio(requestDTO.getBio());
        }

        if (requestDTO.getCity() != null) {
            existingDeveloper.setCity(requestDTO.getCity());
        }

        if (requestDTO.getYearsOfExperience() != null) {
            existingDeveloper.setYearsOfExperience(
                    requestDTO.getYearsOfExperience());
        }

        if (requestDTO.getGitHubUrl() != null) {
            existingDeveloper.setGithubInURL(requestDTO.getGitHubUrl());
        }

        if (requestDTO.getLinkedInUrl() != null) {
            existingDeveloper.setLinkedInURL(requestDTO.getLinkedInUrl());
        }

        return convertToResponseDTO(
                developerRepository.save(existingDeveloper));
    }

    private void checkDuplicateDetails(
            String email,
            String phoneNumber,
            Long developerId) {

        if (email != null &&
                developerRepository.existsByEmailAndDeveloperIdNot(
                        email, developerId)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Email already exists");
        }

        if (phoneNumber != null &&
                developerRepository.existsByPhoneNumberAndDeveloperIdNot(
                        phoneNumber, developerId)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Phone number already exists");
        }
    }

    private DeveloperResponseDTO convertToResponseDTO(Developer developer) {

        DeveloperResponseDTO responseDTO = new DeveloperResponseDTO();

        responseDTO.setDeveloperId(developer.getDeveloperId());
        responseDTO.setName(developer.getName());
        responseDTO.setEmail(developer.getEmail());
        responseDTO.setPhoneNumber(developer.getPhoneNumber());
        responseDTO.setBio(developer.getBio());
        responseDTO.setYearsOfExperience(
                developer.getYearsOfExperience());
        responseDTO.setGitHubUrl(developer.getGithubInURL());
        responseDTO.setLinkedInUrl(developer.getLinkedInURL());

        return responseDTO;
    }
}
