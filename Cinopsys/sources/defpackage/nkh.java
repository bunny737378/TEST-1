package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class nkh {
    public static final mkh Companion = new mkh();
    public static final zj7[] d;
    public final Integer a;
    public final List b;
    public final List c;

    static {
        sjh sjhVar = new sjh((byte) 7);
        ip7 ip7Var = ip7.t;
        d = new zj7[]{null, e77.H(ip7Var, sjhVar), e77.H(ip7Var, new sjh((byte) 8))};
    }

    public /* synthetic */ nkh(int i, Integer num, List list, List list2) {
        this.a = (i & 1) == 0 ? null : num;
        int i2 = i & 2;
        mp4 mp4Var = mp4.q;
        if (i2 == 0) {
            this.b = mp4Var;
        } else {
            this.b = list;
        }
        if ((i & 4) == 0) {
            this.c = mp4Var;
        } else {
            this.c = list2;
        }
    }

    public final List a() {
        return this.b;
    }

    public final List b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nkh)) {
            return false;
        }
        nkh nkhVar = (nkh) obj;
        return e77.i(this.a, nkhVar.a) && e77.i(this.b, nkhVar.b) && e77.i(this.c, nkhVar.c);
    }

    public final int hashCode() {
        Integer num = this.a;
        return this.c.hashCode() + bjb.f((num == null ? 0 : num.hashCode()) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TmdbPersonCombinedCreditsResponse(id=");
        sb.append(this.a);
        sb.append(", cast=");
        sb.append(this.b);
        sb.append(", crew=");
        return ee6.i(")", sb, this.c);
    }
}
