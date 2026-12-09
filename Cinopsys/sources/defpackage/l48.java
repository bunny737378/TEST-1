package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class l48 {
    public static final k48 Companion = new k48();
    public final c48 a;
    public final c48 b;
    public final c48 c;
    public final f48 d;

    public /* synthetic */ l48(int i, c48 c48Var, c48 c48Var2, c48 c48Var3, f48 f48Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = c48Var;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = c48Var2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = c48Var3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = f48Var;
        }
    }

    public final f48 a() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l48)) {
            return false;
        }
        l48 l48Var = (l48) obj;
        return e77.i(this.a, l48Var.a) && e77.i(this.b, l48Var.b) && e77.i(this.c, l48Var.c) && e77.i(this.d, l48Var.d);
    }

    public final int hashCode() {
        c48 c48Var = this.a;
        int iHashCode = (c48Var == null ? 0 : c48Var.hashCode()) * 31;
        c48 c48Var2 = this.b;
        int iHashCode2 = (iHashCode + (c48Var2 == null ? 0 : c48Var2.hashCode())) * 31;
        c48 c48Var3 = this.c;
        int iHashCode3 = (iHashCode2 + (c48Var3 == null ? 0 : c48Var3.hashCode())) * 31;
        f48 f48Var = this.d;
        return iHashCode3 + (f48Var != null ? f48Var.hashCode() : 0);
    }

    public final String toString() {
        return "ListItemsResponse(added=" + this.a + ", deleted=" + this.b + ", existing=" + this.c + ", notFound=" + this.d + ")";
    }
}
