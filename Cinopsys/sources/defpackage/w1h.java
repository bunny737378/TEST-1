package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w1h implements lg5, du5 {
    public final /* synthetic */ et5 q;

    public w1h(et5 et5Var) {
        this.q = et5Var;
    }

    @Override // defpackage.lg5
    public final /* synthetic */ float b() {
        return ((Number) this.q.b()).floatValue();
    }

    @Override // defpackage.du5
    public final qt5 c() {
        return this.q;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lg5) || !(obj instanceof du5)) {
            return false;
        }
        return e77.i(this.q, ((du5) obj).c());
    }

    public final int hashCode() {
        return this.q.hashCode();
    }
}
