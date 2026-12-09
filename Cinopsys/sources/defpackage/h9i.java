package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class h9i {
    public static final g9i Companion = new g9i();
    public static final zj7[] e;
    public final List a;
    public final List b;
    public final String c;
    public final int d;

    static {
        u3i u3iVar = new u3i((byte) 22);
        ip7 ip7Var = ip7.t;
        e = new zj7[]{e77.H(ip7Var, u3iVar), e77.H(ip7Var, new u3i((byte) 23)), null, null};
    }

    public /* synthetic */ h9i(int i, List list, List list2, String str, int i2) {
        int i3 = i & 1;
        mp4 mp4Var = mp4.q;
        if (i3 == 0) {
            this.a = mp4Var;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = mp4Var;
        } else {
            this.b = list2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        if ((i & 8) == 0) {
            this.d = 0;
        } else {
            this.d = i2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h9i)) {
            return false;
        }
        h9i h9iVar = (h9i) obj;
        return e77.i(this.a, h9iVar.a) && e77.i(this.b, h9iVar.b) && e77.i(this.c, h9iVar.c) && this.d == h9iVar.d;
    }

    public final int hashCode() {
        int iF = bjb.f(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return Integer.hashCode(this.d) + ((iF + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbK = ee6.k("TraktSentiments(good=", ", bad=", ", analyzedAt=", this.a, this.b);
        sbK.append(this.c);
        sbK.append(", commentCount=");
        sbK.append(this.d);
        sbK.append(")");
        return sbK.toString();
    }
}
