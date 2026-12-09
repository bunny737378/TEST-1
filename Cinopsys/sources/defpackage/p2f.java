package defpackage;

import java.util.ArrayList;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class p2f implements pca {
    public final je1 a;
    public final Set b;

    public p2f(je1 je1Var) {
        this.a = je1Var;
        pw7 pw7VarW = bn1.w();
        dr4.s(pw7VarW, je1Var);
        pw7 pw7VarN = bn1.n(pw7VarW);
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = pw7VarN.listIterator(0);
        while (true) {
            ow7 ow7Var = (ow7) listIterator;
            if (!ow7Var.hasNext()) {
                break;
            }
            wma wmaVarD = ((oa5) ow7Var.next()).c().d();
            if (wmaVarD != null) {
                arrayList.add(wmaVarD);
            }
        }
        Set setD1 = ql2.D1(arrayList);
        this.b = setD1;
        if (setD1.isEmpty()) {
            ds.i("Signed format must contain at least one field with a sign");
            throw null;
        }
    }

    @Override // defpackage.np5
    public final c23 a() {
        this.a.a.a();
        return new c23();
    }

    @Override // defpackage.np5
    public final v4b b() {
        return k2a.u(bn1.O(new v4b(bn1.N(new c2f(new f7e(this, (byte) 1), "sign for " + this.b)), mp4.q), this.a.a.b()));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p2f) {
            return this.a.equals(((p2f) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + 1231;
    }

    public final String toString() {
        return "SignedFormatStructure(" + this.a + ')';
    }
}
