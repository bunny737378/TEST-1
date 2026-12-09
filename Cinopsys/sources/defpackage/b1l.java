package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b1l extends gkk implements f1l {
    public b1l(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService", (byte) 1);
    }

    @Override // defpackage.f1l
    public final void A(vel velVar) {
        Parcel parcelG = g();
        stk.b(parcelG, velVar);
        H(parcelG, 25);
    }

    @Override // defpackage.f1l
    public final void D(vel velVar) {
        Parcel parcelG = g();
        stk.b(parcelG, velVar);
        H(parcelG, 33);
    }

    @Override // defpackage.f1l
    public final void E(vel velVar) {
        Parcel parcelG = g();
        stk.b(parcelG, velVar);
        H(parcelG, 6);
    }

    @Override // defpackage.f1l
    public final void F(vel velVar) {
        Parcel parcelG = g();
        stk.b(parcelG, velVar);
        H(parcelG, 26);
    }

    @Override // defpackage.f1l
    public final byte[] G(String str, itk itkVar) {
        Parcel parcelG = g();
        stk.b(parcelG, itkVar);
        parcelG.writeString(str);
        Parcel parcelF = f(parcelG, 9);
        byte[] bArrCreateByteArray = parcelF.createByteArray();
        parcelF.recycle();
        return bArrCreateByteArray;
    }

    @Override // defpackage.f1l
    public final void h(Bundle bundle, vel velVar) {
        Parcel parcelG = g();
        stk.b(parcelG, bundle);
        stk.b(parcelG, velVar);
        H(parcelG, 19);
    }

    @Override // defpackage.f1l
    public final ask i(vel velVar) {
        Parcel parcelG = g();
        stk.b(parcelG, velVar);
        Parcel parcelF = f(parcelG, 21);
        ask askVar = (ask) stk.a(parcelF, ask.CREATOR);
        parcelF.recycle();
        return askVar;
    }

    @Override // defpackage.f1l
    public final void k(acl aclVar, vel velVar) {
        Parcel parcelG = g();
        stk.b(parcelG, aclVar);
        stk.b(parcelG, velVar);
        H(parcelG, 2);
    }

    @Override // defpackage.f1l
    public final void l(dpk dpkVar, vel velVar) {
        Parcel parcelG = g();
        stk.b(parcelG, dpkVar);
        stk.b(parcelG, velVar);
        H(parcelG, 12);
    }

    @Override // defpackage.f1l
    public final void m(vel velVar) {
        Parcel parcelG = g();
        stk.b(parcelG, velVar);
        H(parcelG, 4);
    }

    @Override // defpackage.f1l
    public final void n(vel velVar, vnk vnkVar) {
        Parcel parcelG = g();
        stk.b(parcelG, velVar);
        stk.b(parcelG, vnkVar);
        H(parcelG, 30);
    }

    @Override // defpackage.f1l
    public final void o(vel velVar, yal yalVar, n1l n1lVar) {
        Parcel parcelG = g();
        stk.b(parcelG, velVar);
        stk.b(parcelG, yalVar);
        stk.c(parcelG, n1lVar);
        H(parcelG, 29);
    }

    @Override // defpackage.f1l
    public final void p(long j, String str, String str2, String str3) {
        Parcel parcelG = g();
        parcelG.writeLong(j);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        parcelG.writeString(str3);
        H(parcelG, 10);
    }

    @Override // defpackage.f1l
    public final List r(String str, String str2, vel velVar) {
        Parcel parcelG = g();
        parcelG.writeString(str);
        parcelG.writeString(str2);
        stk.b(parcelG, velVar);
        Parcel parcelF = f(parcelG, 16);
        ArrayList arrayListCreateTypedArrayList = parcelF.createTypedArrayList(dpk.CREATOR);
        parcelF.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // defpackage.f1l
    public final void s(vel velVar) {
        Parcel parcelG = g();
        stk.b(parcelG, velVar);
        H(parcelG, 27);
    }

    @Override // defpackage.f1l
    public final void t(itk itkVar, vel velVar) {
        Parcel parcelG = g();
        stk.b(parcelG, itkVar);
        stk.b(parcelG, velVar);
        H(parcelG, 1);
    }

    @Override // defpackage.f1l
    public final void u(vel velVar) {
        Parcel parcelG = g();
        stk.b(parcelG, velVar);
        H(parcelG, 18);
    }

    @Override // defpackage.f1l
    public final void v(vel velVar) {
        Parcel parcelG = g();
        stk.b(parcelG, velVar);
        H(parcelG, 20);
    }

    @Override // defpackage.f1l
    public final String w(vel velVar) {
        Parcel parcelG = g();
        stk.b(parcelG, velVar);
        Parcel parcelF = f(parcelG, 11);
        String string = parcelF.readString();
        parcelF.recycle();
        return string;
    }

    @Override // defpackage.f1l
    public final List x(String str, String str2, boolean z, vel velVar) {
        Parcel parcelG = g();
        parcelG.writeString(str);
        parcelG.writeString(str2);
        ClassLoader classLoader = stk.a;
        parcelG.writeInt(z ? 1 : 0);
        stk.b(parcelG, velVar);
        Parcel parcelF = f(parcelG, 14);
        ArrayList arrayListCreateTypedArrayList = parcelF.createTypedArrayList(acl.CREATOR);
        parcelF.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // defpackage.f1l
    public final void z(vel velVar, List list) {
        Parcel parcelG = g();
        stk.b(parcelG, velVar);
        parcelG.writeTypedList(list);
        H(parcelG, 32);
    }
}
