package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class w27 extends rr9 implements uhi {
    public e9k G;
    public e9k H;

    public w27() {
        nf5 nf5Var = nal.k;
        this.G = nf5Var;
        this.H = nf5Var;
    }

    @Override // defpackage.rr9
    public void l1() {
        ick.H0(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new v27(this, (byte) 1));
        u1();
    }

    @Override // defpackage.rr9
    public void m1() {
        this.H = this.G;
        ick.J0(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new v27(this, (byte) 0));
    }

    @Override // defpackage.rr9
    public final void n1() {
        this.G = nal.k;
    }

    public void u1() {
        if (this.F) {
            this.H = t1(this.G);
            ick.J0(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new v27(this, (byte) 0));
        }
    }

    @Override // defpackage.uhi
    public final Object v() {
        return "androidx.compose.foundation.layout.ConsumedInsetsProvider";
    }

    public e9k t1(e9k e9kVar) {
        return e9kVar;
    }
}
