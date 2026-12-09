package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d5k implements e5k {
    public final String a;

    public d5k(String str) {
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof d5k) && this.a.equals(((d5k) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("Resume(after=", this.a, ")");
    }
}
