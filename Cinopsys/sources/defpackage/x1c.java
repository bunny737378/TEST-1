package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class x1c implements z2c {
    public final String a;

    public x1c(String str) {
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
        return (obj instanceof x1c) && e77.i(this.a, ((x1c) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("ToggleHold(backendId=", this.a, ")");
    }
}
