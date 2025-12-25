package com.dronacharya.raman.dgiadminapp.DataClasses

class AttendanceData {
    lateinit var name:String
    lateinit var rollNo:String
    lateinit var present:String

    constructor()
    constructor(name: String, rollNo: String, present: String) {
        this.name = name
        this.rollNo = rollNo
        this.present = present
    }


}