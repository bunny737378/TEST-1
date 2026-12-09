package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class kp0 extends lf3 {
    public final lp0 a;
    public final List b;
    public final List c;
    public final Boolean d;
    public final kf3 e;
    public final List f;
    public final int g;

    public kp0(lp0 lp0Var, List list, List list2, Boolean bool, kf3 kf3Var, List list3, int i) {
        this.a = lp0Var;
        this.b = list;
        this.c = list2;
        this.d = bool;
        this.e = kf3Var;
        this.f = list3;
        this.g = i;
    }

    public final jp0 a() {
        jp0 jp0Var = new jp0();
        jp0Var.a = this.a;
        jp0Var.b = this.b;
        jp0Var.c = this.c;
        jp0Var.d = this.d;
        jp0Var.e = this.e;
        jp0Var.f = this.f;
        jp0Var.g = this.g;
        jp0Var.h = (byte) 1;
        return jp0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lf3)) {
            return false;
        }
        kp0 kp0Var = (kp0) ((lf3) obj);
        if (!this.a.equals(kp0Var.a)) {
            return false;
        }
        List list = kp0Var.b;
        List list2 = this.b;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else if (!list2.equals(list)) {
            return false;
        }
        List list3 = kp0Var.c;
        List list4 = this.c;
        if (list4 == null) {
            if (list3 != null) {
                return false;
            }
        } else if (!list4.equals(list3)) {
            return false;
        }
        Boolean bool = kp0Var.d;
        Boolean bool2 = this.d;
        if (bool2 == null) {
            if (bool != null) {
                return false;
            }
        } else if (!bool2.equals(bool)) {
            return false;
        }
        kf3 kf3Var = kp0Var.e;
        kf3 kf3Var2 = this.e;
        if (kf3Var2 == null) {
            if (kf3Var != null) {
                return false;
            }
        } else if (!kf3Var2.equals(kf3Var)) {
            return false;
        }
        List list5 = kp0Var.f;
        List list6 = this.f;
        if (list6 == null) {
            if (list5 != null) {
                return false;
            }
        } else if (!list6.equals(list5)) {
            return false;
        }
        return this.g == kp0Var.g;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        List list = this.b;
        int iHashCode2 = (iHashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.c;
        int iHashCode3 = (iHashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.d;
        int iHashCode4 = (iHashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        kf3 kf3Var = this.e;
        int iHashCode5 = (iHashCode4 ^ (kf3Var == null ? 0 : kf3Var.hashCode())) * 1000003;
        List list3 = this.f;
        return ((iHashCode5 ^ (list3 != null ? list3.hashCode() : 0)) * 1000003) ^ this.g;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Application{execution=");
        sb.append(this.a);
        sb.append(", customAttributes=");
        sb.append(this.b);
        sb.append(", internalKeys=");
        sb.append(this.c);
        sb.append(", background=");
        sb.append(this.d);
        sb.append(", currentProcessDetails=");
        sb.append(this.e);
        sb.append(", appProcessDetails=");
        sb.append(this.f);
        sb.append(", uiOrientation=");
        return bjb.r(sb, this.g, "}");
    }
}
