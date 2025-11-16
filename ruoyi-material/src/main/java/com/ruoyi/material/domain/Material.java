package com.ruoyi.material.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 材料管理对象 tb_material
 * 
 * @author cf
 * @date 2025-11-16
 */
public class Material extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 材料ID */
    private Long id;

    /** 材料号 */
    @Excel(name = "材料号")
    private Long materialCode;

    /** 名称 */
    @Excel(name = "名称")
    private String name;

    /** 材料类型 */
    @Excel(name = "材料类型")
    private String materialType;

    /** 位置 */
    @Excel(name = "位置")
    private String location;

    /** 数据库 */
    @Excel(name = "数据库")
    private String materialDb;

    /** 弹性模量 */
    private Long elasticModulus;

    /** 泊松比 */
    private Long poissonRatio;

    /** 质量密度 */
    private Long density;

    /** 比热 */
    private Long specificHeat;

    /** 热传导率 */
    private Long thermalConductivity;

    /** 阻尼比 */
    private Long dampingRatio;

    /** 所属用户ID */
    private Long userId;

    /** 项目ID */
    private Long projectId;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setMaterialCode(Long materialCode) 
    {
        this.materialCode = materialCode;
    }

    public Long getMaterialCode() 
    {
        return materialCode;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }

    public void setMaterialType(String materialType) 
    {
        this.materialType = materialType;
    }

    public String getMaterialType() 
    {
        return materialType;
    }

    public void setLocation(String location) 
    {
        this.location = location;
    }

    public String getLocation() 
    {
        return location;
    }

    public void setMaterialDb(String materialDb) 
    {
        this.materialDb = materialDb;
    }

    public String getMaterialDb() 
    {
        return materialDb;
    }

    public void setElasticModulus(Long elasticModulus) 
    {
        this.elasticModulus = elasticModulus;
    }

    public Long getElasticModulus() 
    {
        return elasticModulus;
    }

    public void setPoissonRatio(Long poissonRatio) 
    {
        this.poissonRatio = poissonRatio;
    }

    public Long getPoissonRatio() 
    {
        return poissonRatio;
    }

    public void setDensity(Long density) 
    {
        this.density = density;
    }

    public Long getDensity() 
    {
        return density;
    }

    public void setSpecificHeat(Long specificHeat) 
    {
        this.specificHeat = specificHeat;
    }

    public Long getSpecificHeat() 
    {
        return specificHeat;
    }

    public void setThermalConductivity(Long thermalConductivity) 
    {
        this.thermalConductivity = thermalConductivity;
    }

    public Long getThermalConductivity() 
    {
        return thermalConductivity;
    }

    public void setDampingRatio(Long dampingRatio) 
    {
        this.dampingRatio = dampingRatio;
    }

    public Long getDampingRatio() 
    {
        return dampingRatio;
    }

    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }

    public void setProjectId(Long projectId) 
    {
        this.projectId = projectId;
    }

    public Long getProjectId() 
    {
        return projectId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("materialCode", getMaterialCode())
            .append("name", getName())
            .append("materialType", getMaterialType())
            .append("location", getLocation())
            .append("materialDb", getMaterialDb())
            .append("elasticModulus", getElasticModulus())
            .append("poissonRatio", getPoissonRatio())
            .append("density", getDensity())
            .append("specificHeat", getSpecificHeat())
            .append("thermalConductivity", getThermalConductivity())
            .append("dampingRatio", getDampingRatio())
            .append("userId", getUserId())
            .append("projectId", getProjectId())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
