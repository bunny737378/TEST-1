package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class pr1 implements g8b {
    public static final wq1 Companion = new wq1();
    public static final zj7[] i;
    public final vq1 a;
    public final f4g b;
    public final qab c;
    public final String d;
    public final String e;
    public final List f;
    public final Boolean g;
    public final List h;

    static {
        q10 q10Var = new q10((byte) 25);
        ip7 ip7Var = ip7.t;
        i = new zj7[]{null, null, null, null, null, e77.H(ip7Var, q10Var), null, e77.H(ip7Var, new q10((byte) 26))};
    }

    public /* synthetic */ pr1(int i2, vq1 vq1Var, f4g f4gVar, qab qabVar, String str, String str2, List list, Boolean bool, List list2) {
        if (3 != (i2 & 3)) {
            n7b.c0(i2, 3, kq1.a.e());
            throw null;
        }
        this.a = vq1Var;
        this.b = f4gVar;
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = qabVar;
        }
        if ((i2 & 8) == 0) {
            this.d = null;
        } else {
            this.d = str;
        }
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
        if ((i2 & 32) == 0) {
            this.f = null;
        } else {
            this.f = list;
        }
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = bool;
        }
        if ((i2 & 128) == 0) {
            this.h = mp4.q;
        } else {
            this.h = list2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pr1)) {
            return false;
        }
        pr1 pr1Var = (pr1) obj;
        return e77.i(this.a, pr1Var.a) && e77.i(this.b, pr1Var.b) && e77.i(this.c, pr1Var.c) && e77.i(this.d, pr1Var.d) && e77.i(this.e, pr1Var.e) && e77.i(this.f, pr1Var.f) && e77.i(this.g, pr1Var.g) && e77.i(this.h, pr1Var.h);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        qab qabVar = this.c;
        int iHashCode2 = (iHashCode + (qabVar == null ? 0 : qabVar.hashCode())) * 31;
        String str = this.d;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.f;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.g;
        return this.h.hashCode() + ((iHashCode5 + (bool != null ? bool.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ButtonComponent(action=" + this.a + ", stack=" + this.b + ", transition=" + this.c + ", name=" + this.d + ", id=" + this.e + ", stateUpdates=" + this.f + ", visible=" + this.g + ", overrides=" + this.h + ')';
    }
}
