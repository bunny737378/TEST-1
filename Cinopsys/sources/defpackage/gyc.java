package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gyc {
    public static final fyc Companion = new fyc();
    public final String a;

    public /* synthetic */ gyc(int i, String str) {
        if (1 == (i & 1)) {
            this.a = str;
        } else {
            n7b.c0(i, 1, eyc.a.e());
            throw null;
        }
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gyc) && e77.i(this.a, ((gyc) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("ReactionPayload(reactionType=", this.a, ")");
    }

    public gyc(String str) {
        str.getClass();
        this.a = str;
    }
}
