package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hpj implements jpj {
    public final String a;

    public hpj(String str) {
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof hpj) && this.a.equals(((hpj) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("Bad(reason=", this.a, ")");
    }
}
