package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yj5 implements du5 {
    public final /* synthetic */ gt5 q;

    public yj5(gt5 gt5Var) {
        this.q = gt5Var;
    }

    @Override // defpackage.du5
    public final qt5 c() {
        return this.q;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yj5)) {
            return false;
        }
        return e77.i(this.q, ((du5) obj).c());
    }

    public final int hashCode() {
        return this.q.hashCode();
    }
}
