package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ljh {
    public static final kjh Companion = new kjh();
    public final int a;
    public final String b;

    public /* synthetic */ ljh(int i, int i2, String str) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, jjh.a.e());
            throw null;
        }
        this.a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ljh)) {
            return false;
        }
        ljh ljhVar = (ljh) obj;
        return this.a == ljhVar.a && e77.i(this.b, ljhVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return tb2.l("TmdbKeyword(id=", this.a, ", name=", this.b, ")");
    }
}
