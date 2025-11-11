package com.ruoyi.project.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 项目管理对象 tb_project
 * 
 * @author cf
 * @date 2025-11-11
 */
public class Project extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 项目ID */
    private Long id;

    /** 桥梁名称 */
    @Excel(name = "桥梁名称")
    private String bridgeName;

    /** 软件版本 */
    @Excel(name = "软件版本")
    private String softwareVersion;

    /** 起点标号 */
    private String startMark;

    /** 终点标号 */
    private String endMark;

    /** 桥梁位置 */
    private String bridgeLocation;

    /** 项目名称 */
    @Excel(name = "项目名称")
    private String projectName;

    /** 设计日期 */
    private String designDate;

    /** 设计人员 */
    private String designer;

    /** 审核 */
    private String reviewer;

    /** 设计单位 */
    @Excel(name = "设计单位")
    private String designUnit;

    /** 施工单位 */
    @Excel(name = "施工单位")
    private String constructionUnit;

    /** 所属用户ID */
    private Long userId;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setBridgeName(String bridgeName) 
    {
        this.bridgeName = bridgeName;
    }

    public String getBridgeName() 
    {
        return bridgeName;
    }

    public void setSoftwareVersion(String softwareVersion) 
    {
        this.softwareVersion = softwareVersion;
    }

    public String getSoftwareVersion() 
    {
        return softwareVersion;
    }

    public void setStartMark(String startMark) 
    {
        this.startMark = startMark;
    }

    public String getStartMark() 
    {
        return startMark;
    }

    public void setEndMark(String endMark) 
    {
        this.endMark = endMark;
    }

    public String getEndMark() 
    {
        return endMark;
    }

    public void setBridgeLocation(String bridgeLocation) 
    {
        this.bridgeLocation = bridgeLocation;
    }

    public String getBridgeLocation() 
    {
        return bridgeLocation;
    }

    public void setProjectName(String projectName) 
    {
        this.projectName = projectName;
    }

    public String getProjectName() 
    {
        return projectName;
    }

    public void setDesignDate(String designDate) 
    {
        this.designDate = designDate;
    }

    public String getDesignDate() 
    {
        return designDate;
    }

    public void setDesigner(String designer) 
    {
        this.designer = designer;
    }

    public String getDesigner() 
    {
        return designer;
    }

    public void setReviewer(String reviewer) 
    {
        this.reviewer = reviewer;
    }

    public String getReviewer() 
    {
        return reviewer;
    }

    public void setDesignUnit(String designUnit) 
    {
        this.designUnit = designUnit;
    }

    public String getDesignUnit() 
    {
        return designUnit;
    }

    public void setConstructionUnit(String constructionUnit) 
    {
        this.constructionUnit = constructionUnit;
    }

    public String getConstructionUnit() 
    {
        return constructionUnit;
    }

    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("bridgeName", getBridgeName())
            .append("softwareVersion", getSoftwareVersion())
            .append("startMark", getStartMark())
            .append("endMark", getEndMark())
            .append("bridgeLocation", getBridgeLocation())
            .append("projectName", getProjectName())
            .append("designDate", getDesignDate())
            .append("designer", getDesigner())
            .append("reviewer", getReviewer())
            .append("designUnit", getDesignUnit())
            .append("constructionUnit", getConstructionUnit())
            .append("remark", getRemark())
            .append("userId", getUserId())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
