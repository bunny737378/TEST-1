package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.bn1;
import defpackage.k3;
import defpackage.ual;
import defpackage.wik;

/* JADX INFO: loaded from: classes2.dex */
public class SignInAccount extends k3 implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInAccount> CREATOR = new wik((byte) 5);
    public final String q;
    public final GoogleSignInAccount t;
    public final String u;

    public SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.t = googleSignInAccount;
        ual.n(str, "8.3 and 8.4 SDKs require non-null email");
        this.q = str;
        ual.n(str2, "8.3 and 8.4 SDKs require non-null userId");
        this.u = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.k0(parcel, 4, this.q);
        bn1.j0(parcel, 7, this.t, i);
        bn1.k0(parcel, 8, this.u);
        bn1.s0(parcel, iR0);
    }
}
