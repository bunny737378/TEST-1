package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class amd extends cmd {
    public final l1i a;

    public amd(l1i l1iVar) {
        l1iVar.getClass();
        this.a = l1iVar;
    }

    @Override // defpackage.cmd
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
        return (obj instanceof amd) && e77.i(this.a, ((amd) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Movie(movie=" + this.a + ")";
    }
}
