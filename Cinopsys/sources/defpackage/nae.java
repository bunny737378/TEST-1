package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class nae {
    public static final nae a = new nae();
    public static final ehd b;

    static {
        sa7 sa7Var = new sa7();
        sa7Var.a(mae.class, go0.a);
        sa7Var.a(vae.class, ho0.a);
        sa7Var.a(tn3.class, eo0.a);
        sa7Var.a(zc0.class, do0.a);
        sa7Var.a(xr.class, co0.a);
        sa7Var.a(jsb.class, fo0.a);
        sa7Var.d = true;
        b = new ehd(sa7Var);
    }

    public static zc0 a(nd5 nd5Var) throws PackageManager.NameNotFoundException {
        nd5Var.a();
        Context context = nd5Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String strValueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        nd5Var.a();
        String str = nd5Var.c.b;
        str.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = strValueOf;
        }
        Build.MANUFACTURER.getClass();
        nd5Var.a();
        jsb jsbVarB = i70.b(context);
        nd5Var.a();
        return new zc0(str, new xr(packageName, str2, strValueOf, jsbVarB, i70.a(context)));
    }
}
