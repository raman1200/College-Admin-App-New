package com.dronacharya.raman.dgiadminapp.DataClasses

class StudentData {
    lateinit var uid:String
    lateinit var collegeRollNo:String
    lateinit var universityRollNo:String
    lateinit var name:String
    lateinit var fatherName:String
    lateinit var email:String
    lateinit var password:String

    constructor()

    constructor(
        uid: String,
        collegeRollNo: String,
        universityRollNo: String,
        name: String,
        fatherName: String,
        email: String,
        password: String
    ) {
        this.uid = uid
        this.collegeRollNo = collegeRollNo
        this.universityRollNo = universityRollNo
        this.name = name
        this.fatherName = fatherName
        this.email = email
        this.password = password
    }


}