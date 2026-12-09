package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class nd3 {
    public static final qpb d = new qpb("selected_country");
    public final eo3 a;
    public final oyc b;
    public final ba1 c;

    public nd3(hc3 hc3Var, eo3 eo3Var) {
        hc3Var.getClass();
        eo3Var.getClass();
        this.a = eo3Var;
        ba1 ba1Var = new ba1(eo3Var.b(), (byte) 2);
        ay3 ay3Var = xc4.a;
        this.b = rn3.W(qgl.K(ba1Var, gx3.u), hc3Var, nqe.a, null);
        this.c = new ba1(eo3Var.b(), (byte) 3);
    }

    public final String a() {
        String strX = (String) this.b.q.getValue();
        if (strX == null) {
            strX = jz1.x();
            if (xcg.X0(strX)) {
                strX = null;
            }
        }
        if (strX == null) {
            return "US";
        }
        String upperCase = strX.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        return upperCase;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, la3 la3Var) {
        id3 id3Var;
        if (la3Var instanceof id3) {
            id3Var = (id3) la3Var;
            int i = id3Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                id3Var.x = i - Integer.MIN_VALUE;
            } else {
                id3Var = new id3(this, la3Var);
            }
        } else {
            id3Var = new id3(this, la3Var);
        }
        Object obj = id3Var.v;
        int i2 = id3Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            n90 n90Var = new n90(str, ja3Var, (byte) 11);
            id3Var.x = 1;
            Object objE = jn4.E(this.a, n90Var, id3Var);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
