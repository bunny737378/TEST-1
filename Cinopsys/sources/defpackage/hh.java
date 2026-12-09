package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class hh implements eu5, Serializable {
    public final Object q;
    public final Class t;
    public final String u;
    public final String v;
    public final boolean w;
    public final byte x;
    public final int y;

    /* JADX WARN: Multi-variable type inference failed */
    public hh(int i, Object obj, Class cls, String str, String str2, int i2) {
        this.q = obj;
        this.t = cls;
        this.u = str;
        this.v = str2;
        this.w = false;
        this.x = i;
        this.y = i2 >> 1;
    }

    @Override // defpackage.eu5
    public final int d() {
        return this.x;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hh)) {
            return false;
        }
        hh hhVar = (hh) obj;
        return this.w == hhVar.w && this.x == hhVar.x && this.y == hhVar.y && e77.i(this.q, hhVar.q) && e77.i(this.t, hhVar.t) && this.u.equals(hhVar.u) && this.v.equals(hhVar.v);
    }

    public final int hashCode() {
        Object obj = this.q;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Class cls = this.t;
        return ((((bjb.e(bjb.e((iHashCode + (cls != null ? cls.hashCode() : 0)) * 31, 31, this.u), 31, this.v) + (this.w ? 1231 : 1237)) * 31) + this.x) * 31) + this.y;
    }

    public final String toString() {
        r1d.a.getClass();
        return s1d.a(this);
    }

    public hh(int i, Class cls, String str, String str2, int i2) {
        this(i, gx1.q, cls, str, str2, i2);
    }
}
