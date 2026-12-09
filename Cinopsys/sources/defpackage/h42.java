package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class h42 extends i42 {
    public final Throwable a;

    public h42(Throwable th) {
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h42) {
            return e77.i(this.a, ((h42) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // defpackage.i42
    public final String toString() {
        return "Closed(" + this.a + ')';
    }
}
