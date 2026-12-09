package defpackage;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ksb {
    public static final ksb a = new ksb();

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
            sp0 sp0Var = new sp0();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                vbd.s("Null processName");
                return null;
            }
            sp0Var.a = str2;
            sp0Var.b = runningAppProcessInfo.pid;
            byte b = (byte) (sp0Var.e | 1);
            sp0Var.c = runningAppProcessInfo.importance;
            sp0Var.e = (byte) (b | 2);
            sp0Var.d = e77.i(str2, str);
            sp0Var.e = (byte) (sp0Var.e | 4);
            arrayList3.add(sp0Var.a());
        }
        return arrayList3;
    }

    public final kf3 b(Context context) {
        Object obj;
        String processName;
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
        } while (((tp0) ((kf3) obj)).b != iMyPid);
        kf3 kf3Var = (kf3) obj;
        if (kf3Var != null) {
            return kf3Var;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 33) {
            processName = Process.myProcessName();
            processName.getClass();
        } else if (i2 < 28 || (processName = Application.getProcessName()) == null) {
            processName = "";
        }
        sp0 sp0Var = new sp0();
        sp0Var.a = processName;
        sp0Var.b = iMyPid;
        byte b = (byte) (sp0Var.e | 1);
        sp0Var.c = 0;
        sp0Var.d = false;
        sp0Var.e = (byte) (((byte) (b | 2)) | 4);
        return sp0Var.a();
    }
}
