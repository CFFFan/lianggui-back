package com.ruoyi.material.service;

import java.util.List;
import com.ruoyi.material.domain.Material;

/**
 * 材料管理Service接口
 * 
 * @author cf
 * @date 2025-11-16
 */
public interface IMaterialService 
{
    /**
     * 查询材料管理
     * 
     * @param id 材料管理主键
     * @return 材料管理
     */
    public Material selectMaterialById(Long id);

    /**
     * 查询材料管理列表
     * 
     * @param material 材料管理
     * @return 材料管理集合
     */
    public List<Material> selectMaterialList(Material material);

    /**
     * 新增材料管理
     * 
     * @param material 材料管理
     * @return 结果
     */
    public int insertMaterial(Material material);

    /**
     * 修改材料管理
     * 
     * @param material 材料管理
     * @return 结果
     */
    public int updateMaterial(Material material);

    /**
     * 批量删除材料管理
     * 
     * @param ids 需要删除的材料管理主键集合
     * @return 结果
     */
    public int deleteMaterialByIds(Long[] ids);

    /**
     * 删除材料管理信息
     * 
     * @param id 材料管理主键
     * @return 结果
     */
    public int deleteMaterialById(Long id);
}
