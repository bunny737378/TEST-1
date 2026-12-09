package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class q4d {
    public static final p4d Companion = new p4d();
    public final String a;
    public final boolean b;
    public final pb7 c;

    public q4d(String str, boolean z, pb7 pb7Var) {
        this.a = str;
        this.b = z;
        this.c = pb7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q4d)) {
            return false;
        }
        q4d q4dVar = (q4d) obj;
        return e77.i(this.a, q4dVar.a) && this.b == q4dVar.b && this.c.equals(q4dVar.c);
    }

    public final int hashCode() {
        String str = this.a;
        return this.c.q.hashCode() + tb2.d((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
    }

    public final String toString() {
        return "ConfigItem(blobRef=" + this.a + ", prefetch=" + this.b + ", metadata=" + this.c + ')';
    }
}
