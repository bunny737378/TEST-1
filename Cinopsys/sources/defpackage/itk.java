package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class itk extends k3 {
    public static final Parcelable.Creator<itk> CREATOR = new in3((byte) 15);
    public final String q;
    public final wsk t;
    public final String u;
    public final long v;
    public final long w;

    public itk(itk itkVar, long j, long j2) {
        ual.p(itkVar);
        this.q = itkVar.q;
        this.t = itkVar.t;
        this.u = itkVar.u;
        this.v = j;
        this.w = j2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.t);
        String str = this.u;
        int length = String.valueOf(str).length();
        String str2 = this.q;
        StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + strValueOf.length());
        tb2.A(sb, "origin=", str, ",name=", str2);
        return tb2.q(sb, ",params=", strValueOf);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.k0(parcel, 2, this.q);
        bn1.j0(parcel, 3, this.t, i);
        bn1.k0(parcel, 4, this.u);
        bn1.q0(parcel, 5, 8);
        parcel.writeLong(this.v);
        bn1.q0(parcel, 6, 8);
        parcel.writeLong(this.w);
        bn1.s0(parcel, iR0);
    }

    public itk(String str, wsk wskVar, String str2, long j, long j2) {
        this.q = str;
        this.t = wskVar;
        this.u = str2;
        this.v = j;
        this.w = j2;
    }
}
