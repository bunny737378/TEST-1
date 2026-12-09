package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class x3i {
    public static final w3i Companion = new w3i();
    public static final zj7[] l;
    public final List a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;
    public final List f;
    public final List g;
    public final List h;
    public final List i;
    public final List j;
    public final List k;

    static {
        psh pshVar = new psh((byte) 22);
        ip7 ip7Var = ip7.t;
        l = new zj7[]{e77.H(ip7Var, pshVar), e77.H(ip7Var, new psh((byte) 25)), e77.H(ip7Var, new psh((byte) 26)), e77.H(ip7Var, new psh((byte) 27)), e77.H(ip7Var, new psh((byte) 28)), e77.H(ip7Var, new psh((byte) 29)), e77.H(ip7Var, new u3i((byte) 0)), e77.H(ip7Var, new u3i((byte) 1)), e77.H(ip7Var, new u3i((byte) 2)), e77.H(ip7Var, new psh((byte) 23)), e77.H(ip7Var, new psh((byte) 24))};
    }

    public /* synthetic */ x3i(int i, List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, List list9, List list10, List list11) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = list2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = list3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = list4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = list5;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = list6;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = list7;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = list8;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = list9;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = list10;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = list11;
        }
    }

    public final ArrayList a() {
        return rl2.u0(ze0.M0(new List[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k}));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x3i)) {
            return false;
        }
        x3i x3iVar = (x3i) obj;
        return e77.i(this.a, x3iVar.a) && e77.i(this.b, x3iVar.b) && e77.i(this.c, x3iVar.c) && e77.i(this.d, x3iVar.d) && e77.i(this.e, x3iVar.e) && e77.i(this.f, x3iVar.f) && e77.i(this.g, x3iVar.g) && e77.i(this.h, x3iVar.h) && e77.i(this.i, x3iVar.i) && e77.i(this.j, x3iVar.j) && e77.i(this.k, x3iVar.k);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.b;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List list3 = this.c;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List list4 = this.d;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List list5 = this.e;
        int iHashCode5 = (iHashCode4 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List list6 = this.f;
        int iHashCode6 = (iHashCode5 + (list6 == null ? 0 : list6.hashCode())) * 31;
        List list7 = this.g;
        int iHashCode7 = (iHashCode6 + (list7 == null ? 0 : list7.hashCode())) * 31;
        List list8 = this.h;
        int iHashCode8 = (iHashCode7 + (list8 == null ? 0 : list8.hashCode())) * 31;
        List list9 = this.i;
        int iHashCode9 = (iHashCode8 + (list9 == null ? 0 : list9.hashCode())) * 31;
        List list10 = this.j;
        int iHashCode10 = (iHashCode9 + (list10 == null ? 0 : list10.hashCode())) * 31;
        List list11 = this.k;
        return iHashCode10 + (list11 != null ? list11.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbK = ee6.k("TraktPersonMovieCrewCredits(directing=", ", writing=", ", production=", this.a, this.b);
        b3.y(sbK, this.c, ", art=", this.d, ", crew=");
        b3.y(sbK, this.e, ", costumeAndMakeUp=", this.f, ", sound=");
        b3.y(sbK, this.g, ", camera=", this.h, ", lighting=");
        b3.y(sbK, this.i, ", visualEffects=", this.j, ", editing=");
        return ee6.i(")", sbK, this.k);
    }
}
