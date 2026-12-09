package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ni9 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;

    public /* synthetic */ ni9(int i, e4a e4aVar) {
        this.q = (byte) 1;
        this.t = i;
        this.u = e4aVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        int i = this.t;
        Object obj = this.u;
        switch (b) {
            case 0:
                qx3 qx3Var = (qx3) obj;
                float fAbs = Math.abs(((b4b) qx3Var.e.v).h() + (((c4b) qx3Var.e.u).h() - i));
                if (fAbs > 1.0f) {
                    fAbs = 1.0f;
                }
                return Float.valueOf(fAbs);
            case 1:
                e4a e4aVar = (e4a) obj;
                e4aVar.setValue(((Set) e4aVar.getValue()).contains(Integer.valueOf(i)) ? cce.k0((Set) e4aVar.getValue(), Integer.valueOf(i)) : cce.o0((Set) e4aVar.getValue(), Integer.valueOf(i)));
                return woi.a;
            case 2:
                return Integer.valueOf(((u4h) ((lj1) obj).e).b.d(i));
            default:
                ((h1h) obj).w1(i);
                return Boolean.TRUE;
        }
    }

    public /* synthetic */ ni9(Object obj, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.t = i;
    }
}
