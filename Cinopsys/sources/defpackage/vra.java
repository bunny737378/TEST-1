package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
public final class vra implements pca {
    public final String a;
    public final b23 b;
    public final ArrayList c;

    public vra(String str, b23 b23Var) {
        this.a = str;
        this.b = b23Var;
        pw7 pw7VarW = bn1.w();
        dr4.s(pw7VarW, b23Var);
        pw7 pw7VarN = bn1.n(pw7VarW);
        ArrayList arrayList = new ArrayList(rl2.t0(pw7VarN, 10));
        ListIterator listIterator = pw7VarN.listIterator(0);
        while (true) {
            ow7 ow7Var = (ow7) listIterator;
            if (!ow7Var.hasNext()) {
                break;
            } else {
                arrayList.add(((oa5) ow7Var.next()).c());
            }
        }
        List<u0> listY1 = ql2.y1(ql2.C1(arrayList));
        ArrayList arrayList2 = new ArrayList(rl2.t0(listY1, 10));
        for (u0 u0Var : listY1) {
            u0Var.getClass();
            Object objB = u0Var.b();
            if (objB == null) {
                vbd.r(u0Var.c(), "' does not define a default value", "The field '");
                throw null;
            }
            arrayList2.add(new ura(u0Var.a(), objB));
        }
        this.c = arrayList2;
    }

    @Override // defpackage.np5
    public final c23 a() {
        Object m43Var;
        c23 c23VarA = this.b.a();
        ArrayList arrayList = this.c;
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ura uraVar = (ura) obj;
            arrayList2.add(new ov2(uraVar.b, new wc9(1, uraVar.a, nfc.class, "getter", "getter(Ljava/lang/Object;)Ljava/lang/Object;", 0, (byte) 18)));
        }
        boolean zIsEmpty = arrayList2.isEmpty();
        oji ojiVar = oji.a;
        if (zIsEmpty) {
            m43Var = ojiVar;
        } else {
            m43Var = arrayList2.size() == 1 ? (jpb) ql2.k1(arrayList2) : new m43(arrayList2);
        }
        if (m43Var instanceof oji) {
            return new c23();
        }
        bn1.O(new k3b(new wc9(1, m43Var, jpb.class, "test", "test(Ljava/lang/Object;)Z", 0, (byte) 19), new c23()), new k3b(new wc9(1, ojiVar, oji.class, "test", "test(Ljava/lang/Object;)Z", 0, (byte) 20), c23VarA));
        return new c23();
    }

    @Override // defpackage.np5
    public final v4b b() {
        v4b v4bVarB = this.b.b();
        v4b v4bVarB2 = new q53(this.a).b();
        boolean zIsEmpty = this.c.isEmpty();
        mp4 mp4Var = mp4.q;
        return new v4b(mp4Var, bn1.O(v4bVarB, k2a.u(bn1.O(v4bVarB2, new v4b(zIsEmpty ? mp4Var : bn1.N(new foi(new o69(this, (byte) 9))), mp4Var)))));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vra)) {
            return false;
        }
        vra vraVar = (vra) obj;
        return this.a.equals(vraVar.a) && this.b.equals(vraVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Optional(" + this.a + ", " + this.b + ')';
    }
}
