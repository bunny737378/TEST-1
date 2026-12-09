package com.google.android.gms.auth.api.identity;

import android.accounts.Account;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.bn1;
import defpackage.cm0;
import defpackage.k3;
import defpackage.ual;
import defpackage.wik;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class AuthorizationRequest extends k3 implements ReflectedParcelable {
    public static final Parcelable.Creator<AuthorizationRequest> CREATOR = new wik((byte) 3);
    public final Bundle A;
    public final boolean B;
    public final int C;
    public final List q;
    public final String t;
    public final boolean u;
    public final boolean v;
    public final Account w;
    public final String x;
    public final String y;
    public final boolean z;

    public AuthorizationRequest(List list, String str, boolean z, boolean z2, Account account, String str2, String str3, boolean z3, Bundle bundle, boolean z4, int i) {
        boolean z5 = false;
        if (list != null && !list.isEmpty()) {
            z5 = true;
        }
        ual.j("requestedScopes cannot be null or empty", z5);
        this.q = list;
        this.t = str;
        this.u = z;
        this.v = z2;
        this.w = account;
        this.x = str2;
        this.y = str3;
        this.z = z3;
        this.A = bundle;
        this.B = z4;
        this.C = i;
    }

    public static cm0 d() {
        cm0 cm0Var = new cm0();
        cm0Var.k = 0;
        return cm0Var;
    }

    public static boolean e(Bundle bundle, Bundle bundle2) {
        if (bundle == bundle2) {
            return true;
        }
        if (bundle == null || bundle2 == null || bundle.size() != bundle2.size()) {
            return false;
        }
        Set<String> setKeySet = bundle.keySet();
        if (!setKeySet.equals(bundle2.keySet())) {
            return false;
        }
        for (String str : setKeySet) {
            Object obj = bundle.get(str);
            Object obj2 = bundle2.get(str);
            if ((obj instanceof Bundle) && (obj2 instanceof Bundle)) {
                if (!e((Bundle) obj, (Bundle) obj2)) {
                    return false;
                }
            } else if (obj == null || obj2 == null || !obj.getClass().isArray() || !obj2.getClass().isArray()) {
                if (!Objects.equals(obj, obj2)) {
                    return false;
                }
            } else if (!Objects.deepEquals(obj, obj2)) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AuthorizationRequest)) {
            return false;
        }
        AuthorizationRequest authorizationRequest = (AuthorizationRequest) obj;
        List list = this.q;
        int size = list.size();
        List list2 = authorizationRequest.q;
        return size == list2.size() && list.containsAll(list2) && e(this.A, authorizationRequest.A) && this.u == authorizationRequest.u && this.z == authorizationRequest.z && this.v == authorizationRequest.v && this.B == authorizationRequest.B && this.C == authorizationRequest.C && Objects.equals(this.t, authorizationRequest.t) && Objects.equals(this.w, authorizationRequest.w) && Objects.equals(this.x, authorizationRequest.x) && Objects.equals(this.y, authorizationRequest.y);
    }

    public final int hashCode() {
        return Objects.hash(this.q, this.t, Boolean.valueOf(this.u), Boolean.valueOf(this.z), Boolean.valueOf(this.v), this.w, this.x, this.y, this.A, Boolean.valueOf(this.B), Integer.valueOf(this.C));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.n0(parcel, 1, this.q);
        bn1.k0(parcel, 2, this.t);
        bn1.q0(parcel, 3, 4);
        parcel.writeInt(this.u ? 1 : 0);
        bn1.q0(parcel, 4, 4);
        parcel.writeInt(this.v ? 1 : 0);
        bn1.j0(parcel, 5, this.w, i);
        bn1.k0(parcel, 6, this.x);
        bn1.k0(parcel, 7, this.y);
        bn1.q0(parcel, 8, 4);
        parcel.writeInt(this.z ? 1 : 0);
        bn1.e0(parcel, 9, this.A);
        bn1.q0(parcel, 10, 4);
        parcel.writeInt(this.B ? 1 : 0);
        bn1.q0(parcel, 11, 4);
        parcel.writeInt(this.C);
        bn1.s0(parcel, iR0);
    }
}
