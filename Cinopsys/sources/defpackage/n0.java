package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Process;
import android.os.Trace;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.nio.MappedByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n0 implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ n0(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x01f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0041  */
    /* JADX WARN: Code duplicated, block: B:69:0x020a A[Catch: all -> 0x0221, SecurityException -> 0x0235, IllegalStateException -> 0x024d, TryCatch #5 {IllegalStateException -> 0x024d, SecurityException -> 0x0235, all -> 0x0221, blocks: (B:3:0x0019, B:23:0x0042, B:25:0x0045, B:26:0x0054, B:27:0x0057, B:28:0x005c, B:29:0x005d, B:64:0x01f5, B:66:0x0205, B:67:0x0206, B:69:0x020a, B:70:0x0211, B:73:0x021c, B:74:0x021d, B:30:0x006a, B:32:0x0074, B:33:0x008f, B:34:0x009c, B:36:0x00a6, B:37:0x00c1, B:39:0x00cb, B:40:0x00e6, B:42:0x00f0, B:63:0x01f2, B:43:0x0108, B:45:0x0112, B:46:0x012a, B:48:0x0134, B:49:0x014f, B:50:0x015c, B:52:0x0166, B:53:0x017e, B:55:0x0188, B:56:0x01a2, B:58:0x01ac, B:59:0x01c6, B:60:0x01d2, B:62:0x01dc, B:76:0x021f, B:77:0x0220), top: B:128:0x0019 }] */
    private final void a() {
        xg1 xg1Var;
        String str;
        String str2;
        m64 m64Var;
        byte b;
        ki1 ki1Var = (ki1) this.t;
        byte b2 = 0;
        try {
            synchronized (ki1Var) {
                if (ki1Var.F == null) {
                    ki1Var.F = ki1Var.v.a(ki1Var);
                }
                ki1Var.J = false;
                xg1Var = ki1Var.F;
                if (xg1Var == null || xg1Var.K()) {
                    xg1Var = null;
                } else {
                    synchronized (xg1Var.a) {
                        b = xg1Var.b;
                    }
                    if (b == 1) {
                        xg1Var = null;
                    }
                }
            }
            if (xg1Var != null) {
                qe8 qe8Var = qe8.DEBUG;
                gi1 gi1Var = new gi1(qe8Var, xg1Var, b2);
                switch (ye8.a[qe8Var.ordinal()]) {
                    case 1:
                        se8 se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            str = "[Purchases] - " + se8Var.name();
                            str2 = (String) gi1Var.b();
                            Log.d(str, str2);
                        }
                        synchronized (ki1Var) {
                            ki1Var.L = (Long) ki1Var.B.b();
                            ki1Var.K.incrementAndGet();
                        }
                        m64Var = ki1Var.y;
                        if (m64Var != null) {
                            m64Var.c(e64.GOOGLE_BILLING_START_CONNECTION, np4.q);
                        }
                        xg1Var.h(new j27((Object) ki1Var, (Object) xg1Var, (byte) 6));
                        return;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) gi1Var.b());
                        synchronized (ki1Var) {
                            ki1Var.L = (Long) ki1Var.B.b();
                            ki1Var.K.incrementAndGet();
                            m64Var = ki1Var.y;
                            if (m64Var != null) {
                                m64Var.c(e64.GOOGLE_BILLING_START_CONNECTION, np4.q);
                            }
                            xg1Var.h(new j27((Object) ki1Var, (Object) xg1Var, (byte) 6));
                            return;
                        }
                    case 3:
                        se8 se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w("[Purchases] - " + se8Var2.name(), (String) gi1Var.b());
                        }
                        synchronized (ki1Var) {
                            ki1Var.L = (Long) ki1Var.B.b();
                            ki1Var.K.incrementAndGet();
                            m64Var = ki1Var.y;
                            if (m64Var != null) {
                                m64Var.c(e64.GOOGLE_BILLING_START_CONNECTION, np4.q);
                            }
                            xg1Var.h(new j27((Object) ki1Var, (Object) xg1Var, (byte) 6));
                            return;
                        }
                    case 4:
                        se8 se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i("[Purchases] - " + se8Var3.name(), (String) gi1Var.b());
                        }
                        synchronized (ki1Var) {
                            ki1Var.L = (Long) ki1Var.B.b();
                            ki1Var.K.incrementAndGet();
                            m64Var = ki1Var.y;
                            if (m64Var != null) {
                                m64Var.c(e64.GOOGLE_BILLING_START_CONNECTION, np4.q);
                            }
                            xg1Var.h(new j27((Object) ki1Var, (Object) xg1Var, (byte) 6));
                            return;
                        }
                    case 5:
                        se8 se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            str = "[Purchases] - " + se8Var4.name();
                            str2 = (String) gi1Var.b();
                            Log.d(str, str2);
                        }
                        synchronized (ki1Var) {
                            ki1Var.L = (Long) ki1Var.B.b();
                            ki1Var.K.incrementAndGet();
                            m64Var = ki1Var.y;
                            if (m64Var != null) {
                                m64Var.c(e64.GOOGLE_BILLING_START_CONNECTION, np4.q);
                            }
                            xg1Var.h(new j27((Object) ki1Var, (Object) xg1Var, (byte) 6));
                            return;
                        }
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) gi1Var.b());
                        synchronized (ki1Var) {
                            ki1Var.L = (Long) ki1Var.B.b();
                            ki1Var.K.incrementAndGet();
                            m64Var = ki1Var.y;
                            if (m64Var != null) {
                                m64Var.c(e64.GOOGLE_BILLING_START_CONNECTION, np4.q);
                            }
                            xg1Var.h(new j27((Object) ki1Var, (Object) xg1Var, (byte) 6));
                            return;
                        }
                    case 7:
                        se8 se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i("[Purchases] - " + se8Var5.name(), (String) gi1Var.b());
                        }
                        synchronized (ki1Var) {
                            ki1Var.L = (Long) ki1Var.B.b();
                            ki1Var.K.incrementAndGet();
                            m64Var = ki1Var.y;
                            if (m64Var != null) {
                                m64Var.c(e64.GOOGLE_BILLING_START_CONNECTION, np4.q);
                            }
                            xg1Var.h(new j27((Object) ki1Var, (Object) xg1Var, (byte) 6));
                            return;
                        }
                    case 8:
                        se8 se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            str = "[Purchases] - " + se8Var6.name();
                            str2 = (String) gi1Var.b();
                            Log.d(str, str2);
                        }
                        synchronized (ki1Var) {
                            ki1Var.L = (Long) ki1Var.B.b();
                            ki1Var.K.incrementAndGet();
                            m64Var = ki1Var.y;
                            if (m64Var != null) {
                                m64Var.c(e64.GOOGLE_BILLING_START_CONNECTION, np4.q);
                            }
                            xg1Var.h(new j27((Object) ki1Var, (Object) xg1Var, (byte) 6));
                            return;
                        }
                    case 9:
                        se8 se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            str = "[Purchases] - " + se8Var7.name();
                            str2 = (String) gi1Var.b();
                            Log.d(str, str2);
                        }
                        synchronized (ki1Var) {
                            ki1Var.L = (Long) ki1Var.B.b();
                            ki1Var.K.incrementAndGet();
                            m64Var = ki1Var.y;
                            if (m64Var != null) {
                                m64Var.c(e64.GOOGLE_BILLING_START_CONNECTION, np4.q);
                            }
                            xg1Var.h(new j27((Object) ki1Var, (Object) xg1Var, (byte) 6));
                            return;
                        }
                    case 10:
                        se8 se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w("[Purchases] - " + se8Var8.name(), (String) gi1Var.b());
                        }
                        synchronized (ki1Var) {
                            ki1Var.L = (Long) ki1Var.B.b();
                            ki1Var.K.incrementAndGet();
                            m64Var = ki1Var.y;
                            if (m64Var != null) {
                                m64Var.c(e64.GOOGLE_BILLING_START_CONNECTION, np4.q);
                            }
                            xg1Var.h(new j27((Object) ki1Var, (Object) xg1Var, (byte) 6));
                            return;
                        }
                    case 11:
                        se8 se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w("[Purchases] - " + se8Var9.name(), (String) gi1Var.b());
                        }
                        synchronized (ki1Var) {
                            ki1Var.L = (Long) ki1Var.B.b();
                            ki1Var.K.incrementAndGet();
                            m64Var = ki1Var.y;
                            if (m64Var != null) {
                                m64Var.c(e64.GOOGLE_BILLING_START_CONNECTION, np4.q);
                            }
                            xg1Var.h(new j27((Object) ki1Var, (Object) xg1Var, (byte) 6));
                            return;
                        }
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) gi1Var.b());
                        synchronized (ki1Var) {
                            ki1Var.L = (Long) ki1Var.B.b();
                            ki1Var.K.incrementAndGet();
                            m64Var = ki1Var.y;
                            if (m64Var != null) {
                                m64Var.c(e64.GOOGLE_BILLING_START_CONNECTION, np4.q);
                            }
                            xg1Var.h(new j27((Object) ki1Var, (Object) xg1Var, (byte) 6));
                            return;
                        }
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8 se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w("[Purchases] - " + se8Var10.name(), (String) gi1Var.b());
                        }
                        synchronized (ki1Var) {
                            ki1Var.L = (Long) ki1Var.B.b();
                            ki1Var.K.incrementAndGet();
                            m64Var = ki1Var.y;
                            if (m64Var != null) {
                                m64Var.c(e64.GOOGLE_BILLING_START_CONNECTION, np4.q);
                            }
                            xg1Var.h(new j27((Object) ki1Var, (Object) xg1Var, (byte) 6));
                            return;
                        }
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) gi1Var.b());
                        synchronized (ki1Var) {
                            ki1Var.L = (Long) ki1Var.B.b();
                            ki1Var.K.incrementAndGet();
                            m64Var = ki1Var.y;
                            if (m64Var != null) {
                                m64Var.c(e64.GOOGLE_BILLING_START_CONNECTION, np4.q);
                            }
                            xg1Var.h(new j27((Object) ki1Var, (Object) xg1Var, (byte) 6));
                            return;
                        }
                    default:
                        throw new wv2();
                }
            }
        } catch (IllegalStateException e) {
            qe8 qe8Var2 = qe8.GOOGLE_ERROR;
            zh zhVar = new zh(qe8Var2, e, (byte) 7);
            switch (ye8.a[qe8Var2.ordinal()]) {
                case 1:
                    se8 se8Var11 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var11) <= 0) {
                        Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                    }
                    break;
                case 2:
                    Log.e("[Purchases] - ERROR", (String) zhVar.b());
                    break;
                case 3:
                    se8 se8Var12 = se8.WARN;
                    if (m23.a.compareTo(se8Var12) <= 0) {
                        Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                    }
                    break;
                case 4:
                    se8 se8Var13 = se8.INFO;
                    if (m23.a.compareTo(se8Var13) <= 0) {
                        Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                    }
                    break;
                case 5:
                    se8 se8Var14 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var14) <= 0) {
                        Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                    }
                    break;
                case 6:
                    Log.e("[Purchases] - ERROR", (String) zhVar.b());
                    break;
                case 7:
                    se8 se8Var15 = se8.INFO;
                    if (m23.a.compareTo(se8Var15) <= 0) {
                        Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                    }
                    break;
                case 8:
                    se8 se8Var16 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var16) <= 0) {
                        Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                    }
                    break;
                case 9:
                    se8 se8Var17 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var17) <= 0) {
                        Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                    }
                    break;
                case 10:
                    se8 se8Var18 = se8.WARN;
                    if (m23.a.compareTo(se8Var18) <= 0) {
                        Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                    }
                    break;
                case 11:
                    se8 se8Var19 = se8.WARN;
                    if (m23.a.compareTo(se8Var19) <= 0) {
                        Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                    }
                    break;
                case 12:
                    Log.e("[Purchases] - ERROR", (String) zhVar.b());
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    se8 se8Var20 = se8.WARN;
                    if (m23.a.compareTo(se8Var20) <= 0) {
                        Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                    }
                    break;
                case 14:
                    Log.e("[Purchases] - ERROR", (String) zhVar.b());
                    break;
                default:
                    qp3.c();
                    return;
            }
            ki1Var.B(new ujc(wjc.StoreProblemError, e.getMessage()));
        } catch (SecurityException e2) {
            Log.e("[Purchases] - ERROR", "There was a SecurityException when connecting to BillingClient. This has been reported to occur on some devices in unknown circumstances. See issuetracker: https://issuetracker.google.com/issues/457463701", e2);
            ki1Var.B(new ujc(wjc.StoreProblemError, e2.getMessage()));
        } catch (Throwable th) {
            Log.e("[Purchases] - ERROR", "Unexpected error while starting the billing connection", th);
            ki1Var.w.post(new uh1(th, (byte) 0));
        }
    }

    private final void b() {
        bt5 bt5Var = (bt5) this.t;
        synchronized (bt5Var.c) {
            bt5Var.e = false;
            if (bt5Var.d == 0 && !bt5Var.f) {
                bt5Var.b.b();
                bt5Var.a();
            }
        }
    }

    private final void c() {
        t33 t33Var;
        String str;
        qhi qhiVar = (qhi) this.t;
        nd5 nd5Var = qhiVar.v;
        nd5Var.a();
        Context context = nd5Var.a;
        qhiVar.B = context;
        qhiVar.G = context.getPackageName();
        qhiVar.C = f33.e();
        qhiVar.D = new rqc(qhiVar.B, new jqc(100L, 1L, TimeUnit.MINUTES));
        qhiVar.E = bc0.a();
        hgc hgcVar = qhiVar.y;
        f33 f33Var = qhiVar.C;
        f33Var.getClass();
        t33 t33Var2 = t33.E;
        synchronized (t33.class) {
            t33Var = t33.E;
            if (t33Var == null) {
                t33Var = new t33((byte) 10);
                t33.E = t33Var;
            }
        }
        Long l = (Long) f33Var.a.getRemoteConfigValueOrDefault("fpr_log_source", -1L);
        l.getClass();
        Map map = t33.F;
        if (!map.containsKey(l) || (str = (String) map.get(l)) == null) {
            rra rraVarD = f33Var.d(t33Var);
            str = rraVarD.b() ? (String) rraVarD.a() : "FIREPERF";
        } else {
            f33Var.c.f("com.google.firebase.perf.LogSourceName", str);
        }
        qhiVar.z = new zf5(hgcVar, str);
        ConcurrentLinkedQueue concurrentLinkedQueue = qhiVar.t;
        bc0 bc0Var = qhiVar.E;
        WeakReference weakReference = new WeakReference(qhi.K);
        synchronized (bc0Var.x) {
            bc0Var.x.add(weakReference);
        }
        xc0 xc0VarY = ad0.y();
        qhiVar.F = xc0VarY;
        nd5 nd5Var2 = qhiVar.v;
        nd5Var2.a();
        String str2 = nd5Var2.c.b;
        xc0VarY.j();
        ((ad0) xc0VarY.t).C(str2);
        wr wrVarU = yr.u();
        String str3 = qhiVar.G;
        wrVarU.j();
        ((yr) wrVarU.t).v(str3);
        wrVarU.j();
        ((yr) wrVarU.t).w();
        Context context2 = qhiVar.B;
        String str4 = "";
        try {
            String str5 = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionName;
            if (str5 != null) {
                str4 = str5;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        wrVarU.j();
        ((yr) wrVarU.t).x(str4);
        xc0VarY.j();
        ((ad0) xc0VarY.t).z((yr) wrVarU.h());
        qhiVar.u.set(true);
        while (!concurrentLinkedQueue.isEmpty()) {
            hbb hbbVar = (hbb) concurrentLinkedQueue.poll();
            if (hbbVar != null) {
                qhiVar.A.execute(new xh1(qhiVar, hbbVar, (byte) 18));
            }
        }
    }

    private final void d() throws Throwable {
        boolean z;
        String str;
        lb5 lb5Var = (lb5) this.t;
        synchronized (((AtomicMarkableReference) lb5Var.z)) {
            z = false;
            if (((AtomicMarkableReference) lb5Var.z).isMarked()) {
                str = (String) ((AtomicMarkableReference) lb5Var.z).getReference();
                ((AtomicMarkableReference) lb5Var.z).set(str, false);
                z = true;
            } else {
                str = null;
            }
        }
        if (z) {
            ((jl9) lb5Var.u).j((String) lb5Var.t, str);
        }
    }

    private final void e() throws Throwable {
        bc4 bc4Var = (bc4) this.t;
        Map mapUnmodifiableMap = null;
        ((AtomicReference) bc4Var.b).set(null);
        synchronized (bc4Var) {
            if (((AtomicMarkableReference) bc4Var.c).isMarked()) {
                ce7 ce7Var = (ce7) ((AtomicMarkableReference) bc4Var.c).getReference();
                synchronized (ce7Var) {
                    try {
                        mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(ce7Var.a));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) bc4Var.c;
                atomicMarkableReference.set((ce7) atomicMarkableReference.getReference(), false);
            }
        }
        if (mapUnmodifiableMap != null) {
            lb5 lb5Var = (lb5) bc4Var.d;
            ((jl9) lb5Var.u).h((String) lb5Var.t, mapUnmodifiableMap, bc4Var.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:128:0x01c8  */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int[] iArr;
        int i = 0;
        switch (this.q) {
            case 0:
                ((o0) this.t).b();
                return;
            case 1:
                ((qs7) this.t).b();
                return;
            case 2:
                pt ptVar = (pt) this.t;
                gt gtVar = ptVar.v;
                if (!gtVar.isAttachedToWindow()) {
                    ptVar.Z = false;
                    return;
                }
                Trace.beginSection("Compose:semantics:measureAndLayout");
                try {
                    gtVar.u(true);
                    Trace.endSection();
                    Trace.beginSection("Compose:semantics:checkForSemanticsChanges");
                    try {
                        ptVar.j();
                        Trace.endSection();
                        ptVar.Z = false;
                        return;
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            case 3:
                bu buVar = (bu) this.t;
                boolean zE = buVar.e();
                gt gtVar2 = buVar.q;
                if (zE) {
                    if (!gtVar2.isAttachedToWindow()) {
                        buVar.D = false;
                        return;
                    }
                    Trace.beginSection("ContentCapture:changeChecker");
                    try {
                        gtVar2.u(true);
                        a3a a3aVar = buVar.B;
                        int[] iArr2 = a3aVar.b;
                        long[] jArr = a3aVar.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i2 = 0;
                            while (true) {
                                long j = jArr[i2];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                                    int i4 = i;
                                    while (i4 < i3) {
                                        if ((255 & j) < 128) {
                                            int i5 = iArr2[(i2 << 3) + i4];
                                            if (!buVar.d().a(i5)) {
                                                buVar.v.add(new v63(i5, buVar.A, w63.t, null));
                                                buVar.y.j(woi.a);
                                            }
                                        }
                                        j >>= 8;
                                        i4++;
                                        iArr2 = iArr2;
                                    }
                                    iArr = iArr2;
                                    if (i3 == 8) {
                                    }
                                } else {
                                    iArr = iArr2;
                                }
                                if (i2 != length) {
                                    i2++;
                                    iArr2 = iArr;
                                    i = 0;
                                }
                            }
                        }
                        Trace.beginSection("ContentCapture:sendAppearEvents");
                        try {
                            buVar.g(gtVar2.getSemanticsOwner().a(), buVar.C);
                            Trace.endSection();
                            buVar.b(buVar.d());
                            buVar.k();
                            buVar.D = false;
                            return;
                        } finally {
                            Trace.endSection();
                        }
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
                return;
            case 4:
                a();
                return;
            case 5:
                lw2 lw2Var = (lw2) this.t;
                Runnable runnable = lw2Var.t;
                if (runnable != null) {
                    runnable.run();
                    lw2Var.t = null;
                    return;
                }
                return;
            case 6:
                pn5 pn5Var = (pn5) this.t;
                synchronized (pn5Var.u) {
                    if (pn5Var.y == null) {
                        return;
                    }
                    try {
                        to5 to5VarC = pn5Var.c();
                        int i6 = to5VarC.f;
                        if (i6 == 2) {
                            synchronized (pn5Var.u) {
                            }
                        }
                        if (i6 != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + i6 + ")");
                        }
                        try {
                            int i7 = uqh.a;
                            Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Context context = pn5Var.q;
                            to5[] to5VarArr = {to5VarC};
                            s06 s06Var = gki.a;
                            Trace.beginSection("TypefaceCompat.createFromFontInfo");
                            try {
                                Typeface typefaceY = gki.a.y(context, to5VarArr, 0);
                                Trace.endSection();
                                MappedByteBuffer mappedByteBufferQ = bn1.Q(pn5Var.q, to5VarC.a);
                                if (mappedByteBufferQ == null || typefaceY == null) {
                                    throw new RuntimeException("Unable to open file.");
                                }
                                try {
                                    Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                    sl9 sl9Var = new sl9(typefaceY, s06.d0(mappedByteBufferQ));
                                    Trace.endSection();
                                    Trace.endSection();
                                    synchronized (pn5Var.u) {
                                        yy1 yy1Var = pn5Var.y;
                                        if (yy1Var != null) {
                                            yy1Var.p0(sl9Var);
                                        }
                                        break;
                                    }
                                    pn5Var.b();
                                    return;
                                } catch (Throwable th4) {
                                    int i8 = uqh.a;
                                    Trace.endSection();
                                    throw th4;
                                }
                            } catch (Throwable th5) {
                                Trace.endSection();
                                throw th5;
                            }
                        } catch (Throwable th6) {
                            int i9 = uqh.a;
                            Trace.endSection();
                            throw th6;
                        }
                    } catch (Throwable th7) {
                        synchronized (pn5Var.u) {
                            yy1 yy1Var2 = pn5Var.y;
                            if (yy1Var2 != null) {
                                yy1Var2.o0(th7);
                            }
                            pn5Var.b();
                            return;
                        }
                    }
                    break;
                }
            case 7:
                b();
                return;
            case 8:
                ((bf0) this.t).b();
                return;
            case 9:
                ((AtomicBoolean) this.t).set(true);
                return;
            case 10:
                u97 u97Var = (u97) this.t;
                if (u97Var != null) {
                    u97Var.l(null);
                    return;
                }
                return;
            case 11:
                ((pla) this.t).d();
                return;
            case 12:
                msb msbVar = (msb) this.t;
                ss7 ss7Var = msbVar.x;
                if (msbVar.t == 0) {
                    msbVar.u = true;
                    ss7Var.d(cs7.ON_PAUSE);
                }
                if (msbVar.q == 0 && msbVar.u) {
                    ss7Var.d(cs7.ON_STOP);
                    msbVar.v = true;
                    return;
                }
                return;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                Runnable runnable2 = (Runnable) this.t;
                if (runnable2 != null) {
                    Process.setThreadPriority(5);
                    runnable2.run();
                    return;
                }
                return;
            case 14:
                c();
                return;
            case 15:
                d();
                return;
            case 16:
                e();
                return;
            default:
                gy0 gy0Var = (gy0) this.t;
                ((ijd) gy0Var.w).p(new cc(gy0Var, (byte) 17));
                return;
        }
    }
}
