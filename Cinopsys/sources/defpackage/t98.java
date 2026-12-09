package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t98 implements aa8 {
    public final String a;

    public t98(String str) {
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof t98) && this.a.equals(((t98) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("BackingUp(step=", this.a, ")");
    }
}
