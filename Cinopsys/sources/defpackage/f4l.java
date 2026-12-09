package defpackage;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public final class f4l implements a6l {
    public static volatile f4l Y;
    public final gcl A;
    public final r1l B;
    public final xe8 C;
    public final i1l D;
    public final u8l E;
    public final qwk F;
    public final d9l G;
    public final String H;
    public zzk I;
    public eal J;
    public psk K;
    public p1l L;
    public b2l M;
    public fsk N;
    public Boolean P;
    public long Q;
    public volatile Boolean R;
    public volatile boolean S;
    public int T;
    public int U;
    public final long W;
    public final long X;
    public final Context q;
    public final boolean t;
    public final dvg u;
    public final zrk v;
    public final h3l w;
    public final k2l x;
    public final n0l y;
    public final o1l z;
    public boolean O = false;
    public final AtomicInteger V = new AtomicInteger(0);

    public f4l(m6l m6lVar) {
        long jCurrentTimeMillis;
        long jElapsedRealtime;
        Context applicationContext;
        boolean z = false;
        Context context = m6lVar.a;
        dvg dvgVar = new dvg((byte) 7);
        this.u = dvgVar;
        bki.g = dvgVar;
        this.q = context;
        this.t = m6lVar.e;
        this.R = m6lVar.b;
        this.H = m6lVar.h;
        this.S = true;
        if (fbl.b == null) {
            Object obj = fbl.a;
            synchronized (obj) {
                if (fbl.b == null) {
                    synchronized (obj) {
                        try {
                            ral ralVar = fbl.b;
                            Context applicationContext2 = context.getApplicationContext();
                            applicationContext2 = applicationContext2 == null ? context : applicationContext2;
                            if (ralVar == null) {
                                fbl.b = new ral(applicationContext2, d26.F(new lo4(applicationContext2, z)));
                                fbl.c.incrementAndGet();
                            } else if (ralVar.a != applicationContext2) {
                                sal.a();
                                obl.a();
                                fbl.b = new ral(applicationContext2, d26.F(new lo4(applicationContext2, z)));
                                fbl.c.incrementAndGet();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        }
        this.C = xe8.M;
        y9l y9lVar = new y9l(context, o9l.a, e50.a, a36.c);
        String strConcat = "com.google.android.gms.measurement#".concat(String.valueOf(context.getPackageName()));
        iyg iygVarB = iyg.b();
        iygVarB.d = new y9e((Object) strConcat, (Object) new String[0], (byte) 20);
        y9lVar.b(0, iygVarB.a());
        AtomicReference atomicReference = zal.j;
        if (atomicReference.get() == null) {
            try {
                applicationContext = context.getApplicationContext();
            } catch (NullPointerException unused) {
                zal.b();
                dtk.J(Level.WARNING, (Executor) zal.l.get(), null, "context.getApplicationContext() yielded NullPointerException", new Object[0]);
                applicationContext = null;
            }
            if (applicationContext != null) {
                while (!atomicReference.compareAndSet(null, applicationContext) && atomicReference.get() == null) {
                }
            }
        }
        Long l = m6lVar.f;
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            this.C.getClass();
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        this.W = jCurrentTimeMillis;
        Long l2 = m6lVar.g;
        if (l2 != null) {
            jElapsedRealtime = l2.longValue();
        } else {
            this.C.getClass();
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        this.X = jElapsedRealtime;
        zrk zrkVar = new zrk(this);
        zrkVar.v = fvg.u;
        this.v = zrkVar;
        h3l h3lVar = new h3l(this);
        h3lVar.c0();
        this.w = h3lVar;
        k2l k2lVar = new k2l(this);
        k2lVar.c0();
        this.x = k2lVar;
        gcl gclVar = new gcl(this);
        gclVar.c0();
        this.A = gclVar;
        this.B = new r1l(new j6l(m6lVar, this));
        this.F = new qwk(this);
        i1l i1lVar = new i1l(this);
        i1lVar.b0();
        this.D = i1lVar;
        u8l u8lVar = new u8l(this);
        u8lVar.b0();
        this.E = u8lVar;
        o1l o1lVar = new o1l(this);
        o1lVar.b0();
        this.z = o1lVar;
        d9l d9lVar = new d9l(this);
        ((f4l) d9lVar.q).T++;
        d9lVar.c0();
        this.G = d9lVar;
        n0l n0lVar = new n0l(this);
        n0lVar.c0();
        this.y = n0lVar;
        vwk vwkVar = m6lVar.d;
        z = vwkVar == null || vwkVar.t == 0;
        if (this.q.getApplicationContext() instanceof Application) {
            l(u8lVar);
            if (((f4l) u8lVar.q).q.getApplicationContext() instanceof Application) {
                Application application = (Application) ((f4l) u8lVar.q).q.getApplicationContext();
                eb2 eb2Var = u8lVar.u;
                if (eb2Var == null) {
                    eb2Var = new eb2(u8lVar, (byte) 2);
                    u8lVar.u = eb2Var;
                }
                if (z) {
                    application.unregisterActivityLifecycleCallbacks(eb2Var);
                    application.registerActivityLifecycleCallbacks(u8lVar.u);
                    k2l k2lVar2 = ((f4l) u8lVar.q).x;
                    m(k2lVar2);
                    k2lVar2.F.a("Registered activity lifecycle callback");
                }
            }
        } else {
            m(k2lVar);
            k2lVar.A.a("Application context is not an Application");
        }
        n0lVar.j0(new nz3(this, m6lVar, (byte) 10));
    }

    public static f4l a(Context context, vwk vwkVar, Long l, Long l2) {
        Bundle bundle;
        if (vwkVar != null) {
            Bundle bundle2 = vwkVar.v;
            vwkVar = new vwk(vwkVar.q, vwkVar.t, vwkVar.u, bundle2, null);
        }
        ual.p(context);
        ual.p(context.getApplicationContext());
        if (Y == null) {
            synchronized (f4l.class) {
                if (Y == null) {
                    Y = new f4l(new m6l(context, vwkVar, l, l2));
                }
            }
        } else if (vwkVar != null && (bundle = vwkVar.v) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            ual.p(Y);
            Y.R = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled"));
        }
        ual.p(Y);
        return Y;
    }

    public static final void j(uxk uxkVar) {
        if (uxkVar != null) {
            return;
        }
        ds.r("Component not created");
    }

    public static final void k(znk znkVar) {
        if (znkVar != null) {
            return;
        }
        ds.r("Component not created");
    }

    public static final void l(bzk bzkVar) {
        if (bzkVar == null) {
            ds.r("Component not created");
        } else {
            if (bzkVar.t) {
                return;
            }
            ds.r("Component not initialized: ".concat(String.valueOf(bzkVar.getClass())));
        }
    }

    public static final void m(x5l x5lVar) {
        if (x5lVar == null) {
            ds.r("Component not created");
        } else {
            if (x5lVar.t) {
                return;
            }
            ds.r("Component not initialized: ".concat(String.valueOf(x5lVar.getClass())));
        }
    }

    public final boolean b() {
        return f() == 0;
    }

    @Override // defpackage.a6l
    public final dvg c() {
        return this.u;
    }

    @Override // defpackage.a6l
    public final k2l d() {
        k2l k2lVar = this.x;
        m(k2lVar);
        return k2lVar;
    }

    @Override // defpackage.a6l
    public final xe8 e() {
        return this.C;
    }

    public final int f() {
        n0l n0lVar = this.y;
        m(n0lVar);
        n0lVar.P();
        zrk zrkVar = this.v;
        if (zrkVar.m0()) {
            return 1;
        }
        m(n0lVar);
        n0lVar.P();
        if (!this.S) {
            return 8;
        }
        h3l h3lVar = this.w;
        k(h3lVar);
        h3lVar.P();
        Boolean boolValueOf = h3lVar.e0().contains("measurement_enabled") ? Boolean.valueOf(h3lVar.e0().getBoolean("measurement_enabled", true)) : null;
        if (boolValueOf != null) {
            return !boolValueOf.booleanValue() ? 3 : 0;
        }
        dvg dvgVar = ((f4l) zrkVar.q).u;
        Boolean boolL0 = zrkVar.l0("firebase_analytics_collection_enabled");
        if (boolL0 != null) {
            return !boolL0.booleanValue() ? 4 : 0;
        }
        return (this.R == null || this.R.booleanValue()) ? 0 : 7;
    }

    @Override // defpackage.a6l
    public final n0l g() {
        n0l n0lVar = this.y;
        m(n0lVar);
        return n0lVar;
    }

    @Override // defpackage.a6l
    public final Context h() {
        return this.q;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0035  */
    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    /* JADX WARN: Code duplicated, block: B:27:0x007d  */
    public final boolean i() {
        gcl gclVar;
        Context context;
        boolean z = false;
        if (!this.O) {
            ds.r("AppMeasurement is not initialized");
            return false;
        }
        n0l n0lVar = this.y;
        m(n0lVar);
        n0lVar.P();
        Boolean bool = this.P;
        xe8 xe8Var = this.C;
        if (bool == null || this.Q == 0) {
            xe8Var.getClass();
            this.Q = SystemClock.elapsedRealtime();
            gclVar = this.A;
            k(gclVar);
            if (gclVar.y0("android.permission.INTERNET") && gclVar.y0("android.permission.ACCESS_NETWORK_STATE")) {
                context = this.q;
                if (ufk.a(context).b() || this.v.b0() || (gcl.a1(context) && gcl.w0(context))) {
                    z = true;
                }
            }
            this.P = Boolean.valueOf(z);
            if (z) {
                this.P = Boolean.valueOf(gclVar.i0(q().g0()));
            }
        } else if (!bool.booleanValue()) {
            xe8Var.getClass();
            if (Math.abs(SystemClock.elapsedRealtime() - this.Q) > 1000) {
                xe8Var.getClass();
                this.Q = SystemClock.elapsedRealtime();
                gclVar = this.A;
                k(gclVar);
                if (gclVar.y0("android.permission.INTERNET")) {
                    context = this.q;
                    if (ufk.a(context).b()) {
                        z = true;
                    } else {
                        z = true;
                    }
                }
                this.P = Boolean.valueOf(z);
                if (z) {
                    this.P = Boolean.valueOf(gclVar.i0(q().g0()));
                }
            }
        }
        return this.P.booleanValue();
    }

    public final zzk n() {
        l(this.I);
        return this.I;
    }

    public final eal o() {
        l(this.J);
        return this.J;
    }

    public final psk p() {
        m(this.K);
        return this.K;
    }

    public final p1l q() {
        l(this.L);
        return this.L;
    }

    public final b2l r() {
        j(this.M);
        return this.M;
    }
}
