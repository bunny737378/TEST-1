package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class n37 implements jgc, zj7 {
    public final Object q;

    public /* synthetic */ n37(Object obj) {
        this.q = obj;
    }

    @Override // defpackage.zj7
    public final boolean a() {
        return true;
    }

    @Override // defpackage.et5
    public final Object b() {
        return this.q;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n37) {
            return e77.i(this.q, ((n37) obj).q);
        }
        return false;
    }

    @Override // defpackage.zj7
    public final Object getValue() {
        return this.q;
    }

    public final int hashCode() {
        Object obj = this.q;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return String.valueOf(this.q);
    }
}
