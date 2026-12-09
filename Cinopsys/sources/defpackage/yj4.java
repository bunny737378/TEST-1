package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yj4 implements zj4 {
    public final String a;

    public yj4(String str) {
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof yj4) && this.a.equals(((yj4) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("Ok(value=", this.a, ")");
    }
}
