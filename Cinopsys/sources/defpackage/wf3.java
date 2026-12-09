package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.SensorManager;
import android.os.Environment;
import android.os.StatFs;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class wf3 {
    public static final HashMap f;
    public static final String g;
    public final Context a;
    public final ws6 b;
    public final l90 c;
    public final pq6 d;
    public final z23 e;

    static {
        HashMap map = new HashMap();
        f = map;
        map.put("armeabi", 5);
        map.put("armeabi-v7a", 6);
        map.put("arm64-v8a", 9);
        map.put("x86", 0);
        map.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/21.1.0";
    }

    public wf3(Context context, ws6 ws6Var, l90 l90Var, pq6 pq6Var, z23 z23Var) {
        this.a = context;
        this.b = ws6Var;
        this.c = l90Var;
        this.d = pq6Var;
        this.e = z23Var;
    }

    public static np0 d(gy0 gy0Var, int i) {
        String str = (String) gy0Var.u;
        String str2 = (String) gy0Var.t;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) gy0Var.v;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        gy0 gy0Var2 = (gy0) gy0Var.w;
        if (i >= 8) {
            gy0 gy0Var3 = gy0Var2;
            while (gy0Var3 != null) {
                gy0Var3 = (gy0) gy0Var3.w;
                i2++;
            }
        }
        int i3 = i2;
        List listE = e(stackTraceElementArr, 4);
        if (listE == null) {
            vbd.s("Null frames");
            return null;
        }
        byte b = (byte) (0 | 1);
        np0 np0VarD = (gy0Var2 == null || i3 != 0) ? null : d(gy0Var2, i + 1);
        if (b == 1) {
            return new np0(str, str2, listE, np0VarD, i3);
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" overflowCount");
        }
        ds.r(tb2.o("Missing required properties:", sb));
        return null;
    }

    public static List e(StackTraceElement[] stackTraceElementArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            qp0 qp0Var = new qp0();
            qp0Var.e = i;
            qp0Var.f = (byte) (qp0Var.f | 4);
            long lineNumber = 0;
            long jMax = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                lineNumber = stackTraceElement.getLineNumber();
            }
            qp0Var.a = jMax;
            byte b = (byte) (qp0Var.f | 1);
            qp0Var.b = str;
            qp0Var.c = fileName;
            qp0Var.d = lineNumber;
            qp0Var.f = (byte) (b | 2);
            arrayList.add(qp0Var.a());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static op0 f() {
        return new op0(0L, "0", "0");
    }

    public final ip0 a(String str, to0 to0Var) {
        List listUnmodifiableList;
        int i = this.a.getResources().getConfiguration().orientation;
        hp0 hp0Var = new hp0();
        hp0Var.b = str;
        long j = to0Var.g;
        hp0Var.a = j / 1000;
        hp0Var.g = (byte) (hp0Var.g | 1);
        ArrayList arrayList = this.c.c;
        boolean z = false;
        if (!this.e.e().b.c || arrayList.size() <= 0) {
            listUnmodifiableList = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                zp1 zp1Var = (zp1) obj;
                w1 w1Var = new w1((byte) 3, z);
                w1Var.q0(zp1Var.c());
                w1Var.o0(zp1Var.a());
                w1Var.p0(zp1Var.b());
                arrayList2.add(w1Var.G());
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList2);
        }
        so0 so0Var = new so0();
        so0Var.c(to0Var.d);
        so0Var.e(to0Var.b);
        so0Var.g(to0Var.c);
        so0Var.i(j);
        so0Var.d(to0Var.a);
        so0Var.f(to0Var.e);
        so0Var.h(to0Var.f);
        so0Var.j(to0Var.h);
        so0Var.b(listUnmodifiableList);
        to0 to0VarA = so0Var.a();
        int i3 = to0VarA.d;
        Boolean boolValueOf = Boolean.valueOf(i3 != 100);
        String str2 = to0VarA.b;
        int i4 = to0VarA.a;
        str2.getClass();
        sp0 sp0Var = new sp0();
        sp0Var.a = str2;
        sp0Var.b = i4;
        byte b = (byte) (sp0Var.e | 1);
        sp0Var.c = i3;
        sp0Var.d = false;
        sp0Var.e = (byte) (((byte) (b | 2)) | 4);
        tp0 tp0VarA = sp0Var.a();
        op0 op0VarF = f();
        List listB = b();
        if (listB == null) {
            vbd.s("Null binaries");
            return null;
        }
        hp0Var.c = new kp0(new lp0(null, null, to0VarA, null, op0VarF, listB), null, null, boolValueOf, tp0VarA, null, i);
        hp0Var.d = c(i);
        return hp0Var.a();
    }

    public final List b() {
        byte b = (byte) (((byte) (0 | 1)) | 2);
        l90 l90Var = this.c;
        String str = l90Var.e;
        if (str == null) {
            vbd.s("Null name");
            return null;
        }
        String str2 = l90Var.b;
        if (b == 3) {
            return Collections.singletonList(new mp0(0L, 0L, str, str2));
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" baseAddress");
        }
        if ((b & 2) == 0) {
            sb.append(" size");
        }
        ds.r(tb2.o("Missing required properties:", sb));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:33:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a3  */
    public final vp0 c(int i) {
        boolean z;
        Float fValueOf;
        int i2;
        long j;
        Context context = this.a;
        boolean z2 = false;
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
                z = intExtra != -1 && (intExtra == 2 || intExtra == 5);
                try {
                    int intExtra2 = intentRegisterReceiver.getIntExtra("level", -1);
                    int intExtra3 = intentRegisterReceiver.getIntExtra("scale", -1);
                    if (intExtra2 != -1 && intExtra3 != -1) {
                        fValueOf = Float.valueOf(intExtra2 / intExtra3);
                    }
                } catch (IllegalStateException e) {
                    e = e;
                    Log.e("FirebaseCrashlytics", "An error occurred getting battery state.", e);
                }
                Double dValueOf = fValueOf != null ? Double.valueOf(fValueOf.doubleValue()) : null;
                if (z || fValueOf == null) {
                    i2 = 1;
                } else {
                    i2 = ((double) fValueOf.floatValue()) < 0.99d ? 2 : 3;
                }
                if (!iv2.g() && ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) != null) {
                    z2 = true;
                }
                long jA = iv2.a(context);
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
                j = jA - memoryInfo.availMem;
                if (j <= 0) {
                    j = 0;
                }
                StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                long blockSize = statFs.getBlockSize();
                long blockCount = (((long) statFs.getBlockCount()) * blockSize) - (blockSize * ((long) statFs.getAvailableBlocks()));
                up0 up0Var = new up0();
                up0Var.a = dValueOf;
                up0Var.b = i2;
                byte b = (byte) (up0Var.g | 1);
                up0Var.c = z2;
                up0Var.d = i;
                up0Var.e = j;
                up0Var.f = blockCount;
                up0Var.g = (byte) (((byte) (((byte) (((byte) (b | 2)) | 4)) | 8)) | 16);
                return up0Var.a();
            }
            z = false;
        } catch (IllegalStateException e2) {
            e = e2;
            z = false;
        }
        fValueOf = null;
        if (fValueOf != null) {
        }
        if (z) {
            i2 = 1;
        } else {
            i2 = 1;
        }
        if (!iv2.g()) {
            z2 = true;
        }
        long jA2 = iv2.a(context);
        ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo2);
        j = jA2 - memoryInfo2.availMem;
        if (j <= 0) {
            j = 0;
        }
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        long blockSize2 = statFs2.getBlockSize();
        long blockCount2 = (((long) statFs2.getBlockCount()) * blockSize2) - (blockSize2 * ((long) statFs2.getAvailableBlocks()));
        up0 up0Var2 = new up0();
        up0Var2.a = dValueOf;
        up0Var2.b = i2;
        byte b2 = (byte) (up0Var2.g | 1);
        up0Var2.c = z2;
        up0Var2.d = i;
        up0Var2.e = j;
        up0Var2.f = blockCount2;
        up0Var2.g = (byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16);
        return up0Var2.a();
    }
}
