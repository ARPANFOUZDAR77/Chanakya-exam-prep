# ==============================================================================
# Maximum Anti-Reverse-Engineering, DEX Hardening & Code Obfuscation Rules
# ==============================================================================

# 7 passes of aggressive bytecode optimization, inlining, and control-flow restructuring
-optimizationpasses 7
-allowaccessmodification
-repackageclasses 'o'
-flattenpackagehierarchy 'o'
-overloadaggressively
-mergeinterfacesaggressively
-renamesourcefileattribute ""

# Strip all Kotlin reflection/debug metadata assertions and parameter names from DEX
-assumenosideeffects class kotlin.jvm.internal.Intrinsics {
    public static void checkNotNullParameter(java.lang.Object, java.lang.String);
    public static void checkExpressionValueIsNotNull(java.lang.Object, java.lang.String);
    public static void checkNotNullExpressionValue(java.lang.Object, java.lang.String);
    public static void checkReturnedValueIsNotNull(java.lang.Object, java.lang.String);
    public static void checkFieldIsNotNull(java.lang.Object, java.lang.String, java.lang.String);
}

# Remove all Android Log statements from compiled bytecode
-assumenosideeffects class android.util.Log {
    public static boolean isLoggable(java.lang.String, int);
    public static int v(...);
    public static int d(...);
    public static int i(...);
    public static int w(...);
    public static int e(...);
}

# Force obfuscation of all internal question repositories, data models, and cipher utilities
-obfuscationdictionaryproguard
-AdaptResourceFileNames
-AdaptResourceFileContents

# Keep only the strict Android Manifest entry points (Activities & Custom XML View constructors)
-keep public class * extends android.app.Activity
-keep public class * extends androidx.appcompat.app.AppCompatActivity
-keep public class com.example.ui.CircularAccuracyView {
    public <init>(android.content.Context);
    public <init>(android.content.Context, android.util.AttributeSet);
    public <init>(android.content.Context, android.util.AttributeSet, int);
}
