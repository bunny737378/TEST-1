package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class af extends kqe {
    public final gi a;
    public final f4b b;
    public final f4b c;

    public af(gi giVar, foe foeVar, b1d b1dVar) {
        this.a = giVar;
        this.b = tl8.B(foeVar);
        this.c = tl8.B(b1dVar);
    }

    @Override // defpackage.kqe
    public final kqe a(loe loeVar, foe foeVar, long j, long j2, long j3) {
        f4b f4bVar = this.b;
        h6e.F0(this.a, j, j2, j3, !e77.i((foe) f4bVar.getValue(), foeVar));
        f4bVar.setValue(foeVar);
        return this;
    }

    @Override // defpackage.kqe
    public final b1d c() {
        return (b1d) this.c.getValue();
    }

    @Override // defpackage.kqe
    public final boolean d() {
        return true;
    }

    @Override // defpackage.kqe
    public final gi e() {
        return this.a;
    }

    @Override // defpackage.kqe
    public final kqe h() {
        gi giVar = this.a;
        long j = ((rma) ((f4b) giVar.d).getValue()).a;
        long j2 = ((rma) ((f4b) giVar.c).getValue()).a;
        long j3 = ((ysf) ((f4b) giVar.a).getValue()).a;
        moe moeVar = ((foe) this.b.getValue()).L;
        wpe wpeVar = (wpe) moeVar.l().b.getValue();
        moeVar.l();
        dh7 dh7Var = moeVar.h().b.x;
        if (dh7Var == null) {
            ds.i("Error: Uninitialized LayoutCoordinates. Please make sure when using the SharedTransitionScope composable function, the modifier passed to the child content is being used, or use SharedTransitionLayout instead.");
            return null;
        }
        dh7Var.a();
        wpeVar.getClass();
        return tba.a;
    }

    @Override // defpackage.kqe
    public final void i(b1d b1dVar) {
        this.c.setValue(b1dVar);
    }
}
