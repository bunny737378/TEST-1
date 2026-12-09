package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class e8d extends pzi {
    public final nuc b;
    public final n5g c;
    public final oyc d;

    public e8d(wv0 wv0Var, nuc nucVar) {
        this.b = nucVar;
        oyc oycVar = nucVar.b;
        List list = (List) oycVar.q.getValue();
        oyc oycVar2 = nucVar.c;
        n5g n5gVarA = o5g.a(e(list, (Set) oycVar2.q.getValue(), wv0Var));
        this.c = n5gVarA;
        this.d = rn3.s(n5gVarA);
        ja3 ja3Var = null;
        ual.Q(new kh5(bv3.p(oycVar, oycVar2, new ba0(wv0Var, (byte) 7), new k93(this, ja3Var, (byte) 8)), new t6a(this, ja3Var, (byte) 12), (byte) 2), e9e.r(this));
    }

    public static d8d e(List list, Set set, wv0 wv0Var) {
        mx6 mx6VarH0 = ayc.h0(list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((xtc) obj) != xtc.D || wv0Var != wv0.u) {
                arrayList.add(obj);
            }
        }
        return new d8d(mx6VarH0, ayc.h0(arrayList), ayc.m0(set), wv0Var);
    }
}
