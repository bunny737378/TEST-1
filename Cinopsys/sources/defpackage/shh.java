package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class shh {
    public static final rhh Companion = new rhh();
    public static final zj7[] f;
    public final List a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;

    static {
        bdh bdhVar = new bdh((byte) 16);
        ip7 ip7Var = ip7.t;
        f = new zj7[]{e77.H(ip7Var, bdhVar), e77.H(ip7Var, new bdh((byte) 17)), e77.H(ip7Var, new bdh((byte) 18)), e77.H(ip7Var, new bdh((byte) 19)), e77.H(ip7Var, new bdh((byte) 20))};
    }

    public /* synthetic */ shh(int i, List list, List list2, List list3, List list4, List list5) {
        int i2 = i & 1;
        mp4 mp4Var = mp4.q;
        if (i2 == 0) {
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
            this.c = mp4Var;
        } else {
            this.c = list3;
        }
        if ((i & 8) == 0) {
            this.d = mp4Var;
        } else {
            this.d = list4;
        }
        if ((i & 16) == 0) {
            this.e = mp4Var;
        } else {
            this.e = list5;
        }
    }

    public final List a() {
        return this.a;
    }

    public final List b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof shh)) {
            return false;
        }
        shh shhVar = (shh) obj;
        return e77.i(this.a, shhVar.a) && e77.i(this.b, shhVar.b) && e77.i(this.c, shhVar.c) && e77.i(this.d, shhVar.d) && e77.i(this.e, shhVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + bjb.f(bjb.f(bjb.f(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbK = ee6.k("TmdbFindResponse(movieResults=", ", tvResults=", ", tvSeasonResults=", this.a, this.b);
        b3.y(sbK, this.c, ", tvEpisodeResults=", this.d, ", personResults=");
        return ee6.i(")", sbK, this.e);
    }
}
