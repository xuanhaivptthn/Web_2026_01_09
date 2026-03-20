/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Test;

import Model.XeMay;
import Model.XeMayDAO;
import java.util.List;

/**
 *
 * @author gmtfarcb
 */
public class Test {
    public static void main(String[] args) {
        XeMayDAO db = new XeMayDAO();
        XeMay item = db.getById("X001");
        List<XeMay> list = db.getByName("Vision");
        for (XeMay i : list) {
            System.out.println(item.getBKSXe());
        }
//        System.out.println(item.getTenXe());
    }
}
