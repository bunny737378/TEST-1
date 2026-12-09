package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ku2 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ qt5 w;
    public final /* synthetic */ Object x;

    public /* synthetic */ ku2(Object obj, Object obj2, boolean z, qt5 qt5Var, Object obj3, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = z;
        this.w = qt5Var;
        this.x = obj3;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj = this.x;
        qt5 qt5Var = this.w;
        Object obj2 = this.v;
        Object obj3 = this.u;
        switch (b) {
            case 0:
                e4a e4aVar = (e4a) obj;
                Set set = (Set) e4aVar.getValue();
                long j = ((yth) obj3).a;
                boolean zContains = set.contains(Long.valueOf(j));
                Set set2 = (Set) e4aVar.getValue();
                e4aVar.setValue(set2.contains(Long.valueOf(j)) ? cce.k0(set2, Long.valueOf(j)) : cce.o0(set2, Long.valueOf(j)));
                if (!zContains && ((v2) obj2).isEmpty() && !this.t) {
                    ((gt5) qt5Var).j(Long.valueOf(j));
                }
                break;
            case 1:
                ut5 ut5Var = (ut5) qt5Var;
                a6a a6aVar = (a6a) obj3;
                rvb rvbVar = (rvb) obj2;
                String str = rvbVar.a;
                boolean z = rvbVar.n;
                boolean z2 = rvbVar.m;
                boolean z3 = rvbVar.l;
                rh9.a(a6aVar, str, (!z3 || z) ? wh9.t : wh9.u, rvbVar.b, z2, rvbVar.c, rvbVar.d, rvbVar.e, rvbVar.f, rvbVar.h, rvbVar.g, null, rvbVar.o, null, null, z3 ? rvbVar.k : null, rvbVar.i, rvbVar.j, null, this.t, 144384);
                if (z || !z3) {
                    ut5Var.p(str, Boolean.valueOf(z2));
                } else {
                    ((ut5) obj).p(str, Boolean.valueOf(z2));
                }
                break;
            default:
                a6a a6aVar2 = (a6a) obj3;
                ae9 ae9Var = (ae9) obj2;
                ut5 ut5Var2 = (ut5) qt5Var;
                ut5 ut5Var3 = (ut5) obj;
                jhd jhdVar = o2e.a;
                String str2 = ae9Var.a;
                boolean z4 = ae9Var.o;
                boolean z5 = ae9Var.n;
                boolean z6 = ae9Var.m;
                rh9.a(a6aVar2, str2, (!z6 || z4) ? wh9.t : wh9.u, ae9Var.b, z5, ae9Var.f, ae9Var.c, ae9Var.d, ae9Var.l, ae9Var.h, ae9Var.g, null, ae9Var.p, null, null, z6 ? ae9Var.k : null, ae9Var.i, ae9Var.j, null, this.t, 144384);
                if (z4 || !z6) {
                    ut5Var2.p(str2, Boolean.valueOf(z5));
                } else {
                    ut5Var3.p(str2, Boolean.valueOf(z5));
                }
                break;
        }
        return woiVar;
    }
}
