package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wi4 implements dj4 {
    public final String a;

    public wi4(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof wi4) && this.a.equals(((wi4) obj).a);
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
