package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class g4g implements ja3, kc3 {
    public final ja3 q;
    public final yb3 t;

    public g4g(ja3 ja3Var, yb3 yb3Var) {
        this.q = ja3Var;
        this.t = yb3Var;
    }

    @Override // defpackage.kc3
    public final kc3 e() {
        ja3 ja3Var = this.q;
        if (ja3Var instanceof kc3) {
            return (kc3) ja3Var;
        }
        return null;
    }

    @Override // defpackage.ja3
    public final void f(Object obj) {
        this.q.f(obj);
    }

    @Override // defpackage.ja3
    public final yb3 s() {
        return this.t;
    }
}
