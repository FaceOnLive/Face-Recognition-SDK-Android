# The engine resolves these by name through JNI.
-keep class com.facesdk.facerecognitionsdk.** { *; }
-keep class facesdk.** { *; }
-keepclassmembers class * { native <methods>; }
