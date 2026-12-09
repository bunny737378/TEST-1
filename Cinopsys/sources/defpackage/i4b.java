package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class i4b extends rr9 implements uhi, b8e {
    public f5 G;
    public boolean H;

    @Override // defpackage.b8e
    public final void Y0(l8e l8eVar) throws Throwable {
        if (this.H) {
            return;
        }
        this.G.j(l8eVar);
    }

    @Override // defpackage.b8e
    public final boolean Z0() {
        return true;
    }

    public final void t1(l8e l8eVar) throws Throwable {
        this.H = true;
        this.G.j(l8eVar);
        leg.v0(this);
    }

    @Override // defpackage.uhi
    public final Object v() {
        return ya6.G;
    }
}
