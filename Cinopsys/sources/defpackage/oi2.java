package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oi2 implements mh7 {
    @Override // defpackage.mh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        float f;
        float fH0 = ab9Var.h0(g63.g(j));
        z2a z2aVar = oah.a;
        if (cf4.b(fH0, 384.0f) >= 0) {
            f = 256.0f;
        } else {
            f = cf4.b(fH0, 330.0f) >= 0 ? 238.0f : 200.0f;
        }
        int iN0 = ab9Var.N0(f);
        boolean z = iN0 >= 0;
        if (!(z & z)) {
            l17.a("width(" + iN0 + ") and height(" + iN0 + ") must be >= 0");
        }
        lib libVarI = sa9Var.I(h63.h(iN0, iN0, iN0, iN0));
        return ab9Var.a0(libVarI.q, libVarI.t, np4.q, new r20(libVarI, (byte) 4));
    }
}
