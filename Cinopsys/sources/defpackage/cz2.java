package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class cz2 implements ut5, vt5, wt5, xt5, yt5, zt5, au5, bu5, ft5, ht5, jt5, kt5, lt5, mt5, nt5, ot5, pt5, rt5, st5 {
    public final int q;
    public final boolean t;
    public Object u;
    public f0d v;
    public ArrayList w;

    public cz2(int i, boolean z, Object obj) {
        this.q = i;
        this.t = z;
        this.u = obj;
    }

    public final Object a(int i, uu5 uu5Var) {
        uu5Var.k0(this.q);
        l(uu5Var);
        int iL = i | (uu5Var.g(this) ? ul8.l(2, 0) : ul8.l(1, 0));
        Object obj = this.u;
        bki.h(2, obj);
        Object objP = ((ut5) obj).p(uu5Var, Integer.valueOf(iL));
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bz2(2, this, cz2.class, "invoke", "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", 8);
        }
        return objP;
    }

    public final Object c(Object obj, uu5 uu5Var, int i) {
        uu5Var.k0(this.q);
        l(uu5Var);
        int iL = uu5Var.g(this) ? ul8.l(2, 1) : ul8.l(1, 1);
        Object obj2 = this.u;
        bki.h(3, obj2);
        Object objG = ((vt5) obj2).g(obj, uu5Var, Integer.valueOf(iL | i));
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yy2((Object) this, obj, i, (byte) 0);
        }
        return objG;
    }

    public final Object e(Object obj, Object obj2, uu5 uu5Var, int i) {
        uu5Var.k0(this.q);
        l(uu5Var);
        int iL = uu5Var.g(this) ? ul8.l(2, 2) : ul8.l(1, 2);
        Object obj3 = this.u;
        bki.h(4, obj3);
        Object objN = ((wt5) obj3).n(obj, obj2, uu5Var, Integer.valueOf(iL | i));
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xy2((Object) this, obj, obj2, i, (byte) 0);
        }
        return objN;
    }

    public final Object f(Object obj, Object obj2, Object obj3, uu5 uu5Var, int i) {
        uu5Var.k0(this.q);
        l(uu5Var);
        int iL = uu5Var.g(this) ? ul8.l(2, 3) : ul8.l(1, 3);
        Object obj4 = this.u;
        bki.h(5, obj4);
        Object objQ = ((xt5) obj4).q(obj, obj2, obj3, uu5Var, Integer.valueOf(iL | i));
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lm(this, obj, obj2, obj3, i);
        }
        return objQ;
    }

    @Override // defpackage.vt5
    public final /* bridge */ /* synthetic */ Object g(Object obj, Object obj2, Object obj3) {
        return c(obj, (uu5) obj2, ((Number) obj3).intValue());
    }

    public final Object h(Object obj, Object obj2, Object obj3, Object obj4, uu5 uu5Var, int i) {
        uu5Var.k0(this.q);
        l(uu5Var);
        int iL = uu5Var.g(this) ? ul8.l(2, 4) : ul8.l(1, 4);
        Object obj5 = this.u;
        bki.h(6, obj5);
        Object objO = ((yt5) obj5).o(obj, obj2, obj3, obj4, uu5Var, Integer.valueOf(iL | i));
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new zy2(this, obj, obj2, obj3, obj4, i);
        }
        return objO;
    }

    public final Object k(String str, Boolean bool, y93 y93Var, Object obj, Object obj2, uu5 uu5Var, int i) {
        uu5Var.k0(this.q);
        l(uu5Var);
        int iL = uu5Var.g(this) ? ul8.l(2, 6) : ul8.l(1, 6);
        Object obj3 = this.u;
        bki.h(8, obj3);
        Object objR = ((au5) obj3).r(str, bool, y93Var, obj, obj2, uu5Var, Integer.valueOf(i | iL));
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new az2(this, str, bool, y93Var, obj, obj2, i);
        }
        return objR;
    }

    public final void l(uu5 uu5Var) {
        f0d f0dVarC;
        if (!this.t || (f0dVarC = uu5Var.C()) == null) {
            return;
        }
        f0dVarC.f();
        f0d f0dVar = this.v;
        if (f0dVar == null || !f0dVar.a() || f0dVar == f0dVarC || e77.i(f0dVar.c, f0dVarC.c)) {
            this.v = f0dVarC;
            return;
        }
        ArrayList arrayList = this.w;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.w = arrayList2;
            arrayList2.add(f0dVarC);
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            f0d f0dVar2 = (f0d) arrayList.get(i);
            if (f0dVar2 == null || !f0dVar2.a() || f0dVar2 == f0dVarC || e77.i(f0dVar2.c, f0dVarC.c)) {
                arrayList.set(i, f0dVarC);
                return;
            }
        }
        arrayList.add(f0dVarC);
    }

    @Override // defpackage.wt5
    public final /* bridge */ /* synthetic */ Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        return e(obj, obj2, (uu5) obj3, ((Number) obj4).intValue());
    }

    @Override // defpackage.yt5
    public final /* bridge */ /* synthetic */ Object o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return h(obj, obj2, obj3, obj4, (uu5) obj5, ((Number) obj6).intValue());
    }

    @Override // defpackage.ut5
    public final /* bridge */ /* synthetic */ Object p(Object obj, Object obj2) {
        return a(((Number) obj2).intValue(), (uu5) obj);
    }

    @Override // defpackage.xt5
    public final /* bridge */ /* synthetic */ Object q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return f(obj, obj2, obj3, (uu5) obj4, ((Number) obj5).intValue());
    }

    @Override // defpackage.au5
    public final /* bridge */ /* synthetic */ Object r(String str, Boolean bool, y93 y93Var, Object obj, Object obj2, uu5 uu5Var, Integer num) {
        return k(str, bool, y93Var, obj, obj2, uu5Var, num.intValue());
    }
}
