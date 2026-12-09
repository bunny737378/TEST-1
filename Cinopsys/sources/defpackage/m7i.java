package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class m7i {
    public static final l7i Companion = new l7i();
    public final String a;
    public final String b;

    public /* synthetic */ m7i(int i, String str, String str2) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, k7i.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m7i)) {
            return false;
        }
        m7i m7iVar = (m7i) obj;
        return e77.i(this.a, m7iVar.a) && e77.i(this.b, m7iVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return bjb.q("TraktReaction(type=", this.a, ", emoji=", this.b, ")");
    }
}
