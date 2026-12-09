package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lae {
    public static final kae Companion = new kae();
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public /* synthetic */ lae(int i, int i2, long j, String str, String str2) {
        if (15 != (i & 15)) {
            n7b.c0(i, 15, jae.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = i2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lae)) {
            return false;
        }
        lae laeVar = (lae) obj;
        return e77.i(this.a, laeVar.a) && e77.i(this.b, laeVar.b) && this.c == laeVar.c && this.d == laeVar.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + bjb.b(this.c, bjb.e(this.a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", sessionStartTimestampUs=" + this.d + ')';
    }

    public lae(int i, long j, String str, String str2) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}
