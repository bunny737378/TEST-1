package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s39 {
    public static final r39 Companion = new r39();
    public final String a;
    public final int b;

    public /* synthetic */ s39(int i, int i2, String str) {
        this.a = (i & 1) == 0 ? null : str;
        if ((i & 2) == 0) {
            this.b = 0;
        } else {
            this.b = i2;
        }
    }

    public final int a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s39)) {
            return false;
        }
        s39 s39Var = (s39) obj;
        return e77.i(this.a, s39Var.a) && this.b == s39Var.b;
    }

    public final int hashCode() {
        String str = this.a;
        return Integer.hashCode(this.b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return tb2.n("MdblistReactionCount(reaction=", this.a, ", count=", this.b, ")");
    }
}
