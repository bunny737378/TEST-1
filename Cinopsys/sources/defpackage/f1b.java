package defpackage;

import android.content.ComponentName;
import android.content.pm.PackageManager;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class f1b {
    public static final String a = df8.g("PackageManagerHelper");
    public static final HashMap b = new HashMap();

    public static final void a(PackageManager packageManager, ComponentName componentName, boolean z, ut5 ut5Var) {
        String str = a;
        try {
            if (z == ((Boolean) ut5Var.p(packageManager, componentName)).booleanValue()) {
                return;
            }
            packageManager.setComponentEnabledSetting(componentName, z ? 1 : 2, 1);
            df8.e().a(str, componentName.getClassName() + " " + (z ? "enabled" : "disabled"));
        } catch (Exception e) {
            df8.e().b(str, cg5.m(componentName.getClassName(), " could not be ", z ? "enabled" : "disabled"), e);
        }
    }
}
