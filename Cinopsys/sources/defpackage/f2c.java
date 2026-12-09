package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f2c implements z2c {
    public final String a;

    public f2c(String str) {
        str.getClass();
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f2c) && e77.i(this.a, ((f2c) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("TogglePin(backendId=", this.a, ")");
    }
}
