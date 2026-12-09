package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tn8 {
    public static final sn8 Companion = new sn8();
    public final String a;
    public final Boolean b;

    public /* synthetic */ tn8(int i, Boolean bool, String str) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, rn8.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = bool;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tn8)) {
            return false;
        }
        tn8 tn8Var = (tn8) obj;
        return e77.i(this.a, tn8Var.a) && e77.i(this.b, tn8Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Boolean bool = this.b;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        return "MdblistCommentWriteRequest(content=" + this.a + ", spoiler=" + this.b + ")";
    }

    public tn8(String str, Boolean bool) {
        str.getClass();
        this.a = str;
        this.b = bool;
    }
}
