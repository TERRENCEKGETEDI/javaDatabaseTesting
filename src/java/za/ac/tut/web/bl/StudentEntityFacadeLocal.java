/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package za.ac.tut.web.bl;

import java.util.List;
import javax.ejb.Local;
import za.ac.tut.entity.StudentEntity;

/**
 *
 * @author terre
 */
@Local
public interface StudentEntityFacadeLocal {

    void create(StudentEntity studentEntity);

    void edit(StudentEntity studentEntity);

    void remove(StudentEntity studentEntity);

    StudentEntity find(Object id);

    List<StudentEntity> findAll();

    List<StudentEntity> findRange(int[] range);

    int count();
    
}
