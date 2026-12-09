package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dw3 extends iw3 {
    public final String a;

    public dw3(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dw3) && e77.i(this.a, ((dw3) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return lra.p("Profile(userSlug=", this.a, ")");
    }
}
