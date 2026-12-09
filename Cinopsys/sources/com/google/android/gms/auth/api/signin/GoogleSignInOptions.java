package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.bn1;
import defpackage.e50;
import defpackage.ekk;
import defpackage.i7j;
import defpackage.k3;
import defpackage.v46;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class GoogleSignInOptions extends k3 implements e50, ReflectedParcelable {
    public static final GoogleSignInOptions C;
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;
    public static final Scope D;
    public static final Scope E;
    public static final Scope F;
    public static final i7j G;
    public final ArrayList A;
    public final String B;
    public final int q;
    public final ArrayList t;
    public final Account u;
    public final boolean v;
    public final boolean w;
    public final boolean x;
    public final String y;
    public final String z;

    static {
        Scope scope = new Scope(1, "profile");
        new Scope(1, "email");
        Scope scope2 = new Scope(1, "openid");
        D = scope2;
        Scope scope3 = new Scope(1, "https://www.googleapis.com/auth/games_lite");
        E = scope3;
        F = new Scope(1, "https://www.googleapis.com/auth/games");
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        hashSet.add(scope2);
        hashSet.add(scope);
        if (hashSet.contains(F)) {
            Scope scope4 = E;
            if (hashSet.contains(scope4)) {
                hashSet.remove(scope4);
            }
        }
        C = new GoogleSignInOptions(3, new ArrayList(hashSet), null, false, false, false, null, null, map, null);
        HashSet hashSet2 = new HashSet();
        HashMap map2 = new HashMap();
        hashSet2.add(scope3);
        hashSet2.addAll(Arrays.asList(new Scope[0]));
        if (hashSet2.contains(F)) {
            Scope scope5 = E;
            if (hashSet2.contains(scope5)) {
                hashSet2.remove(scope5);
            }
        }
        new GoogleSignInOptions(3, new ArrayList(hashSet2), null, false, false, false, null, null, map2, null);
        CREATOR = new ekk((byte) 28);
        G = new i7j((byte) 13);
    }

    public GoogleSignInOptions(int i, ArrayList arrayList, Account account, boolean z, boolean z2, boolean z3, String str, String str2, HashMap map, String str3) {
        this.q = i;
        this.t = arrayList;
        this.u = account;
        this.v = z;
        this.w = z2;
        this.x = z3;
        this.y = str;
        this.z = str2;
        this.A = new ArrayList(map.values());
        this.B = str3;
    }

    public static GoogleSignInOptions d(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("scopes");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            hashSet.add(new Scope(1, jSONArray.getString(i)));
        }
        String strOptString = jSONObject.has("accountName") ? jSONObject.optString("accountName") : null;
        return new GoogleSignInOptions(3, new ArrayList(hashSet), !TextUtils.isEmpty(strOptString) ? new Account(strOptString, "com.google") : null, jSONObject.getBoolean("idTokenRequested"), jSONObject.getBoolean("serverAuthRequested"), jSONObject.getBoolean("forceCodeForRefreshToken"), jSONObject.has("serverClientId") ? jSONObject.optString("serverClientId") : null, jSONObject.has("hostedDomain") ? jSONObject.optString("hostedDomain") : null, new HashMap(), null);
    }

    public static HashMap e(ArrayList arrayList) {
        HashMap map = new HashMap();
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                v46 v46Var = (v46) obj;
                map.put(Integer.valueOf(v46Var.t), v46Var);
            }
        }
        return map;
    }

    public final boolean equals(Object obj) {
        String str = this.y;
        ArrayList arrayList = this.t;
        if (obj == null) {
            return false;
        }
        try {
            GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
            ArrayList arrayList2 = googleSignInOptions.t;
            String str2 = googleSignInOptions.y;
            Account account = googleSignInOptions.u;
            if (!this.A.isEmpty() || !googleSignInOptions.A.isEmpty() || arrayList.size() != new ArrayList(arrayList2).size() || !arrayList.containsAll(new ArrayList(arrayList2))) {
                return false;
            }
            Account account2 = this.u;
            if (account2 == null) {
                if (account != null) {
                    return false;
                }
            } else if (!account2.equals(account)) {
                return false;
            }
            if (TextUtils.isEmpty(str)) {
                if (!TextUtils.isEmpty(str2)) {
                    return false;
                }
            } else if (!str.equals(str2)) {
                return false;
            }
            return this.x == googleSignInOptions.x && this.v == googleSignInOptions.v && this.w == googleSignInOptions.w && TextUtils.equals(this.B, googleSignInOptions.B);
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public final int hashCode() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.t;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(((Scope) arrayList2.get(i)).t);
        }
        Collections.sort(arrayList);
        int iHashCode = (arrayList.hashCode() + (1 * 31)) * 31;
        Account account = this.u;
        int iHashCode2 = (iHashCode + (account == null ? 0 : account.hashCode())) * 31;
        String str = this.y;
        int iHashCode3 = (((((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + (this.x ? 1 : 0)) * 31) + (this.v ? 1 : 0)) * 31) + (this.w ? 1 : 0)) * 31;
        String str2 = this.B;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.q0(parcel, 1, 4);
        parcel.writeInt(this.q);
        bn1.n0(parcel, 2, new ArrayList(this.t));
        bn1.j0(parcel, 3, this.u, i);
        bn1.q0(parcel, 4, 4);
        parcel.writeInt(this.v ? 1 : 0);
        bn1.q0(parcel, 5, 4);
        parcel.writeInt(this.w ? 1 : 0);
        bn1.q0(parcel, 6, 4);
        parcel.writeInt(this.x ? 1 : 0);
        bn1.k0(parcel, 7, this.y);
        bn1.k0(parcel, 8, this.z);
        bn1.n0(parcel, 9, this.A);
        bn1.k0(parcel, 10, this.B);
        bn1.s0(parcel, iR0);
    }
}
