package com.dronacharya.raman.dgiadminapp.DataClasses

class AnnouncementData {
    lateinit var title:String
    lateinit var description:String
    lateinit var uploadedBy:String
    lateinit var time:String
    lateinit var date:String
    var imageUrl:String = ""
    lateinit var uniqueId:String
    lateinit var lastDate:String

    constructor(
        title: String,
        description: String,
        uploadedBy: String,
        time: String,
        date: String,
        imageUrl: String,
        uniqueId: String,
        lastDate: String
    ) {
        this.title = title
        this.description = description
        this.uploadedBy = uploadedBy
        this.time = time
        this.date = date
        this.imageUrl = imageUrl
        this.uniqueId = uniqueId
        this.lastDate = lastDate
    }

    constructor()


}