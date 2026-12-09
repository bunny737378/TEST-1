package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jm6 implements et5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ int t;
    public final /* synthetic */ int u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ jm6(pm6 pm6Var, int i, dp1 dp1Var, int i2, boolean z) {
        this.v = pm6Var;
        this.t = i;
        this.w = dp1Var;
        this.u = i2;
    }

    @Override // defpackage.et5
    public final Object b() {
        switch (this.q) {
            case 0:
                pm6 pm6Var = (pm6) this.v;
                int i = this.t;
                dp1 dp1Var = (dp1) this.w;
                int i2 = this.u;
                try {
                    pm6Var.C.getClass();
                    dp1Var.R(i2);
                    pm6Var.O.r(i, zx4.z);
                    synchronized (pm6Var) {
                        pm6Var.Q.remove(Integer.valueOf(i));
                    }
                } catch (IOException unused) {
                }
                return woi.a;
            default:
                xib xibVar = (xib) this.v;
                CharSequence charSequence = (CharSequence) this.w;
                int i3 = this.t;
                return "Expected " + xibVar.a + " but got " + charSequence.subSequence(i3, this.u + i3 + 1).toString();
        }
    }

    public /* synthetic */ jm6(xib xibVar, CharSequence charSequence, int i, int i2) {
        this.v = xibVar;
        this.w = charSequence;
        this.t = i;
        this.u = i2;
    }
}
