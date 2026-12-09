package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.backup.BackupManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class vkc implements fs7, fi3 {
    public static ejb n0 = new ejb("native", null);
    public final gy0 A;
    public final v70 B;
    public final m64 C;
    public final bg2 D;
    public final lb5 E;
    public final aca F;
    public final pq6 G;
    public final ty2 H;
    public final bm2 I;
    public final eji J;
    public final vz4 K;
    public final vz4 L;
    public final zkc M;
    public final Handler N;
    public final sc4 O;
    public final sjc P;
    public final jy1 Q;
    public final dek R;
    public final et5 S;
    public final gy0 T;
    public final BackupManager U;
    public final g4d V;
    public final vjk W;
    public final zmi X;
    public final mfk Y;
    public final r92 Z;
    public final il0 a0;
    public final trd b0;
    public final r92 c0;
    public final iph d0;
    public final th3 e0;
    public final cvg f0;
    public final LinkedHashMap g0;
    public String h0;
    public final Object i0;
    public boolean j0;
    public final ArrayList k0;
    public final AtomicBoolean l0;
    public final bm0 m0;
    public final Application q;
    public final vv0 t;
    public final vg1 u;
    public final u54 v;
    public final it6 w;
    public final fsc x;
    public final k90 y;
    public final am3 z;

    public vkc(Application application, String str, vv0 vv0Var, vg1 vg1Var, u54 u54Var, it6 it6Var, fsc fscVar, k90 k90Var, am3 am3Var, gy0 gy0Var, v70 v70Var, m64 m64Var, lb5 lb5Var, aca acaVar, pq6 pq6Var, ty2 ty2Var, bm2 bm2Var, eji ejiVar, vz4 vz4Var, vz4 vz4Var2, ehd ehdVar, zkc zkcVar, sc4 sc4Var, sjc sjcVar, tq0 tq0Var, xw2 xw2Var, dvg dvgVar, jy1 jy1Var, dek dekVar, n9a n9aVar, hi2 hi2Var, g4d g4dVar, vjk vjkVar, zmi zmiVar, mfk mfkVar, r92 r92Var, il0 il0Var, trd trdVar, r92 r92Var2, iph iphVar, hi2 hi2Var2) {
        bg2 bg2Var = new bg2((byte) 5);
        Handler handler = new Handler(Looper.getMainLooper());
        new Handler(Looper.getMainLooper());
        it6Var.getClass();
        gy0 gy0Var2 = new gy0(application, it6Var);
        BackupManager backupManager = new BackupManager(application);
        th3 th3Var = th3.a;
        this.q = application;
        this.t = vv0Var;
        this.u = vg1Var;
        this.v = u54Var;
        this.w = it6Var;
        this.x = fscVar;
        this.y = k90Var;
        this.z = am3Var;
        this.A = gy0Var;
        this.B = v70Var;
        this.C = m64Var;
        this.D = bg2Var;
        this.E = lb5Var;
        this.F = acaVar;
        this.G = pq6Var;
        this.H = ty2Var;
        this.I = bm2Var;
        this.J = ejiVar;
        this.K = vz4Var;
        this.L = vz4Var2;
        this.M = zkcVar;
        this.N = handler;
        this.O = sc4Var;
        this.P = sjcVar;
        this.Q = jy1Var;
        this.R = dekVar;
        this.S = n9aVar;
        this.T = gy0Var2;
        this.U = backupManager;
        this.V = g4dVar;
        this.W = vjkVar;
        this.X = zmiVar;
        this.Y = mfkVar;
        this.Z = r92Var;
        this.a0 = il0Var;
        this.b0 = trdVar;
        this.c0 = r92Var2;
        this.d0 = iphVar;
        this.e0 = th3Var;
        this.f0 = new cvg(new kkc(this, (byte) 1));
        xw2 xw2Var2 = uk4.t;
        yk4 yk4Var = yk4.SECONDS;
        bki.d0(60, yk4Var);
        bki.d0(60, yk4Var);
        this.g0 = new LinkedHashMap();
        this.i0 = new Object();
        this.k0 = new ArrayList();
        this.l0 = new AtomicBoolean(false);
        this.m0 = new bm0(new b0(1, this, vkc.class, "dispatch", "dispatch(Lkotlin/jvm/functions/Function0;)V", 0, (byte) 10), new kkc(this, (byte) 2), new b0(1, iphVar, iph.class, "currentAccessToken", "currentAccessToken(Ljava/lang/String;)Ljava/lang/String;", 0, (byte) 11));
        it6Var.c(str);
        trdVar.f = this;
        ehd ehdVar2 = new ehd(this);
        synchronized (vg1Var) {
            vg1Var.t = ehdVar2;
        }
        vg1Var.u = new p26((Object) this, (byte) 20);
        vg1Var.r(0L);
        c(new kkc(this, (byte) 4));
        if (k90Var.f.q) {
            return;
        }
        qe8 qe8Var = qe8.WARNING;
        skc skcVar = new skc(qe8Var, (byte) 4);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                    return;
                }
                return;
            case 2:
                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                return;
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                    return;
                }
                return;
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                    return;
                }
                return;
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                    return;
                }
                return;
            case 6:
                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                return;
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                    return;
                }
                return;
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                    return;
                }
                return;
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                    return;
                }
                return;
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                    return;
                }
                return;
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                    return;
                }
                return;
            case 12:
                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                return;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                    return;
                }
                return;
            case 14:
                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                return;
            default:
                qp3.c();
                throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0195 A[Catch: all -> 0x01cf, DONT_GENERATE, TRY_LEAVE, TryCatch #2 {, blocks: (B:45:0x0192, B:46:0x0194, B:47:0x0195), top: B:75:0x0192 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:53:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x01cc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x01c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0192 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.fs7
    public final void a() {
        y82 y82Var;
        String strL;
        String str;
        boolean z;
        lz3 lz3Var;
        keg kegVar;
        ma0 ma0Var;
        synchronized (this) {
            y82Var = null;
            m(ykc.a(this.M.a(), null, true, 23));
        }
        qe8 qe8Var = qe8.DEBUG;
        ec ecVar = new ec(qe8Var, (byte) 29);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                    str = (String) ecVar.b();
                    Log.d(strL, str);
                }
                synchronized (this) {
                    synchronized (this.K) {
                        break;
                    }
                }
                this.y.g.set(true);
                z = this.y.f.u;
                if (z) {
                    return;
                }
                lz3Var = lz3.NONE;
                if (!z) {
                    fsc fscVar = this.x;
                    String strI = i();
                    fscVar.getClass();
                    lz3Var.getClass();
                    kegVar = (keg) fscVar.v;
                    ma0Var = new ma0(fscVar, y82Var, lz3Var, strI);
                    synchronized (kegVar) {
                        ma0Var.b();
                    }
                }
                e(lz3Var);
                return;
            case 2:
                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                synchronized (this) {
                    synchronized (this.K) {
                        this.y.g.set(true);
                        z = this.y.f.u;
                        if (z) {
                            lz3Var = lz3.NONE;
                            if (!z) {
                                fsc fscVar2 = this.x;
                                String strI2 = i();
                                fscVar2.getClass();
                                lz3Var.getClass();
                                kegVar = (keg) fscVar2.v;
                                ma0Var = new ma0(fscVar2, y82Var, lz3Var, strI2);
                                synchronized (kegVar) {
                                    ma0Var.b();
                                }
                            }
                            e(lz3Var);
                            return;
                        }
                        return;
                    }
                }
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                synchronized (this) {
                    synchronized (this.K) {
                        this.y.g.set(true);
                        z = this.y.f.u;
                        if (z) {
                            lz3Var = lz3.NONE;
                            if (!z) {
                                fsc fscVar3 = this.x;
                                String strI3 = i();
                                fscVar3.getClass();
                                lz3Var.getClass();
                                kegVar = (keg) fscVar3.v;
                                ma0Var = new ma0(fscVar3, y82Var, lz3Var, strI3);
                                synchronized (kegVar) {
                                    ma0Var.b();
                                }
                            }
                            e(lz3Var);
                            return;
                        }
                        return;
                    }
                }
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                synchronized (this) {
                    synchronized (this.K) {
                        this.y.g.set(true);
                        z = this.y.f.u;
                        if (z) {
                            lz3Var = lz3.NONE;
                            if (!z) {
                                fsc fscVar4 = this.x;
                                String strI4 = i();
                                fscVar4.getClass();
                                lz3Var.getClass();
                                kegVar = (keg) fscVar4.v;
                                ma0Var = new ma0(fscVar4, y82Var, lz3Var, strI4);
                                synchronized (kegVar) {
                                    ma0Var.b();
                                }
                            }
                            e(lz3Var);
                            return;
                        }
                        return;
                    }
                }
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                    str = (String) ecVar.b();
                    Log.d(strL, str);
                }
                synchronized (this) {
                    synchronized (this.K) {
                        this.y.g.set(true);
                        z = this.y.f.u;
                        if (z) {
                            lz3Var = lz3.NONE;
                            if (!z) {
                                fsc fscVar5 = this.x;
                                String strI5 = i();
                                fscVar5.getClass();
                                lz3Var.getClass();
                                kegVar = (keg) fscVar5.v;
                                ma0Var = new ma0(fscVar5, y82Var, lz3Var, strI5);
                                synchronized (kegVar) {
                                    ma0Var.b();
                                }
                            }
                            e(lz3Var);
                            return;
                        }
                        return;
                    }
                }
            case 6:
                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                synchronized (this) {
                    synchronized (this.K) {
                        this.y.g.set(true);
                        z = this.y.f.u;
                        if (z) {
                            lz3Var = lz3.NONE;
                            if (!z) {
                                fsc fscVar6 = this.x;
                                String strI6 = i();
                                fscVar6.getClass();
                                lz3Var.getClass();
                                kegVar = (keg) fscVar6.v;
                                ma0Var = new ma0(fscVar6, y82Var, lz3Var, strI6);
                                synchronized (kegVar) {
                                    ma0Var.b();
                                }
                            }
                            e(lz3Var);
                            return;
                        }
                        return;
                    }
                }
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                synchronized (this) {
                    synchronized (this.K) {
                        this.y.g.set(true);
                        z = this.y.f.u;
                        if (z) {
                            lz3Var = lz3.NONE;
                            if (!z) {
                                fsc fscVar7 = this.x;
                                String strI7 = i();
                                fscVar7.getClass();
                                lz3Var.getClass();
                                kegVar = (keg) fscVar7.v;
                                ma0Var = new ma0(fscVar7, y82Var, lz3Var, strI7);
                                synchronized (kegVar) {
                                    ma0Var.b();
                                }
                            }
                            e(lz3Var);
                            return;
                        }
                        return;
                    }
                }
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                    str = (String) ecVar.b();
                    Log.d(strL, str);
                }
                synchronized (this) {
                    synchronized (this.K) {
                        this.y.g.set(true);
                        z = this.y.f.u;
                        if (z) {
                            lz3Var = lz3.NONE;
                            if (!z) {
                                fsc fscVar8 = this.x;
                                String strI8 = i();
                                fscVar8.getClass();
                                lz3Var.getClass();
                                kegVar = (keg) fscVar8.v;
                                ma0Var = new ma0(fscVar8, y82Var, lz3Var, strI8);
                                synchronized (kegVar) {
                                    ma0Var.b();
                                }
                            }
                            e(lz3Var);
                            return;
                        }
                        return;
                    }
                }
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                    str = (String) ecVar.b();
                    Log.d(strL, str);
                }
                synchronized (this) {
                    synchronized (this.K) {
                        this.y.g.set(true);
                        z = this.y.f.u;
                        if (z) {
                            lz3Var = lz3.NONE;
                            if (!z) {
                                fsc fscVar9 = this.x;
                                String strI9 = i();
                                fscVar9.getClass();
                                lz3Var.getClass();
                                kegVar = (keg) fscVar9.v;
                                ma0Var = new ma0(fscVar9, y82Var, lz3Var, strI9);
                                synchronized (kegVar) {
                                    ma0Var.b();
                                }
                            }
                            e(lz3Var);
                            return;
                        }
                        return;
                    }
                }
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                synchronized (this) {
                    synchronized (this.K) {
                        this.y.g.set(true);
                        z = this.y.f.u;
                        if (z) {
                            lz3Var = lz3.NONE;
                            if (!z) {
                                fsc fscVar10 = this.x;
                                String strI10 = i();
                                fscVar10.getClass();
                                lz3Var.getClass();
                                kegVar = (keg) fscVar10.v;
                                ma0Var = new ma0(fscVar10, y82Var, lz3Var, strI10);
                                synchronized (kegVar) {
                                    ma0Var.b();
                                }
                            }
                            e(lz3Var);
                            return;
                        }
                        return;
                    }
                }
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                synchronized (this) {
                    synchronized (this.K) {
                        this.y.g.set(true);
                        z = this.y.f.u;
                        if (z) {
                            lz3Var = lz3.NONE;
                            if (!z) {
                                fsc fscVar11 = this.x;
                                String strI11 = i();
                                fscVar11.getClass();
                                lz3Var.getClass();
                                kegVar = (keg) fscVar11.v;
                                ma0Var = new ma0(fscVar11, y82Var, lz3Var, strI11);
                                synchronized (kegVar) {
                                    ma0Var.b();
                                }
                            }
                            e(lz3Var);
                            return;
                        }
                        return;
                    }
                }
            case 12:
                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                synchronized (this) {
                    synchronized (this.K) {
                        this.y.g.set(true);
                        z = this.y.f.u;
                        if (z) {
                            lz3Var = lz3.NONE;
                            if (!z) {
                                fsc fscVar12 = this.x;
                                String strI12 = i();
                                fscVar12.getClass();
                                lz3Var.getClass();
                                kegVar = (keg) fscVar12.v;
                                ma0Var = new ma0(fscVar12, y82Var, lz3Var, strI12);
                                synchronized (kegVar) {
                                    ma0Var.b();
                                }
                            }
                            e(lz3Var);
                            return;
                        }
                        return;
                    }
                }
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                synchronized (this) {
                    synchronized (this.K) {
                        this.y.g.set(true);
                        z = this.y.f.u;
                        if (z) {
                            lz3Var = lz3.NONE;
                            if (!z) {
                                fsc fscVar13 = this.x;
                                String strI13 = i();
                                fscVar13.getClass();
                                lz3Var.getClass();
                                kegVar = (keg) fscVar13.v;
                                ma0Var = new ma0(fscVar13, y82Var, lz3Var, strI13);
                                synchronized (kegVar) {
                                    ma0Var.b();
                                }
                            }
                            e(lz3Var);
                            return;
                        }
                        return;
                    }
                }
            case 14:
                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                synchronized (this) {
                    synchronized (this.K) {
                        this.y.g.set(true);
                        z = this.y.f.u;
                        if (z) {
                            lz3Var = lz3.NONE;
                            if (!z) {
                                fsc fscVar14 = this.x;
                                String strI14 = i();
                                fscVar14.getClass();
                                lz3Var.getClass();
                                kegVar = (keg) fscVar14.v;
                                ma0Var = new ma0(fscVar14, y82Var, lz3Var, strI14);
                                synchronized (kegVar) {
                                    ma0Var.b();
                                }
                            }
                            e(lz3Var);
                            return;
                        }
                        return;
                    }
                }
            default:
                qp3.c();
                return;
        }
    }

    @Override // defpackage.fs7
    public final void b() {
        String strL;
        String str;
        j1d j1dVar = new j1d();
        synchronized (this) {
            j1dVar.q = this.M.a().c;
            m(ykc.a(this.M.a(), null, false, 7));
        }
        qe8 qe8Var = qe8.DEBUG;
        ji1 ji1Var = new ji1(qe8Var, (byte) 4);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                    str = (String) ji1Var.b();
                    Log.d(strL, str);
                }
                this.y.g.set(false);
                this.O.a(new qs(new f6a((Object) this, (Object) j1dVar, (byte) 5), (byte) 7), lz3.NONE);
                return;
            case 2:
                Log.e("[Purchases] - ERROR", (String) ji1Var.b());
                this.y.g.set(false);
                this.O.a(new qs(new f6a((Object) this, (Object) j1dVar, (byte) 5), (byte) 7), lz3.NONE);
                return;
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                }
                this.y.g.set(false);
                this.O.a(new qs(new f6a((Object) this, (Object) j1dVar, (byte) 5), (byte) 7), lz3.NONE);
                return;
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                }
                this.y.g.set(false);
                this.O.a(new qs(new f6a((Object) this, (Object) j1dVar, (byte) 5), (byte) 7), lz3.NONE);
                return;
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                    str = (String) ji1Var.b();
                    Log.d(strL, str);
                }
                this.y.g.set(false);
                this.O.a(new qs(new f6a((Object) this, (Object) j1dVar, (byte) 5), (byte) 7), lz3.NONE);
                return;
            case 6:
                Log.e("[Purchases] - ERROR", (String) ji1Var.b());
                this.y.g.set(false);
                this.O.a(new qs(new f6a((Object) this, (Object) j1dVar, (byte) 5), (byte) 7), lz3.NONE);
                return;
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                }
                this.y.g.set(false);
                this.O.a(new qs(new f6a((Object) this, (Object) j1dVar, (byte) 5), (byte) 7), lz3.NONE);
                return;
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                    str = (String) ji1Var.b();
                    Log.d(strL, str);
                }
                this.y.g.set(false);
                this.O.a(new qs(new f6a((Object) this, (Object) j1dVar, (byte) 5), (byte) 7), lz3.NONE);
                return;
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                    str = (String) ji1Var.b();
                    Log.d(strL, str);
                }
                this.y.g.set(false);
                this.O.a(new qs(new f6a((Object) this, (Object) j1dVar, (byte) 5), (byte) 7), lz3.NONE);
                return;
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                }
                this.y.g.set(false);
                this.O.a(new qs(new f6a((Object) this, (Object) j1dVar, (byte) 5), (byte) 7), lz3.NONE);
                return;
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                }
                this.y.g.set(false);
                this.O.a(new qs(new f6a((Object) this, (Object) j1dVar, (byte) 5), (byte) 7), lz3.NONE);
                return;
            case 12:
                Log.e("[Purchases] - ERROR", (String) ji1Var.b());
                this.y.g.set(false);
                this.O.a(new qs(new f6a((Object) this, (Object) j1dVar, (byte) 5), (byte) 7), lz3.NONE);
                return;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                }
                this.y.g.set(false);
                this.O.a(new qs(new f6a((Object) this, (Object) j1dVar, (byte) 5), (byte) 7), lz3.NONE);
                return;
            case 14:
                Log.e("[Purchases] - ERROR", (String) ji1Var.b());
                this.y.g.set(false);
                this.O.a(new qs(new f6a((Object) this, (Object) j1dVar, (byte) 5), (byte) 7), lz3.NONE);
                return;
            default:
                qp3.c();
                return;
        }
    }

    public final void c(et5 et5Var) {
        if (e77.i(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            et5Var.b();
            return;
        }
        Handler handler = this.N;
        if (handler == null) {
            handler = new Handler(Looper.getMainLooper());
        }
        handler.post(new qs(et5Var, (byte) 6));
    }

    public final void d(vic vicVar, ujc ujcVar) {
        c(new d8c(vicVar, ujcVar, (byte) 8));
    }

    public final void e(lz3 lz3Var) {
        byte b;
        if (this.y.f.u) {
            return;
        }
        vz4 vz4Var = this.K;
        synchronized (vz4Var) {
            lz3Var.getClass();
            b = 12;
            vz4.a(vz4Var, new tt(vz4Var, lz3Var, b));
        }
        vz4 vz4Var2 = this.L;
        synchronized (vz4Var2) {
            vz4.a(vz4Var2, new tt(vz4Var2, lz3Var, b));
        }
    }

    public final boolean f() {
        boolean z;
        synchronized (this) {
            this.M.a();
        }
        it6 it6Var = this.w;
        synchronized (it6Var) {
            z = it6Var.h(it6Var.f()) || e77.i(it6Var.a.k(), it6Var.a.n());
        }
        return z;
    }

    public final List g() {
        List listY1;
        synchronized (this) {
            Map map = this.M.a().a;
            ykc ykcVarA = this.M.a();
            Map map2 = Collections.EMPTY_MAP;
            map2.getClass();
            m(ykc.a(ykcVarA, map2, false, 29));
            listY1 = ql2.y1(map.values());
        }
        return listY1;
    }

    public final void h() {
        zkc zkcVar = this.M;
        zkcVar.a();
        m(ykc.a(zkcVar.a(), null, false, 27));
    }

    public final synchronized String i() {
        return this.w.f();
    }

    public final void j(Set set, Set set2, List list, Date date, j27 j27Var) {
        if (date == null) {
            m64 m64Var = this.C;
            if (m64Var != null) {
                e64 e64Var = e64.GET_PRODUCTS_STARTED;
                Map mapSingletonMap = Collections.singletonMap("requested_product_ids", set);
                mapSingletonMap.getClass();
                m64Var.c(e64Var, mapSingletonMap);
            }
            this.D.getClass();
            date = new Date();
        }
        Date date2 = date;
        Set setC1 = ql2.C1(set2);
        ntb ntbVar = (ntb) ql2.L0(setC1);
        if (ntbVar != null) {
            setC1.remove(ntbVar);
        } else {
            ntbVar = null;
        }
        if (ntbVar != null) {
            this.u.o(ntbVar, set, new t9((Object) this, (Object) set, (Object) setC1, (Object) list, (Object) date2, (Object) j27Var, (byte) 15), new gyb((Object) this, (Object) date2, (Object) set, (Object) j27Var, (byte) 3));
        } else {
            ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((oag) it.next()).getId());
            }
            p(date2, set, cce.l0(set, ql2.D1(arrayList)), null);
            j27Var.G(list);
        }
    }

    public final vic k(String str, vic vicVar) {
        vic vicVar2;
        synchronized (this) {
            vic vicVar3 = (vic) this.M.a().a.get(str);
            vicVar2 = null;
            if (vicVar3 != null) {
                if (vicVar3 != vicVar) {
                    vicVar3 = null;
                }
                if (vicVar3 != null) {
                    ykc ykcVarA = this.M.a();
                    Map map = this.M.a().a;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : map.entrySet()) {
                        if (!e77.i(entry.getKey(), str)) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    m(ykc.a(ykcVarA, linkedHashMap, false, 29));
                    vicVar2 = vicVar3;
                }
            }
        }
        return vicVar2;
    }

    public final void l(blc blcVar) {
        o46 o46Var = blcVar instanceof o46 ? (o46) blcVar : null;
        if (o46Var == null) {
            return;
        }
        synchronized (this) {
            LinkedHashMap linkedHashMap = this.g0;
            String strA = o46Var.a();
            Object linkedHashSet = linkedHashMap.get(strA);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet();
                linkedHashMap.put(strA, linkedHashSet);
            }
            ((Set) linkedHashSet).add(xcg.t1(o46Var.c(), ':'));
        }
    }

    public final void m(ykc ykcVar) {
        zkc zkcVar = this.M;
        synchronized (zkcVar) {
            zkcVar.a = ykcVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:45:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:49:0x01f8 A[Catch: all -> 0x0411, TryCatch #0 {, blocks: (B:47:0x01f2, B:49:0x01f8, B:50:0x0206, B:51:0x0209, B:52:0x020e, B:53:0x020f, B:54:0x021c, B:56:0x0226, B:57:0x0241, B:58:0x024e, B:60:0x0258, B:61:0x0273, B:63:0x027d, B:64:0x0298, B:66:0x02a2, B:87:0x03a4, B:67:0x02ba, B:69:0x02c4, B:70:0x02dc, B:72:0x02e6, B:73:0x0301, B:74:0x030e, B:76:0x0318, B:77:0x0330, B:79:0x033a, B:80:0x0354, B:82:0x035e, B:83:0x0378, B:84:0x0384, B:86:0x038e, B:88:0x03a7, B:90:0x03ba), top: B:102:0x01f2 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0209 A[Catch: all -> 0x0411, TryCatch #0 {, blocks: (B:47:0x01f2, B:49:0x01f8, B:50:0x0206, B:51:0x0209, B:52:0x020e, B:53:0x020f, B:54:0x021c, B:56:0x0226, B:57:0x0241, B:58:0x024e, B:60:0x0258, B:61:0x0273, B:63:0x027d, B:64:0x0298, B:66:0x02a2, B:87:0x03a4, B:67:0x02ba, B:69:0x02c4, B:70:0x02dc, B:72:0x02e6, B:73:0x0301, B:74:0x030e, B:76:0x0318, B:77:0x0330, B:79:0x033a, B:80:0x0354, B:82:0x035e, B:83:0x0378, B:84:0x0384, B:86:0x038e, B:88:0x03a7, B:90:0x03ba), top: B:102:0x01f2 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x020f A[Catch: all -> 0x0411, TryCatch #0 {, blocks: (B:47:0x01f2, B:49:0x01f8, B:50:0x0206, B:51:0x0209, B:52:0x020e, B:53:0x020f, B:54:0x021c, B:56:0x0226, B:57:0x0241, B:58:0x024e, B:60:0x0258, B:61:0x0273, B:63:0x027d, B:64:0x0298, B:66:0x02a2, B:87:0x03a4, B:67:0x02ba, B:69:0x02c4, B:70:0x02dc, B:72:0x02e6, B:73:0x0301, B:74:0x030e, B:76:0x0318, B:77:0x0330, B:79:0x033a, B:80:0x0354, B:82:0x035e, B:83:0x0378, B:84:0x0384, B:86:0x038e, B:88:0x03a7, B:90:0x03ba), top: B:102:0x01f2 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x021c A[Catch: all -> 0x0411, TryCatch #0 {, blocks: (B:47:0x01f2, B:49:0x01f8, B:50:0x0206, B:51:0x0209, B:52:0x020e, B:53:0x020f, B:54:0x021c, B:56:0x0226, B:57:0x0241, B:58:0x024e, B:60:0x0258, B:61:0x0273, B:63:0x027d, B:64:0x0298, B:66:0x02a2, B:87:0x03a4, B:67:0x02ba, B:69:0x02c4, B:70:0x02dc, B:72:0x02e6, B:73:0x0301, B:74:0x030e, B:76:0x0318, B:77:0x0330, B:79:0x033a, B:80:0x0354, B:82:0x035e, B:83:0x0378, B:84:0x0384, B:86:0x038e, B:88:0x03a7, B:90:0x03ba), top: B:102:0x01f2 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0226 A[Catch: all -> 0x0411, TryCatch #0 {, blocks: (B:47:0x01f2, B:49:0x01f8, B:50:0x0206, B:51:0x0209, B:52:0x020e, B:53:0x020f, B:54:0x021c, B:56:0x0226, B:57:0x0241, B:58:0x024e, B:60:0x0258, B:61:0x0273, B:63:0x027d, B:64:0x0298, B:66:0x02a2, B:87:0x03a4, B:67:0x02ba, B:69:0x02c4, B:70:0x02dc, B:72:0x02e6, B:73:0x0301, B:74:0x030e, B:76:0x0318, B:77:0x0330, B:79:0x033a, B:80:0x0354, B:82:0x035e, B:83:0x0378, B:84:0x0384, B:86:0x038e, B:88:0x03a7, B:90:0x03ba), top: B:102:0x01f2 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0241 A[Catch: all -> 0x0411, TryCatch #0 {, blocks: (B:47:0x01f2, B:49:0x01f8, B:50:0x0206, B:51:0x0209, B:52:0x020e, B:53:0x020f, B:54:0x021c, B:56:0x0226, B:57:0x0241, B:58:0x024e, B:60:0x0258, B:61:0x0273, B:63:0x027d, B:64:0x0298, B:66:0x02a2, B:87:0x03a4, B:67:0x02ba, B:69:0x02c4, B:70:0x02dc, B:72:0x02e6, B:73:0x0301, B:74:0x030e, B:76:0x0318, B:77:0x0330, B:79:0x033a, B:80:0x0354, B:82:0x035e, B:83:0x0378, B:84:0x0384, B:86:0x038e, B:88:0x03a7, B:90:0x03ba), top: B:102:0x01f2 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x024e A[Catch: all -> 0x0411, TryCatch #0 {, blocks: (B:47:0x01f2, B:49:0x01f8, B:50:0x0206, B:51:0x0209, B:52:0x020e, B:53:0x020f, B:54:0x021c, B:56:0x0226, B:57:0x0241, B:58:0x024e, B:60:0x0258, B:61:0x0273, B:63:0x027d, B:64:0x0298, B:66:0x02a2, B:87:0x03a4, B:67:0x02ba, B:69:0x02c4, B:70:0x02dc, B:72:0x02e6, B:73:0x0301, B:74:0x030e, B:76:0x0318, B:77:0x0330, B:79:0x033a, B:80:0x0354, B:82:0x035e, B:83:0x0378, B:84:0x0384, B:86:0x038e, B:88:0x03a7, B:90:0x03ba), top: B:102:0x01f2 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0258 A[Catch: all -> 0x0411, TryCatch #0 {, blocks: (B:47:0x01f2, B:49:0x01f8, B:50:0x0206, B:51:0x0209, B:52:0x020e, B:53:0x020f, B:54:0x021c, B:56:0x0226, B:57:0x0241, B:58:0x024e, B:60:0x0258, B:61:0x0273, B:63:0x027d, B:64:0x0298, B:66:0x02a2, B:87:0x03a4, B:67:0x02ba, B:69:0x02c4, B:70:0x02dc, B:72:0x02e6, B:73:0x0301, B:74:0x030e, B:76:0x0318, B:77:0x0330, B:79:0x033a, B:80:0x0354, B:82:0x035e, B:83:0x0378, B:84:0x0384, B:86:0x038e, B:88:0x03a7, B:90:0x03ba), top: B:102:0x01f2 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0273 A[Catch: all -> 0x0411, TryCatch #0 {, blocks: (B:47:0x01f2, B:49:0x01f8, B:50:0x0206, B:51:0x0209, B:52:0x020e, B:53:0x020f, B:54:0x021c, B:56:0x0226, B:57:0x0241, B:58:0x024e, B:60:0x0258, B:61:0x0273, B:63:0x027d, B:64:0x0298, B:66:0x02a2, B:87:0x03a4, B:67:0x02ba, B:69:0x02c4, B:70:0x02dc, B:72:0x02e6, B:73:0x0301, B:74:0x030e, B:76:0x0318, B:77:0x0330, B:79:0x033a, B:80:0x0354, B:82:0x035e, B:83:0x0378, B:84:0x0384, B:86:0x038e, B:88:0x03a7, B:90:0x03ba), top: B:102:0x01f2 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x027d A[Catch: all -> 0x0411, TryCatch #0 {, blocks: (B:47:0x01f2, B:49:0x01f8, B:50:0x0206, B:51:0x0209, B:52:0x020e, B:53:0x020f, B:54:0x021c, B:56:0x0226, B:57:0x0241, B:58:0x024e, B:60:0x0258, B:61:0x0273, B:63:0x027d, B:64:0x0298, B:66:0x02a2, B:87:0x03a4, B:67:0x02ba, B:69:0x02c4, B:70:0x02dc, B:72:0x02e6, B:73:0x0301, B:74:0x030e, B:76:0x0318, B:77:0x0330, B:79:0x033a, B:80:0x0354, B:82:0x035e, B:83:0x0378, B:84:0x0384, B:86:0x038e, B:88:0x03a7, B:90:0x03ba), top: B:102:0x01f2 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0298 A[Catch: all -> 0x0411, TryCatch #0 {, blocks: (B:47:0x01f2, B:49:0x01f8, B:50:0x0206, B:51:0x0209, B:52:0x020e, B:53:0x020f, B:54:0x021c, B:56:0x0226, B:57:0x0241, B:58:0x024e, B:60:0x0258, B:61:0x0273, B:63:0x027d, B:64:0x0298, B:66:0x02a2, B:87:0x03a4, B:67:0x02ba, B:69:0x02c4, B:70:0x02dc, B:72:0x02e6, B:73:0x0301, B:74:0x030e, B:76:0x0318, B:77:0x0330, B:79:0x033a, B:80:0x0354, B:82:0x035e, B:83:0x0378, B:84:0x0384, B:86:0x038e, B:88:0x03a7, B:90:0x03ba), top: B:102:0x01f2 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x02a2 A[Catch: all -> 0x0411, TryCatch #0 {, blocks: (B:47:0x01f2, B:49:0x01f8, B:50:0x0206, B:51:0x0209, B:52:0x020e, B:53:0x020f, B:54:0x021c, B:56:0x0226, B:57:0x0241, B:58:0x024e, B:60:0x0258, B:61:0x0273, B:63:0x027d, B:64:0x0298, B:66:0x02a2, B:87:0x03a4, B:67:0x02ba, B:69:0x02c4, B:70:0x02dc, B:72:0x02e6, B:73:0x0301, B:74:0x030e, B:76:0x0318, B:77:0x0330, B:79:0x033a, B:80:0x0354, B:82:0x035e, B:83:0x0378, B:84:0x0384, B:86:0x038e, B:88:0x03a7, B:90:0x03ba), top: B:102:0x01f2 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x02ba A[Catch: all -> 0x0411, TryCatch #0 {, blocks: (B:47:0x01f2, B:49:0x01f8, B:50:0x0206, B:51:0x0209, B:52:0x020e, B:53:0x020f, B:54:0x021c, B:56:0x0226, B:57:0x0241, B:58:0x024e, B:60:0x0258, B:61:0x0273, B:63:0x027d, B:64:0x0298, B:66:0x02a2, B:87:0x03a4, B:67:0x02ba, B:69:0x02c4, B:70:0x02dc, B:72:0x02e6, B:73:0x0301, B:74:0x030e, B:76:0x0318, B:77:0x0330, B:79:0x033a, B:80:0x0354, B:82:0x035e, B:83:0x0378, B:84:0x0384, B:86:0x038e, B:88:0x03a7, B:90:0x03ba), top: B:102:0x01f2 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x02c4 A[Catch: all -> 0x0411, TryCatch #0 {, blocks: (B:47:0x01f2, B:49:0x01f8, B:50:0x0206, B:51:0x0209, B:52:0x020e, B:53:0x020f, B:54:0x021c, B:56:0x0226, B:57:0x0241, B:58:0x024e, B:60:0x0258, B:61:0x0273, B:63:0x027d, B:64:0x0298, B:66:0x02a2, B:87:0x03a4, B:67:0x02ba, B:69:0x02c4, B:70:0x02dc, B:72:0x02e6, B:73:0x0301, B:74:0x030e, B:76:0x0318, B:77:0x0330, B:79:0x033a, B:80:0x0354, B:82:0x035e, B:83:0x0378, B:84:0x0384, B:86:0x038e, B:88:0x03a7, B:90:0x03ba), top: B:102:0x01f2 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x02dc A[Catch: all -> 0x0411, TryCatch #0 {, blocks: (B:47:0x01f2, B:49:0x01f8, B:50:0x0206, B:51:0x0209, B:52:0x020e, B:53:0x020f, B:54:0x021c, B:56:0x0226, B:57:0x0241, B:58:0x024e, B:60:0x0258, B:61:0x0273, B:63:0x027d, B:64:0x0298, B:66:0x02a2, B:87:0x03a4, B:67:0x02ba, B:69:0x02c4, B:70:0x02dc, B:72:0x02e6, B:73:0x0301, B:74:0x030e, B:76:0x0318, B:77:0x0330, B:79:0x033a, B:80:0x0354, B:82:0x035e, B:83:0x0378, B:84:0x0384, B:86:0x038e, B:88:0x03a7, B:90:0x03ba), top: B:102:0x01f2 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x02e6 A[Catch: all -> 0x0411, TryCatch #0 {, blocks: (B:47:0x01f2, B:49:0x01f8, B:50:0x0206, B:51:0x0209, B:52:0x020e, B:53:0x020f, B:54:0x021c, B:56:0x0226, B:57:0x0241, B:58:0x024e, B:60:0x0258, B:61:0x0273, B:63:0x027d, B:64:0x0298, B:66:0x02a2, B:87:0x03a4, B:67:0x02ba, B:69:0x02c4, B:70:0x02dc, B:72:0x02e6, B:73:0x0301, B:74:0x030e, B:76:0x0318, B:77:0x0330, B:79:0x033a, B:80:0x0354, B:82:0x035e, B:83:0x0378, B:84:0x0384, B:86:0x038e, B:88:0x03a7, B:90:0x03ba), top: B:102:0x01f2 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0301 A[Catch: all -> 0x0411, TryCatch #0 {, blocks: (B:47:0x01f2, B:49:0x01f8, B:50:0x0206, B:51:0x0209, B:52:0x020e, B:53:0x020f, B:54:0x021c, B:56:0x0226, B:57:0x0241, B:58:0x024e, B:60:0x0258, B:61:0x0273, B:63:0x027d, B:64:0x0298, B:66:0x02a2, B:87:0x03a4, B:67:0x02ba, B:69:0x02c4, B:70:0x02dc, B:72:0x02e6, B:73:0x0301, B:74:0x030e, B:76:0x0318, B:77:0x0330, B:79:0x033a, B:80:0x0354, B:82:0x035e, B:83:0x0378, B:84:0x0384, B:86:0x038e, B:88:0x03a7, B:90:0x03ba), top: B:102:0x01f2 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x030e A[Catch: all -> 0x0411, TryCatch #0 {, blocks: (B:47:0x01f2, B:49:0x01f8, B:50:0x0206, B:51:0x0209, B:52:0x020e, B:53:0x020f, B:54:0x021c, B:56:0x0226, B:57:0x0241, B:58:0x024e, B:60:0x0258, B:61:0x0273, B:63:0x027d, B:64:0x0298, B:66:0x02a2, B:87:0x03a4, B:67:0x02ba, B:69:0x02c4, B:70:0x02dc, B:72:0x02e6, B:73:0x0301, B:74:0x030e, B:76:0x0318, B:77:0x0330, B:79:0x033a, B:80:0x0354, B:82:0x035e, B:83:0x0378, B:84:0x0384, B:86:0x038e, B:88:0x03a7, B:90:0x03ba), top: B:102:0x01f2 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0318 A[Catch: all -> 0x0411, TryCatch #0 {, blocks: (B:47:0x01f2, B:49:0x01f8, B:50:0x0206, B:51:0x0209, B:52:0x020e, B:53:0x020f, B:54:0x021c, B:56:0x0226, B:57:0x0241, B:58:0x024e, B:60:0x0258, B:61:0x0273, B:63:0x027d, B:64:0x0298, B:66:0x02a2, B:87:0x03a4, B:67:0x02ba, B:69:0x02c4, B:70:0x02dc, B:72:0x02e6, B:73:0x0301, B:74:0x030e, B:76:0x0318, B:77:0x0330, B:79:0x033a, B:80:0x0354, B:82:0x035e, B:83:0x0378, B:84:0x0384, B:86:0x038e, B:88:0x03a7, B:90:0x03ba), top: B:102:0x01f2 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0330 A[Catch: all -> 0x0411, TryCatch #0 {, blocks: (B:47:0x01f2, B:49:0x01f8, B:50:0x0206, B:51:0x0209, B:52:0x020e, B:53:0x020f, B:54:0x021c, B:56:0x0226, B:57:0x0241, B:58:0x024e, B:60:0x0258, B:61:0x0273, B:63:0x027d, B:64:0x0298, B:66:0x02a2, B:87:0x03a4, B:67:0x02ba, B:69:0x02c4, B:70:0x02dc, B:72:0x02e6, B:73:0x0301, B:74:0x030e, B:76:0x0318, B:77:0x0330, B:79:0x033a, B:80:0x0354, B:82:0x035e, B:83:0x0378, B:84:0x0384, B:86:0x038e, B:88:0x03a7, B:90:0x03ba), top: B:102:0x01f2 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x033a A[Catch: all -> 0x0411, TryCatch #0 {, blocks: (B:47:0x01f2, B:49:0x01f8, B:50:0x0206, B:51:0x0209, B:52:0x020e, B:53:0x020f, B:54:0x021c, B:56:0x0226, B:57:0x0241, B:58:0x024e, B:60:0x0258, B:61:0x0273, B:63:0x027d, B:64:0x0298, B:66:0x02a2, B:87:0x03a4, B:67:0x02ba, B:69:0x02c4, B:70:0x02dc, B:72:0x02e6, B:73:0x0301, B:74:0x030e, B:76:0x0318, B:77:0x0330, B:79:0x033a, B:80:0x0354, B:82:0x035e, B:83:0x0378, B:84:0x0384, B:86:0x038e, B:88:0x03a7, B:90:0x03ba), top: B:102:0x01f2 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0354 A[Catch: all -> 0x0411, TryCatch #0 {, blocks: (B:47:0x01f2, B:49:0x01f8, B:50:0x0206, B:51:0x0209, B:52:0x020e, B:53:0x020f, B:54:0x021c, B:56:0x0226, B:57:0x0241, B:58:0x024e, B:60:0x0258, B:61:0x0273, B:63:0x027d, B:64:0x0298, B:66:0x02a2, B:87:0x03a4, B:67:0x02ba, B:69:0x02c4, B:70:0x02dc, B:72:0x02e6, B:73:0x0301, B:74:0x030e, B:76:0x0318, B:77:0x0330, B:79:0x033a, B:80:0x0354, B:82:0x035e, B:83:0x0378, B:84:0x0384, B:86:0x038e, B:88:0x03a7, B:90:0x03ba), top: B:102:0x01f2 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x035e A[Catch: all -> 0x0411, TryCatch #0 {, blocks: (B:47:0x01f2, B:49:0x01f8, B:50:0x0206, B:51:0x0209, B:52:0x020e, B:53:0x020f, B:54:0x021c, B:56:0x0226, B:57:0x0241, B:58:0x024e, B:60:0x0258, B:61:0x0273, B:63:0x027d, B:64:0x0298, B:66:0x02a2, B:87:0x03a4, B:67:0x02ba, B:69:0x02c4, B:70:0x02dc, B:72:0x02e6, B:73:0x0301, B:74:0x030e, B:76:0x0318, B:77:0x0330, B:79:0x033a, B:80:0x0354, B:82:0x035e, B:83:0x0378, B:84:0x0384, B:86:0x038e, B:88:0x03a7, B:90:0x03ba), top: B:102:0x01f2 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0378 A[Catch: all -> 0x0411, TryCatch #0 {, blocks: (B:47:0x01f2, B:49:0x01f8, B:50:0x0206, B:51:0x0209, B:52:0x020e, B:53:0x020f, B:54:0x021c, B:56:0x0226, B:57:0x0241, B:58:0x024e, B:60:0x0258, B:61:0x0273, B:63:0x027d, B:64:0x0298, B:66:0x02a2, B:87:0x03a4, B:67:0x02ba, B:69:0x02c4, B:70:0x02dc, B:72:0x02e6, B:73:0x0301, B:74:0x030e, B:76:0x0318, B:77:0x0330, B:79:0x033a, B:80:0x0354, B:82:0x035e, B:83:0x0378, B:84:0x0384, B:86:0x038e, B:88:0x03a7, B:90:0x03ba), top: B:102:0x01f2 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0384 A[Catch: all -> 0x0411, TryCatch #0 {, blocks: (B:47:0x01f2, B:49:0x01f8, B:50:0x0206, B:51:0x0209, B:52:0x020e, B:53:0x020f, B:54:0x021c, B:56:0x0226, B:57:0x0241, B:58:0x024e, B:60:0x0258, B:61:0x0273, B:63:0x027d, B:64:0x0298, B:66:0x02a2, B:87:0x03a4, B:67:0x02ba, B:69:0x02c4, B:70:0x02dc, B:72:0x02e6, B:73:0x0301, B:74:0x030e, B:76:0x0318, B:77:0x0330, B:79:0x033a, B:80:0x0354, B:82:0x035e, B:83:0x0378, B:84:0x0384, B:86:0x038e, B:88:0x03a7, B:90:0x03ba), top: B:102:0x01f2 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x038e A[Catch: all -> 0x0411, TryCatch #0 {, blocks: (B:47:0x01f2, B:49:0x01f8, B:50:0x0206, B:51:0x0209, B:52:0x020e, B:53:0x020f, B:54:0x021c, B:56:0x0226, B:57:0x0241, B:58:0x024e, B:60:0x0258, B:61:0x0273, B:63:0x027d, B:64:0x0298, B:66:0x02a2, B:87:0x03a4, B:67:0x02ba, B:69:0x02c4, B:70:0x02dc, B:72:0x02e6, B:73:0x0301, B:74:0x030e, B:76:0x0318, B:77:0x0330, B:79:0x033a, B:80:0x0354, B:82:0x035e, B:83:0x0378, B:84:0x0384, B:86:0x038e, B:88:0x03a7, B:90:0x03ba), top: B:102:0x01f2 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x03ba A[Catch: all -> 0x0411, TRY_LEAVE, TryCatch #0 {, blocks: (B:47:0x01f2, B:49:0x01f8, B:50:0x0206, B:51:0x0209, B:52:0x020e, B:53:0x020f, B:54:0x021c, B:56:0x0226, B:57:0x0241, B:58:0x024e, B:60:0x0258, B:61:0x0273, B:63:0x027d, B:64:0x0298, B:66:0x02a2, B:87:0x03a4, B:67:0x02ba, B:69:0x02c4, B:70:0x02dc, B:72:0x02e6, B:73:0x0301, B:74:0x030e, B:76:0x0318, B:77:0x0330, B:79:0x033a, B:80:0x0354, B:82:0x035e, B:83:0x0378, B:84:0x0384, B:86:0x038e, B:88:0x03a7, B:90:0x03ba), top: B:102:0x01f2 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:95:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:97:0x0402  */
    /* JADX WARN: Instruction removed from duplicated block: B:56:0x0226, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x0258, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x027d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:66:0x02a2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:69:0x02c4, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x02e6, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x0318, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:79:0x033a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:82:0x035e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:86:0x038e, please report this as an issue */
    public final void n(Activity activity, blc blcVar, hqb hqbVar, Boolean bool, s78 s78Var) {
        int[] iArr;
        String strL;
        String str;
        Date date;
        vic qkcVar;
        String strF;
        qe8 qe8Var;
        skc skcVar;
        se8 se8Var;
        String str2;
        String str3;
        se8 se8Var2;
        se8 se8Var3;
        se8 se8Var4;
        se8 se8Var5;
        se8 se8Var6;
        se8 se8Var7;
        se8 se8Var8;
        se8 se8Var9;
        se8 se8Var10;
        qe8 qe8Var2 = qe8.PURCHASE;
        ah0 ah0Var = new ah0(qe8Var2, blcVar, hqbVar, (byte) 18);
        int[] iArr2 = ye8.a;
        switch (iArr2[qe8Var2.ordinal()]) {
            case 1:
                iArr = iArr2;
                se8 se8Var11 = se8.DEBUG;
                if (m23.a.compareTo(se8Var11) <= 0) {
                    strL = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                    str = (String) ah0Var.b();
                    Log.d(strL, str);
                }
                r(blcVar.a(), blcVar.b());
                this.D.getClass();
                date = new Date();
                if (this.C == null) {
                    qkcVar = s78Var;
                } else {
                    qkcVar = new qkc(this, blcVar, date, s78Var);
                }
                synchronized (this) {
                    if (!this.y.k) {
                        qe8Var = qe8.WARNING;
                        skcVar = new skc(qe8Var, (byte) 6);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str2 = "[Purchases] - " + se8Var.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str2 = "[Purchases] - " + se8Var4.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str2 = "[Purchases] - " + se8Var6.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str2 = "[Purchases] - " + se8Var7.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                throw new wv2();
                        }
                    }
                    if (this.M.a().a.containsKey(blcVar.a())) {
                        strF = null;
                    } else {
                        Map mapSingletonMap = Collections.singletonMap(blcVar.a(), new pkc(qkcVar));
                        mapSingletonMap.getClass();
                        m(ykc.a(this.M.a(), jk8.W(this.M.a().a, mapSingletonMap), false, 29));
                        l(blcVar);
                        strF = this.w.f();
                    }
                }
                if (strF != null) {
                    this.u.m(activity, strF, blcVar, null, hqbVar, bool);
                    return;
                }
                ujc ujcVar = new ujc(wjc.OperationAlreadyInProgressError, null);
                ayc.w(ujcVar);
                d(qkcVar, ujcVar);
                return;
            case 2:
                iArr = iArr2;
                Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                r(blcVar.a(), blcVar.b());
                this.D.getClass();
                date = new Date();
                if (this.C == null) {
                    qkcVar = s78Var;
                } else {
                    qkcVar = new qkc(this, blcVar, date, s78Var);
                }
                synchronized (this) {
                    if (!this.y.k) {
                        qe8Var = qe8.WARNING;
                        skcVar = new skc(qe8Var, (byte) 6);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str2 = "[Purchases] - " + se8Var.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str2 = "[Purchases] - " + se8Var4.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str2 = "[Purchases] - " + se8Var6.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str2 = "[Purchases] - " + se8Var7.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                throw new wv2();
                        }
                    }
                    if (this.M.a().a.containsKey(blcVar.a())) {
                        Map mapSingletonMap2 = Collections.singletonMap(blcVar.a(), new pkc(qkcVar));
                        mapSingletonMap2.getClass();
                        m(ykc.a(this.M.a(), jk8.W(this.M.a().a, mapSingletonMap2), false, 29));
                        l(blcVar);
                        strF = this.w.f();
                    } else {
                        strF = null;
                    }
                    if (strF != null) {
                        this.u.m(activity, strF, blcVar, null, hqbVar, bool);
                        return;
                    }
                    ujc ujcVar2 = new ujc(wjc.OperationAlreadyInProgressError, null);
                    ayc.w(ujcVar2);
                    d(qkcVar, ujcVar2);
                    return;
                }
            case 3:
                iArr = iArr2;
                se8 se8Var12 = se8.WARN;
                if (m23.a.compareTo(se8Var12) <= 0) {
                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                }
                r(blcVar.a(), blcVar.b());
                this.D.getClass();
                date = new Date();
                if (this.C == null) {
                    qkcVar = s78Var;
                } else {
                    qkcVar = new qkc(this, blcVar, date, s78Var);
                }
                synchronized (this) {
                    if (!this.y.k) {
                        qe8Var = qe8.WARNING;
                        skcVar = new skc(qe8Var, (byte) 6);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str2 = "[Purchases] - " + se8Var.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str2 = "[Purchases] - " + se8Var4.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str2 = "[Purchases] - " + se8Var6.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str2 = "[Purchases] - " + se8Var7.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                throw new wv2();
                        }
                    }
                    if (this.M.a().a.containsKey(blcVar.a())) {
                        Map mapSingletonMap3 = Collections.singletonMap(blcVar.a(), new pkc(qkcVar));
                        mapSingletonMap3.getClass();
                        m(ykc.a(this.M.a(), jk8.W(this.M.a().a, mapSingletonMap3), false, 29));
                        l(blcVar);
                        strF = this.w.f();
                    } else {
                        strF = null;
                    }
                    if (strF != null) {
                        this.u.m(activity, strF, blcVar, null, hqbVar, bool);
                        return;
                    }
                    ujc ujcVar3 = new ujc(wjc.OperationAlreadyInProgressError, null);
                    ayc.w(ujcVar3);
                    d(qkcVar, ujcVar3);
                    return;
                }
            case 4:
                iArr = iArr2;
                se8 se8Var13 = se8.INFO;
                if (m23.a.compareTo(se8Var13) <= 0) {
                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                }
                r(blcVar.a(), blcVar.b());
                this.D.getClass();
                date = new Date();
                if (this.C == null) {
                    qkcVar = s78Var;
                } else {
                    qkcVar = new qkc(this, blcVar, date, s78Var);
                }
                synchronized (this) {
                    if (!this.y.k) {
                        qe8Var = qe8.WARNING;
                        skcVar = new skc(qe8Var, (byte) 6);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str2 = "[Purchases] - " + se8Var.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str2 = "[Purchases] - " + se8Var4.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str2 = "[Purchases] - " + se8Var6.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str2 = "[Purchases] - " + se8Var7.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                throw new wv2();
                        }
                    }
                    if (this.M.a().a.containsKey(blcVar.a())) {
                        Map mapSingletonMap4 = Collections.singletonMap(blcVar.a(), new pkc(qkcVar));
                        mapSingletonMap4.getClass();
                        m(ykc.a(this.M.a(), jk8.W(this.M.a().a, mapSingletonMap4), false, 29));
                        l(blcVar);
                        strF = this.w.f();
                    } else {
                        strF = null;
                    }
                    if (strF != null) {
                        this.u.m(activity, strF, blcVar, null, hqbVar, bool);
                        return;
                    }
                    ujc ujcVar4 = new ujc(wjc.OperationAlreadyInProgressError, null);
                    ayc.w(ujcVar4);
                    d(qkcVar, ujcVar4);
                    return;
                }
            case 5:
                iArr = iArr2;
                se8 se8Var14 = se8.DEBUG;
                if (m23.a.compareTo(se8Var14) <= 0) {
                    strL = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                    str = (String) ah0Var.b();
                    Log.d(strL, str);
                }
                r(blcVar.a(), blcVar.b());
                this.D.getClass();
                date = new Date();
                if (this.C == null) {
                    qkcVar = s78Var;
                } else {
                    qkcVar = new qkc(this, blcVar, date, s78Var);
                }
                synchronized (this) {
                    if (!this.y.k) {
                        qe8Var = qe8.WARNING;
                        skcVar = new skc(qe8Var, (byte) 6);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str2 = "[Purchases] - " + se8Var.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str2 = "[Purchases] - " + se8Var4.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str2 = "[Purchases] - " + se8Var6.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str2 = "[Purchases] - " + se8Var7.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                throw new wv2();
                        }
                    }
                    if (this.M.a().a.containsKey(blcVar.a())) {
                        Map mapSingletonMap5 = Collections.singletonMap(blcVar.a(), new pkc(qkcVar));
                        mapSingletonMap5.getClass();
                        m(ykc.a(this.M.a(), jk8.W(this.M.a().a, mapSingletonMap5), false, 29));
                        l(blcVar);
                        strF = this.w.f();
                    } else {
                        strF = null;
                    }
                    if (strF != null) {
                        this.u.m(activity, strF, blcVar, null, hqbVar, bool);
                        return;
                    }
                    ujc ujcVar5 = new ujc(wjc.OperationAlreadyInProgressError, null);
                    ayc.w(ujcVar5);
                    d(qkcVar, ujcVar5);
                    return;
                }
            case 6:
                iArr = iArr2;
                Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                r(blcVar.a(), blcVar.b());
                this.D.getClass();
                date = new Date();
                if (this.C == null) {
                    qkcVar = s78Var;
                } else {
                    qkcVar = new qkc(this, blcVar, date, s78Var);
                }
                synchronized (this) {
                    if (!this.y.k) {
                        qe8Var = qe8.WARNING;
                        skcVar = new skc(qe8Var, (byte) 6);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str2 = "[Purchases] - " + se8Var.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str2 = "[Purchases] - " + se8Var4.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str2 = "[Purchases] - " + se8Var6.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str2 = "[Purchases] - " + se8Var7.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                throw new wv2();
                        }
                    }
                    if (this.M.a().a.containsKey(blcVar.a())) {
                        Map mapSingletonMap6 = Collections.singletonMap(blcVar.a(), new pkc(qkcVar));
                        mapSingletonMap6.getClass();
                        m(ykc.a(this.M.a(), jk8.W(this.M.a().a, mapSingletonMap6), false, 29));
                        l(blcVar);
                        strF = this.w.f();
                    } else {
                        strF = null;
                    }
                    if (strF != null) {
                        this.u.m(activity, strF, blcVar, null, hqbVar, bool);
                        return;
                    }
                    ujc ujcVar6 = new ujc(wjc.OperationAlreadyInProgressError, null);
                    ayc.w(ujcVar6);
                    d(qkcVar, ujcVar6);
                    return;
                }
            case 7:
                iArr = iArr2;
                se8 se8Var15 = se8.INFO;
                if (m23.a.compareTo(se8Var15) <= 0) {
                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                }
                r(blcVar.a(), blcVar.b());
                this.D.getClass();
                date = new Date();
                if (this.C == null) {
                    qkcVar = s78Var;
                } else {
                    qkcVar = new qkc(this, blcVar, date, s78Var);
                }
                synchronized (this) {
                    if (!this.y.k) {
                        qe8Var = qe8.WARNING;
                        skcVar = new skc(qe8Var, (byte) 6);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str2 = "[Purchases] - " + se8Var.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str2 = "[Purchases] - " + se8Var4.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str2 = "[Purchases] - " + se8Var6.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str2 = "[Purchases] - " + se8Var7.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                throw new wv2();
                        }
                    }
                    if (this.M.a().a.containsKey(blcVar.a())) {
                        Map mapSingletonMap7 = Collections.singletonMap(blcVar.a(), new pkc(qkcVar));
                        mapSingletonMap7.getClass();
                        m(ykc.a(this.M.a(), jk8.W(this.M.a().a, mapSingletonMap7), false, 29));
                        l(blcVar);
                        strF = this.w.f();
                    } else {
                        strF = null;
                    }
                    if (strF != null) {
                        this.u.m(activity, strF, blcVar, null, hqbVar, bool);
                        return;
                    }
                    ujc ujcVar7 = new ujc(wjc.OperationAlreadyInProgressError, null);
                    ayc.w(ujcVar7);
                    d(qkcVar, ujcVar7);
                    return;
                }
            case 8:
                iArr = iArr2;
                se8 se8Var16 = se8.DEBUG;
                if (m23.a.compareTo(se8Var16) <= 0) {
                    strL = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                    str = (String) ah0Var.b();
                    Log.d(strL, str);
                }
                r(blcVar.a(), blcVar.b());
                this.D.getClass();
                date = new Date();
                if (this.C == null) {
                    qkcVar = s78Var;
                } else {
                    qkcVar = new qkc(this, blcVar, date, s78Var);
                }
                synchronized (this) {
                    if (!this.y.k) {
                        qe8Var = qe8.WARNING;
                        skcVar = new skc(qe8Var, (byte) 6);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str2 = "[Purchases] - " + se8Var.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str2 = "[Purchases] - " + se8Var4.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str2 = "[Purchases] - " + se8Var6.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str2 = "[Purchases] - " + se8Var7.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                throw new wv2();
                        }
                    }
                    if (this.M.a().a.containsKey(blcVar.a())) {
                        Map mapSingletonMap8 = Collections.singletonMap(blcVar.a(), new pkc(qkcVar));
                        mapSingletonMap8.getClass();
                        m(ykc.a(this.M.a(), jk8.W(this.M.a().a, mapSingletonMap8), false, 29));
                        l(blcVar);
                        strF = this.w.f();
                    } else {
                        strF = null;
                    }
                    if (strF != null) {
                        this.u.m(activity, strF, blcVar, null, hqbVar, bool);
                        return;
                    }
                    ujc ujcVar8 = new ujc(wjc.OperationAlreadyInProgressError, null);
                    ayc.w(ujcVar8);
                    d(qkcVar, ujcVar8);
                    return;
                }
            case 9:
                iArr = iArr2;
                se8 se8Var17 = se8.DEBUG;
                if (m23.a.compareTo(se8Var17) <= 0) {
                    strL = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                    str = (String) ah0Var.b();
                    Log.d(strL, str);
                }
                r(blcVar.a(), blcVar.b());
                this.D.getClass();
                date = new Date();
                if (this.C == null) {
                    qkcVar = s78Var;
                } else {
                    qkcVar = new qkc(this, blcVar, date, s78Var);
                }
                synchronized (this) {
                    if (!this.y.k) {
                        qe8Var = qe8.WARNING;
                        skcVar = new skc(qe8Var, (byte) 6);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str2 = "[Purchases] - " + se8Var.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str2 = "[Purchases] - " + se8Var4.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str2 = "[Purchases] - " + se8Var6.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str2 = "[Purchases] - " + se8Var7.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                throw new wv2();
                        }
                    }
                    if (this.M.a().a.containsKey(blcVar.a())) {
                        Map mapSingletonMap9 = Collections.singletonMap(blcVar.a(), new pkc(qkcVar));
                        mapSingletonMap9.getClass();
                        m(ykc.a(this.M.a(), jk8.W(this.M.a().a, mapSingletonMap9), false, 29));
                        l(blcVar);
                        strF = this.w.f();
                    } else {
                        strF = null;
                    }
                    if (strF != null) {
                        this.u.m(activity, strF, blcVar, null, hqbVar, bool);
                        return;
                    }
                    ujc ujcVar9 = new ujc(wjc.OperationAlreadyInProgressError, null);
                    ayc.w(ujcVar9);
                    d(qkcVar, ujcVar9);
                    return;
                }
            case 10:
                iArr = iArr2;
                se8 se8Var18 = se8.WARN;
                if (m23.a.compareTo(se8Var18) <= 0) {
                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                }
                r(blcVar.a(), blcVar.b());
                this.D.getClass();
                date = new Date();
                if (this.C == null) {
                    qkcVar = s78Var;
                } else {
                    qkcVar = new qkc(this, blcVar, date, s78Var);
                }
                synchronized (this) {
                    if (!this.y.k) {
                        qe8Var = qe8.WARNING;
                        skcVar = new skc(qe8Var, (byte) 6);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str2 = "[Purchases] - " + se8Var.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str2 = "[Purchases] - " + se8Var4.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str2 = "[Purchases] - " + se8Var6.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str2 = "[Purchases] - " + se8Var7.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                throw new wv2();
                        }
                    }
                    if (this.M.a().a.containsKey(blcVar.a())) {
                        Map mapSingletonMap10 = Collections.singletonMap(blcVar.a(), new pkc(qkcVar));
                        mapSingletonMap10.getClass();
                        m(ykc.a(this.M.a(), jk8.W(this.M.a().a, mapSingletonMap10), false, 29));
                        l(blcVar);
                        strF = this.w.f();
                    } else {
                        strF = null;
                    }
                    if (strF != null) {
                        this.u.m(activity, strF, blcVar, null, hqbVar, bool);
                        return;
                    }
                    ujc ujcVar10 = new ujc(wjc.OperationAlreadyInProgressError, null);
                    ayc.w(ujcVar10);
                    d(qkcVar, ujcVar10);
                    return;
                }
            case 11:
                iArr = iArr2;
                se8 se8Var19 = se8.WARN;
                if (m23.a.compareTo(se8Var19) <= 0) {
                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                }
                r(blcVar.a(), blcVar.b());
                this.D.getClass();
                date = new Date();
                if (this.C == null) {
                    qkcVar = s78Var;
                } else {
                    qkcVar = new qkc(this, blcVar, date, s78Var);
                }
                synchronized (this) {
                    if (!this.y.k) {
                        qe8Var = qe8.WARNING;
                        skcVar = new skc(qe8Var, (byte) 6);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str2 = "[Purchases] - " + se8Var.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str2 = "[Purchases] - " + se8Var4.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str2 = "[Purchases] - " + se8Var6.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str2 = "[Purchases] - " + se8Var7.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                throw new wv2();
                        }
                    }
                    if (this.M.a().a.containsKey(blcVar.a())) {
                        Map mapSingletonMap11 = Collections.singletonMap(blcVar.a(), new pkc(qkcVar));
                        mapSingletonMap11.getClass();
                        m(ykc.a(this.M.a(), jk8.W(this.M.a().a, mapSingletonMap11), false, 29));
                        l(blcVar);
                        strF = this.w.f();
                    } else {
                        strF = null;
                    }
                    if (strF != null) {
                        this.u.m(activity, strF, blcVar, null, hqbVar, bool);
                        return;
                    }
                    ujc ujcVar11 = new ujc(wjc.OperationAlreadyInProgressError, null);
                    ayc.w(ujcVar11);
                    d(qkcVar, ujcVar11);
                    return;
                }
            case 12:
                iArr = iArr2;
                Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                r(blcVar.a(), blcVar.b());
                this.D.getClass();
                date = new Date();
                if (this.C == null) {
                    qkcVar = s78Var;
                } else {
                    qkcVar = new qkc(this, blcVar, date, s78Var);
                }
                synchronized (this) {
                    if (!this.y.k) {
                        qe8Var = qe8.WARNING;
                        skcVar = new skc(qe8Var, (byte) 6);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str2 = "[Purchases] - " + se8Var.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str2 = "[Purchases] - " + se8Var4.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str2 = "[Purchases] - " + se8Var6.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str2 = "[Purchases] - " + se8Var7.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                throw new wv2();
                        }
                    }
                    if (this.M.a().a.containsKey(blcVar.a())) {
                        Map mapSingletonMap12 = Collections.singletonMap(blcVar.a(), new pkc(qkcVar));
                        mapSingletonMap12.getClass();
                        m(ykc.a(this.M.a(), jk8.W(this.M.a().a, mapSingletonMap12), false, 29));
                        l(blcVar);
                        strF = this.w.f();
                    } else {
                        strF = null;
                    }
                    if (strF != null) {
                        this.u.m(activity, strF, blcVar, null, hqbVar, bool);
                        return;
                    }
                    ujc ujcVar12 = new ujc(wjc.OperationAlreadyInProgressError, null);
                    ayc.w(ujcVar12);
                    d(qkcVar, ujcVar12);
                    return;
                }
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var20 = se8.WARN;
                if (m23.a.compareTo(se8Var20) <= 0) {
                    iArr = iArr2;
                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                } else {
                    iArr = iArr2;
                }
                r(blcVar.a(), blcVar.b());
                this.D.getClass();
                date = new Date();
                if (this.C == null) {
                    qkcVar = s78Var;
                } else {
                    qkcVar = new qkc(this, blcVar, date, s78Var);
                }
                synchronized (this) {
                    if (!this.y.k) {
                        qe8Var = qe8.WARNING;
                        skcVar = new skc(qe8Var, (byte) 6);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str2 = "[Purchases] - " + se8Var.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str2 = "[Purchases] - " + se8Var4.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str2 = "[Purchases] - " + se8Var6.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str2 = "[Purchases] - " + se8Var7.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                throw new wv2();
                        }
                    }
                    if (this.M.a().a.containsKey(blcVar.a())) {
                        Map mapSingletonMap13 = Collections.singletonMap(blcVar.a(), new pkc(qkcVar));
                        mapSingletonMap13.getClass();
                        m(ykc.a(this.M.a(), jk8.W(this.M.a().a, mapSingletonMap13), false, 29));
                        l(blcVar);
                        strF = this.w.f();
                    } else {
                        strF = null;
                    }
                    if (strF != null) {
                        this.u.m(activity, strF, blcVar, null, hqbVar, bool);
                        return;
                    }
                    ujc ujcVar13 = new ujc(wjc.OperationAlreadyInProgressError, null);
                    ayc.w(ujcVar13);
                    d(qkcVar, ujcVar13);
                    return;
                }
            case 14:
                Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                iArr = iArr2;
                r(blcVar.a(), blcVar.b());
                this.D.getClass();
                date = new Date();
                if (this.C == null) {
                    qkcVar = s78Var;
                } else {
                    qkcVar = new qkc(this, blcVar, date, s78Var);
                }
                synchronized (this) {
                    if (!this.y.k) {
                        qe8Var = qe8.WARNING;
                        skcVar = new skc(qe8Var, (byte) 6);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str2 = "[Purchases] - " + se8Var.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str2 = "[Purchases] - " + se8Var4.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str2 = "[Purchases] - " + se8Var6.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str2 = "[Purchases] - " + se8Var7.name();
                                    str3 = (String) skcVar.b();
                                    Log.d(str2, str3);
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                throw new wv2();
                        }
                    }
                    if (this.M.a().a.containsKey(blcVar.a())) {
                        Map mapSingletonMap14 = Collections.singletonMap(blcVar.a(), new pkc(qkcVar));
                        mapSingletonMap14.getClass();
                        m(ykc.a(this.M.a(), jk8.W(this.M.a().a, mapSingletonMap14), false, 29));
                        l(blcVar);
                        strF = this.w.f();
                    } else {
                        strF = null;
                    }
                    if (strF != null) {
                        this.u.m(activity, strF, blcVar, null, hqbVar, bool);
                        return;
                    }
                    ujc ujcVar14 = new ujc(wjc.OperationAlreadyInProgressError, null);
                    ayc.w(ujcVar14);
                    d(qkcVar, ujcVar14);
                    return;
                }
            default:
                qp3.c();
                return;
        }
    }

    public final void o(pq6 pq6Var) {
        String strL;
        String str;
        e eVar = this.y.e;
        e eVar2 = e.SIMULATED_STORE;
        it6 it6Var = this.w;
        if (eVar != eVar2) {
            i2b i2bVar = new i2b(this, new i2b(this, pq6Var, (byte) 2), (byte) 3);
            it6Var.getClass();
            i2bVar.j(Boolean.FALSE);
            return;
        }
        qe8 qe8Var = qe8.DEBUG;
        skc skcVar = new skc(qe8Var, (byte) 7);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                    str = (String) skcVar.b();
                    Log.d(strL, str);
                }
                vmb vmbVar = new vmb((Object) pq6Var, (byte) 1);
                ou1.Companion.getClass();
                ou1 ou1Var = ou1.CACHED_OR_FETCHED;
                ou1Var.getClass();
                this.z.d(it6Var.f(), ou1Var, this.M.a().b, f(), false, vmbVar);
                break;
            case 2:
                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                vmb vmbVar2 = new vmb((Object) pq6Var, (byte) 1);
                ou1.Companion.getClass();
                ou1 ou1Var2 = ou1.CACHED_OR_FETCHED;
                ou1Var2.getClass();
                this.z.d(it6Var.f(), ou1Var2, this.M.a().b, f(), false, vmbVar2);
                break;
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                }
                vmb vmbVar3 = new vmb((Object) pq6Var, (byte) 1);
                ou1.Companion.getClass();
                ou1 ou1Var3 = ou1.CACHED_OR_FETCHED;
                ou1Var3.getClass();
                this.z.d(it6Var.f(), ou1Var3, this.M.a().b, f(), false, vmbVar3);
                break;
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                }
                vmb vmbVar4 = new vmb((Object) pq6Var, (byte) 1);
                ou1.Companion.getClass();
                ou1 ou1Var4 = ou1.CACHED_OR_FETCHED;
                ou1Var4.getClass();
                this.z.d(it6Var.f(), ou1Var4, this.M.a().b, f(), false, vmbVar4);
                break;
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                    str = (String) skcVar.b();
                    Log.d(strL, str);
                }
                vmb vmbVar5 = new vmb((Object) pq6Var, (byte) 1);
                ou1.Companion.getClass();
                ou1 ou1Var5 = ou1.CACHED_OR_FETCHED;
                ou1Var5.getClass();
                this.z.d(it6Var.f(), ou1Var5, this.M.a().b, f(), false, vmbVar5);
                break;
            case 6:
                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                vmb vmbVar6 = new vmb((Object) pq6Var, (byte) 1);
                ou1.Companion.getClass();
                ou1 ou1Var6 = ou1.CACHED_OR_FETCHED;
                ou1Var6.getClass();
                this.z.d(it6Var.f(), ou1Var6, this.M.a().b, f(), false, vmbVar6);
                break;
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                }
                vmb vmbVar7 = new vmb((Object) pq6Var, (byte) 1);
                ou1.Companion.getClass();
                ou1 ou1Var7 = ou1.CACHED_OR_FETCHED;
                ou1Var7.getClass();
                this.z.d(it6Var.f(), ou1Var7, this.M.a().b, f(), false, vmbVar7);
                break;
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                    str = (String) skcVar.b();
                    Log.d(strL, str);
                }
                vmb vmbVar8 = new vmb((Object) pq6Var, (byte) 1);
                ou1.Companion.getClass();
                ou1 ou1Var8 = ou1.CACHED_OR_FETCHED;
                ou1Var8.getClass();
                this.z.d(it6Var.f(), ou1Var8, this.M.a().b, f(), false, vmbVar8);
                break;
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                    str = (String) skcVar.b();
                    Log.d(strL, str);
                }
                vmb vmbVar9 = new vmb((Object) pq6Var, (byte) 1);
                ou1.Companion.getClass();
                ou1 ou1Var9 = ou1.CACHED_OR_FETCHED;
                ou1Var9.getClass();
                this.z.d(it6Var.f(), ou1Var9, this.M.a().b, f(), false, vmbVar9);
                break;
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                }
                vmb vmbVar10 = new vmb((Object) pq6Var, (byte) 1);
                ou1.Companion.getClass();
                ou1 ou1Var10 = ou1.CACHED_OR_FETCHED;
                ou1Var10.getClass();
                this.z.d(it6Var.f(), ou1Var10, this.M.a().b, f(), false, vmbVar10);
                break;
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                }
                vmb vmbVar11 = new vmb((Object) pq6Var, (byte) 1);
                ou1.Companion.getClass();
                ou1 ou1Var11 = ou1.CACHED_OR_FETCHED;
                ou1Var11.getClass();
                this.z.d(it6Var.f(), ou1Var11, this.M.a().b, f(), false, vmbVar11);
                break;
            case 12:
                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                vmb vmbVar12 = new vmb((Object) pq6Var, (byte) 1);
                ou1.Companion.getClass();
                ou1 ou1Var12 = ou1.CACHED_OR_FETCHED;
                ou1Var12.getClass();
                this.z.d(it6Var.f(), ou1Var12, this.M.a().b, f(), false, vmbVar12);
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                }
                vmb vmbVar13 = new vmb((Object) pq6Var, (byte) 1);
                ou1.Companion.getClass();
                ou1 ou1Var13 = ou1.CACHED_OR_FETCHED;
                ou1Var13.getClass();
                this.z.d(it6Var.f(), ou1Var13, this.M.a().b, f(), false, vmbVar13);
                break;
            case 14:
                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                vmb vmbVar14 = new vmb((Object) pq6Var, (byte) 1);
                ou1.Companion.getClass();
                ou1 ou1Var14 = ou1.CACHED_OR_FETCHED;
                ou1Var14.getClass();
                this.z.d(it6Var.f(), ou1Var14, this.M.a().b, f(), false, vmbVar14);
                break;
            default:
                qp3.c();
                break;
        }
    }

    @Override // defpackage.fi3, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        activity.getClass();
        e(lz3.NONE);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        activity.getClass();
        this.e0.a(activity);
        this.y.getClass();
        this.u.q(activity, ze0.e1(yx6.values()), new qs7(this, (byte) 14));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        activity.getClass();
        this.e0.b(activity);
    }

    public final void p(Date date, Set set, Set set2, ujc ujcVar) {
        wjc wjcVar;
        m64 m64Var = this.C;
        if (m64Var == null) {
            return;
        }
        xw2 xw2Var = uk4.t;
        this.D.getClass();
        long jL = v7h.L(date, new Date());
        Integer numValueOf = null;
        String strB = ujcVar != null ? ujcVar.q.b() : null;
        if (ujcVar != null && (wjcVar = ujcVar.q) != null) {
            numValueOf = Integer.valueOf(wjcVar.a());
        }
        m64Var.c(e64.GET_PRODUCTS_RESULT, zsk.F(jk8.S(new k3b("requested_product_ids", set), new k3b("not_found_product_ids", set2), new k3b("error_message", strB), new k3b("error_code", numValueOf), new k3b("response_time_millis", Long.valueOf(uk4.d(jL))))));
    }

    public final void q(blc blcVar, ujc ujcVar, Date date, yxi yxiVar) {
        wjc wjcVar;
        m64 m64Var = this.C;
        if (m64Var == null) {
            return;
        }
        xw2 xw2Var = uk4.t;
        this.D.getClass();
        long jL = v7h.L(date, new Date());
        String strA = blcVar.a();
        ntb ntbVarB = blcVar.b();
        Integer numValueOf = (ujcVar == null || (wjcVar = ujcVar.q) == null) ? null : Integer.valueOf(wjcVar.a());
        String strB = ujcVar != null ? ujcVar.q.b() : null;
        strA.getClass();
        ntbVarB.getClass();
        m64Var.c(e64.PURCHASE_RESULT, zsk.F(jk8.S(new k3b("product_id", strA), new k3b("product_type", sy1.s(ntbVarB)), new k3b("error_code", numValueOf), new k3b("error_message", strB), new k3b("response_time_millis", Long.valueOf(uk4.d(jL))), new k3b("verification_result", yxiVar != null ? yxiVar.name() : null))));
    }

    public final void r(String str, ntb ntbVar) {
        m64 m64Var = this.C;
        if (m64Var != null) {
            str.getClass();
            ntbVar.getClass();
            m64Var.c(e64.PURCHASE_STARTED, jk8.S(new k3b("product_id", str), new k3b("product_type", sy1.s(ntbVar))));
        }
    }
}
