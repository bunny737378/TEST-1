package defpackage;

import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
public final class js4 implements q17 {
    public static final vjk a;
    public static final vjk b;
    public static final vjk c;
    public static final vjk d;

    static {
        ztk ztkVarP = vjk.p();
        ztkVarP.E('0', '9');
        ztkVarP.E('A', 'F');
        ztkVarP.E('a', 'f');
        a = new vjk(ztkVarP);
        ztk ztkVarP2 = vjk.p();
        ztkVarP2.E('0', '9');
        b = new vjk(ztkVarP2);
        ztk ztkVarP3 = vjk.p();
        ztkVarP3.E('A', 'Z');
        ztkVarP3.E('a', 'z');
        vjk vjkVar = new vjk(ztkVarP3);
        c = vjkVar;
        ztk ztkVarZ = vjkVar.z();
        ztkVarZ.E('0', '9');
        d = new vjk(ztkVarZ);
    }

    public static oj8 b(wpc wpcVar, bod bodVar) {
        return new oj8(new wyg(tl6.a(bodVar.c(wpcVar, bodVar.k()).d())), bodVar.k(), (byte) 21);
    }

    @Override // defpackage.q17
    public final oj8 a(v17 v17Var) {
        bod bodVar = v17Var.h;
        wpc wpcVarK = bodVar.k();
        bodVar.g();
        char cJ = bodVar.j();
        if (cJ != '#') {
            if (!((BitSet) c.q).get(cJ)) {
                return null;
            }
            bodVar.e(d);
            if (bodVar.h(';')) {
                return b(wpcVarK, bodVar);
            }
            return null;
        }
        bodVar.g();
        if (bodVar.h('x') || bodVar.h('X')) {
            int iE = bodVar.e(a);
            if (1 > iE || iE > 6 || !bodVar.h(';')) {
                return null;
            }
            return b(wpcVarK, bodVar);
        }
        int iE2 = bodVar.e(b);
        if (1 > iE2 || iE2 > 7 || !bodVar.h(';')) {
            return null;
        }
        return b(wpcVarK, bodVar);
    }
}
