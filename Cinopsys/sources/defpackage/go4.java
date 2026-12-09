package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class go4 {
    public final dtk a;
    public final d23 b;

    public go4(d23 d23Var, dtk dtkVar) {
        this.a = dtkVar;
        this.b = d23Var;
    }

    public final void a(Throwable th) {
        this.b.execute(new fo4(this, th));
    }

    public final void b() {
        this.b.execute(new fo4(this));
    }
}
