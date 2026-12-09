package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class dpk extends k3 {
    public static final Parcelable.Creator<dpk> CREATOR = new wik((byte) 9);
    public itk A;
    public final long B;
    public final itk C;
    public String q;
    public String t;
    public acl u;
    public long v;
    public boolean w;
    public String x;
    public final itk y;
    public long z;

    public dpk(dpk dpkVar) {
        ual.p(dpkVar);
        this.q = dpkVar.q;
        this.t = dpkVar.t;
        this.u = dpkVar.u;
        this.v = dpkVar.v;
        this.w = dpkVar.w;
        this.x = dpkVar.x;
        this.y = dpkVar.y;
        this.z = dpkVar.z;
        this.A = dpkVar.A;
        this.B = dpkVar.B;
        this.C = dpkVar.C;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.k0(parcel, 2, this.q);
        bn1.k0(parcel, 3, this.t);
        bn1.j0(parcel, 4, this.u, i);
        long j = this.v;
        bn1.q0(parcel, 5, 8);
        parcel.writeLong(j);
        boolean z = this.w;
        bn1.q0(parcel, 6, 4);
        parcel.writeInt(z ? 1 : 0);
        bn1.k0(parcel, 7, this.x);
        bn1.j0(parcel, 8, this.y, i);
        long j2 = this.z;
        bn1.q0(parcel, 9, 8);
        parcel.writeLong(j2);
        bn1.j0(parcel, 10, this.A, i);
        bn1.q0(parcel, 11, 8);
        parcel.writeLong(this.B);
        bn1.j0(parcel, 12, this.C, i);
        bn1.s0(parcel, iR0);
    }

    public dpk(String str, String str2, acl aclVar, long j, boolean z, String str3, itk itkVar, long j2, itk itkVar2, long j3, itk itkVar3) {
        this.q = str;
        this.t = str2;
        this.u = aclVar;
        this.v = j;
        this.w = z;
        this.x = str3;
        this.y = itkVar;
        this.z = j2;
        this.A = itkVar2;
        this.B = j3;
        this.C = itkVar3;
    }
}
