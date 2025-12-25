package com.dronacharya.raman.dgiadminapp.Activities

import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.View
import android.widget.Toast
import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.dronacharya.raman.dgiadminapp.DataClasses.AnnouncementData
import com.dronacharya.raman.dgiadminapp.R
import com.dronacharya.raman.dgiadminapp.databinding.ActivityUpcomingEventsAddBinding
import com.google.android.gms.tasks.OnFailureListener
import com.google.android.gms.tasks.OnSuccessListener
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.storage.FirebaseStorage
import com.google.firebase.storage.StorageReference
import com.google.firebase.storage.UploadTask
import java.io.ByteArrayOutputStream
import java.io.IOException
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Objects

class UpcomingEventsAddActivity : AppCompatActivity() {
    lateinit var binding:ActivityUpcomingEventsAddBinding
    lateinit var progressDialog: ProgressDialog
    lateinit var data: AnnouncementData
    lateinit var auth: FirebaseAuth
    lateinit var database: FirebaseDatabase
    lateinit var storage: FirebaseStorage
    var selectedImageBitmap: Bitmap? = null
    lateinit var downloadedUrl:String
    lateinit var sharedPref:SharedPreferences
    var selectedImageUri: Uri? = null
    lateinit var launchSomeActivity: ActivityResultLauncher<Intent>


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUpcomingEventsAddBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setActionBar()
        init()
        clickListeners()
    }

    private fun setActionBar(){
        setSupportActionBar(binding.toolbar)
        Objects.requireNonNull(supportActionBar)!!.setDisplayHomeAsUpEnabled(true)
        supportActionBar!!.setDisplayShowTitleEnabled(false)
        binding.toolbar.setNavigationIcon(R.drawable.baseline_arrow_back_24)
        binding.toolbar.setNavigationOnClickListener {
            onBackPressed() }
    }
    private fun clickListeners() {
        binding.Continue.setOnClickListener {
            checkValidation()
        }
        binding.openGallery.setOnClickListener {
            imageChooser()
        }
    }

    private fun init() {
        imageSet()
        data = AnnouncementData()
        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()
        storage = FirebaseStorage.getInstance()
        progressDialog = ProgressDialog(this)
        progressDialog.setTitle("Uploading Notice")
        progressDialog.setCancelable(false)

    }

    private fun insertImage() {
        val baos = ByteArrayOutputStream()
        selectedImageBitmap?.compress(Bitmap.CompressFormat.JPEG, 100, baos)
        val finalimg = baos.toByteArray()
        val reference: StorageReference =
            storage.getReference().child("Notice").child(finalimg.toString() + "jpg")
        val uploadTask: UploadTask = reference.putBytes(finalimg)
        uploadTask.addOnFailureListener(OnFailureListener { exception ->
            progressDialog.dismiss()
            Toast.makeText(this@UpcomingEventsAddActivity, exception.message, Toast.LENGTH_SHORT).show()
        }).addOnSuccessListener(OnSuccessListener<Any?> {
            reference.getDownloadUrl().addOnSuccessListener(OnSuccessListener<Uri> { uri ->
                downloadedUrl = uri.toString()
                data.imageUrl=downloadedUrl
                insertData()
            })
        })
    }

    private fun checkValidation() {
        val title: String = binding.noticeTitle.getText().toString()
        val description: String = binding.noticeDescription.getText().toString()
        sharedPref = getSharedPreferences("MyShref", Context.MODE_PRIVATE)
        val uploadedBy = sharedPref.getString("FACULTY_NAME","")!!
        val lastDate = binding.noticeLastDate.text.toString()
        if (title.isEmpty()) {
            binding.noticeTitle.setError("Please Enter the Notice Title")
        } else if (description.isEmpty()) {
            binding.noticeDescription.setError("Please Enter the Notice Description")
        } else if (lastDate.isEmpty()) {
            binding.noticeLastDate.error = "Please Enter the Last Date of Submission"
        }
        else if (selectedImageUri == null) {
            progressDialog.show()
            data.title = title
            data.description = description
            data.uploadedBy = uploadedBy
            data.lastDate = lastDate
            insertData()
        } else {
            progressDialog.show()
            data.title= title
            data.description= description
            data.uploadedBy=uploadedBy
            data.lastDate = lastDate
            insertImage()
        }
    }

    private fun clearData() {
        binding.noticeTitle.text?.clear()
        binding.noticeDescription.text?.clear()

        binding.noticeLastDate.text?.clear()
        binding.cardViewImage.visibility = View.GONE
        binding.noticeTitle.requestFocus()
    }

    private fun imageChooser() {
        val i = Intent()
        i.type = "image/*"
        i.action = Intent.ACTION_GET_CONTENT
        launchSomeActivity.launch(i)
    }

    fun imageSet() {
        launchSomeActivity = registerForActivityResult<Intent, ActivityResult>(
            ActivityResultContracts.StartActivityForResult()
        ) { result: ActivityResult ->
            if (result.resultCode == RESULT_OK) {
                val data = result.data
                // do your operation from here....
                if (data != null && data.data != null) {
                    selectedImageUri = data.data
                    try {
                        selectedImageBitmap = MediaStore.Images.Media.getBitmap(
                            this.contentResolver,
                            selectedImageUri
                        )
                        binding.cardViewImage.setVisibility(View.VISIBLE)
                        binding.noticeImage.setImageBitmap(selectedImageBitmap)
                    } catch (e: IOException) {
                        e.printStackTrace()
                    }
                }
            }
        }
    }

    private fun setCurrentDateAndTime() {
        val calForDate = Calendar.getInstance()
        val currentDate = SimpleDateFormat("dd-MM-yy")
        val date = currentDate.format(calForDate.time)
        val calForTime = Calendar.getInstance()
        val currentTime = SimpleDateFormat("hh:mm a")
        val time = currentTime.format(calForTime.time)
        data.time=time
        data.date=date
    }

    private fun insertData() {
        setCurrentDateAndTime()
        val uniqueKey: String? = database.getReference().child("Upcoming Events").push().getKey()
        data.uniqueId=uniqueKey!!
        database.reference.child("Upcoming Events").child(uniqueKey).setValue(data).addOnCompleteListener {
            progressDialog.dismiss()
            if(it.isSuccessful){
                clearData()
                Toast.makeText(this@UpcomingEventsAddActivity, "Notice Uploaded Successfully", Toast.LENGTH_SHORT).show()
            }
            else{
                Toast.makeText(this@UpcomingEventsAddActivity, it.exception?.localizedMessage, Toast.LENGTH_SHORT).show()
            }
        }

    }

}