package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class rm9 {
    public static final qm9 Companion = new qm9();
    public static final zj7[] h = {null, null, null, null, null, null, e77.H(ip7.t, new d79(24))};
    public final Integer a;
    public final int b;
    public final int c;
    public final Long d;
    public final String e;
    public final Long f;
    public final List g;

    public /* synthetic */ rm9(int i, Integer num, int i2, int i3, Long l, String str, Long l2, List list) {
        if (6 != (i & 6)) {
            n7b.c0(i, 6, pm9.a.e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        this.b = i2;
        this.c = i3;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = l;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = l2;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = list;
        }
    }

    public static rm9 a(rm9 rm9Var, Integer num, Long l, String str, Long l2, ArrayList arrayList, int i) {
        if ((i & 1) != 0) {
            num = rm9Var.a;
        }
        Integer num2 = num;
        int i2 = rm9Var.b;
        int i3 = rm9Var.c;
        if ((i & 8) != 0) {
            l = rm9Var.d;
        }
        Long l3 = l;
        if ((i & 16) != 0) {
            str = rm9Var.e;
        }
        String str2 = str;
        if ((i & 32) != 0) {
            l2 = rm9Var.f;
        }
        Long l4 = l2;
        List list = arrayList;
        if ((i & 64) != 0) {
            list = rm9Var.g;
        }
        rm9Var.getClass();
        return new rm9(num2, i2, i3, l3, str2, l4, list);
    }

    public final Long b() {
        return this.f;
    }

    public final int c() {
        return this.c;
    }

    public final int d() {
        return this.b;
    }

    public final String e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rm9)) {
            return false;
        }
        rm9 rm9Var = (rm9) obj;
        return e77.i(this.a, rm9Var.a) && this.b == rm9Var.b && this.c == rm9Var.c && e77.i(this.d, rm9Var.d) && e77.i(this.e, rm9Var.e) && e77.i(this.f, rm9Var.f) && e77.i(this.g, rm9Var.g);
    }

    public final Integer f() {
        return this.a;
    }

    public final Long g() {
        return this.d;
    }

    public final boolean h() {
        List list;
        return this.a != null || !((list = this.g) == null || list.isEmpty()) || (this.b >= 1 && this.f != null);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iB = bjb.b(this.c, bjb.b(this.b, (num == null ? 0 : num.hashCode()) * 31, 31), 31);
        Long l = this.d;
        int iHashCode = (iB + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.f;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        List list = this.g;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MirrorEpisode(tmdbId=");
        sb.append(this.a);
        sb.append(", season=");
        sb.append(this.b);
        sb.append(", episode=");
        sb.append(this.c);
        sb.append(", watchedAtMs=");
        sb.append(this.d);
        sb.append(", title=");
        sb.append(this.e);
        sb.append(", airedAtMs=");
        sb.append(this.f);
        sb.append(", placedAs=");
        return ee6.i(")", sb, this.g);
    }

    public rm9(Integer num, int i, int i2, Long l, String str, Long l2, List list) {
        this.a = num;
        this.b = i;
        this.c = i2;
        this.d = l;
        this.e = str;
        this.f = l2;
        this.g = list;
    }

    public /* synthetic */ rm9(Integer num, int i, int i2, Long l, String str, Long l2, int i3) {
        this(num, i, i2, (i3 & 8) != 0 ? null : l, (i3 & 16) != 0 ? null : str, (i3 & 32) != 0 ? null : l2, (List) null);
    }
}
