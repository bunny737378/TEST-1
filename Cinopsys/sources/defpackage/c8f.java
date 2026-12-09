package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class c8f {
    public static final b8f Companion = new b8f();
    public static final zj7[] d = {null, null, e77.H(ip7.t, new b4f(8))};
    public final String a;
    public final wcf b;
    public final List c;

    public /* synthetic */ c8f(int i, String str, wcf wcfVar, List list) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = wcfVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = list;
        }
    }

    public final List a() {
        return this.c;
    }

    public final wcf b() {
        return this.b;
    }

    public final boolean c() {
        return e77.i(this.a, "premium_only");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c8f)) {
            return false;
        }
        c8f c8fVar = (c8f) obj;
        return e77.i(this.a, c8fVar.a) && e77.i(this.b, c8fVar.b) && e77.i(this.c, c8fVar.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        wcf wcfVar = this.b;
        int iHashCode2 = (iHashCode + (wcfVar == null ? 0 : wcfVar.hashCode())) * 31;
        List list = this.c;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimklCustomListDetailResponse(error=");
        sb.append(this.a);
        sb.append(", pagination=");
        sb.append(this.b);
        sb.append(", items=");
        return ee6.i(")", sb, this.c);
    }
}
