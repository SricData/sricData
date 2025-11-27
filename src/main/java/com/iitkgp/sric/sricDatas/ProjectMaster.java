/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.iitkgp.sric.sricDatas;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import java.io.Serializable;

/**
 *
 * @author DELL
 */
@Entity
@Table(name = "project_master")
@NamedQueries({
    @NamedQuery(name = "ProjectMaster.findAll", query = "SELECT p FROM ProjectMaster p"),
    @NamedQuery(name = "ProjectMaster.findByProjectId", query = "SELECT p FROM ProjectMaster p WHERE p.projectId = :projectId"),
    @NamedQuery(name = "ProjectMaster.findByProjectName", query = "SELECT p FROM ProjectMaster p WHERE p.projectName = :projectName")})
public class ProjectMaster implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "project_id")
    private String projectId;
    @Column(name = "project_name")
    private String projectName;

    public ProjectMaster() {
    }

    public ProjectMaster(String projectId) {
        this.projectId = projectId;
    }

    public String getProjectId() {
        return projectId;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (projectId != null ? projectId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ProjectMaster)) {
            return false;
        }
        ProjectMaster other = (ProjectMaster) object;
        if ((this.projectId == null && other.projectId != null) || (this.projectId != null && !this.projectId.equals(other.projectId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.iitkgp.sric.sricDatas.ProjectMaster[ projectId=" + projectId + " ]";
    }
    
}
