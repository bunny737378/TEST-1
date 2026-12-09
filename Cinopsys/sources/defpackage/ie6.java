package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ie6 implements me6 {
    public final String a;

    public ie6(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ie6) && this.a.equals(((ie6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("On(text=", this.a, ")");
    }
}
