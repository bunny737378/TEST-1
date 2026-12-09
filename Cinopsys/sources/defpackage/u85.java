package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u85 {
    public static final t85 Companion = new t85();
    public final String a;
    public final String b;

    public /* synthetic */ u85(int i, String str, String str2) {
        if ((i & 1) == 0) {
            this.a = "";
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u85)) {
            return false;
        }
        u85 u85Var = (u85) obj;
        return e77.i(this.a, u85Var.a) && e77.i(this.b, u85Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return bjb.q("FestiveAccentConfig(dark=", this.a, ", light=", this.b, ")");
    }
}
