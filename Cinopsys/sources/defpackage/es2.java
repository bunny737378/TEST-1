package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class es2 implements it2 {
    public final String a;

    public es2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof es2) && e77.i(this.a, ((es2) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return lra.p("ChangeLanguage(code=", this.a, ")");
    }
}
