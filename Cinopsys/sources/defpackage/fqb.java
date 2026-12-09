package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fqb extends tra {
    public final Object q;

    public fqb(Object obj) {
        this.q = obj;
    }

    @Override // defpackage.tra
    public final Object a() {
        return this.q;
    }

    @Override // defpackage.tra
    public final boolean b() {
        return true;
    }

    @Override // defpackage.tra
    public final Object c() {
        return this.q;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fqb) {
            return this.q.equals(((fqb) obj).q);
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode() + 1502476572;
    }

    public final String toString() {
        return "Optional.of(" + this.q + ")";
    }
}
