package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class eqb extends sra {
    public final Object q;

    public eqb(Object obj) {
        this.q = obj;
    }

    @Override // defpackage.sra
    public final Object a() {
        return this.q;
    }

    @Override // defpackage.sra
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof eqb) {
            return this.q.equals(((eqb) obj).q);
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
