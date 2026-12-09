package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class q7a implements uc2 {
    public static final p7a Companion = new p7a();
    public final String a;

    public /* synthetic */ q7a(int i, String str) {
        if (1 == (i & 1)) {
            this.a = str;
        } else {
            n7b.c0(i, 1, o7a.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q7a) && e77.i(this.a, ((q7a) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("NeedsAttentionKey(backend=", this.a, ")");
    }

    public q7a(String str) {
        str.getClass();
        this.a = str;
    }
}
