package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s45 implements t45 {
    public final rvb a;

    public s45(rvb rvbVar) {
        rvbVar.getClass();
        this.a = rvbVar;
    }

    public final rvb a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s45) && e77.i(this.a, ((s45) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Title(item=" + this.a + ")";
    }
}
