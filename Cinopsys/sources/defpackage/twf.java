package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class twf extends vwf {
    public final l1i a;

    public twf(l1i l1iVar) {
        l1iVar.getClass();
        this.a = l1iVar;
    }

    @Override // defpackage.vwf
    public final String a() {
        return bjb.C(this.a.c.a, "m_");
    }

    public final l1i b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof twf) && e77.i(this.a, ((twf) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Movie(movie=" + this.a + ")";
    }
}
