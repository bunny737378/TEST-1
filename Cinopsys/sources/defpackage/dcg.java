package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class dcg extends pzi {
    public final pgc b;
    public final yia c;
    public final n5g d;
    public final oyc e;
    public final n5g f;
    public p4g g;
    public final v4a h;

    public dcg(pgc pgcVar, yia yiaVar, pd3 pd3Var, jhh jhhVar) {
        this.b = pgcVar;
        this.c = yiaVar;
        n5g n5gVarA = o5g.a(new ccg());
        this.d = n5gVarA;
        this.e = rn3.s(n5gVarA);
        n5g n5gVarA2 = o5g.a("US");
        this.f = n5gVarA2;
        this.h = new v4a();
        String strH = jhhVar.h();
        ja3 ja3Var = null;
        n5gVarA2.n(null, strH);
        n5gVarA.n(null, ccg.a((ccg) n5gVarA.getValue(), strH, strH, null, null, null, null, false, false, false, pd3.a, 508));
        g(strH);
        ual.Q(new kh5(new c83(yiaVar.d, di5.b(n5gVarA2, new yq(ja3Var, (Object) this, (byte) 14)), new o93(), (byte) 1), new t6a(this, ja3Var, (byte) 29), (byte) 2), e9e.r(this));
    }

    public static mx6 h(Collection collection) {
        List<ngc> listN1 = ql2.n1(collection, new y8f((byte) 11));
        ArrayList arrayList = new ArrayList(rl2.t0(listN1, 10));
        for (ngc ngcVar : listN1) {
            arrayList.add(new qgc(ngcVar.b(), ngcVar.c(), p7b.f0(ngcVar.a())));
        }
        return ayc.h0(arrayList);
    }

    public final void e(String str) {
        n5g n5gVar = this.d;
        n5gVar.n(null, ccg.a((ccg) n5gVar.getValue(), null, null, str, null, null, null, false, false, false, null, 1019));
    }

    public final void f(boolean z) {
        n5g n5gVar = this.d;
        n5gVar.n(null, ccg.a((ccg) n5gVar.getValue(), null, null, null, null, null, null, false, false, z, null, 767));
    }

    public final void g(String str) {
        i53.A(e9e.r(this), null, null, new sbe((byte) 20, (ja3) null, (Object) this, (Object) str), 3);
    }
}
