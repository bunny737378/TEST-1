package defpackage;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class cg5 {
    public static int A(int i, int i2, int i3, int i4) {
        return ij2.c(i) + i2 + i3 + i4;
    }

    public static void B(q6b q6bVar, float f, float f2, float f3, float f4) {
        q6bVar.j(f, f2);
        q6bVar.g(f3);
        q6bVar.o(f4);
    }

    public static float a(float f, float f2, float f3, float f4) {
        return (f3 - (f * f2)) * f4;
    }

    public static int b(int i, int i2, int i3, int i4) {
        return bz.h(i) + i2 + i3 + i4;
    }

    public static wv2 c(String str) {
        m17.b(str);
        return new wv2();
    }

    public static sr9 d(pr9 pr9Var, float f, uu5 uu5Var, pr9 pr9Var2, float f2) {
        ayc.k(uu5Var, ttf.h(pr9Var, f));
        return ttf.f(pr9Var2, f2);
    }

    public static q6b e(float f, float f2, float f3, float f4) {
        q6b q6bVar = new q6b();
        q6bVar.j(f, f2);
        q6bVar.h(f3, f4);
        return q6bVar;
    }

    public static cyf f(uu5 uu5Var) {
        cyf cyfVar = new cyf();
        uu5Var.t0(cyfVar);
        return cyfVar;
    }

    public static Integer g(int i, kad kadVar, String str, boolean z, int i2) {
        kadVar.e(Integer.valueOf(i), str, z);
        return Integer.valueOf(i2);
    }

    public static Integer h(kad kadVar, int i, String str, boolean z, int i2) {
        kadVar.getClass();
        kadVar.e(Integer.valueOf(i), str, z);
        return Integer.valueOf(i2);
    }

    public static Object i(int i, LinkedHashMap linkedHashMap) {
        return linkedHashMap.get(new Integer(i));
    }

    public static String j(int i, int i2, String str, String str2, String str3) {
        return str + i + str2 + i2 + str3;
    }

    public static String k(int i, String str, String str2, String str3) {
        return str + i + str2 + str3;
    }

    public static String l(uu5 uu5Var, int i, int i2, uu5 uu5Var2, boolean z) {
        uu5Var.i0(i);
        String strD0 = ual.d0(i2, uu5Var2);
        uu5Var.r(z);
        return strD0;
    }

    public static String m(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String n(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String o(StringBuilder sb, int i, char c) {
        sb.append(i);
        sb.append(c);
        return sb.toString();
    }

    public static String p(StringBuilder sb, int i, String str, int i2, String str2) {
        sb.append(i);
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
        return sb.toString();
    }

    public static String q(StringBuilder sb, long j, String str) {
        sb.append(j);
        sb.append(str);
        return sb.toString();
    }

    public static String r(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb.toString();
    }

    public static StringBuilder s(int i, int i2, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder t(String str, float f, String str2, float f2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(f);
        sb.append(str2);
        sb.append(f2);
        sb.append(str3);
        return sb;
    }

    public static ArrayList u(String str, LinkedHashMap linkedHashMap) {
        ArrayList arrayList = new ArrayList();
        linkedHashMap.put(str, arrayList);
        return arrayList;
    }

    public static ArrayList v(LinkedHashMap linkedHashMap, Integer num) {
        ArrayList arrayList = new ArrayList();
        linkedHashMap.put(num, arrayList);
        return arrayList;
    }

    public static void w(int i, String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(i);
        sb.append(str3);
    }

    public static void x(q6b q6bVar, float f, float f2, float f3, float f4) {
        q6bVar.h(f, f2);
        q6bVar.h(f3, f4);
        q6bVar.c();
    }

    public static void y(qbh qbhVar, kaa kaaVar, kaa kaaVar2) {
        kaaVar.i(qbhVar.b());
        laa.a(kaaVar2);
    }

    public static /* synthetic */ void z(AutoCloseable autoCloseable) throws Exception {
        boolean zIsTerminated;
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (!(autoCloseable instanceof ExecutorService)) {
            if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
                return;
            }
            if (autoCloseable instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) autoCloseable).release();
                return;
            } else if (autoCloseable instanceof MediaDrm) {
                ((MediaDrm) autoCloseable).release();
                return;
            } else {
                vbd.q();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) autoCloseable;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    executorService.shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }
}
