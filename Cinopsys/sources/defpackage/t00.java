package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class t00 implements n00 {
    public final qgi a;
    public rg1 b;
    public final f4b c = tl8.B(new a57(0));
    public final y3a d;

    public t00(qgi qgiVar, rg1 rg1Var) {
        this.a = qgiVar;
        this.b = rg1Var;
        long[] jArr = cod.a;
        this.d = new y3a();
    }

    @Override // defpackage.n00
    public final j83 a(j83 j83Var, auf aufVar) {
        j83Var.d = aufVar;
        return j83Var;
    }

    @Override // defpackage.lgi
    public final Object b() {
        return this.a.f().b();
    }

    @Override // defpackage.lgi
    public final Object d() {
        return this.a.f().d();
    }
}
