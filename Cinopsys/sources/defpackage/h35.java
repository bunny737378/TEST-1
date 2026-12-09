package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class h35 implements ohd {
    public final nhd a;

    public h35(Throwable th) {
        this.a = new nhd(this, th, 2);
    }

    @Override // defpackage.ohd
    public final ohd a() {
        throw new IllegalStateException("unexpected retry");
    }

    @Override // defpackage.ohd
    public final vyc b() {
        throw new IllegalStateException("unexpected call");
    }

    @Override // defpackage.ohd
    public final boolean c() {
        return false;
    }

    @Override // defpackage.ohd
    public final void cancel() {
        throw new IllegalStateException("unexpected cancel");
    }

    @Override // defpackage.ohd
    public final nhd d() {
        return this.a;
    }

    @Override // defpackage.ohd
    public final nhd g() {
        return this.a;
    }
}
