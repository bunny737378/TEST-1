package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cp4 implements qy6 {
    public final boolean q;

    public cp4(boolean z) {
        this.q = z;
    }

    @Override // defpackage.qy6
    public final boolean c() {
        return this.q;
    }

    @Override // defpackage.qy6
    public final ica d() {
        return null;
    }

    public final String toString() {
        return tb2.p(new StringBuilder("Empty{"), this.q ? "Active" : "New", '}');
    }
}
