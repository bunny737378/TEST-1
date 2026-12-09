package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class j4i {
    public static final i4i Companion = new i4i();
    public static final zj7[] m;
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
    public final List l;

    static {
        u3i u3iVar = new u3i((byte) 6);
        ip7 ip7Var = ip7.t;
        m = new zj7[]{e77.H(ip7Var, u3iVar), e77.H(ip7Var, new u3i((byte) 11)), e77.H(ip7Var, new u3i((byte) 12)), e77.H(ip7Var, new u3i((byte) 13)), e77.H(ip7Var, new u3i((byte) 14)), e77.H(ip7Var, new u3i((byte) 15)), e77.H(ip7Var, new u3i((byte) 16)), e77.H(ip7Var, new u3i((byte) 17)), e77.H(ip7Var, new u3i((byte) 7)), e77.H(ip7Var, new u3i((byte) 8)), e77.H(ip7Var, new u3i((byte) 9)), e77.H(ip7Var, new u3i((byte) 10))};
    }

    public /* synthetic */ j4i(int i, List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, List list9, List list10, List list11, List list12) {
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
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = list12;
        }
    }

    public final ArrayList a() {
        return rl2.u0(ze0.M0(new List[]{this.d, this.a, this.b, this.c, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l}));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j4i)) {
            return false;
        }
        j4i j4iVar = (j4i) obj;
        return e77.i(this.a, j4iVar.a) && e77.i(this.b, j4iVar.b) && e77.i(this.c, j4iVar.c) && e77.i(this.d, j4iVar.d) && e77.i(this.e, j4iVar.e) && e77.i(this.f, j4iVar.f) && e77.i(this.g, j4iVar.g) && e77.i(this.h, j4iVar.h) && e77.i(this.i, j4iVar.i) && e77.i(this.j, j4iVar.j) && e77.i(this.k, j4iVar.k) && e77.i(this.l, j4iVar.l);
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
        int iHashCode11 = (iHashCode10 + (list11 == null ? 0 : list11.hashCode())) * 31;
        List list12 = this.l;
        return iHashCode11 + (list12 != null ? list12.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbK = ee6.k("TraktPersonShowCrewCredits(directing=", ", writing=", ", production=", this.a, this.b);
        b3.y(sbK, this.c, ", createdBy=", this.d, ", art=");
        b3.y(sbK, this.e, ", crew=", this.f, ", costumeAndMakeUp=");
        b3.y(sbK, this.g, ", sound=", this.h, ", camera=");
        b3.y(sbK, this.i, ", lighting=", this.j, ", visualEffects=");
        sbK.append(this.k);
        sbK.append(", editing=");
        sbK.append(this.l);
        sbK.append(")");
        return sbK.toString();
    }
}
