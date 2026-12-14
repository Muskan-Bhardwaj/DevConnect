
package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.dto.project.*;
import java.util.List;

public interface ProjectService {

    ProjectResponseDTO createProject(CreateProjectRequestDTO requestDTO);

    List<ProjectResponseDTO> getAllProjects();

    ProjectResponseDTO getProjectById(Long projectId);

    ProjectResponseDTO updateProject(Long projectId, UpdateProjectRequestDTO requestDTO);

    ProjectResponseDTO patchProject(Long projectId, PatchProjectRequestDTO requestDTO);

    List<ProjectResponseDTO> getProjectsByDeveloperId(Long developerId);
}
