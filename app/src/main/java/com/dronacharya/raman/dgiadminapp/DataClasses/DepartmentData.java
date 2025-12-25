package com.dronacharya.raman.dgiadminapp.DataClasses;


public class DepartmentData {

    private String itemText;
    private boolean isExpandable;

    public DepartmentData(String itemText, boolean isExpandable) {
        this.itemText = itemText;
        this.isExpandable = false;
    }


    public DepartmentData(String itemText) {
        this.itemText = itemText;
    }

    public DepartmentData() {
    }

    public String getItemText() {
        return itemText;
    }


    public boolean isExpandable() {
        return isExpandable;
    }

    public void setExpandable(boolean expandable) {
        isExpandable = expandable;
    }
}