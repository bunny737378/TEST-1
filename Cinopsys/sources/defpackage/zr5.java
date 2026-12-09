package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class zr5 {
    public final tgd a;
    public final ts0 b = new ts0((byte) 9);

    public zr5(tgd tgdVar) {
        this.a = tgdVar;
    }

    public final Object a(String str, String str2, ns5 ns5Var) {
        Object objM0 = leg.M0(ns5Var, new ku4(str, str2, null, (byte) 6), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object b(String str, ns5 ns5Var) {
        Object objM0 = leg.M0(ns5Var, new pu4(str, null, (byte) 7), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object c(ArrayList arrayList, ns5 ns5Var) {
        Object objM0 = leg.M0(ns5Var, new xg3((byte) 17, null, this, arrayList), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }
}
