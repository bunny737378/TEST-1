package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e12 implements f12 {
    public final String a;

    public e12(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof e12) && this.a.equals(((e12) obj).a);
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
