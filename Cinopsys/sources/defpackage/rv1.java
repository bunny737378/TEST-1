package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rv1 {
    public static final qv1 Companion = new qv1();
    public final l1i a;
    public final String b;
    public final hai c;
    public final zwh d;
    public final String e;

    public /* synthetic */ rv1(int i, l1i l1iVar, String str, hai haiVar, zwh zwhVar, String str2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l1iVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = haiVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = zwhVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rv1)) {
            return false;
        }
        rv1 rv1Var = (rv1) obj;
        return e77.i(this.a, rv1Var.a) && e77.i(this.b, rv1Var.b) && e77.i(this.c, rv1Var.c) && e77.i(this.d, rv1Var.d) && e77.i(this.e, rv1Var.e);
    }

    public final int hashCode() {
        l1i l1iVar = this.a;
        int iHashCode = (l1iVar == null ? 0 : l1iVar.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        hai haiVar = this.c;
        int iHashCode3 = (iHashCode2 + (haiVar == null ? 0 : haiVar.hashCode())) * 31;
        zwh zwhVar = this.d;
        int iHashCode4 = (iHashCode3 + (zwhVar == null ? 0 : zwhVar.hashCode())) * 31;
        String str2 = this.e;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CalendarHotItem(movie=");
        sb.append(this.a);
        sb.append(", released=");
        sb.append(this.b);
        sb.append(", show=");
        sb.append(this.c);
        sb.append(", episode=");
        sb.append(this.d);
        sb.append(", firstAired=");
        return tb2.q(sb, this.e, ")");
    }
}
