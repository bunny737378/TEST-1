package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class hwf extends pzi {
    public final uvf b;
    public final qxf c;
    public final qwf d;
    public final ef8 e = new ef8("SmartListDetailVM");
    public final n5g f;
    public final oyc g;
    public jwf h;
    public int i;
    public int j;

    public hwf(uvf uvfVar, qxf qxfVar, qwf qwfVar) {
        this.b = uvfVar;
        this.c = qxfVar;
        this.d = qwfVar;
        deb debVar = deb.v;
        ywf ywfVar = ywf.u;
        dvf dvfVar = dvf.t;
        n5g n5gVarA = o5g.a(new bwf("", "", false, ywfVar, dvfVar, 0, null, dvfVar, true, false, false, true, 0, false, false, false, debVar));
        this.f = n5gVarA;
        this.g = rn3.s(n5gVarA);
        this.i = 1;
        e(false);
        ja3 ja3Var = null;
        i53.A(e9e.r(this), null, null, new fwf(this, ja3Var, (byte) 0), 3);
        i53.A(e9e.r(this), null, null, new fwf(this, ja3Var, (byte) 1), 3);
    }

    public static bwf f(bwf bwfVar, jwf jwfVar) {
        String str = jwfVar.f;
        String str2 = jwfVar.g;
        String str3 = jwfVar.h;
        bjb.z(str, str2, str3);
        List listA = sxf.a(str, str2, str3, false);
        List listQ1 = ql2.q1(listA, 2);
        List listG0 = ql2.G0(listA, 2);
        ArrayList arrayListF1 = ql2.f1(listQ1, ql2.q1(listG0, 3));
        int size = listG0.size() - 3;
        int i = size < 0 ? 0 : size;
        mx6 mx6VarH0 = ayc.h0(arrayListF1);
        str.getClass();
        rwf rwfVarA = kwf.a(str, str2, str3);
        return bwf.a(bwfVar, null, null, false, null, mx6VarH0, i, rwfVarA != null ? s6e.D(rwfVarA) : null, null, false, false, false, false, 0, false, false, false, null, 130959);
    }

    public final void e(boolean z) {
        i53.A(e9e.r(this), null, null, new hld(this, z, null, (byte) 1), 3);
    }
}
