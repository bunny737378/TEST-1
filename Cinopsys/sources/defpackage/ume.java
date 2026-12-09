package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ume {
    public static final ArrayList a;

    static {
        ws4 ws4Var = i4.F;
        ArrayList arrayListU = tb2.u(ws4Var);
        g2 g2Var = new g2(ws4Var);
        while (g2Var.hasNext()) {
            Object next = g2Var.next();
            if (((i4) next) != i4.v) {
                arrayListU.add(next);
            }
        }
        a = arrayListU;
    }
}
