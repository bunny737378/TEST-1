package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uej {
    public static final tej Companion = new tej();
    public final String a;
    public final boolean b;
    public final wa7 c;

    public /* synthetic */ uej(int i, String str, boolean z, wa7 wa7Var) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, sej.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = false;
        } else {
            this.b = z;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = wa7Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uej)) {
            return false;
        }
        uej uejVar = (uej) obj;
        return e77.i(this.a, uejVar.a) && this.b == uejVar.b && e77.i(this.c, uejVar.c);
    }

    public final int hashCode() {
        int iD = tb2.d(this.a.hashCode() * 31, 31, this.b);
        wa7 wa7Var = this.c;
        return iD + (wa7Var == null ? 0 : wa7Var.hashCode());
    }

    public final String toString() {
        return "WetrakrCommentText(text=" + this.a + ", spoiler=" + this.b + ", attachment=" + this.c + ")";
    }

    public uej(String str, boolean z, wa7 wa7Var) {
        str.getClass();
        this.a = str;
        this.b = z;
        this.c = wa7Var;
    }
}
