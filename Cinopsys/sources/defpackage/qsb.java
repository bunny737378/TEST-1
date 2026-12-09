package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class qsb {
    public static final String a = df8.g("ProcessUtils");

    public static final boolean a(Context context, n33 n33Var) {
        String strH;
        Object next;
        context.getClass();
        n33Var.getClass();
        if (Build.VERSION.SDK_INT >= 28) {
            strH = n50.h();
        } else {
            strH = null;
            try {
                Method declaredMethod = Class.forName("android.app.ActivityThread", false, gck.class.getClassLoader()).getDeclaredMethod("currentProcessName", null);
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(null, null);
                objInvoke.getClass();
                if (objInvoke instanceof String) {
                    strH = (String) objInvoke;
                } else {
                    int iMyPid = Process.myPid();
                    Object systemService = context.getSystemService("activity");
                    systemService.getClass();
                    List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
                    if (runningAppProcesses != null) {
                        Iterator<T> it = runningAppProcesses.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (((ActivityManager.RunningAppProcessInfo) next).pid != iMyPid);
                        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) next;
                        if (runningAppProcessInfo != null) {
                            strH = runningAppProcessInfo.processName;
                        }
                    }
                }
            } catch (Throwable th) {
                df8.e().b(a, "Unable to check ActivityThread for processName", th);
            }
        }
        return e77.i(strH, context.getApplicationInfo().processName);
    }
}
