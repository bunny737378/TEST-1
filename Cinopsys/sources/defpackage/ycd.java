package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ycd implements ohd {
    public final vyc a;

    public ycd(vyc vycVar) {
        vycVar.getClass();
        this.a = vycVar;
    }

    @Override // defpackage.ohd
    public final ohd a() {
        throw new IllegalStateException("unexpected retry");
    }

    @Override // defpackage.ohd
    public final vyc b() {
        return this.a;
    }

    @Override // defpackage.ohd
    public final boolean c() {
        return true;
    }

    @Override // defpackage.ohd
    public final void cancel() {
        throw new IllegalStateException("unexpected cancel");
    }

    @Override // defpackage.ohd
    public final nhd d() {
        throw new IllegalStateException("already connected");
    }

    @Override // defpackage.ohd
    public final nhd g() {
        throw new IllegalStateException("already connected");
    }
}
