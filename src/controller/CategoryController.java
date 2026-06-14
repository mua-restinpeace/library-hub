/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.impl.CategoryDAOImpl;
import java.util.List;
import model.Category;

/**
 *
 * @author Lenovo
 */
public class CategoryController {
    
    CategoryDAOImpl categoryImpl;
    
    public CategoryController(){
        categoryImpl = new CategoryDAOImpl();
    }
    
    public List<Category> getAll(){
        return categoryImpl.getAll();
    }
    public List<Category> getCategory(String name){
        return categoryImpl.getCategory(name);
    }
    
    public boolean insert(Category category){
        return categoryImpl.insert(category);
    }
    
    public boolean update(Category category){
        return categoryImpl.update(category);
    }
    
    public boolean delete(String id){
        return categoryImpl.delete(id);
    }
}
