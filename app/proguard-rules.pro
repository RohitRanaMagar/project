# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.

# Keep ARCore classes
-keep class com.google.ar.** { *; }

# Keep Firebase classes
-keep class com.google.firebase.** { *; }

# Keep Sceneform classes
-keep class com.google.ar.sceneform.** { *; }

# Keep model classes
-keep class com.gandaki.piratearhunt.models.** { *; }

# Keep location services
-keep class com.google.android.gms.location.** { *; }