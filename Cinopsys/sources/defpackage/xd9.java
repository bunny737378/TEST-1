package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xd9 implements yd9 {
    public final String a;

    public xd9(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof xd9) && this.a.equals(((xd9) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("Unknown(message=", this.a, ")");
    }
}
