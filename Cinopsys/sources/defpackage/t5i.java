package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class t5i extends u5i {
    public final pbd a;

    public t5i(pbd pbdVar) {
        this.a = pbdVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t5i) && this.a == ((t5i) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Success(response=" + this.a + ")";
    }
}
