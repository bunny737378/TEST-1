package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public abstract class dtk {
    public static jw6 D;
    public static ClassLoader t;
    public static Thread u;
    public final /* synthetic */ byte q;
    public static final cz2 v = new cz2(-51699941, false, new hz2(3));
    public static final d7k w = new d7k(0.31006f, 0.31616f);
    public static final d7k x = new d7k(0.34567f, 0.3585f);
    public static final d7k y = new d7k(0.32168f, 0.33767f);
    public static final d7k z = new d7k(0.31271f, 0.32902f);
    public static final float[] A = {0.964212f, 1.0f, 0.825188f};
    public static final id7[] B = new id7[0];
    public static final b1d C = new b1d(1.0f, 1.0f, 1.0f, 1.0f);

    public /* synthetic */ dtk(byte b) {
        this.q = b;
    }

    public static final Object[] A(int i, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 2];
        ze0.D0(0, i, 6, objArr, objArr2);
        ze0.z0(i, i + 2, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public static final Object[] B(int i, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 1];
        ze0.D0(0, i, 6, objArr, objArr2);
        ze0.z0(i, i + 1, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public static final f4 C(i4 i4Var, wv0 wv0Var, boolean z2) {
        i4Var.getClass();
        wv0Var.getClass();
        f4 f4VarK = k(i4Var, z2);
        return f4VarK == null ? new f4(xw0.a(wv0Var).e, 4294967295L) : f4VarK;
    }

    public static final l06 D(float f, w06 w06Var, float f2, w06 w06Var2, vl3 vl3Var) {
        if (!w06Var.a()) {
            return null;
        }
        if (w06Var2.a()) {
            return new l06(f2, w06Var2);
        }
        for (int i = 0; i < 16; i++) {
            float f3 = (f + f2) / 2.0f;
            w06 w06Var3 = (w06) vl3Var.j(Float.valueOf(f3));
            if (w06Var3.a()) {
                f = f3;
                w06Var = w06Var3;
            } else {
                f2 = f3;
            }
        }
        return new l06(f, w06Var);
    }

    public static String E(int i) {
        if (i == 0) {
            return "Clear";
        }
        if (i == 1) {
            return "Src";
        }
        if (i == 2) {
            return "Dst";
        }
        if (i == 3) {
            return "SrcOver";
        }
        if (i == 4) {
            return "DstOver";
        }
        if (i == 5) {
            return "SrcIn";
        }
        if (i == 6) {
            return "DstIn";
        }
        if (i == 7) {
            return "SrcOut";
        }
        if (i == 8) {
            return "DstOut";
        }
        if (i == 9) {
            return "SrcAtop";
        }
        if (i == 10) {
            return "DstAtop";
        }
        if (i == 11) {
            return "Xor";
        }
        if (i == 12) {
            return "Plus";
        }
        if (i == 13) {
            return "Modulate";
        }
        if (i == 14) {
            return "Screen";
        }
        if (i == 15) {
            return "Overlay";
        }
        if (i == 16) {
            return "Darken";
        }
        if (i == 17) {
            return "Lighten";
        }
        if (i == 18) {
            return "ColorDodge";
        }
        if (i == 19) {
            return "ColorBurn";
        }
        if (i == 20) {
            return "HardLight";
        }
        if (i == 21) {
            return "Softlight";
        }
        if (i == 22) {
            return "Difference";
        }
        if (i == 23) {
            return "Exclusion";
        }
        if (i == 24) {
            return "Multiply";
        }
        if (i == 25) {
            return "Hue";
        }
        if (i == 26) {
            return "Saturation";
        }
        if (i == 27) {
            return "Color";
        }
        return i == 28 ? "Luminosity" : "Unknown";
    }

    public static String F(int i) {
        if (i == 1) {
            return "Clip";
        }
        if (i == 2) {
            return "Ellipsis";
        }
        if (i == 5) {
            return "MiddleEllipsis";
        }
        if (i == 3) {
            return "Visible";
        }
        return i == 4 ? "StartEllipsis" : "Invalid";
    }

    public static final String G(i9e i9eVar) {
        return ql2.R0(zsk.b0(0, i9eVar.f()), ", ", i9eVar.a() + '(', ")", new o69((Object) i9eVar, (byte) 19), 24);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object H(ja3 ja3Var, gt5 gt5Var) {
        op3 op3Var;
        mz4 mz4Var;
        mz4 mz4Var2;
        boolean zIsTerminated;
        boolean zIsTerminated2;
        if (ja3Var instanceof op3) {
            op3Var = (op3) ja3Var;
            int i = op3Var.w;
            if ((i & Integer.MIN_VALUE) != 0) {
                op3Var.w = i - Integer.MIN_VALUE;
            } else {
                op3Var = new op3(ja3Var);
            }
        } else {
            op3Var = new op3(ja3Var);
        }
        Object obj = op3Var.v;
        int i2 = op3Var.w;
        Object obj2 = fp4.q;
        TimeUnit timeUnit = TimeUnit.DAYS;
        boolean z2 = false;
        switch (i2) {
            case 0:
                d26.N(obj);
                op3Var.w = 7;
                Object objJ = gt5Var.j(op3Var);
                Object obj3 = jc3.q;
                return objJ == obj3 ? obj3 : objJ;
            case 1:
                d26.N(obj);
                mz4Var2 = (mz4) obj;
                mz4Var2.getClass();
                try {
                    op3Var.w = 3;
                    throw null;
                } catch (Throwable unused) {
                    try {
                        throw null;
                    } catch (Throwable th) {
                        mz4Var2.getClass();
                        if (!(obj2 instanceof AutoCloseable)) {
                            if (!(obj2 instanceof ExecutorService)) {
                                vbd.q();
                                return null;
                            }
                            ExecutorService executorService = (ExecutorService) obj2;
                            if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                                executorService.shutdown();
                                while (!zIsTerminated) {
                                    try {
                                        zIsTerminated = executorService.awaitTermination(1L, timeUnit);
                                    } catch (InterruptedException unused2) {
                                        if (!z2) {
                                            executorService.shutdownNow();
                                            z2 = true;
                                        }
                                    }
                                }
                                if (z2) {
                                    Thread.currentThread().interrupt();
                                }
                            }
                        }
                        throw th;
                    }
                }
            case 2:
            case 3:
                try {
                    d26.N(obj);
                    throw null;
                } catch (Throwable unused3) {
                    mz4Var2 = null;
                    throw null;
                }
            case 4:
                d26.N(obj);
                mz4Var = (mz4) obj;
                mz4Var.getClass();
                try {
                    op3Var.w = 6;
                    throw null;
                } catch (Throwable unused4) {
                    try {
                        throw null;
                    } catch (Throwable th2) {
                        mz4Var.getClass();
                        if (!(obj2 instanceof AutoCloseable)) {
                            if (!(obj2 instanceof ExecutorService)) {
                                vbd.q();
                                return null;
                            }
                            ExecutorService executorService2 = (ExecutorService) obj2;
                            if (executorService2 != ForkJoinPool.commonPool() && !(zIsTerminated2 = executorService2.isTerminated())) {
                                executorService2.shutdown();
                                while (!zIsTerminated2) {
                                    try {
                                        zIsTerminated2 = executorService2.awaitTermination(1L, timeUnit);
                                    } catch (InterruptedException unused5) {
                                        if (!z2) {
                                            executorService2.shutdownNow();
                                            z2 = true;
                                        }
                                    }
                                }
                                if (z2) {
                                    Thread.currentThread().interrupt();
                                }
                            }
                        }
                        throw th2;
                    }
                }
            case 5:
            case 6:
                try {
                    d26.N(obj);
                    throw null;
                } catch (Throwable unused6) {
                    mz4Var = null;
                    throw null;
                }
            case 7:
                d26.N(obj);
                return obj;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00b1 A[Catch: all -> 0x00e9, PHI: r2
      0x00b1: PHI (r2v1 java.lang.Thread) = (r2v0 java.lang.Thread), (r2v11 java.lang.Thread) binds: [B:7:0x000c, B:42:0x00aa] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #4 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000e, B:41:0x00a8, B:55:0x00de, B:12:0x0023, B:45:0x00ae, B:48:0x00b1, B:58:0x00e2, B:49:0x00b2, B:53:0x00dc, B:52:0x00ba, B:13:0x0024, B:15:0x0031, B:17:0x003f, B:20:0x0045, B:21:0x004c, B:23:0x0057, B:28:0x006b, B:29:0x0072, B:38:0x0084, B:39:0x00a6), top: B:74:0x0003, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x00b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static synchronized ClassLoader I() {
        ClassLoader classLoader;
        SecurityException e;
        Thread thread;
        ThreadGroup threadGroup;
        classLoader = t;
        if (classLoader == null) {
            Thread thread2 = u;
            ClassLoader contextClassLoader = null;
            if (thread2 != null) {
                synchronized (thread2) {
                    try {
                        contextClassLoader = u.getContextClassLoader();
                    } catch (SecurityException e2) {
                        String message = e2.getMessage();
                        StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 41);
                        sb.append("Failed to get thread context classloader ");
                        sb.append(message);
                        Log.w("DynamiteLoaderV2CL", sb.toString());
                    }
                }
                classLoader = contextClassLoader;
                t = classLoader;
            } else {
                ThreadGroup threadGroup2 = Looper.getMainLooper().getThread().getThreadGroup();
                if (threadGroup2 == null) {
                    thread2 = null;
                } else {
                    synchronized (Void.class) {
                        try {
                            try {
                                int iActiveGroupCount = threadGroup2.activeGroupCount();
                                ThreadGroup[] threadGroupArr = new ThreadGroup[iActiveGroupCount];
                                threadGroup2.enumerate(threadGroupArr);
                                int i = 0;
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= iActiveGroupCount) {
                                        threadGroup = null;
                                        break;
                                    }
                                    threadGroup = threadGroupArr[i2];
                                    if ("dynamiteLoader".equals(threadGroup.getName())) {
                                        break;
                                    }
                                    i2++;
                                }
                                if (threadGroup == null) {
                                    threadGroup = new ThreadGroup(threadGroup2, "dynamiteLoader");
                                }
                                int iActiveCount = threadGroup.activeCount();
                                Thread[] threadArr = new Thread[iActiveCount];
                                threadGroup.enumerate(threadArr);
                                while (true) {
                                    if (i >= iActiveCount) {
                                        thread = null;
                                        break;
                                    }
                                    thread = threadArr[i];
                                    if ("GmsDynamite".equals(thread.getName())) {
                                        break;
                                    }
                                    i++;
                                }
                                if (thread == null) {
                                    try {
                                        pj0 pj0Var = new pj0(threadGroup, "GmsDynamite");
                                        try {
                                            pj0Var.setContextClassLoader(null);
                                            pj0Var.start();
                                            thread = pj0Var;
                                        } catch (SecurityException e3) {
                                            e = e3;
                                            thread = pj0Var;
                                            String message2 = e.getMessage();
                                            StringBuilder sb2 = new StringBuilder(String.valueOf(message2).length() + 39);
                                            sb2.append("Failed to enumerate thread/threadgroup ");
                                            sb2.append(message2);
                                            Log.w("DynamiteLoaderV2CL", sb2.toString());
                                        }
                                    } catch (SecurityException e4) {
                                        e = e4;
                                    }
                                }
                            } catch (SecurityException e5) {
                                e = e5;
                                thread = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    thread2 = thread;
                }
                u = thread2;
                if (thread2 != null) {
                    synchronized (thread2) {
                        contextClassLoader = u.getContextClassLoader();
                    }
                }
                classLoader = contextClassLoader;
                t = classLoader;
            }
        }
        return classLoader;
    }

    public static final void J(Level level, Executor executor, Exception exc, String str, Object... objArr) {
        mbl mblVar = new mbl(level, exc, str, objArr);
        int i = ogl.a;
        executor.execute(new u7h(new o1d(), agl.a(), mblVar, (byte) 2));
    }

    public static hv a(int i, int i2, int i3, int i4) {
        Bitmap bitmapCreateBitmap;
        if ((i4 & 4) != 0) {
            i3 = 0;
        }
        ned nedVar = in2.e;
        Bitmap.Config configU = p37.u(i3);
        if (Build.VERSION.SDK_INT >= 26) {
            bitmapCreateBitmap = p37.c(i, i2, i3, nedVar);
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap((DisplayMetrics) null, i, i2, configU);
            bitmapCreateBitmap.setHasAlpha(true);
        }
        return new hv(bitmapCreateBitmap);
    }

    public static hb7 b(gt5 gt5Var) {
        ga7 ga7Var = ha7.d;
        ga7Var.getClass();
        ma7 ma7Var = new ma7();
        oa7 oa7Var = ga7Var.a;
        ma7Var.a = oa7Var.a;
        ma7Var.b = oa7Var.c;
        ma7Var.c = oa7Var.b;
        String str = oa7Var.d;
        ma7Var.d = oa7Var.e;
        ig2 ig2Var = oa7Var.g;
        boolean z2 = oa7Var.f;
        ma7Var.e = ga7Var.b;
        boolean z3 = oa7Var.h;
        short s = oa7Var.i;
        gt5Var.j(ma7Var);
        if (!str.equals("    ")) {
            ds.i("Indent should not be specified when default printing mode is used");
            return null;
        }
        oa7 oa7Var2 = new oa7(ma7Var.a, ma7Var.c, ma7Var.b, str, ma7Var.d, z2, ig2Var, z3, s);
        bm2 bm2Var = ma7Var.e;
        bm2Var.getClass();
        hb7 hb7Var = new hb7(oa7Var2, bm2Var);
        if (bm2Var != r9e.a) {
            boolean z4 = oa7Var2.g != ig2.q;
            for (Map.Entry entry : ((Map) bm2Var.t).entrySet()) {
                kg2 kg2Var = (kg2) entry.getKey();
                ia3 ia3Var = (ia3) entry.getValue();
                if (ia3Var instanceof ga3) {
                    kg2Var.getClass();
                } else {
                    if (!(ia3Var instanceof ha3)) {
                        qp3.c();
                        return null;
                    }
                    gt5 gt5VarB = ((ha3) ia3Var).b();
                    kg2Var.getClass();
                    gt5VarB.getClass();
                }
            }
            for (Map.Entry entry2 : ((Map) bm2Var.u).entrySet()) {
                kg2 kg2Var2 = (kg2) entry2.getKey();
                for (Map.Entry entry3 : ((Map) entry2.getValue()).entrySet()) {
                    kg2 kg2Var3 = (kg2) entry3.getKey();
                    id7 id7Var = (id7) entry3.getValue();
                    kg2Var2.getClass();
                    kg2Var3.getClass();
                    id7Var.getClass();
                    dtk dtkVarE = id7Var.e().e();
                    if ((dtkVarE instanceof umb) || e77.i(dtkVarE, m9e.E)) {
                        throw new IllegalArgumentException("Serializer for " + kg2Var3.d() + " can't be registered as a subclass for polymorphic serialization because its kind " + dtkVarE + " is not concrete. To work with multiple hierarchies, register it as a base class.");
                    }
                    if (z4 && (e77.i(dtkVarE, idg.F) || e77.i(dtkVarE, idg.G) || (dtkVarE instanceof zqb) || (dtkVarE instanceof n9e))) {
                        throw new IllegalArgumentException("Serializer for " + kg2Var3.d() + " of kind " + dtkVarE + " cannot be serialized polymorphically with class discriminator.");
                    }
                }
            }
            for (Map.Entry entry4 : ((Map) bm2Var.v).entrySet()) {
                kg2 kg2Var4 = (kg2) entry4.getKey();
                gt5 gt5Var2 = (gt5) entry4.getValue();
                kg2Var4.getClass();
                gt5Var2.getClass();
                bki.h(1, gt5Var2);
            }
            for (Map.Entry entry5 : ((Map) bm2Var.x).entrySet()) {
                kg2 kg2Var5 = (kg2) entry5.getKey();
                gt5 gt5Var3 = (gt5) entry5.getValue();
                kg2Var5.getClass();
                gt5Var3.getClass();
                bki.h(1, gt5Var3);
            }
        }
        return hb7Var;
    }

    public static final void c(cz2 cz2Var, uu5 uu5Var, int i) {
        uu5Var.k0(-709502251);
        byte b = 2;
        byte b2 = 1;
        if (uu5Var.Y(i & 1, (i & 3) != 2)) {
            zk4 zk4Var = jkd.a;
            hkd hkdVar = (hkd) uu5Var.k(zk4Var);
            ekd ekdVarL = i53.L(uu5Var);
            Object[] objArr = {hkdVar};
            pq6 pq6Var = new pq6(new hl7(b2), new ju0((Object) hkdVar, (Object) ekdVarL, (byte) 21), (byte) 29);
            boolean zI = uu5Var.i(hkdVar) | uu5Var.i(ekdVarL);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new tt(hkdVar, ekdVarL, (byte) 28);
                uu5Var.t0(objT);
            }
            ho7 ho7Var = (ho7) bf3.Y(objArr, pq6Var, (et5) objT, uu5Var, 0);
            ick.c(zk4Var.a(ho7Var), ul8.N(-412824043, new oa0(cz2Var, ho7Var, (byte) 13), uu5Var), uu5Var, 48);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new h26(cz2Var, i, b);
        }
    }

    public static final mcg d(ha7 ha7Var, String str) {
        ha7Var.getClass();
        str.getClass();
        return new mcg(str, ha7Var.a);
    }

    public static void e(cvf cvfVar, List list, g0d g0dVar) {
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int iC = cvfVar.c((nu5) list.get(i));
            int iP = cvfVar.P(cvfVar.b, cvfVar.r(iC));
            Object obj = iP < cvfVar.h(cvfVar.b, cvfVar.r(iC + 1)) ? cvfVar.c[cvfVar.i(iP)] : a13.a;
            f0d f0dVar = obj instanceof f0d ? (f0d) obj : null;
            if (f0dVar != null) {
                f0dVar.a = g0dVar;
            }
        }
    }

    public static final iy5 f(w06 w06Var) {
        List list = w06Var.a;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((u06) it.next()).a == v06.u) {
                    List list2 = w06Var.a;
                    if (list2 == null || !list2.isEmpty()) {
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            if (((u06) it2.next()).a == v06.t) {
                                return iy5.q;
                            }
                        }
                    }
                    return iy5.t;
                }
            }
        }
        return iy5.u;
    }

    public static final sr9 g(sr9 sr9Var, fje fjeVar) {
        return ick.a0(sr9Var, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, fjeVar, true, 1042431);
    }

    public static final sr9 h(sr9 sr9Var) {
        return ick.a0(sr9Var, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, true, 1044479);
    }

    public static boolean i(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static final boolean j(long j) {
        int i;
        int i2 = (int) (j >> 32);
        return 1 <= i2 && i2 < 4097 && 1 <= (i = (int) (j & 4294967295L)) && i < 4097 && ((long) i2) * ((long) i) <= 16777216;
    }

    public static final f4 k(i4 i4Var, boolean z2) {
        i4Var.getClass();
        switch (i4Var.ordinal()) {
            case 0:
            case 1:
                return null;
            case 2:
                return z2 ? new f4(4293011263L, 4294967295L) : new f4(4290909231L, 4294967295L);
            case 3:
                return z2 ? new f4(4293960960L, 4280556032L) : new f4(4288309760L, 4294967295L);
            case 4:
                return z2 ? new f4(4281317490L, 4278461466L) : new f4(4280187469L, 4294967295L);
            case 5:
                return z2 ? new f4(4279548100L, 4278463021L) : new f4(4279138946L, 4294967295L);
            case 6:
                return z2 ? new f4(4282090230L, 4294967295L) : new f4(4281164484L, 4294967295L);
            case 7:
                return z2 ? new f4(4286340351L, 4294967295L) : new f4(4284170201L, 4294967295L);
            case 8:
                return z2 ? new f4(4294917515L, 4294967295L) : new f4(4291894894L, 4294967295L);
            case 9:
                return z2 ? new f4(4291282892L, 4279900698L) : new f4(4284440419L, 4294967295L);
            default:
                qp3.c();
                return null;
        }
    }

    public static final ba0 l() {
        return new ba0(null, (byte) 7);
    }

    public static final boolean m() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public static final jw6 n() {
        jw6 jw6Var = D;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.CalendarMonth", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(19.0f, 4.0f);
        q6bVar.g(-1.0f);
        q6bVar.n(2.0f);
        q6bVar.g(-2.0f);
        q6bVar.o(2.0f);
        q6bVar.f(8.0f);
        q6bVar.n(2.0f);
        q6bVar.f(6.0f);
        q6bVar.o(2.0f);
        q6bVar.f(5.0f);
        q6bVar.d(3.89f, 4.0f, 3.01f, 4.9f, 3.01f, 6.0f);
        q6bVar.h(3.0f, 20.0f);
        q6bVar.e(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        q6bVar.g(14.0f);
        q6bVar.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        q6bVar.n(6.0f);
        q6bVar.d(21.0f, 4.9f, 20.1f, 4.0f, 19.0f, 4.0f);
        q6bVar.c();
        q6bVar.j(19.0f, 20.0f);
        q6bVar.f(5.0f);
        q6bVar.n(10.0f);
        q6bVar.g(14.0f);
        q6bVar.n(20.0f);
        q6bVar.c();
        q6bVar.j(19.0f, 8.0f);
        q6bVar.f(5.0f);
        q6bVar.n(6.0f);
        q6bVar.g(14.0f);
        q6bVar.n(8.0f);
        q6bVar.c();
        q6bVar.j(9.0f, 14.0f);
        q6bVar.f(7.0f);
        q6bVar.o(-2.0f);
        q6bVar.g(2.0f);
        q6bVar.n(14.0f);
        q6bVar.c();
        q6bVar.j(13.0f, 14.0f);
        q6bVar.g(-2.0f);
        q6bVar.o(-2.0f);
        q6bVar.g(2.0f);
        q6bVar.n(14.0f);
        q6bVar.c();
        cg5.B(q6bVar, 17.0f, 14.0f, -2.0f, -2.0f);
        q6bVar.g(2.0f);
        q6bVar.n(14.0f);
        q6bVar.c();
        q6bVar.j(9.0f, 18.0f);
        q6bVar.f(7.0f);
        q6bVar.o(-2.0f);
        q6bVar.g(2.0f);
        q6bVar.n(18.0f);
        q6bVar.c();
        cg5.B(q6bVar, 13.0f, 18.0f, -2.0f, -2.0f);
        q6bVar.g(2.0f);
        q6bVar.n(18.0f);
        q6bVar.c();
        q6bVar.j(17.0f, 18.0f);
        q6bVar.g(-2.0f);
        q6bVar.o(-2.0f);
        q6bVar.g(2.0f);
        q6bVar.n(18.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        D = jw6VarB;
        return jw6VarB;
    }

    public static final int o(jjd jjdVar, String str) {
        jjdVar.getClass();
        return ual.v(jjdVar, str);
    }

    public static final int p(jjd jjdVar, String str) {
        jjdVar.getClass();
        int iV = ual.v(jjdVar, str);
        if (iV >= 0) {
            return iV;
        }
        int columnCount = jjdVar.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i = 0; i < columnCount; i++) {
            arrayList.add(jjdVar.getColumnName(i));
        }
        ds.i(bjb.q("Column '", str, "' does not exist. Available columns: [", ql2.R0(arrayList, null, null, null, null, 63), "]"));
        return 0;
    }

    public static final int s(i9e i9eVar, i9e[] i9eVarArr) {
        i9eVarArr.getClass();
        int iHashCode = (i9eVar.a().hashCode() * 31) + Arrays.hashCode(i9eVarArr);
        g2 g2Var = new g2(i9eVar);
        int iHashCode2 = 1;
        int i = 1;
        while (true) {
            int iHashCode3 = 0;
            if (!g2Var.hasNext()) {
                break;
            }
            int i2 = i * 31;
            String strA = ((i9e) g2Var.next()).a();
            if (strA != null) {
                iHashCode3 = strA.hashCode();
            }
            i = i2 + iHashCode3;
        }
        g2 g2Var2 = new g2(i9eVar);
        while (g2Var2.hasNext()) {
            int i3 = iHashCode2 * 31;
            dtk dtkVarE = ((i9e) g2Var2.next()).e();
            iHashCode2 = i3 + (dtkVarE != null ? dtkVarE.hashCode() : 0);
        }
        return (((iHashCode * 31) + i) * 31) + iHashCode2;
    }

    public static final int t(int i, int i2) {
        return (i >> i2) & 31;
    }

    public static final Object[] u(Object[] objArr, int i, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        ze0.D0(0, i, 6, objArr, objArr2);
        ze0.z0(i + 2, i, objArr.length, objArr, objArr2);
        objArr2[i] = obj;
        objArr2[i + 1] = obj2;
        return objArr2;
    }

    public static jj8 v(Object obj, Object obj2) {
        jj8 jj8VarC = (jj8) obj;
        jj8 jj8Var = (jj8) obj2;
        if (!jj8Var.isEmpty()) {
            if (!jj8VarC.q) {
                jj8VarC = jj8VarC.c();
            }
            jj8VarC.b();
            if (!jj8Var.isEmpty()) {
                jj8VarC.putAll(jj8Var);
            }
        }
        return jj8VarC;
    }

    public static final void w(Context context) {
        Map map;
        context.getClass();
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        databasePath.getClass();
        if (databasePath.exists()) {
            df8.e().a(vbk.a, "Migrating WorkDatabase to the no-backup directory");
            File databasePath2 = context.getDatabasePath("androidx.work.workdb");
            databasePath2.getClass();
            File file = new File(context.getNoBackupFilesDir(), "androidx.work.workdb");
            String[] strArr = vbk.b;
            int iQ = kk8.Q(strArr.length);
            if (iQ < 16) {
                iQ = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
            for (String str : strArr) {
                linkedHashMap.put(new File(bjb.D(databasePath2.getPath(), str)), new File(bjb.D(file.getPath(), str)));
            }
            if (linkedHashMap.isEmpty()) {
                Map mapSingletonMap = Collections.singletonMap(databasePath2, file);
                mapSingletonMap.getClass();
                map = mapSingletonMap;
            } else {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
                linkedHashMap2.put(databasePath2, file);
                map = linkedHashMap2;
            }
            for (Map.Entry entry : map.entrySet()) {
                File file2 = (File) entry.getKey();
                File file3 = (File) entry.getValue();
                if (file2.exists()) {
                    if (file3.exists()) {
                        df8.e().h(vbk.a, "Over-writing contents of " + file3);
                    }
                    df8.e().a(vbk.a, file2.renameTo(file3) ? "Migrated " + file2 + "to " + file3 : "Renaming " + file2 + " to " + file3 + " failed");
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object z(x1g x1gVar, la3 la3Var) {
        zvi zviVar;
        x1g x1gVar2;
        Throwable th;
        dp1 dp1Var;
        if (la3Var instanceof zvi) {
            zviVar = (zvi) la3Var;
            int i = zviVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                zviVar.y = i - Integer.MIN_VALUE;
            } else {
                zviVar = new zvi(la3Var);
            }
        } else {
            zviVar = new zvi(la3Var);
        }
        Object obj = zviVar.x;
        int i2 = zviVar.y;
        if (i2 != 0) {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dp1Var = zviVar.w;
            x1gVar2 = zviVar.v;
            try {
                d26.N(obj);
                bv3.l(x1gVar2, null);
                return dp1Var;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    bv3.l(x1gVar2, th);
                    throw th3;
                }
            }
        }
        d26.N(obj);
        try {
            dp1 dp1Var2 = new dp1();
            zviVar.v = x1gVar;
            zviVar.w = dp1Var2;
            zviVar.y = 1;
            x1gVar.c(dp1Var2);
            woi woiVar = woi.a;
            jc3 jc3Var = jc3.q;
            if (woiVar == jc3Var) {
                return jc3Var;
            }
            x1gVar2 = x1gVar;
            dp1Var = dp1Var2;
            bv3.l(x1gVar2, null);
            return dp1Var;
        } catch (Throwable th4) {
            x1gVar2 = x1gVar;
            th = th4;
            throw th;
        }
    }

    public final int hashCode() {
        switch (this.q) {
            case 23:
                return toString().hashCode();
            default:
                return super.hashCode();
        }
    }

    public String q() {
        return null;
    }

    public String r() {
        return null;
    }

    public final String toString() {
        switch (this.q) {
            case 23:
                String strD = r1d.a(getClass()).d();
                strD.getClass();
                return strD;
            default:
                return super.toString();
        }
    }

    public abstract void y();

    public void x() {
    }
}
