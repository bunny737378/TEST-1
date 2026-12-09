package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class oaf {
    public static final naf Companion = new naf();
    public static final zj7[] d = {null, null, e77.H(ip7.t, new b4f(11))};
    public final int a;
    public final String b;
    public final List c;

    public /* synthetic */ oaf(int i, int i2, String str, List list) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, maf.a.e());
            throw null;
        }
        this.a = i2;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oaf)) {
            return false;
        }
        oaf oafVar = (oaf) obj;
        return this.a == oafVar.a && e77.i(this.b, oafVar.b) && e77.i(this.c, oafVar.c);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List list = this.c;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return ee6.i(")", tb2.s("SimklHistorySeason(number=", this.a, ", watchedAt=", this.b, ", episodes="), this.c);
    }

    public oaf(int i, String str, ArrayList arrayList) {
        this.a = i;
        this.b = str;
        this.c = arrayList;
    }

    public /* synthetic */ oaf(int i, ArrayList arrayList) {
        this(i, null, arrayList);
    }
}
