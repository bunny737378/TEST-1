package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class bpd extends q0 implements kc3 {
    public final ja3 w;

    public bpd(ja3 ja3Var, yb3 yb3Var) {
        super(yb3Var, true);
        this.w = ja3Var;
    }

    @Override // defpackage.da7
    public void A(Object obj) {
        this.w.f(tl8.L(obj));
    }

    @Override // defpackage.kc3
    public final kc3 e() {
        ja3 ja3Var = this.w;
        if (ja3Var instanceof kc3) {
            return (kc3) ja3Var;
        }
        return null;
    }

    @Override // defpackage.da7
    public final boolean f0() {
        return true;
    }

    @Override // defpackage.da7
    public void k(Object obj) throws mc4 {
        oc4.a(ayc.J(this.w), tl8.L(obj));
    }

    public void v0() {
    }
}
