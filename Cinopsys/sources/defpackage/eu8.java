package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class eu8 {
    public static final du8 Companion = new du8();
    public static final zj7[] f = {e77.H(ip7.t, new cl8(14)), null, null, null, null};
    public final List a;
    public final String b;
    public final Boolean c;
    public final String d;
    public final st8 e;

    public /* synthetic */ eu8(int i, List list, String str, Boolean bool, String str2, st8 st8Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = bool;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = st8Var;
        }
    }

    public final List a() {
        return this.a;
    }

    public final st8 b() {
        return this.e;
    }

    public final String c() {
        return this.d;
    }

    public final Boolean d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eu8)) {
            return false;
        }
        eu8 eu8Var = (eu8) obj;
        return e77.i(this.a, eu8Var.a) && e77.i(this.b, eu8Var.b) && e77.i(this.c, eu8Var.c) && e77.i(this.d, eu8Var.d) && e77.i(this.e, eu8Var.e);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.c;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        st8 st8Var = this.e;
        return iHashCode4 + (st8Var != null ? st8Var.hashCode() : 0);
    }

    public final String toString() {
        return "MdblistJournalResponse(journal=" + this.a + ", serverTime=" + this.b + ", requiresFullSync=" + this.c + ", reason=" + this.d + ", pagination=" + this.e + ")";
    }
}
