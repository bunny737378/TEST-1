package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class iv8 {
    public static final hv8 Companion = new hv8();
    public final yr8 a;
    public final yr8 b;
    public final yr8 c;

    public /* synthetic */ iv8(int i, yr8 yr8Var, yr8 yr8Var2, yr8 yr8Var3) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = yr8Var;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = yr8Var2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = yr8Var3;
        }
    }

    public final yr8 a() {
        return this.a;
    }

    public final yr8 b() {
        return this.b;
    }

    public final yr8 c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iv8)) {
            return false;
        }
        iv8 iv8Var = (iv8) obj;
        return e77.i(this.a, iv8Var.a) && e77.i(this.b, iv8Var.b) && e77.i(this.c, iv8Var.c);
    }

    public final int hashCode() {
        yr8 yr8Var = this.a;
        int iHashCode = (yr8Var == null ? 0 : Integer.hashCode(yr8Var.a)) * 31;
        yr8 yr8Var2 = this.b;
        int iHashCode2 = (iHashCode + (yr8Var2 == null ? 0 : Integer.hashCode(yr8Var2.a))) * 31;
        yr8 yr8Var3 = this.c;
        return iHashCode2 + (yr8Var3 != null ? Integer.hashCode(yr8Var3.a) : 0);
    }

    public final String toString() {
        return "MdblistListItemsWriteResponse(added=" + this.a + ", existing=" + this.b + ", removed=" + this.c + ")";
    }
}
