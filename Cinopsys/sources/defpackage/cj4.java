package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cj4 implements dj4 {
    public final String a;

    public /* synthetic */ cj4() {
        this("");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cj4) && e77.i(this.a, ((cj4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("Restoring(step=", this.a, ")");
    }

    public cj4(String str) {
        this.a = str;
    }
}
