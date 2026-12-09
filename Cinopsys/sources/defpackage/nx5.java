package defpackage;

import android.app.Application;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public final class nx5 {
    public static final /* synthetic */ hd7[] a;

    static {
        qfc qfcVar = new qfc(nx5.class, "appManagerDataStore", "getAppManagerDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;");
        r1d.a.getClass();
        a = new hd7[]{qfcVar};
    }

    public static String a() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 28) {
            return Application.getProcessName();
        }
        Method declaredMethod = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentProcessName", null);
        declaredMethod.setAccessible(true);
        Object objInvoke = declaredMethod.invoke(null, null);
        objInvoke.getClass();
        return (String) objInvoke;
    }
}
