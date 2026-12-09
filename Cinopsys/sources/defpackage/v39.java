package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class v39 {
    public static final u39 Companion = new u39();
    public final String a;

    public /* synthetic */ v39(int i, String str) {
        if (1 == (i & 1)) {
            this.a = str;
        } else {
            n7b.c0(i, 1, t39.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v39) && e77.i(this.a, ((v39) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("MdblistReactionRequest(reaction=", this.a, ")");
    }

    public v39(String str) {
        str.getClass();
        this.a = str;
    }
}
