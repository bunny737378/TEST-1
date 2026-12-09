package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gv1 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ qt5 u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ gv1(v2 v2Var, boolean z, gt5 gt5Var, yth ythVar, e4a e4aVar) {
        this.q = (byte) 1;
        this.v = v2Var;
        this.t = z;
        this.u = gt5Var;
        this.w = ythVar;
        this.x = e4aVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        qt5 qt5Var = this.u;
        Object obj = this.x;
        Object obj2 = this.w;
        Object obj3 = this.v;
        switch (b) {
            case 0:
                ev1 ev1Var = (ev1) obj;
                ((kpe) obj3).a();
                rh9.a((a6a) obj2, ev1Var.a, wh9.u, ev1Var.c, false, ev1Var.d, ev1Var.f, ev1Var.g, ev1Var.h, ev1Var.o, ev1Var.r, ev1Var.s, null, ev1Var.t, ev1Var.v, ev1Var.u, ev1Var.b, ev1Var.e, null, this.t, 133128);
                ((gt5) qt5Var).j(ev1Var.a);
                break;
            case 1:
                v2 v2Var = (v2) obj3;
                gt5 gt5Var = (gt5) qt5Var;
                yth ythVar = (yth) obj2;
                e4a e4aVar = (e4a) obj;
                e4aVar.setValue(Boolean.valueOf(!((Boolean) e4aVar.getValue()).booleanValue()));
                if (((Boolean) e4aVar.getValue()).booleanValue() && v2Var.isEmpty() && !this.t) {
                    gt5Var.j(Long.valueOf(ythVar.a));
                }
                break;
            case 2:
                wl3 wl3Var = (wl3) qt5Var;
                ((aca) ((ty2) obj3).z).g((String) obj2, this.t, (Set) obj, new ok5((Object) wl3Var, (byte) 22), new cob(wl3Var, (byte) 2), new cob(wl3Var, (byte) 3));
                break;
            case 3:
                a6a a6aVar = (a6a) obj2;
                rvb rvbVar = (rvb) obj3;
                ut5 ut5Var = (ut5) obj;
                ut5 ut5Var2 = (ut5) qt5Var;
                String str = rvbVar.a;
                boolean z = rvbVar.n;
                boolean z2 = rvbVar.m;
                boolean z3 = rvbVar.l;
                rh9.a(a6aVar, str, (!z3 || z) ? wh9.t : wh9.u, rvbVar.b, z2, rvbVar.c, rvbVar.d, rvbVar.e, rvbVar.f, rvbVar.h, rvbVar.g, null, rvbVar.o, null, null, z3 ? rvbVar.k : null, rvbVar.i, rvbVar.j, null, this.t, 144384);
                if (z || !z3) {
                    ut5Var.p(str, Boolean.valueOf(z2));
                } else {
                    ut5Var2.p(str, Boolean.valueOf(z2));
                }
                break;
            default:
                ev1 ev1Var2 = (ev1) obj;
                ((kpe) obj3).a();
                rh9.a((a6a) obj2, ev1Var2.a, wh9.u, ev1Var2.c, false, ev1Var2.d, ev1Var2.f, ev1Var2.g, ev1Var2.h, ev1Var2.o, ev1Var2.r, ev1Var2.s, null, ev1Var2.t, ev1Var2.v, ev1Var2.u, ev1Var2.b, ev1Var2.e, null, this.t, 133128);
                ((ut5) qt5Var).p(ev1Var2.a, null);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ gv1(ty2 ty2Var, String str, boolean z, Set set, wl3 wl3Var) {
        this.q = (byte) 2;
        this.v = ty2Var;
        this.w = str;
        this.t = z;
        this.x = set;
        this.u = wl3Var;
    }

    public /* synthetic */ gv1(a6a a6aVar, rvb rvbVar, boolean z, ut5 ut5Var, ut5 ut5Var2) {
        this.q = (byte) 3;
        this.w = a6aVar;
        this.v = rvbVar;
        this.t = z;
        this.x = ut5Var;
        this.u = ut5Var2;
    }

    public /* synthetic */ gv1(kpe kpeVar, a6a a6aVar, ev1 ev1Var, boolean z, qt5 qt5Var, byte b) {
        this.q = b;
        this.v = kpeVar;
        this.w = a6aVar;
        this.x = ev1Var;
        this.t = z;
        this.u = qt5Var;
    }
}
