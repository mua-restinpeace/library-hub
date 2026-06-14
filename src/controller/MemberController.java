/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.impl.MemberDAOImpl;
import java.util.List;
import model.Member;

/**
 *
 * @author Lenovo
 */
public class MemberController {
    
    MemberDAOImpl memberImp;
    
    public MemberController() {
        memberImp = new MemberDAOImpl();
    }
    
    public List<Member> getAll() {
        return memberImp.getAll();
    }
    
    public void insert(Member member) {
        memberImp.insert(member);
    }
    
    public void update(Member member) {
        memberImp.update(member);
    }
    
    public void delete(Member member) {
        memberImp.delete(member);
    }
    
    public List<Member> getMember(String keyword) {
        return memberImp.getMember(keyword);
    }
}
