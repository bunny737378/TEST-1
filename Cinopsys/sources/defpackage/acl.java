package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class acl extends k3 {
    public static final Parcelable.Creator<acl> CREATOR = new in3((byte) 22);
    public final int q;
    public final String t;
    public final long u;
    public final Long v;
    public final String w;
    public final String x;
    public final Double y;

    public acl(long j, Object obj, String str, String str2) {
        ual.m(str);
        this.q = 2;
        this.t = str;
        this.u = j;
        this.x = str2;
        if (obj == null) {
            this.v = null;
            this.y = null;
            this.w = null;
            return;
        }
        if (obj instanceof Long) {
            this.v = (Long) obj;
            this.y = null;
            this.w = null;
        } else if (obj instanceof String) {
            this.v = null;
            this.y = null;
            this.w = (String) obj;
        } else {
            if (!(obj instanceof Double)) {
                ds.i("User attribute given of un-supported type");
                throw null;
            }
            this.v = null;
            this.y = (Double) obj;
            this.w = null;
        }
    }

    public final Object d() {
        Long l = this.v;
        if (l != null) {
            return l;
        }
        Double d = this.y;
        if (d != null) {
            return d;
        }
        String str = this.w;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.q0(parcel, 1, 4);
        parcel.writeInt(this.q);
        bn1.k0(parcel, 2, this.t);
        bn1.q0(parcel, 3, 8);
        parcel.writeLong(this.u);
        Long l = this.v;
        if (l != null) {
            bn1.q0(parcel, 4, 8);
            parcel.writeLong(l.longValue());
        }
        bn1.k0(parcel, 6, this.w);
        bn1.k0(parcel, 7, this.x);
        Double d = this.y;
        if (d != null) {
            bn1.q0(parcel, 8, 8);
            parcel.writeDouble(d.doubleValue());
        }
        bn1.s0(parcel, iR0);
    }

    public acl(int i, String str, long j, Long l, Float f, String str2, String str3, Double d) {
        this.q = i;
        this.t = str;
        this.u = j;
        this.v = l;
        this.y = i == 1 ? f != null ? Double.valueOf(f.doubleValue()) : null : d;
        this.w = str2;
        this.x = str3;
    }

    public acl(ccl cclVar) {
        this(cclVar.d, cclVar.e, cclVar.c, cclVar.b);
    }
}
