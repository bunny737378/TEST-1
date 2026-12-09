package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ph3 implements qh3 {
    public final String a;

    public ph3(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ph3) && e77.i(this.a, ((ph3) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("Title(text=", this.a, ")");
    }
}
