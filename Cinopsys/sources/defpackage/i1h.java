package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i1h implements wm2, du5 {
    public final /* synthetic */ on7 q;

    public i1h(on7 on7Var) {
        this.q = on7Var;
    }

    @Override // defpackage.wm2
    public final long a() {
        return ((wl2) this.q.get()).a;
    }

    @Override // defpackage.du5
    public final qt5 c() {
        return this.q;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wm2) || !(obj instanceof du5)) {
            return false;
        }
        return this.q.equals(((du5) obj).c());
    }

    public final int hashCode() {
        return this.q.hashCode();
    }
}
