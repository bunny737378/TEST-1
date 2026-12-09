package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ykg implements zkg {
    public final wv0 a;

    public ykg(wv0 wv0Var) {
        wv0Var.getClass();
        this.a = wv0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ykg) && this.a == ((ykg) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Remote(backend=" + this.a + ")";
    }
}
