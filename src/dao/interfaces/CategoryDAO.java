/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao.interfaces;

import java.util.List;
import model.Category;

/**
 *
 * @author Lenovo
 */
public interface CategoryDAO {
    public List<Category> getAll();
    public List<Category> getCategory(String name);
    public boolean insert(Category category);
    public boolean update(Category category);
    public boolean delete(String id);
    
}
