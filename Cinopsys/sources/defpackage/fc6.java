package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fc6 {
    public static final ec6 Companion = new ec6();
    public final String a;
    public final String b;
    public final l1i c;
    public final hai d;
    public final v8i e;

    public /* synthetic */ fc6(int i, String str, String str2, l1i l1iVar, hai haiVar, v8i v8iVar) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, dc6.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = l1iVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = haiVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = v8iVar;
        }
    }

    public final String a() {
        return this.a;
    }

    public final l1i b() {
        return this.c;
    }

    public final hai c() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fc6)) {
            return false;
        }
        fc6 fc6Var = (fc6) obj;
        return e77.i(this.a, fc6Var.a) && e77.i(this.b, fc6Var.b) && e77.i(this.c, fc6Var.c) && e77.i(this.d, fc6Var.d) && e77.i(this.e, fc6Var.e);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        l1i l1iVar = this.c;
        int iHashCode = (iE + (l1iVar == null ? 0 : l1iVar.hashCode())) * 31;
        hai haiVar = this.d;
        int iHashCode2 = (iHashCode + (haiVar == null ? 0 : haiVar.hashCode())) * 31;
        v8i v8iVar = this.e;
        return iHashCode2 + (v8iVar != null ? v8iVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("HiddenItem(hiddenAt=", this.a, ", type=", this.b, ", movie=");
        sbT.append(this.c);
        sbT.append(", show=");
        sbT.append(this.d);
        sbT.append(", season=");
        sbT.append(this.e);
        sbT.append(")");
        return sbT.toString();
    }
}
