package defpackage;

import android.app.Activity;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class ki1 extends vg1 implements yg1 {
    public final bg2 A;
    public final et5 B;
    public final HandlerThread C;
    public final Handler D;
    public final Date E;
    public volatile xg1 F;
    public final LinkedHashMap G;
    public final ConcurrentLinkedQueue H;
    public long I;
    public boolean J;
    public final AtomicLong K;
    public Long L;
    public xg1 M;
    public final ci1 v;
    public final Handler w;
    public final u54 x;
    public final m64 y;
    public final boolean z;

    public ki1(ci1 ci1Var, Handler handler, u54 u54Var, m64 m64Var, zkc zkcVar, boolean z) {
        bg2 bg2Var = new bg2((byte) 5);
        bi1 bi1Var = bi1.z;
        super(zkcVar);
        this.v = ci1Var;
        this.w = handler;
        this.x = u54Var;
        this.y = m64Var;
        this.z = z;
        this.A = bg2Var;
        this.B = bi1Var;
        HandlerThread handlerThread = new HandlerThread("revenuecat-billing");
        handlerThread.start();
        this.C = handlerThread;
        this.D = new Handler(handlerThread.getLooper());
        this.E = new Date();
        this.G = new LinkedHashMap();
        this.H = new ConcurrentLinkedQueue();
        this.I = 1000L;
        this.K = new AtomicLong();
    }

    public final void A(String str, String str2, zh1 zh1Var, gt5 gt5Var) {
        byte b = 1;
        vh1 vh1Var = new vh1(zh1Var, b);
        zg1.g(new bmc(new cmc(this.A, this.y, str, w()), new zh1(gt5Var, str2, b), vh1Var, new zh1(this, vh1Var, (byte) 2), new eb1(this, (byte) 5)));
    }

    public final synchronized void B(ujc ujcVar) {
        while (true) {
            k3b k3bVar = (k3b) this.H.poll();
            if (k3bVar != null) {
                this.w.post(new xh1((gt5) k3bVar.q, ujcVar, (byte) 0));
            }
        }
    }

    public final void C(boolean z) {
        m64 m64Var = this.y;
        if (m64Var == null || m64Var.f.get() == l64.DISABLED) {
            m64Var = null;
        }
        if (m64Var == null) {
            return;
        }
        u54 u54Var = this.x;
        synchronized (u54Var) {
            if (u54Var.a.getBoolean((String) u54Var.l.getValue(), false)) {
                return;
            }
            u54Var.a.edit().putBoolean((String) u54Var.l.getValue(), true).apply();
            xw2 xw2Var = uk4.t;
            m64Var.c(e64.GOOGLE_INITIAL_STOREFRONT_LOAD, jk8.S(new k3b("successful", Boolean.valueOf(z)), new k3b("response_time_millis", Long.valueOf(uk4.d(v7h.L(this.E, new Date()))))));
        }
    }

    public final void D(gt5 gt5Var, gt5 gt5Var2) {
        String strL;
        String str;
        xg1 xg1Var = this.F;
        if (xg1Var == null || !xg1Var.K()) {
            xg1Var = null;
        }
        if (xg1Var != null) {
            gt5Var2.j(xg1Var);
        }
        qe8 qe8Var = qe8.GOOGLE_WARNING;
        ec ecVar = new ec(qe8Var, this);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                    str = (String) ecVar.b();
                    Log.d(strL, str);
                }
                gt5Var.j(new ujc(wjc.StoreProblemError, "Billing Service disconnected"));
                break;
            case 2:
                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                gt5Var.j(new ujc(wjc.StoreProblemError, "Billing Service disconnected"));
                break;
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                gt5Var.j(new ujc(wjc.StoreProblemError, "Billing Service disconnected"));
                break;
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                gt5Var.j(new ujc(wjc.StoreProblemError, "Billing Service disconnected"));
                break;
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                    str = (String) ecVar.b();
                    Log.d(strL, str);
                }
                gt5Var.j(new ujc(wjc.StoreProblemError, "Billing Service disconnected"));
                break;
            case 6:
                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                gt5Var.j(new ujc(wjc.StoreProblemError, "Billing Service disconnected"));
                break;
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                gt5Var.j(new ujc(wjc.StoreProblemError, "Billing Service disconnected"));
                break;
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                    str = (String) ecVar.b();
                    Log.d(strL, str);
                }
                gt5Var.j(new ujc(wjc.StoreProblemError, "Billing Service disconnected"));
                break;
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                    str = (String) ecVar.b();
                    Log.d(strL, str);
                }
                gt5Var.j(new ujc(wjc.StoreProblemError, "Billing Service disconnected"));
                break;
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                gt5Var.j(new ujc(wjc.StoreProblemError, "Billing Service disconnected"));
                break;
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                gt5Var.j(new ujc(wjc.StoreProblemError, "Billing Service disconnected"));
                break;
            case 12:
                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                gt5Var.j(new ujc(wjc.StoreProblemError, "Billing Service disconnected"));
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                gt5Var.j(new ujc(wjc.StoreProblemError, "Billing Service disconnected"));
                break;
            case 14:
                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                gt5Var.j(new ujc(wjc.StoreProblemError, "Billing Service disconnected"));
                break;
            default:
                qp3.c();
                break;
        }
    }

    @Override // defpackage.yg1
    public final void d(ih1 ih1Var) {
        ih1Var.getClass();
        x(ih1Var, null);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0169  */
    @Override // defpackage.yg1
    public final void f() {
        String strL;
        String str;
        m64 m64Var;
        qe8 qe8Var = qe8.WARNING;
        fi1 fi1Var = new fi1(qe8Var, this, (byte) 0);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                    str = (String) fi1Var.b();
                    Log.d(strL, str);
                }
                m64Var = this.y;
                if (m64Var != null) {
                    m64Var.c(e64.GOOGLE_BILLING_SERVICE_DISCONNECTED, np4.q);
                }
                break;
            case 2:
                Log.e("[Purchases] - ERROR", (String) fi1Var.b());
                m64Var = this.y;
                if (m64Var != null) {
                    m64Var.c(e64.GOOGLE_BILLING_SERVICE_DISCONNECTED, np4.q);
                }
                break;
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) fi1Var.b());
                }
                m64Var = this.y;
                if (m64Var != null) {
                    m64Var.c(e64.GOOGLE_BILLING_SERVICE_DISCONNECTED, np4.q);
                }
                break;
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) fi1Var.b());
                }
                m64Var = this.y;
                if (m64Var != null) {
                    m64Var.c(e64.GOOGLE_BILLING_SERVICE_DISCONNECTED, np4.q);
                }
                break;
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                    str = (String) fi1Var.b();
                    Log.d(strL, str);
                }
                m64Var = this.y;
                if (m64Var != null) {
                    m64Var.c(e64.GOOGLE_BILLING_SERVICE_DISCONNECTED, np4.q);
                }
                break;
            case 6:
                Log.e("[Purchases] - ERROR", (String) fi1Var.b());
                m64Var = this.y;
                if (m64Var != null) {
                    m64Var.c(e64.GOOGLE_BILLING_SERVICE_DISCONNECTED, np4.q);
                }
                break;
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) fi1Var.b());
                }
                m64Var = this.y;
                if (m64Var != null) {
                    m64Var.c(e64.GOOGLE_BILLING_SERVICE_DISCONNECTED, np4.q);
                }
                break;
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                    str = (String) fi1Var.b();
                    Log.d(strL, str);
                }
                m64Var = this.y;
                if (m64Var != null) {
                    m64Var.c(e64.GOOGLE_BILLING_SERVICE_DISCONNECTED, np4.q);
                }
                break;
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                    str = (String) fi1Var.b();
                    Log.d(strL, str);
                }
                m64Var = this.y;
                if (m64Var != null) {
                    m64Var.c(e64.GOOGLE_BILLING_SERVICE_DISCONNECTED, np4.q);
                }
                break;
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) fi1Var.b());
                }
                m64Var = this.y;
                if (m64Var != null) {
                    m64Var.c(e64.GOOGLE_BILLING_SERVICE_DISCONNECTED, np4.q);
                }
                break;
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) fi1Var.b());
                }
                m64Var = this.y;
                if (m64Var != null) {
                    m64Var.c(e64.GOOGLE_BILLING_SERVICE_DISCONNECTED, np4.q);
                }
                break;
            case 12:
                Log.e("[Purchases] - ERROR", (String) fi1Var.b());
                m64Var = this.y;
                if (m64Var != null) {
                    m64Var.c(e64.GOOGLE_BILLING_SERVICE_DISCONNECTED, np4.q);
                }
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) fi1Var.b());
                }
                m64Var = this.y;
                if (m64Var != null) {
                    m64Var.c(e64.GOOGLE_BILLING_SERVICE_DISCONNECTED, np4.q);
                }
                break;
            case 14:
                Log.e("[Purchases] - ERROR", (String) fi1Var.b());
                m64Var = this.y;
                if (m64Var != null) {
                    m64Var.c(e64.GOOGLE_BILLING_SERVICE_DISCONNECTED, np4.q);
                }
                break;
            default:
                qp3.c();
                break;
        }
    }

    @Override // defpackage.vg1
    public final void g() {
        super.g();
        HandlerThread handlerThread = this.C;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
    }

    @Override // defpackage.vg1
    public final void h(boolean z, wag wagVar, boolean z2, kob kobVar) {
        String strL;
        String str;
        String strL2;
        String str2;
        wagVar.getClass();
        kobVar.getClass();
        if (wagVar.g() == ntb.UNKNOWN || wagVar.c() == hjc.PENDING) {
            return;
        }
        yhc yhcVarH0 = h6e.h0(wagVar);
        byte b = 0;
        boolean zD = yhcVarH0 != null ? yhcVarH0.d() : false;
        boolean z3 = wagVar.g() == ntb.INAPP;
        zh1 zh1Var = new zh1(this, wagVar, (byte) 3);
        if (!z3) {
            if (!z || zD) {
                zh1Var.j(wagVar.e());
                return;
            } else {
                t(wagVar.e(), kobVar, zh1Var);
                return;
            }
        }
        if (z) {
            if (z2) {
                String strE = wagVar.e();
                strE.getClass();
                qe8 qe8Var = qe8.PURCHASE;
                fc fcVar = new fc(qe8Var, strE, (byte) 4);
                switch (ye8.a[qe8Var.ordinal()]) {
                    case 1:
                        se8 se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            strL2 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                            str2 = (String) fcVar.b();
                            Log.d(strL2, str2);
                        }
                        zg1.g(new gc((ati) new hc(strE, kobVar, w(), (byte) 1), zh1Var, (gt5) new ta1((byte) 7), (gt5) new qh1(this, b), (fu5) new eb1(this, (byte) 2), (byte) 1));
                        break;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) fcVar.b());
                        zg1.g(new gc((ati) new hc(strE, kobVar, w(), (byte) 1), zh1Var, (gt5) new ta1((byte) 7), (gt5) new qh1(this, b), (fu5) new eb1(this, (byte) 2), (byte) 1));
                        break;
                    case 3:
                        se8 se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                        }
                        zg1.g(new gc((ati) new hc(strE, kobVar, w(), (byte) 1), zh1Var, (gt5) new ta1((byte) 7), (gt5) new qh1(this, b), (fu5) new eb1(this, (byte) 2), (byte) 1));
                        break;
                    case 4:
                        se8 se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                        }
                        zg1.g(new gc((ati) new hc(strE, kobVar, w(), (byte) 1), zh1Var, (gt5) new ta1((byte) 7), (gt5) new qh1(this, b), (fu5) new eb1(this, (byte) 2), (byte) 1));
                        break;
                    case 5:
                        se8 se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            strL2 = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                            str2 = (String) fcVar.b();
                            Log.d(strL2, str2);
                        }
                        zg1.g(new gc((ati) new hc(strE, kobVar, w(), (byte) 1), zh1Var, (gt5) new ta1((byte) 7), (gt5) new qh1(this, b), (fu5) new eb1(this, (byte) 2), (byte) 1));
                        break;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) fcVar.b());
                        zg1.g(new gc((ati) new hc(strE, kobVar, w(), (byte) 1), zh1Var, (gt5) new ta1((byte) 7), (gt5) new qh1(this, b), (fu5) new eb1(this, (byte) 2), (byte) 1));
                        break;
                    case 7:
                        se8 se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                        }
                        zg1.g(new gc((ati) new hc(strE, kobVar, w(), (byte) 1), zh1Var, (gt5) new ta1((byte) 7), (gt5) new qh1(this, b), (fu5) new eb1(this, (byte) 2), (byte) 1));
                        break;
                    case 8:
                        se8 se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            strL2 = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                            str2 = (String) fcVar.b();
                            Log.d(strL2, str2);
                        }
                        zg1.g(new gc((ati) new hc(strE, kobVar, w(), (byte) 1), zh1Var, (gt5) new ta1((byte) 7), (gt5) new qh1(this, b), (fu5) new eb1(this, (byte) 2), (byte) 1));
                        break;
                    case 9:
                        se8 se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            strL2 = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                            str2 = (String) fcVar.b();
                            Log.d(strL2, str2);
                        }
                        zg1.g(new gc((ati) new hc(strE, kobVar, w(), (byte) 1), zh1Var, (gt5) new ta1((byte) 7), (gt5) new qh1(this, b), (fu5) new eb1(this, (byte) 2), (byte) 1));
                        break;
                    case 10:
                        se8 se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                        }
                        zg1.g(new gc((ati) new hc(strE, kobVar, w(), (byte) 1), zh1Var, (gt5) new ta1((byte) 7), (gt5) new qh1(this, b), (fu5) new eb1(this, (byte) 2), (byte) 1));
                        break;
                    case 11:
                        se8 se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                        }
                        zg1.g(new gc((ati) new hc(strE, kobVar, w(), (byte) 1), zh1Var, (gt5) new ta1((byte) 7), (gt5) new qh1(this, b), (fu5) new eb1(this, (byte) 2), (byte) 1));
                        break;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) fcVar.b());
                        zg1.g(new gc((ati) new hc(strE, kobVar, w(), (byte) 1), zh1Var, (gt5) new ta1((byte) 7), (gt5) new qh1(this, b), (fu5) new eb1(this, (byte) 2), (byte) 1));
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8 se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                        }
                        zg1.g(new gc((ati) new hc(strE, kobVar, w(), (byte) 1), zh1Var, (gt5) new ta1((byte) 7), (gt5) new qh1(this, b), (fu5) new eb1(this, (byte) 2), (byte) 1));
                        break;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) fcVar.b());
                        zg1.g(new gc((ati) new hc(strE, kobVar, w(), (byte) 1), zh1Var, (gt5) new ta1((byte) 7), (gt5) new qh1(this, b), (fu5) new eb1(this, (byte) 2), (byte) 1));
                        break;
                    default:
                        qp3.c();
                        break;
                }
                return;
            }
            if (!zD) {
                qe8 qe8Var2 = qe8.PURCHASE;
                ec ecVar = new ec(qe8Var2, (byte) 5);
                switch (ye8.a[qe8Var2.ordinal()]) {
                    case 1:
                        se8 se8Var11 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var11) <= 0) {
                            strL = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                            str = (String) ecVar.b();
                            Log.d(strL, str);
                        }
                        t(wagVar.e(), kobVar, zh1Var);
                        break;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) ecVar.b());
                        t(wagVar.e(), kobVar, zh1Var);
                        break;
                    case 3:
                        se8 se8Var12 = se8.WARN;
                        if (m23.a.compareTo(se8Var12) <= 0) {
                            Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        t(wagVar.e(), kobVar, zh1Var);
                        break;
                    case 4:
                        se8 se8Var13 = se8.INFO;
                        if (m23.a.compareTo(se8Var13) <= 0) {
                            Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        t(wagVar.e(), kobVar, zh1Var);
                        break;
                    case 5:
                        se8 se8Var14 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var14) <= 0) {
                            strL = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                            str = (String) ecVar.b();
                            Log.d(strL, str);
                        }
                        t(wagVar.e(), kobVar, zh1Var);
                        break;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) ecVar.b());
                        t(wagVar.e(), kobVar, zh1Var);
                        break;
                    case 7:
                        se8 se8Var15 = se8.INFO;
                        if (m23.a.compareTo(se8Var15) <= 0) {
                            Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        t(wagVar.e(), kobVar, zh1Var);
                        break;
                    case 8:
                        se8 se8Var16 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var16) <= 0) {
                            strL = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                            str = (String) ecVar.b();
                            Log.d(strL, str);
                        }
                        t(wagVar.e(), kobVar, zh1Var);
                        break;
                    case 9:
                        se8 se8Var17 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var17) <= 0) {
                            strL = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                            str = (String) ecVar.b();
                            Log.d(strL, str);
                        }
                        t(wagVar.e(), kobVar, zh1Var);
                        break;
                    case 10:
                        se8 se8Var18 = se8.WARN;
                        if (m23.a.compareTo(se8Var18) <= 0) {
                            Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        t(wagVar.e(), kobVar, zh1Var);
                        break;
                    case 11:
                        se8 se8Var19 = se8.WARN;
                        if (m23.a.compareTo(se8Var19) <= 0) {
                            Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        t(wagVar.e(), kobVar, zh1Var);
                        break;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) ecVar.b());
                        t(wagVar.e(), kobVar, zh1Var);
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8 se8Var20 = se8.WARN;
                        if (m23.a.compareTo(se8Var20) <= 0) {
                            Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                        }
                        t(wagVar.e(), kobVar, zh1Var);
                        break;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) ecVar.b());
                        t(wagVar.e(), kobVar, zh1Var);
                        break;
                    default:
                        qp3.c();
                        break;
                }
                return;
            }
        }
        zh1Var.j(wagVar.e());
    }

    @Override // defpackage.vg1
    public final void i() {
        this.D.post(new cf(this, (byte) 5));
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0171  */
    /* JADX WARN: Code duplicated, block: B:45:0x019a  */
    @Override // defpackage.vg1
    public final void j(String str, ntb ntbVar, String str2, gt5 gt5Var, gt5 gt5Var2) {
        String strL;
        String str3;
        String strH0;
        ntbVar.getClass();
        str2.getClass();
        qe8 qe8Var = qe8.DEBUG;
        sn snVar = new sn(qe8Var, str2, ntbVar, (byte) 1);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                    str3 = (String) snVar.b();
                    Log.d(strL, str3);
                }
                strH0 = dbb.h0(ntbVar);
                if (strH0 != null) {
                    gt5Var2.j(new ujc(wjc.PurchaseInvalidError, "Type of product not recognized."));
                } else {
                    zg1.g(new ylc(new zlc(this.A, this.y, strH0, w()), new f5(gt5Var, gt5Var2, str2), gt5Var2, new z(this, gt5Var2, (byte) 27), new eb1(this, (byte) 3)));
                }
                break;
            case 2:
                Log.e("[Purchases] - ERROR", (String) snVar.b());
                strH0 = dbb.h0(ntbVar);
                if (strH0 != null) {
                    gt5Var2.j(new ujc(wjc.PurchaseInvalidError, "Type of product not recognized."));
                } else {
                    zg1.g(new ylc(new zlc(this.A, this.y, strH0, w()), new f5(gt5Var, gt5Var2, str2), gt5Var2, new z(this, gt5Var2, (byte) 27), new eb1(this, (byte) 3)));
                }
                break;
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) snVar.b());
                }
                strH0 = dbb.h0(ntbVar);
                if (strH0 != null) {
                    gt5Var2.j(new ujc(wjc.PurchaseInvalidError, "Type of product not recognized."));
                } else {
                    zg1.g(new ylc(new zlc(this.A, this.y, strH0, w()), new f5(gt5Var, gt5Var2, str2), gt5Var2, new z(this, gt5Var2, (byte) 27), new eb1(this, (byte) 3)));
                }
                break;
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) snVar.b());
                }
                strH0 = dbb.h0(ntbVar);
                if (strH0 != null) {
                    gt5Var2.j(new ujc(wjc.PurchaseInvalidError, "Type of product not recognized."));
                } else {
                    zg1.g(new ylc(new zlc(this.A, this.y, strH0, w()), new f5(gt5Var, gt5Var2, str2), gt5Var2, new z(this, gt5Var2, (byte) 27), new eb1(this, (byte) 3)));
                }
                break;
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                    str3 = (String) snVar.b();
                    Log.d(strL, str3);
                }
                strH0 = dbb.h0(ntbVar);
                if (strH0 != null) {
                    gt5Var2.j(new ujc(wjc.PurchaseInvalidError, "Type of product not recognized."));
                } else {
                    zg1.g(new ylc(new zlc(this.A, this.y, strH0, w()), new f5(gt5Var, gt5Var2, str2), gt5Var2, new z(this, gt5Var2, (byte) 27), new eb1(this, (byte) 3)));
                }
                break;
            case 6:
                Log.e("[Purchases] - ERROR", (String) snVar.b());
                strH0 = dbb.h0(ntbVar);
                if (strH0 != null) {
                    gt5Var2.j(new ujc(wjc.PurchaseInvalidError, "Type of product not recognized."));
                } else {
                    zg1.g(new ylc(new zlc(this.A, this.y, strH0, w()), new f5(gt5Var, gt5Var2, str2), gt5Var2, new z(this, gt5Var2, (byte) 27), new eb1(this, (byte) 3)));
                }
                break;
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) snVar.b());
                }
                strH0 = dbb.h0(ntbVar);
                if (strH0 != null) {
                    gt5Var2.j(new ujc(wjc.PurchaseInvalidError, "Type of product not recognized."));
                } else {
                    zg1.g(new ylc(new zlc(this.A, this.y, strH0, w()), new f5(gt5Var, gt5Var2, str2), gt5Var2, new z(this, gt5Var2, (byte) 27), new eb1(this, (byte) 3)));
                }
                break;
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                    str3 = (String) snVar.b();
                    Log.d(strL, str3);
                }
                strH0 = dbb.h0(ntbVar);
                if (strH0 != null) {
                    gt5Var2.j(new ujc(wjc.PurchaseInvalidError, "Type of product not recognized."));
                } else {
                    zg1.g(new ylc(new zlc(this.A, this.y, strH0, w()), new f5(gt5Var, gt5Var2, str2), gt5Var2, new z(this, gt5Var2, (byte) 27), new eb1(this, (byte) 3)));
                }
                break;
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                    str3 = (String) snVar.b();
                    Log.d(strL, str3);
                }
                strH0 = dbb.h0(ntbVar);
                if (strH0 != null) {
                    gt5Var2.j(new ujc(wjc.PurchaseInvalidError, "Type of product not recognized."));
                } else {
                    zg1.g(new ylc(new zlc(this.A, this.y, strH0, w()), new f5(gt5Var, gt5Var2, str2), gt5Var2, new z(this, gt5Var2, (byte) 27), new eb1(this, (byte) 3)));
                }
                break;
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) snVar.b());
                }
                strH0 = dbb.h0(ntbVar);
                if (strH0 != null) {
                    gt5Var2.j(new ujc(wjc.PurchaseInvalidError, "Type of product not recognized."));
                } else {
                    zg1.g(new ylc(new zlc(this.A, this.y, strH0, w()), new f5(gt5Var, gt5Var2, str2), gt5Var2, new z(this, gt5Var2, (byte) 27), new eb1(this, (byte) 3)));
                }
                break;
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) snVar.b());
                }
                strH0 = dbb.h0(ntbVar);
                if (strH0 != null) {
                    gt5Var2.j(new ujc(wjc.PurchaseInvalidError, "Type of product not recognized."));
                } else {
                    zg1.g(new ylc(new zlc(this.A, this.y, strH0, w()), new f5(gt5Var, gt5Var2, str2), gt5Var2, new z(this, gt5Var2, (byte) 27), new eb1(this, (byte) 3)));
                }
                break;
            case 12:
                Log.e("[Purchases] - ERROR", (String) snVar.b());
                strH0 = dbb.h0(ntbVar);
                if (strH0 != null) {
                    gt5Var2.j(new ujc(wjc.PurchaseInvalidError, "Type of product not recognized."));
                } else {
                    zg1.g(new ylc(new zlc(this.A, this.y, strH0, w()), new f5(gt5Var, gt5Var2, str2), gt5Var2, new z(this, gt5Var2, (byte) 27), new eb1(this, (byte) 3)));
                }
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) snVar.b());
                }
                strH0 = dbb.h0(ntbVar);
                if (strH0 != null) {
                    gt5Var2.j(new ujc(wjc.PurchaseInvalidError, "Type of product not recognized."));
                } else {
                    zg1.g(new ylc(new zlc(this.A, this.y, strH0, w()), new f5(gt5Var, gt5Var2, str2), gt5Var2, new z(this, gt5Var2, (byte) 27), new eb1(this, (byte) 3)));
                }
                break;
            case 14:
                Log.e("[Purchases] - ERROR", (String) snVar.b());
                strH0 = dbb.h0(ntbVar);
                if (strH0 != null) {
                    gt5Var2.j(new ujc(wjc.PurchaseInvalidError, "Type of product not recognized."));
                } else {
                    zg1.g(new ylc(new zlc(this.A, this.y, strH0, w()), new f5(gt5Var, gt5Var2, str2), gt5Var2, new z(this, gt5Var2, (byte) 27), new eb1(this, (byte) 3)));
                }
                break;
            default:
                qp3.c();
                break;
        }
    }

    @Override // defpackage.vg1
    public final void l(gt5 gt5Var, gt5 gt5Var2) {
        se8 se8Var = se8.VERBOSE;
        if (m23.a.compareTo(se8Var) <= 0) {
            Log.v("[Purchases] - " + se8Var.name(), "Billing client: Initiating getting country code.");
        }
        m64 m64Var = this.y;
        if (m64Var == null || m64Var.f.get() == l64.DISABLED) {
            m64Var = null;
        }
        u54 u54Var = this.x;
        boolean z = m64Var != null && u54Var.q() == null;
        th1 th1Var = new th1(z, this, gt5Var2, (byte) 0);
        zg1.g(new gc(new lw5(w()), u54Var, new th1(z, this, gt5Var, (byte) 1), th1Var, new z(this, th1Var, (byte) 29), new eb1(this, (byte) 4)));
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0377 A[Catch: all -> 0x0423, TryCatch #0 {, blocks: (B:97:0x0358, B:99:0x035e, B:102:0x0368, B:104:0x036e, B:106:0x0372, B:108:0x0385, B:110:0x038c, B:111:0x0396, B:113:0x039a, B:116:0x03a1, B:118:0x03ad, B:119:0x03c1, B:121:0x03cf, B:122:0x03d3, B:107:0x0377), top: B:142:0x0358 }] */
    @Override // defpackage.vg1
    public final void m(Activity activity, String str, blc blcVar, k9d k9dVar, hqb hqbVar, Boolean bool) {
        String strC;
        String strA;
        String strL;
        String str2;
        activity.getClass();
        blcVar.getClass();
        p46 p46Var = blcVar instanceof p46 ? (p46) blcVar : null;
        if (p46Var == null) {
            ujc ujcVar = new ujc(wjc.UnknownError, String.format("Purchase for a %s purchase must be a %s.", Arrays.copyOf(new Object[]{"Play", "GooglePurchasingData"}, 2)));
            ayc.w(ujcVar);
            p26 p26VarK = k();
            if (p26VarK != null) {
                p26VarK.t(ujcVar);
                return;
            }
            return;
        }
        if (p46Var instanceof n46) {
            strC = null;
        } else {
            if (!(p46Var instanceof o46)) {
                qp3.c();
                return;
            }
            strC = ((o46) p46Var).c();
        }
        if (k9dVar != null) {
            qe8 qe8Var = qe8.PURCHASE;
            ah0 ah0Var = new ah0(qe8Var, k9dVar, p46Var, (byte) 1);
            switch (ye8.a[qe8Var.ordinal()]) {
                case 1:
                    se8 se8Var = se8.DEBUG;
                    if (m23.a.compareTo(se8Var) <= 0) {
                        strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                        str2 = (String) ah0Var.b();
                        Log.d(strL, str2);
                    }
                    break;
                case 2:
                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                    break;
                case 3:
                    se8 se8Var2 = se8.WARN;
                    if (m23.a.compareTo(se8Var2) <= 0) {
                        Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                    }
                    break;
                case 4:
                    se8 se8Var3 = se8.INFO;
                    if (m23.a.compareTo(se8Var3) <= 0) {
                        Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                    }
                    break;
                case 5:
                    se8 se8Var4 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var4) <= 0) {
                        strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                        str2 = (String) ah0Var.b();
                        Log.d(strL, str2);
                    }
                    break;
                case 6:
                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                    break;
                case 7:
                    se8 se8Var5 = se8.INFO;
                    if (m23.a.compareTo(se8Var5) <= 0) {
                        Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                    }
                    break;
                case 8:
                    se8 se8Var6 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var6) <= 0) {
                        strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                        str2 = (String) ah0Var.b();
                        Log.d(strL, str2);
                    }
                    break;
                case 9:
                    se8 se8Var7 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var7) <= 0) {
                        strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                        str2 = (String) ah0Var.b();
                        Log.d(strL, str2);
                    }
                    break;
                case 10:
                    se8 se8Var8 = se8.WARN;
                    if (m23.a.compareTo(se8Var8) <= 0) {
                        Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                    }
                    break;
                case 11:
                    se8 se8Var9 = se8.WARN;
                    if (m23.a.compareTo(se8Var9) <= 0) {
                        Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                    }
                    break;
                case 12:
                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    se8 se8Var10 = se8.WARN;
                    if (m23.a.compareTo(se8Var10) <= 0) {
                        Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                    }
                    break;
                case 14:
                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                    break;
                default:
                    qp3.c();
                    return;
            }
        } else {
            qe8 qe8Var2 = qe8.PURCHASE;
            zh zhVar = new zh(qe8Var2, p46Var, (byte) 6);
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
        }
        synchronized (this) {
            if (e77.i(k9dVar != null ? k9dVar.b() : null, rag.x)) {
                strA = (String) ql2.K0(k9dVar.a().b());
            } else if ((k9dVar != null ? k9dVar.b() : null) != r46.DEFERRED) {
                strA = p46Var.a();
            } else {
                strA = (String) ql2.K0(k9dVar.a().b());
            }
            zi8 zi8Var = new zi8();
            if (strC != null) {
            }
            if ((p46Var instanceof o46 ? (o46) p46Var : null) != null) {
                ArrayList arrayList = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    o46 o46Var = (o46) obj;
                    zi8Var.put(o46Var.a(), o46Var.c());
                }
            }
            this.G.put(strA, new wic(p46Var.b(), hqbVar, strC, tag.b(k9dVar != null ? k9dVar.b() : null), zi8Var.b()));
        }
        t9 t9Var = new t9((Object) this, (Object) p46Var, (Object) k9dVar, str, (Object) bool, (Object) activity, (byte) 5);
        if (this.z) {
            t9Var.j(Boolean.TRUE);
            return;
        }
        if (k9dVar != null) {
            t9Var.j(Boolean.FALSE);
        } else if (!(p46Var instanceof o46)) {
            t9Var.j(Boolean.TRUE);
        } else {
            o46 o46Var2 = (o46) p46Var;
            j(str, ntb.SUBS, o46Var2.a(), new z(t9Var, o46Var2, (byte) 25), new z(this, t9Var, (byte) 26));
        }
    }

    @Override // defpackage.vg1
    public final void n(gt5 gt5Var, gt5 gt5Var2, String str) {
        z(new yh1((Object) this, (Object) gt5Var2, (Object) gt5Var, (byte) 0), gt5Var2, "subs");
    }

    @Override // defpackage.vg1
    public final void o(ntb ntbVar, Set set, gt5 gt5Var, gt5 gt5Var2) {
        String strL;
        String str;
        ntbVar.getClass();
        qe8 qe8Var = qe8.DEBUG;
        gi1 gi1Var = new gi1(qe8Var, set, (byte) 1);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                    str = (String) gi1Var.b();
                    Log.d(strL, str);
                }
                zg1.g(new wlc(new xlc(this.A, this.y, set, ntbVar, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 0), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 0), (byte) 0));
                break;
            case 2:
                Log.e("[Purchases] - ERROR", (String) gi1Var.b());
                zg1.g(new wlc(new xlc(this.A, this.y, set, ntbVar, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 0), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 0), (byte) 0));
                break;
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) gi1Var.b());
                }
                zg1.g(new wlc(new xlc(this.A, this.y, set, ntbVar, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 0), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 0), (byte) 0));
                break;
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) gi1Var.b());
                }
                zg1.g(new wlc(new xlc(this.A, this.y, set, ntbVar, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 0), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 0), (byte) 0));
                break;
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                    str = (String) gi1Var.b();
                    Log.d(strL, str);
                }
                zg1.g(new wlc(new xlc(this.A, this.y, set, ntbVar, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 0), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 0), (byte) 0));
                break;
            case 6:
                Log.e("[Purchases] - ERROR", (String) gi1Var.b());
                zg1.g(new wlc(new xlc(this.A, this.y, set, ntbVar, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 0), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 0), (byte) 0));
                break;
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) gi1Var.b());
                }
                zg1.g(new wlc(new xlc(this.A, this.y, set, ntbVar, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 0), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 0), (byte) 0));
                break;
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                    str = (String) gi1Var.b();
                    Log.d(strL, str);
                }
                zg1.g(new wlc(new xlc(this.A, this.y, set, ntbVar, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 0), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 0), (byte) 0));
                break;
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                    str = (String) gi1Var.b();
                    Log.d(strL, str);
                }
                zg1.g(new wlc(new xlc(this.A, this.y, set, ntbVar, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 0), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 0), (byte) 0));
                break;
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) gi1Var.b());
                }
                zg1.g(new wlc(new xlc(this.A, this.y, set, ntbVar, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 0), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 0), (byte) 0));
                break;
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) gi1Var.b());
                }
                zg1.g(new wlc(new xlc(this.A, this.y, set, ntbVar, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 0), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 0), (byte) 0));
                break;
            case 12:
                Log.e("[Purchases] - ERROR", (String) gi1Var.b());
                zg1.g(new wlc(new xlc(this.A, this.y, set, ntbVar, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 0), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 0), (byte) 0));
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) gi1Var.b());
                }
                zg1.g(new wlc(new xlc(this.A, this.y, set, ntbVar, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 0), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 0), (byte) 0));
                break;
            case 14:
                Log.e("[Purchases] - ERROR", (String) gi1Var.b());
                zg1.g(new wlc(new xlc(this.A, this.y, set, ntbVar, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 0), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 0), (byte) 0));
                break;
            default:
                qp3.c();
                break;
        }
    }

    @Override // defpackage.vg1
    public final void p(gt5 gt5Var, gt5 gt5Var2, String str) {
        String strL;
        String str2;
        str.getClass();
        qe8 qe8Var = qe8.DEBUG;
        ji1 ji1Var = new ji1(qe8Var, (byte) 0);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                    str2 = (String) ji1Var.b();
                    Log.d(strL, str2);
                }
                zg1.g(new wlc(new emc(this.A, this.y, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 1), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 2), (byte) 1));
                break;
            case 2:
                Log.e("[Purchases] - ERROR", (String) ji1Var.b());
                zg1.g(new wlc(new emc(this.A, this.y, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 1), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 2), (byte) 1));
                break;
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                }
                zg1.g(new wlc(new emc(this.A, this.y, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 1), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 2), (byte) 1));
                break;
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                }
                zg1.g(new wlc(new emc(this.A, this.y, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 1), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 2), (byte) 1));
                break;
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                    str2 = (String) ji1Var.b();
                    Log.d(strL, str2);
                }
                zg1.g(new wlc(new emc(this.A, this.y, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 1), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 2), (byte) 1));
                break;
            case 6:
                Log.e("[Purchases] - ERROR", (String) ji1Var.b());
                zg1.g(new wlc(new emc(this.A, this.y, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 1), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 2), (byte) 1));
                break;
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                }
                zg1.g(new wlc(new emc(this.A, this.y, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 1), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 2), (byte) 1));
                break;
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                    str2 = (String) ji1Var.b();
                    Log.d(strL, str2);
                }
                zg1.g(new wlc(new emc(this.A, this.y, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 1), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 2), (byte) 1));
                break;
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                    str2 = (String) ji1Var.b();
                    Log.d(strL, str2);
                }
                zg1.g(new wlc(new emc(this.A, this.y, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 1), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 2), (byte) 1));
                break;
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                }
                zg1.g(new wlc(new emc(this.A, this.y, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 1), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 2), (byte) 1));
                break;
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                }
                zg1.g(new wlc(new emc(this.A, this.y, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 1), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 2), (byte) 1));
                break;
            case 12:
                Log.e("[Purchases] - ERROR", (String) ji1Var.b());
                zg1.g(new wlc(new emc(this.A, this.y, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 1), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 2), (byte) 1));
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                }
                zg1.g(new wlc(new emc(this.A, this.y, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 1), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 2), (byte) 1));
                break;
            case 14:
                Log.e("[Purchases] - ERROR", (String) ji1Var.b());
                zg1.g(new wlc(new emc(this.A, this.y, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 1), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 2), (byte) 1));
                break;
            default:
                qp3.c();
                break;
        }
    }

    @Override // defpackage.vg1
    public final void q(Activity activity, List list, qs7 qs7Var) {
        if (list.isEmpty()) {
            Log.e("[Purchases] - ERROR", "Tried to show in-app messages without specifying any types. Please add what types of in-app message you want to display.");
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(Integer.valueOf(((yx6) it.next()).a()));
        }
        v(null, new sz((Object) this, (Object) new WeakReference(activity), (Object) new wx6(hashSet), (Object) qs7Var, (byte) 1));
    }

    @Override // defpackage.vg1
    public final void r(long j) {
        this.D.postDelayed(new n0(this, (byte) 4), j);
    }

    public final void t(String str, kob kobVar, zh1 zh1Var) {
        String strL;
        String str2;
        str.getClass();
        kobVar.getClass();
        qe8 qe8Var = qe8.PURCHASE;
        fc fcVar = new fc(qe8Var, str, (byte) 3);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                    str2 = (String) fcVar.b();
                    Log.d(strL, str2);
                }
                zg1.g(new gc((ati) new hc(str, kobVar, w(), (byte) 0), zh1Var, (gt5) new ta1((byte) 6), (gt5) new qh1(this, (byte) 2), (fu5) new eb1(this, (byte) 1), (byte) 0));
                break;
            case 2:
                Log.e("[Purchases] - ERROR", (String) fcVar.b());
                zg1.g(new gc((ati) new hc(str, kobVar, w(), (byte) 0), zh1Var, (gt5) new ta1((byte) 6), (gt5) new qh1(this, (byte) 2), (fu5) new eb1(this, (byte) 1), (byte) 0));
                break;
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                }
                zg1.g(new gc((ati) new hc(str, kobVar, w(), (byte) 0), zh1Var, (gt5) new ta1((byte) 6), (gt5) new qh1(this, (byte) 2), (fu5) new eb1(this, (byte) 1), (byte) 0));
                break;
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                }
                zg1.g(new gc((ati) new hc(str, kobVar, w(), (byte) 0), zh1Var, (gt5) new ta1((byte) 6), (gt5) new qh1(this, (byte) 2), (fu5) new eb1(this, (byte) 1), (byte) 0));
                break;
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                    str2 = (String) fcVar.b();
                    Log.d(strL, str2);
                }
                zg1.g(new gc((ati) new hc(str, kobVar, w(), (byte) 0), zh1Var, (gt5) new ta1((byte) 6), (gt5) new qh1(this, (byte) 2), (fu5) new eb1(this, (byte) 1), (byte) 0));
                break;
            case 6:
                Log.e("[Purchases] - ERROR", (String) fcVar.b());
                zg1.g(new gc((ati) new hc(str, kobVar, w(), (byte) 0), zh1Var, (gt5) new ta1((byte) 6), (gt5) new qh1(this, (byte) 2), (fu5) new eb1(this, (byte) 1), (byte) 0));
                break;
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                }
                zg1.g(new gc((ati) new hc(str, kobVar, w(), (byte) 0), zh1Var, (gt5) new ta1((byte) 6), (gt5) new qh1(this, (byte) 2), (fu5) new eb1(this, (byte) 1), (byte) 0));
                break;
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                    str2 = (String) fcVar.b();
                    Log.d(strL, str2);
                }
                zg1.g(new gc((ati) new hc(str, kobVar, w(), (byte) 0), zh1Var, (gt5) new ta1((byte) 6), (gt5) new qh1(this, (byte) 2), (fu5) new eb1(this, (byte) 1), (byte) 0));
                break;
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                    str2 = (String) fcVar.b();
                    Log.d(strL, str2);
                }
                zg1.g(new gc((ati) new hc(str, kobVar, w(), (byte) 0), zh1Var, (gt5) new ta1((byte) 6), (gt5) new qh1(this, (byte) 2), (fu5) new eb1(this, (byte) 1), (byte) 0));
                break;
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                }
                zg1.g(new gc((ati) new hc(str, kobVar, w(), (byte) 0), zh1Var, (gt5) new ta1((byte) 6), (gt5) new qh1(this, (byte) 2), (fu5) new eb1(this, (byte) 1), (byte) 0));
                break;
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                }
                zg1.g(new gc((ati) new hc(str, kobVar, w(), (byte) 0), zh1Var, (gt5) new ta1((byte) 6), (gt5) new qh1(this, (byte) 2), (fu5) new eb1(this, (byte) 1), (byte) 0));
                break;
            case 12:
                Log.e("[Purchases] - ERROR", (String) fcVar.b());
                zg1.g(new gc((ati) new hc(str, kobVar, w(), (byte) 0), zh1Var, (gt5) new ta1((byte) 6), (gt5) new qh1(this, (byte) 2), (fu5) new eb1(this, (byte) 1), (byte) 0));
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                }
                zg1.g(new gc((ati) new hc(str, kobVar, w(), (byte) 0), zh1Var, (gt5) new ta1((byte) 6), (gt5) new qh1(this, (byte) 2), (fu5) new eb1(this, (byte) 1), (byte) 0));
                break;
            case 14:
                Log.e("[Purchases] - ERROR", (String) fcVar.b());
                zg1.g(new gc((ati) new hc(str, kobVar, w(), (byte) 0), zh1Var, (gt5) new ta1((byte) 6), (gt5) new qh1(this, (byte) 2), (fu5) new eb1(this, (byte) 1), (byte) 0));
                break;
            default:
                qp3.c();
                break;
        }
    }

    public final void u() {
        k3b k3bVar;
        synchronized (this) {
            while (true) {
                xg1 xg1Var = this.F;
                if (xg1Var == null) {
                    break;
                }
                final byte b = 1;
                if (!xg1Var.K() || (k3bVar = (k3b) this.H.poll()) == null) {
                    break;
                }
                final gt5 gt5Var = (gt5) k3bVar.q;
                Long l = (Long) k3bVar.t;
                Handler handler = this.w;
                if (l != null) {
                    handler.postDelayed(new Runnable() { // from class: jn
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            gt5 gt5Var2 = gt5Var;
                            switch (b2) {
                                case 0:
                                    gt5Var2.j(null);
                                    break;
                                case 1:
                                    gt5Var2.j(null);
                                    break;
                                default:
                                    gt5Var2.j(null);
                                    break;
                            }
                        }
                    }, l.longValue());
                } else {
                    final byte b2 = 2;
                    handler.post(new Runnable() { // from class: jn
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            gt5 gt5Var2 = gt5Var;
                            switch (b3) {
                                case 0:
                                    gt5Var2.j(null);
                                    break;
                                case 1:
                                    gt5Var2.j(null);
                                    break;
                                default:
                                    gt5Var2.j(null);
                                    break;
                            }
                        }
                    });
                }
            }
        }
    }

    public final synchronized void v(Long l, gt5 gt5Var) {
        if (k() != null) {
            k3b k3bVar = new k3b(gt5Var, l);
            this.H.add(k3bVar);
            xg1 xg1Var = this.F;
            if (e77.i(xg1Var != null ? Boolean.valueOf(xg1Var.K()) : null, Boolean.TRUE)) {
                u();
            } else {
                r(0L);
            }
            if (this.H.contains(k3bVar)) {
                this.w.postDelayed(new yt(this, k3bVar, (byte) 3), 10000L);
            }
        } else {
            gt5Var.j(new ujc(wjc.UnknownError, "BillingWrapper is not attached to a listener"));
        }
    }

    public final boolean w() {
        return this.q.a().b;
    }

    public final void x(ih1 ih1Var, xg1 xg1Var) {
        if (xg1Var == null || this.F == xg1Var) {
            m64 m64Var = this.y;
            byte b = 1;
            if (m64Var != null) {
                int i = ih1Var.a;
                String str = ih1Var.c;
                str.getClass();
                Iterator it = d9e.X(new df0(this.H, b), 100).iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    it.next();
                    i2++;
                    if (i2 < 0) {
                        bn1.a0();
                        throw null;
                    }
                }
                m64Var.c(e64.GOOGLE_BILLING_SETUP_FINISHED, jk8.S(new k3b("billing_response_code", Integer.valueOf(i)), new k3b("billing_debug_message", str), new k3b("pending_request_count", Integer.valueOf(i2))));
            }
            this.w.post(new ey(xg1Var, this, ih1Var, b));
        }
    }

    /* JADX WARN: Code duplicated, block: B:119:0x03fc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:123:0x040e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0237 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0245 A[Catch: all -> 0x026e, TryCatch #0 {, blocks: (B:67:0x0237, B:69:0x0245, B:71:0x024b, B:72:0x0253), top: B:125:0x0237 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0253 A[Catch: all -> 0x026e, TRY_LEAVE, TryCatch #0 {, blocks: (B:67:0x0237, B:69:0x0245, B:71:0x024b, B:72:0x0253), top: B:125:0x0237 }] */
    public final void y(ih1 ih1Var, List list) {
        String strL;
        String str;
        String strConcat;
        int i;
        ujc ujcVarI;
        p26 p26VarK;
        String strL2;
        String str2;
        wic wicVar;
        ArrayList arrayList;
        ih1Var.getClass();
        m64 m64Var = this.y;
        if (m64Var != null) {
            ArrayList arrayList2 = null;
            if (list != null) {
                arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    vl2.x0(arrayList, ((yhc) it.next()).a());
                }
            } else {
                arrayList = null;
            }
            if (list != null) {
                arrayList2 = new ArrayList(rl2.t0(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(fcb.X(((yhc) it2.next()).b()).name());
                }
            }
            int i2 = ih1Var.a;
            String str3 = ih1Var.c;
            str3.getClass();
            m64Var.c(e64.GOOGLE_PURCHASES_UPDATE_RECEIVED, zsk.F(jk8.S(new k3b("product_ids", arrayList), new k3b("purchase_statuses", arrayList2), new k3b("billing_response_code", Integer.valueOf(i2)), new k3b("billing_debug_message", str3))));
        }
        List<yhc> list2 = list == null ? mp4.q : list;
        if (ih1Var.a != 0 || list2.isEmpty()) {
            qe8 qe8Var = qe8.GOOGLE_ERROR;
            ah0 ah0Var = new ah0(qe8Var, ih1Var, list2, (byte) 2);
            switch (ye8.a[qe8Var.ordinal()]) {
                case 1:
                    se8 se8Var = se8.DEBUG;
                    if (m23.a.compareTo(se8Var) <= 0) {
                        strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                        str = (String) ah0Var.b();
                        Log.d(strL, str);
                    }
                    strConcat = "Error updating purchases. ".concat(ick.E0(ih1Var));
                    i = ih1Var.a;
                    if (list == null && i == 0) {
                        strConcat = "Error: onPurchasesUpdated received an OK BillingResult with a Null purchases list.";
                        i = 6;
                    }
                    ujcVarI = bv3.i(i, strConcat);
                    ayc.w(ujcVarI);
                    p26VarK = k();
                    if (p26VarK != null) {
                        p26VarK.t(ujcVarI);
                        return;
                    }
                    return;
                case 2:
                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                    strConcat = "Error updating purchases. ".concat(ick.E0(ih1Var));
                    i = ih1Var.a;
                    if (list == null) {
                        strConcat = "Error: onPurchasesUpdated received an OK BillingResult with a Null purchases list.";
                        i = 6;
                    }
                    ujcVarI = bv3.i(i, strConcat);
                    ayc.w(ujcVarI);
                    p26VarK = k();
                    if (p26VarK != null) {
                        p26VarK.t(ujcVarI);
                        return;
                    }
                    return;
                case 3:
                    se8 se8Var2 = se8.WARN;
                    if (m23.a.compareTo(se8Var2) <= 0) {
                        Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                    }
                    strConcat = "Error updating purchases. ".concat(ick.E0(ih1Var));
                    i = ih1Var.a;
                    if (list == null) {
                        strConcat = "Error: onPurchasesUpdated received an OK BillingResult with a Null purchases list.";
                        i = 6;
                    }
                    ujcVarI = bv3.i(i, strConcat);
                    ayc.w(ujcVarI);
                    p26VarK = k();
                    if (p26VarK != null) {
                        p26VarK.t(ujcVarI);
                        return;
                    }
                    return;
                case 4:
                    se8 se8Var3 = se8.INFO;
                    if (m23.a.compareTo(se8Var3) <= 0) {
                        Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                    }
                    strConcat = "Error updating purchases. ".concat(ick.E0(ih1Var));
                    i = ih1Var.a;
                    if (list == null) {
                        strConcat = "Error: onPurchasesUpdated received an OK BillingResult with a Null purchases list.";
                        i = 6;
                    }
                    ujcVarI = bv3.i(i, strConcat);
                    ayc.w(ujcVarI);
                    p26VarK = k();
                    if (p26VarK != null) {
                        p26VarK.t(ujcVarI);
                        return;
                    }
                    return;
                case 5:
                    se8 se8Var4 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var4) <= 0) {
                        strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                        str = (String) ah0Var.b();
                        Log.d(strL, str);
                    }
                    strConcat = "Error updating purchases. ".concat(ick.E0(ih1Var));
                    i = ih1Var.a;
                    if (list == null) {
                        strConcat = "Error: onPurchasesUpdated received an OK BillingResult with a Null purchases list.";
                        i = 6;
                    }
                    ujcVarI = bv3.i(i, strConcat);
                    ayc.w(ujcVarI);
                    p26VarK = k();
                    if (p26VarK != null) {
                        p26VarK.t(ujcVarI);
                        return;
                    }
                    return;
                case 6:
                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                    strConcat = "Error updating purchases. ".concat(ick.E0(ih1Var));
                    i = ih1Var.a;
                    if (list == null) {
                        strConcat = "Error: onPurchasesUpdated received an OK BillingResult with a Null purchases list.";
                        i = 6;
                    }
                    ujcVarI = bv3.i(i, strConcat);
                    ayc.w(ujcVarI);
                    p26VarK = k();
                    if (p26VarK != null) {
                        p26VarK.t(ujcVarI);
                        return;
                    }
                    return;
                case 7:
                    se8 se8Var5 = se8.INFO;
                    if (m23.a.compareTo(se8Var5) <= 0) {
                        Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                    }
                    strConcat = "Error updating purchases. ".concat(ick.E0(ih1Var));
                    i = ih1Var.a;
                    if (list == null) {
                        strConcat = "Error: onPurchasesUpdated received an OK BillingResult with a Null purchases list.";
                        i = 6;
                    }
                    ujcVarI = bv3.i(i, strConcat);
                    ayc.w(ujcVarI);
                    p26VarK = k();
                    if (p26VarK != null) {
                        p26VarK.t(ujcVarI);
                        return;
                    }
                    return;
                case 8:
                    se8 se8Var6 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var6) <= 0) {
                        strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                        str = (String) ah0Var.b();
                        Log.d(strL, str);
                    }
                    strConcat = "Error updating purchases. ".concat(ick.E0(ih1Var));
                    i = ih1Var.a;
                    if (list == null) {
                        strConcat = "Error: onPurchasesUpdated received an OK BillingResult with a Null purchases list.";
                        i = 6;
                    }
                    ujcVarI = bv3.i(i, strConcat);
                    ayc.w(ujcVarI);
                    p26VarK = k();
                    if (p26VarK != null) {
                        p26VarK.t(ujcVarI);
                        return;
                    }
                    return;
                case 9:
                    se8 se8Var7 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var7) <= 0) {
                        strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                        str = (String) ah0Var.b();
                        Log.d(strL, str);
                    }
                    strConcat = "Error updating purchases. ".concat(ick.E0(ih1Var));
                    i = ih1Var.a;
                    if (list == null) {
                        strConcat = "Error: onPurchasesUpdated received an OK BillingResult with a Null purchases list.";
                        i = 6;
                    }
                    ujcVarI = bv3.i(i, strConcat);
                    ayc.w(ujcVarI);
                    p26VarK = k();
                    if (p26VarK != null) {
                        p26VarK.t(ujcVarI);
                        return;
                    }
                    return;
                case 10:
                    se8 se8Var8 = se8.WARN;
                    if (m23.a.compareTo(se8Var8) <= 0) {
                        Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                    }
                    strConcat = "Error updating purchases. ".concat(ick.E0(ih1Var));
                    i = ih1Var.a;
                    if (list == null) {
                        strConcat = "Error: onPurchasesUpdated received an OK BillingResult with a Null purchases list.";
                        i = 6;
                    }
                    ujcVarI = bv3.i(i, strConcat);
                    ayc.w(ujcVarI);
                    p26VarK = k();
                    if (p26VarK != null) {
                        p26VarK.t(ujcVarI);
                        return;
                    }
                    return;
                case 11:
                    se8 se8Var9 = se8.WARN;
                    if (m23.a.compareTo(se8Var9) <= 0) {
                        Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                    }
                    strConcat = "Error updating purchases. ".concat(ick.E0(ih1Var));
                    i = ih1Var.a;
                    if (list == null) {
                        strConcat = "Error: onPurchasesUpdated received an OK BillingResult with a Null purchases list.";
                        i = 6;
                    }
                    ujcVarI = bv3.i(i, strConcat);
                    ayc.w(ujcVarI);
                    p26VarK = k();
                    if (p26VarK != null) {
                        p26VarK.t(ujcVarI);
                        return;
                    }
                    return;
                case 12:
                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                    strConcat = "Error updating purchases. ".concat(ick.E0(ih1Var));
                    i = ih1Var.a;
                    if (list == null) {
                        strConcat = "Error: onPurchasesUpdated received an OK BillingResult with a Null purchases list.";
                        i = 6;
                    }
                    ujcVarI = bv3.i(i, strConcat);
                    ayc.w(ujcVarI);
                    p26VarK = k();
                    if (p26VarK != null) {
                        p26VarK.t(ujcVarI);
                        return;
                    }
                    return;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    se8 se8Var10 = se8.WARN;
                    if (m23.a.compareTo(se8Var10) <= 0) {
                        Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                    }
                    strConcat = "Error updating purchases. ".concat(ick.E0(ih1Var));
                    i = ih1Var.a;
                    if (list == null) {
                        strConcat = "Error: onPurchasesUpdated received an OK BillingResult with a Null purchases list.";
                        i = 6;
                    }
                    ujcVarI = bv3.i(i, strConcat);
                    ayc.w(ujcVarI);
                    p26VarK = k();
                    if (p26VarK != null) {
                        p26VarK.t(ujcVarI);
                        return;
                    }
                    return;
                case 14:
                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                    strConcat = "Error updating purchases. ".concat(ick.E0(ih1Var));
                    i = ih1Var.a;
                    if (list == null) {
                        strConcat = "Error: onPurchasesUpdated received an OK BillingResult with a Null purchases list.";
                        i = 6;
                    }
                    ujcVarI = bv3.i(i, strConcat);
                    ayc.w(ujcVarI);
                    p26VarK = k();
                    if (p26VarK != null) {
                        p26VarK.t(ujcVarI);
                        return;
                    }
                    return;
                default:
                    qp3.c();
                    return;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (yhc yhcVar : list2) {
            f5 f5Var = new f5((Object) arrayList3, (Object) list2, (Object) this, (byte) 19);
            qe8 qe8Var2 = qe8.DEBUG;
            byte b = 0;
            di1 di1Var = new di1(qe8Var2, yhcVar, b);
            switch (ye8.a[qe8Var2.ordinal()]) {
                case 1:
                    se8 se8Var11 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var11) <= 0) {
                        strL2 = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                        str2 = (String) di1Var.b();
                        Log.d(strL2, str2);
                    }
                    synchronized (this) {
                        wicVar = (wic) this.G.get(vbb.g0(yhcVar));
                        if (wicVar != null || wicVar.a() == null) {
                            String strC = yhcVar.c();
                            strC.getClass();
                            zh1 zh1Var = new zh1(f5Var, yhcVar, b);
                            A("subs", strC, zh1Var, new f5((Object) zh1Var, (Object) this, (Object) strC, (byte) 16));
                        } else {
                            f5Var.j(h6e.E0(yhcVar, wicVar));
                        }
                    }
                    break;
                case 2:
                    Log.e("[Purchases] - ERROR", (String) di1Var.b());
                    synchronized (this) {
                        wicVar = (wic) this.G.get(vbb.g0(yhcVar));
                        if (wicVar != null) {
                            String strC2 = yhcVar.c();
                            strC2.getClass();
                            zh1 zh1Var2 = new zh1(f5Var, yhcVar, b);
                            A("subs", strC2, zh1Var2, new f5((Object) zh1Var2, (Object) this, (Object) strC2, (byte) 16));
                        } else {
                            String strC3 = yhcVar.c();
                            strC3.getClass();
                            zh1 zh1Var3 = new zh1(f5Var, yhcVar, b);
                            A("subs", strC3, zh1Var3, new f5((Object) zh1Var3, (Object) this, (Object) strC3, (byte) 16));
                        }
                        break;
                    }
                    break;
                case 3:
                    se8 se8Var12 = se8.WARN;
                    if (m23.a.compareTo(se8Var12) <= 0) {
                        Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) di1Var.b());
                    }
                    synchronized (this) {
                        wicVar = (wic) this.G.get(vbb.g0(yhcVar));
                        if (wicVar != null) {
                            String strC4 = yhcVar.c();
                            strC4.getClass();
                            zh1 zh1Var4 = new zh1(f5Var, yhcVar, b);
                            A("subs", strC4, zh1Var4, new f5((Object) zh1Var4, (Object) this, (Object) strC4, (byte) 16));
                        } else {
                            String strC5 = yhcVar.c();
                            strC5.getClass();
                            zh1 zh1Var5 = new zh1(f5Var, yhcVar, b);
                            A("subs", strC5, zh1Var5, new f5((Object) zh1Var5, (Object) this, (Object) strC5, (byte) 16));
                        }
                        break;
                    }
                    break;
                case 4:
                    se8 se8Var13 = se8.INFO;
                    if (m23.a.compareTo(se8Var13) <= 0) {
                        Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) di1Var.b());
                    }
                    synchronized (this) {
                        wicVar = (wic) this.G.get(vbb.g0(yhcVar));
                        if (wicVar != null) {
                            String strC6 = yhcVar.c();
                            strC6.getClass();
                            zh1 zh1Var6 = new zh1(f5Var, yhcVar, b);
                            A("subs", strC6, zh1Var6, new f5((Object) zh1Var6, (Object) this, (Object) strC6, (byte) 16));
                        } else {
                            String strC7 = yhcVar.c();
                            strC7.getClass();
                            zh1 zh1Var7 = new zh1(f5Var, yhcVar, b);
                            A("subs", strC7, zh1Var7, new f5((Object) zh1Var7, (Object) this, (Object) strC7, (byte) 16));
                        }
                        break;
                    }
                    break;
                case 5:
                    se8 se8Var14 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var14) <= 0) {
                        strL2 = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                        str2 = (String) di1Var.b();
                        Log.d(strL2, str2);
                    }
                    synchronized (this) {
                        wicVar = (wic) this.G.get(vbb.g0(yhcVar));
                        if (wicVar != null) {
                            String strC8 = yhcVar.c();
                            strC8.getClass();
                            zh1 zh1Var8 = new zh1(f5Var, yhcVar, b);
                            A("subs", strC8, zh1Var8, new f5((Object) zh1Var8, (Object) this, (Object) strC8, (byte) 16));
                        } else {
                            String strC9 = yhcVar.c();
                            strC9.getClass();
                            zh1 zh1Var9 = new zh1(f5Var, yhcVar, b);
                            A("subs", strC9, zh1Var9, new f5((Object) zh1Var9, (Object) this, (Object) strC9, (byte) 16));
                        }
                        break;
                    }
                    break;
                case 6:
                    Log.e("[Purchases] - ERROR", (String) di1Var.b());
                    synchronized (this) {
                        wicVar = (wic) this.G.get(vbb.g0(yhcVar));
                        if (wicVar != null) {
                            String strC10 = yhcVar.c();
                            strC10.getClass();
                            zh1 zh1Var10 = new zh1(f5Var, yhcVar, b);
                            A("subs", strC10, zh1Var10, new f5((Object) zh1Var10, (Object) this, (Object) strC10, (byte) 16));
                        } else {
                            String strC11 = yhcVar.c();
                            strC11.getClass();
                            zh1 zh1Var11 = new zh1(f5Var, yhcVar, b);
                            A("subs", strC11, zh1Var11, new f5((Object) zh1Var11, (Object) this, (Object) strC11, (byte) 16));
                        }
                        break;
                    }
                    break;
                case 7:
                    se8 se8Var15 = se8.INFO;
                    if (m23.a.compareTo(se8Var15) <= 0) {
                        Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) di1Var.b());
                    }
                    synchronized (this) {
                        wicVar = (wic) this.G.get(vbb.g0(yhcVar));
                        if (wicVar != null) {
                            String strC12 = yhcVar.c();
                            strC12.getClass();
                            zh1 zh1Var12 = new zh1(f5Var, yhcVar, b);
                            A("subs", strC12, zh1Var12, new f5((Object) zh1Var12, (Object) this, (Object) strC12, (byte) 16));
                        } else {
                            String strC13 = yhcVar.c();
                            strC13.getClass();
                            zh1 zh1Var13 = new zh1(f5Var, yhcVar, b);
                            A("subs", strC13, zh1Var13, new f5((Object) zh1Var13, (Object) this, (Object) strC13, (byte) 16));
                        }
                        break;
                    }
                    break;
                case 8:
                    se8 se8Var16 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var16) <= 0) {
                        strL2 = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                        str2 = (String) di1Var.b();
                        Log.d(strL2, str2);
                    }
                    synchronized (this) {
                        wicVar = (wic) this.G.get(vbb.g0(yhcVar));
                        if (wicVar != null) {
                            String strC14 = yhcVar.c();
                            strC14.getClass();
                            zh1 zh1Var14 = new zh1(f5Var, yhcVar, b);
                            A("subs", strC14, zh1Var14, new f5((Object) zh1Var14, (Object) this, (Object) strC14, (byte) 16));
                        } else {
                            String strC15 = yhcVar.c();
                            strC15.getClass();
                            zh1 zh1Var15 = new zh1(f5Var, yhcVar, b);
                            A("subs", strC15, zh1Var15, new f5((Object) zh1Var15, (Object) this, (Object) strC15, (byte) 16));
                        }
                        break;
                    }
                    break;
                case 9:
                    se8 se8Var17 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var17) <= 0) {
                        strL2 = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                        str2 = (String) di1Var.b();
                        Log.d(strL2, str2);
                    }
                    synchronized (this) {
                        wicVar = (wic) this.G.get(vbb.g0(yhcVar));
                        if (wicVar != null) {
                            String strC16 = yhcVar.c();
                            strC16.getClass();
                            zh1 zh1Var16 = new zh1(f5Var, yhcVar, b);
                            A("subs", strC16, zh1Var16, new f5((Object) zh1Var16, (Object) this, (Object) strC16, (byte) 16));
                        } else {
                            String strC17 = yhcVar.c();
                            strC17.getClass();
                            zh1 zh1Var17 = new zh1(f5Var, yhcVar, b);
                            A("subs", strC17, zh1Var17, new f5((Object) zh1Var17, (Object) this, (Object) strC17, (byte) 16));
                        }
                        break;
                    }
                    break;
                case 10:
                    se8 se8Var18 = se8.WARN;
                    if (m23.a.compareTo(se8Var18) <= 0) {
                        Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) di1Var.b());
                    }
                    synchronized (this) {
                        wicVar = (wic) this.G.get(vbb.g0(yhcVar));
                        if (wicVar != null) {
                            String strC18 = yhcVar.c();
                            strC18.getClass();
                            zh1 zh1Var18 = new zh1(f5Var, yhcVar, b);
                            A("subs", strC18, zh1Var18, new f5((Object) zh1Var18, (Object) this, (Object) strC18, (byte) 16));
                        } else {
                            String strC19 = yhcVar.c();
                            strC19.getClass();
                            zh1 zh1Var19 = new zh1(f5Var, yhcVar, b);
                            A("subs", strC19, zh1Var19, new f5((Object) zh1Var19, (Object) this, (Object) strC19, (byte) 16));
                        }
                        break;
                    }
                    break;
                case 11:
                    se8 se8Var19 = se8.WARN;
                    if (m23.a.compareTo(se8Var19) <= 0) {
                        Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) di1Var.b());
                    }
                    synchronized (this) {
                        wicVar = (wic) this.G.get(vbb.g0(yhcVar));
                        if (wicVar != null) {
                            String strC110 = yhcVar.c();
                            strC110.getClass();
                            zh1 zh1Var110 = new zh1(f5Var, yhcVar, b);
                            A("subs", strC110, zh1Var110, new f5((Object) zh1Var110, (Object) this, (Object) strC110, (byte) 16));
                        } else {
                            String strC111 = yhcVar.c();
                            strC111.getClass();
                            zh1 zh1Var111 = new zh1(f5Var, yhcVar, b);
                            A("subs", strC111, zh1Var111, new f5((Object) zh1Var111, (Object) this, (Object) strC111, (byte) 16));
                        }
                        break;
                    }
                    break;
                case 12:
                    Log.e("[Purchases] - ERROR", (String) di1Var.b());
                    synchronized (this) {
                        wicVar = (wic) this.G.get(vbb.g0(yhcVar));
                        if (wicVar != null) {
                            String strC112 = yhcVar.c();
                            strC112.getClass();
                            zh1 zh1Var112 = new zh1(f5Var, yhcVar, b);
                            A("subs", strC112, zh1Var112, new f5((Object) zh1Var112, (Object) this, (Object) strC112, (byte) 16));
                        } else {
                            String strC113 = yhcVar.c();
                            strC113.getClass();
                            zh1 zh1Var113 = new zh1(f5Var, yhcVar, b);
                            A("subs", strC113, zh1Var113, new f5((Object) zh1Var113, (Object) this, (Object) strC113, (byte) 16));
                        }
                        break;
                    }
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    se8 se8Var20 = se8.WARN;
                    if (m23.a.compareTo(se8Var20) <= 0) {
                        Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) di1Var.b());
                    }
                    synchronized (this) {
                        wicVar = (wic) this.G.get(vbb.g0(yhcVar));
                        if (wicVar != null) {
                            String strC114 = yhcVar.c();
                            strC114.getClass();
                            zh1 zh1Var114 = new zh1(f5Var, yhcVar, b);
                            A("subs", strC114, zh1Var114, new f5((Object) zh1Var114, (Object) this, (Object) strC114, (byte) 16));
                        } else {
                            String strC115 = yhcVar.c();
                            strC115.getClass();
                            zh1 zh1Var115 = new zh1(f5Var, yhcVar, b);
                            A("subs", strC115, zh1Var115, new f5((Object) zh1Var115, (Object) this, (Object) strC115, (byte) 16));
                        }
                        break;
                    }
                    break;
                case 14:
                    Log.e("[Purchases] - ERROR", (String) di1Var.b());
                    synchronized (this) {
                        wicVar = (wic) this.G.get(vbb.g0(yhcVar));
                        if (wicVar != null) {
                            String strC116 = yhcVar.c();
                            strC116.getClass();
                            zh1 zh1Var116 = new zh1(f5Var, yhcVar, b);
                            A("subs", strC116, zh1Var116, new f5((Object) zh1Var116, (Object) this, (Object) strC116, (byte) 16));
                        } else {
                            String strC117 = yhcVar.c();
                            strC117.getClass();
                            zh1 zh1Var117 = new zh1(f5Var, yhcVar, b);
                            A("subs", strC117, zh1Var117, new f5((Object) zh1Var117, (Object) this, (Object) strC117, (byte) 16));
                        }
                        break;
                    }
                    break;
                default:
                    qp3.c();
                    return;
            }
        }
    }

    public final void z(gt5 gt5Var, gt5 gt5Var2, String str) {
        String strL;
        String str2;
        qe8 qe8Var = qe8.DEBUG;
        ii1 ii1Var = new ii1(qe8Var, str, (byte) 0);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                    str2 = (String) ii1Var.b();
                    Log.d(strL, str2);
                }
                zg1.g(new ylc(new zlc(this.A, this.y, str, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 2), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 1)));
                break;
            case 2:
                Log.e("[Purchases] - ERROR", (String) ii1Var.b());
                zg1.g(new ylc(new zlc(this.A, this.y, str, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 2), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 1)));
                break;
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ii1Var.b());
                }
                zg1.g(new ylc(new zlc(this.A, this.y, str, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 2), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 1)));
                break;
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ii1Var.b());
                }
                zg1.g(new ylc(new zlc(this.A, this.y, str, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 2), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 1)));
                break;
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                    str2 = (String) ii1Var.b();
                    Log.d(strL, str2);
                }
                zg1.g(new ylc(new zlc(this.A, this.y, str, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 2), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 1)));
                break;
            case 6:
                Log.e("[Purchases] - ERROR", (String) ii1Var.b());
                zg1.g(new ylc(new zlc(this.A, this.y, str, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 2), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 1)));
                break;
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ii1Var.b());
                }
                zg1.g(new ylc(new zlc(this.A, this.y, str, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 2), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 1)));
                break;
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                    str2 = (String) ii1Var.b();
                    Log.d(strL, str2);
                }
                zg1.g(new ylc(new zlc(this.A, this.y, str, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 2), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 1)));
                break;
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                    str2 = (String) ii1Var.b();
                    Log.d(strL, str2);
                }
                zg1.g(new ylc(new zlc(this.A, this.y, str, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 2), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 1)));
                break;
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ii1Var.b());
                }
                zg1.g(new ylc(new zlc(this.A, this.y, str, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 2), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 1)));
                break;
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ii1Var.b());
                }
                zg1.g(new ylc(new zlc(this.A, this.y, str, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 2), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 1)));
                break;
            case 12:
                Log.e("[Purchases] - ERROR", (String) ii1Var.b());
                zg1.g(new ylc(new zlc(this.A, this.y, str, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 2), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 1)));
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ii1Var.b());
                }
                zg1.g(new ylc(new zlc(this.A, this.y, str, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 2), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 1)));
                break;
            case 14:
                Log.e("[Purchases] - ERROR", (String) ii1Var.b());
                zg1.g(new ylc(new zlc(this.A, this.y, str, w()), gt5Var, gt5Var2, new sh1(this, gt5Var2, (byte) 2), new hi1(2, this, ki1.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0, (byte) 1)));
                break;
            default:
                qp3.c();
                break;
        }
    }
}
