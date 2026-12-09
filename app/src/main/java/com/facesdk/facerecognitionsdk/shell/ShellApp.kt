package com.facesdk.facerecognitionsdk.shell

import android.app.Application
import com.facesdk.facerecognitionsdk.kit.FaceEngine
import com.facesdk.facerecognitionsdk.shell.engine.BuiltInLicense

class ShellApp : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceEngine.start(this, BuiltInLicense.KEY)
    }
}
