package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class i1l extends bzk {
    public volatile v0l A;
    public v0l B;
    public boolean C;
    public final Object D;
    public volatile v0l u;
    public volatile v0l v;
    public v0l w;
    public final ConcurrentHashMap x;
    public xwk y;
    public volatile boolean z;

    public i1l(f4l f4lVar) {
        super(f4lVar);
        this.D = new Object();
        this.x = new ConcurrentHashMap();
    }

    @Override // defpackage.bzk
    public final boolean c0() {
        return false;
    }

    public final void d0(String str, v0l v0lVar, boolean z) {
        v0l v0lVar2;
        v0l v0lVar3 = this.u == null ? this.v : this.u;
        if (v0lVar.b == null) {
            v0lVar2 = new v0l(v0lVar.a, str != null ? i0(str) : null, v0lVar.c, v0lVar.e, v0lVar.f, v0lVar.g);
        } else {
            v0lVar2 = v0lVar;
        }
        this.v = this.u;
        this.u = v0lVar2;
        f4l f4lVar = (f4l) this.q;
        f4lVar.C.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        n0l n0lVar = f4lVar.y;
        f4l.m(n0lVar);
        n0lVar.j0(new y0l(this, v0lVar2, v0lVar3, jElapsedRealtime, z));
    }

    public final void e0(v0l v0lVar, boolean z, long j) {
        f4l f4lVar = (f4l) this.q;
        qwk qwkVar = f4lVar.F;
        f4l.j(qwkVar);
        f4lVar.C.getClass();
        qwkVar.c0(SystemClock.elapsedRealtime());
        boolean z2 = v0lVar != null && v0lVar.d;
        o1l o1lVar = f4lVar.z;
        f4l.l(o1lVar);
        if (!o1lVar.x.a0(j, z2, z) || v0lVar == null) {
            return;
        }
        v0lVar.d = false;
    }

    public final v0l f0(xwk xwkVar) {
        ual.p(xwkVar);
        Integer numValueOf = Integer.valueOf(xwkVar.q);
        ConcurrentHashMap concurrentHashMap = this.x;
        v0l v0lVar = (v0l) concurrentHashMap.get(numValueOf);
        if (v0lVar == null) {
            String str = xwkVar.t;
            String strI0 = str == null ? "Activity" : i0(str);
            gcl gclVar = ((f4l) this.q).A;
            f4l.k(gclVar);
            v0lVar = new v0l(null, strI0, gclVar.c1(), false, 0L, 0L);
            concurrentHashMap.put(numValueOf, v0lVar);
        }
        return this.A != null ? this.A : v0lVar;
    }

    public final v0l g0(boolean z) {
        a0();
        P();
        v0l v0lVar = this.w;
        return (z && v0lVar == null) ? this.B : v0lVar;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0033  */
    public final void h0(v0l v0lVar, v0l v0lVar2, long j, boolean z, Bundle bundle) {
        boolean z2;
        f4l f4lVar = (f4l) this.q;
        P();
        boolean z3 = false;
        if (v0lVar2 != null) {
            if (v0lVar2.c == v0lVar.c && Objects.equals(v0lVar2.b, v0lVar.b) && Objects.equals(v0lVar2.a, v0lVar.a)) {
                z2 = false;
            } else {
                z2 = true;
            }
        } else {
            z2 = true;
        }
        if (z && this.w != null) {
            z3 = true;
        }
        if (z2) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            gcl.b1(v0lVar, bundle2, true);
            if (v0lVar2 != null) {
                String str = v0lVar2.a;
                if (str != null) {
                    bundle2.putString("_pn", str);
                }
                String str2 = v0lVar2.b;
                if (str2 != null) {
                    bundle2.putString("_pc", str2);
                }
                bundle2.putLong("_pi", v0lVar2.c);
            }
            if (z3) {
                o1l o1lVar = f4lVar.z;
                f4l.l(o1lVar);
                t0l t0lVar = o1lVar.x;
                long j2 = j - t0lVar.u;
                t0lVar.u = j;
                if (j2 > 0) {
                    gcl gclVar = f4lVar.A;
                    f4l.k(gclVar);
                    gclVar.O0(bundle2, j2);
                }
            }
            zrk zrkVar = f4lVar.v;
            xe8 xe8Var = f4lVar.C;
            if (!zrkVar.n0()) {
                bundle2.putLong("_mst", 1L);
            }
            boolean z4 = v0lVar.e;
            String str3 = true != z4 ? "auto" : "app";
            xe8Var.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z4) {
                long j3 = v0lVar.f;
                if (j3 != 0) {
                    jCurrentTimeMillis = j3;
                }
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (z4) {
                long j4 = v0lVar.g;
                if (j4 != 0) {
                    jElapsedRealtime = j4;
                }
            }
            u8l u8lVar = f4lVar.E;
            f4l.l(u8lVar);
            u8lVar.l0(jCurrentTimeMillis, jElapsedRealtime, bundle2, str3, "_vs");
        }
        if (z3) {
            e0(this.w, true, j);
        }
        this.w = v0lVar;
        if (v0lVar.e) {
            this.B = v0lVar;
        }
        eal ealVarO = f4lVar.o();
        ealVarO.P();
        ealVarO.a0();
        ealVarO.o0(new nz3(ealVarO, v0lVar));
    }

    public final String i0(String str) {
        String[] strArrSplit = str.split("\\.");
        int length = strArrSplit.length;
        String str2 = length > 0 ? strArrSplit[length - 1] : "";
        f4l f4lVar = (f4l) this.q;
        int length2 = str2.length();
        f4lVar.v.getClass();
        if (length2 <= 500) {
            return str2;
        }
        f4lVar.v.getClass();
        return str2.substring(0, 500);
    }

    public final void j0(xwk xwkVar, Bundle bundle) {
        Bundle bundle2;
        if (!((f4l) this.q).v.n0() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.x.put(Integer.valueOf(xwkVar.q), new v0l(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id"), false, 0L, 0L));
    }
}
