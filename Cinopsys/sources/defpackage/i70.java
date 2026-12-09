package defpackage;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.LocaleManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.graphics.text.LineBreakConfig;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcelable;
import android.os.Process;
import android.text.BoringLayout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.window.OnBackInvokedDispatcher;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class i70 {
    public static ArrayList a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            runningAppProcesses = mp4.q;
        }
        List listI0 = ql2.I0(runningAppProcesses);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) listI0;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            if (((ActivityManager.RunningAppProcessInfo) obj).uid == i) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList, 10));
        int size2 = arrayList.size();
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj2;
            String str2 = runningAppProcessInfo.processName;
            str2.getClass();
            arrayList3.add(new jsb(runningAppProcessInfo.pid, runningAppProcessInfo.importance, str2, e77.i(runningAppProcessInfo.processName, str)));
        }
        return arrayList3;
    }

    public static jsb b(Context context) {
        Object obj;
        String strF;
        context.getClass();
        int iMyPid = Process.myPid();
        ArrayList arrayListA = a(context);
        int size = arrayListA.size();
        int i = 0;
        do {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayListA.get(i);
            i++;
        } while (((jsb) obj).b != iMyPid);
        jsb jsbVar = (jsb) obj;
        if (jsbVar != null) {
            return jsbVar;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 33) {
            strF = Process.myProcessName();
            strF.getClass();
        } else if ((i2 < 28 || (strF = Application.getProcessName()) == null) && (strF = n50.f()) == null) {
            strF = "";
        }
        return new jsb(iMyPid, 0, strF, false);
    }

    public static OnBackInvokedDispatcher c(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static PackageInfo d(PackageManager packageManager, Context context) {
        return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
    }

    public static Object e(Bundle bundle, String str, Class cls) {
        return bundle.getParcelable(str, cls);
    }

    public static Object[] f(String str, Bundle bundle) {
        return bundle.getParcelableArray(str, Parcelable.class);
    }

    public static final BoringLayout.Metrics g(CharSequence charSequence, TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic) {
        return BoringLayout.isBoring(charSequence, textPaint, textDirectionHeuristic, true, null);
    }

    public static final boolean h(BoringLayout boringLayout) {
        return boringLayout.isFallbackLineSpacingEnabled();
    }

    public static final boolean i(StaticLayout staticLayout) {
        return staticLayout.isFallbackLineSpacingEnabled();
    }

    public static LocaleList j(Object obj) {
        return ((LocaleManager) obj).getApplicationLocales();
    }

    public static void k(Object obj, LocaleList localeList) {
        ((LocaleManager) obj).setApplicationLocales(localeList);
    }

    public static n70 l(Object obj, t70 t70Var) {
        n70 n70Var = new n70(t70Var, (byte) 0);
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, n70Var);
        return n70Var;
    }

    public static void m(ShortcutInfo.Builder builder) {
        builder.setExcludedFromSurfaces(0);
    }

    public static final void n(StaticLayout.Builder builder, int i, int i2) {
        builder.setLineBreakConfig(new LineBreakConfig.Builder().setLineBreakStyle(i).setLineBreakWordStyle(i2).build());
    }

    public static void o(Object obj, n70 n70Var) {
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback(n70Var);
    }
}
