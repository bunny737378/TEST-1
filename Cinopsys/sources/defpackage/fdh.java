package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class fdh {
    public final tgd a;
    public final kq9 b = new kq9((byte) 4);

    public fdh(tgd tgdVar) {
        this.a = tgdVar;
    }

    public final Object a(int i, String str, zgh zghVar) {
        Object objM0 = leg.M0(zghVar, new nud(i, str, (ja3) null, (byte) 18), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object b(int i, ojg ojgVar, String str) {
        return leg.M0(ojgVar, new nud(i, str, (ja3) null, (byte) 19), this.a, true, false);
    }

    public final Object c(ArrayList arrayList, zgh zghVar) {
        Object objM0 = leg.M0(zghVar, new ttg((byte) 4, (ja3) null, (Object) this, (Object) arrayList), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }
}
