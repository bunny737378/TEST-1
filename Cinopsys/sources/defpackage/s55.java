package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s55 implements t55 {
    public final String a;

    public s55(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof s55) && this.a.equals(((s55) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("UpdateSearchQuery(query=", this.a, ")");
    }
}
