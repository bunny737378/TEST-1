package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Process;

/* JADX INFO: loaded from: classes.dex */
public abstract class val {
    public static Boolean a;
    public static final ve0 b = new ve0(0);

    public static boolean a() {
        Boolean boolValueOf = a;
        if (boolValueOf == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                boolValueOf = Boolean.valueOf(Process.isIsolated());
                a = boolValueOf;
            } else {
                try {
                    Object objInvoke = Process.class.getMethod("isIsolated", null).invoke(Process.class, null);
                    objInvoke.getClass();
                    boolValueOf = (Boolean) objInvoke;
                    a = boolValueOf;
                } catch (ReflectiveOperationException unused) {
                    boolValueOf = Boolean.FALSE;
                    a = boolValueOf;
                }
            }
        }
        return boolValueOf.booleanValue();
    }

    public static String b(Context context, String str) {
        if (str.contains("#")) {
            ds.i("The passed in package cannot already have a subpackage: ".concat(str));
            return null;
        }
        String packageName = context.getPackageName();
        StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(packageName).length());
        sb.append(str);
        sb.append('#');
        sb.append(packageName);
        return sb.toString();
    }
}
