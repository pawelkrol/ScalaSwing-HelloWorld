object ProguardConf {

  val helloWorld =
"""
-adaptresourcefilecontents META-INF/services/*
-dontnote
-dontwarn
-keepattributes Signature
-libraryjars <java.home>/jmods(!**.jar;!module-info.class)
-optimizations "code/allocation/*,code/merging,code/removal/*,code/simplification/*,class/marking/*,class/merging/*,class/unboxing/*,field/*,method/inlining/*,method/marking/*,method/propagation/*,method/removal/*"
-printmapping mappings.txt

-keepclassmembers class * {
  ** *$lzy*;
  ** MODULE$;
}

-keep public class scala.swing.Label {
  *;
}

-keep public class scala.swing.MainFrame {
  *;
}
"""
}
