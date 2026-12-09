package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class uj7 {
    public static final uj7 b = new uj7(0);
    public static final uj7 c = new uj7(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ uj7(byte b2) {
        this.a = b2;
    }

    public final Object a(Context context, String str) {
        byte b2 = this.a;
        mp4 mp4Var = mp4.q;
        ja3 ja3Var = null;
        switch (b2) {
            case 0:
                qj7 qj7Var = qj7.q;
                tj7 tj7Var = new tj7(context, str, (byte) 0);
                ay3 ay3Var = xc4.a;
                gx3 gx3Var = gx3.u;
                ufg ufgVarQ = jn4.q();
                gx3Var.getClass();
                da3 da3VarA = bv3.a(i53.G(gx3Var, ufgVarQ));
                fb5 fb5Var = new fb5(qj7Var, new qz4((byte) 5), tj7Var);
                yb3 yb3VarH = zsk.H(da3VarA);
                yb3VarH.getClass();
                return new mp3(fb5Var, bn1.N(new vt(ql2.f1(mp4Var, mp4Var), ja3Var, (byte) 4)), new xw2((byte) 24), yb3VarH);
            default:
                tj7 tj7Var2 = new tj7(context, str, (byte) 10);
                ay3 ay3Var2 = xc4.a;
                gx3 gx3Var2 = gx3.u;
                ufg ufgVarQ2 = jn4.q();
                gx3Var2.getClass();
                return bf3.m(null, mp4Var, bv3.a(i53.G(gx3Var2, ufgVarQ2)), tj7Var2);
        }
    }
}
