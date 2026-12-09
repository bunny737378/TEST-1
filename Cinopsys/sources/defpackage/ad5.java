package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ad5 {
    public final hc3 a;
    public final yz b;
    public float c;
    public boolean d;
    public final f4b e;

    public ad5(hc3 hc3Var) {
        hc3Var.getClass();
        this.a = hc3Var;
        this.b = bf3.a(0.0f);
        this.e = tl8.B(Boolean.FALSE);
    }

    public final void a(fc5 fc5Var, boolean z, float f, gt5 gt5Var) {
        int i;
        fc5Var.getClass();
        if (this.d) {
            return;
        }
        float fFloatValue = ((Number) this.b.d()).floatValue();
        if (fFloatValue <= (-f)) {
            i = 1;
        } else {
            i = fFloatValue >= f ? -1 : 0;
        }
        fc5 fc5Var2 = (fc5) ql2.N0(fc5Var.ordinal() + (i * (z ? -1 : 1)), fc5.v);
        i53.A(this.a, null, null, new zc5((fc5Var2 == null || fc5Var2 == fc5Var) ? null : fc5Var2, this, fFloatValue, gt5Var, null), 3);
    }
}
