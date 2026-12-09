package defpackage;

import android.accounts.Account;
import android.content.Intent;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ekk implements Parcelable.Creator {
    public static final ekk b = new ekk(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ ekk(byte b2) {
        this.a = b2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        boolean z = false;
        int iG0 = 0;
        int iG1 = 0;
        ArrayList arrayListF = null;
        ArrayList arrayListH = null;
        LinkedHashMap linkedHashMap = null;
        switch (this.a) {
            case 0:
                int iDataPosition = parcel.dataPosition();
                if (parcel.readInt() == -204102970) {
                    return atk.a(parcel);
                }
                parcel.setDataPosition(iDataPosition - 4);
                return j60.v;
            case 1:
                parcel.getClass();
                return new kg(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
            case 2:
                q80 q80Var = new q80(parcel);
                q80Var.q = parcel.readByte() != 0;
                return q80Var;
            case 3:
                return new jv0(parcel);
            case 4:
                return new kv0(parcel);
            case 5:
                return new hd3(parcel);
            case 6:
                parcel.getClass();
                ds4 ds4VarCreateFromParcel = ds4.CREATOR.createFromParcel(parcel);
                int i = parcel.readInt();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashMap2.put(parcel.readString(), parcel.readSerializable());
                }
                int i3 = parcel.readInt();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    linkedHashMap3.put(parcel.readString(), parcel.readSerializable());
                }
                Date date = (Date) parcel.readSerializable();
                int i5 = parcel.readInt();
                Date date2 = (Date) parcel.readSerializable();
                String string = parcel.readString();
                Uri uri = (Uri) parcel.readParcelable(pl3.class.getClassLoader());
                Date date3 = (Date) parcel.readSerializable();
                JSONObject jSONObject = new JSONObject(parcel.readString());
                cm3 cm3VarValueOf = cm3.valueOf(parcel.readString());
                boolean z2 = parcel.readInt() != 0;
                int i6 = parcel.readInt();
                LinkedHashSet linkedHashSet = new LinkedHashSet(i6);
                for (int i7 = 0; i7 != i6; i7++) {
                    linkedHashSet.add(parcel.readString());
                }
                return new pl3(ds4VarCreateFromParcel, linkedHashMap2, linkedHashMap3, date, i5, date2, string, uri, date3, jSONObject, cm3VarValueOf, z2, linkedHashSet);
            case 7:
                parcel.getClass();
                parcel.readInt();
                return new tx3();
            case 8:
                parcel.getClass();
                String string2 = parcel.readString();
                if (parcel.readInt() != 0) {
                    z = true;
                }
                return new yr4(string2, z, parcel.readInt() != 0 ? true : z, jcb.valueOf(parcel.readString()), (Date) parcel.readSerializable(), (Date) parcel.readSerializable(), (Date) parcel.readSerializable(), kag.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readInt() != 0, (Date) parcel.readSerializable(), (Date) parcel.readSerializable(), y0b.valueOf(parcel.readString()), new JSONObject(parcel.readString()), yxi.valueOf(parcel.readString()));
            case 9:
                parcel.getClass();
                int i8 = parcel.readInt();
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(i8);
                for (int i9 = 0; i9 != i8; i9++) {
                    linkedHashMap4.put(parcel.readString(), yr4.CREATOR.createFromParcel(parcel));
                }
                return new ds4(linkedHashMap4, yxi.valueOf(parcel.readString()));
            case 10:
                tq5 tq5Var = new tq5();
                tq5Var.q = parcel.readString();
                tq5Var.t = parcel.readInt();
                return tq5Var;
            case 11:
                xq5 xq5Var = new xq5();
                xq5Var.w = null;
                xq5Var.x = new ArrayList();
                xq5Var.y = new ArrayList();
                xq5Var.q = parcel.createStringArrayList();
                xq5Var.t = parcel.createStringArrayList();
                xq5Var.u = (jv0[]) parcel.createTypedArray(jv0.CREATOR);
                xq5Var.v = parcel.readInt();
                xq5Var.w = parcel.readString();
                xq5Var.x = parcel.createStringArrayList();
                xq5Var.y = parcel.createTypedArrayList(kv0.CREATOR);
                xq5Var.z = parcel.createTypedArrayList(tq5.CREATOR);
                return xq5Var;
            case 12:
                return new br5(parcel);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                parcel.getClass();
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                parcelable.getClass();
                return new q57((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 14:
                b9a b9aVar = new b9a(parcel);
                b9aVar.q = parcel.readInt();
                return b9aVar;
            case 15:
                return new ParcelImpl(parcel);
            case 16:
                return new a4b(parcel.readDouble());
            case 17:
                parcel.getClass();
                return new xbb(parcel.readInt(), wbb.valueOf(parcel.readString()), parcel.readString());
            case 18:
                parcel.getClass();
                return new hqb(parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? gqb.CREATOR.createFromParcel(parcel) : null, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 19:
                parcel.getClass();
                return new gqb(parcel.readInt(), parcel.readString());
            case 20:
                parcel.getClass();
                return new sqb(parcel.readLong(), parcel.readString(), parcel.readString());
            case 21:
                parcel.getClass();
                return new uqb(xbb.CREATOR.createFromParcel(parcel), d1d.valueOf(parcel.readString()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, sqb.CREATOR.createFromParcel(parcel));
            case 22:
                parcel.getClass();
                return new rag(parcel.readString());
            case 23:
                parcel.getClass();
                String string3 = parcel.readString();
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                ntb ntbVarValueOf = ntb.valueOf(parcel.readString());
                long j = parcel.readLong();
                String string4 = parcel.readString();
                hjc hjcVarValueOf = hjc.valueOf(parcel.readString());
                Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
                String string5 = parcel.readString();
                JSONObject jSONObject2 = new JSONObject(parcel.readString());
                hqb hqbVarCreateFromParcel = parcel.readInt() == 0 ? null : hqb.CREATOR.createFromParcel(parcel);
                String string6 = parcel.readString();
                ijc ijcVarValueOf = ijc.valueOf(parcel.readString());
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                if (parcel.readInt() != 0) {
                    int i10 = parcel.readInt();
                    linkedHashMap = new LinkedHashMap(i10);
                    for (int i11 = 0; i11 != i10; i11++) {
                        linkedHashMap.put(parcel.readString(), parcel.readString());
                    }
                }
                return new wag(string3, arrayListCreateStringArrayList, ntbVarValueOf, j, string4, hjcVarValueOf, boolValueOf, string5, jSONObject2, hqbVarCreateFromParcel, string6, ijcVarValueOf, string7, string8, linkedHashMap, (l9d) parcel.readParcelable(wag.class.getClassLoader()));
            case 24:
                parcel.getClass();
                return new lfi(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), (Date) parcel.readSerializable(), parcel.readString(), kag.valueOf(parcel.readString()), parcel.readString(), parcel.readInt() != 0, (Date) parcel.readSerializable(), parcel.readInt() != 0 ? sqb.CREATOR.createFromParcel(parcel) : null);
            case 25:
                int iV0 = s06.v0(parcel);
                Bundle bundleU = null;
                int iG2 = 0;
                while (parcel.dataPosition() < iV0) {
                    int i12 = parcel.readInt();
                    char c = (char) i12;
                    if (c == 1) {
                        iG1 = s06.g0(parcel, i12);
                    } else if (c == 2) {
                        iG2 = s06.g0(parcel, i12);
                    } else if (c != 3) {
                        s06.q0(parcel, i12);
                    } else {
                        bundleU = s06.u(parcel, i12);
                    }
                }
                s06.M(parcel, iV0);
                return new v46(iG1, iG2, bundleU);
            case 26:
                int iV1 = s06.v0(parcel);
                Intent intent = null;
                int iG3 = 0;
                while (parcel.dataPosition() < iV1) {
                    int i13 = parcel.readInt();
                    char c2 = (char) i13;
                    if (c2 == 1) {
                        iG0 = s06.g0(parcel, i13);
                    } else if (c2 == 2) {
                        iG3 = s06.g0(parcel, i13);
                    } else if (c2 != 3) {
                        s06.q0(parcel, i13);
                    } else {
                        intent = (Intent) s06.C(parcel, i13, Intent.CREATOR);
                    }
                }
                s06.M(parcel, iV1);
                return new shk(iG0, iG3, intent);
            case 27:
                int iV2 = s06.v0(parcel);
                long jH0 = 0;
                int iG4 = 0;
                String strE = null;
                String strE2 = null;
                String strE3 = null;
                String strE4 = null;
                Uri uri2 = null;
                String strE5 = null;
                String strE6 = null;
                ArrayList arrayListH2 = null;
                String strE7 = null;
                String strE8 = null;
                while (parcel.dataPosition() < iV2) {
                    int i14 = parcel.readInt();
                    switch ((char) i14) {
                        case 1:
                            iG4 = s06.g0(parcel, i14);
                            break;
                        case 2:
                            strE = s06.E(parcel, i14);
                            break;
                        case 3:
                            strE2 = s06.E(parcel, i14);
                            break;
                        case 4:
                            strE3 = s06.E(parcel, i14);
                            break;
                        case 5:
                            strE4 = s06.E(parcel, i14);
                            break;
                        case 6:
                            uri2 = (Uri) s06.C(parcel, i14, Uri.CREATOR);
                            break;
                        case 7:
                            strE5 = s06.E(parcel, i14);
                            break;
                        case '\b':
                            jH0 = s06.h0(parcel, i14);
                            break;
                        case '\t':
                            strE6 = s06.E(parcel, i14);
                            break;
                        case '\n':
                            arrayListH2 = s06.H(parcel, i14, Scope.CREATOR);
                            break;
                        case 11:
                            strE7 = s06.E(parcel, i14);
                            break;
                        case '\f':
                            strE8 = s06.E(parcel, i14);
                            break;
                        default:
                            s06.q0(parcel, i14);
                            break;
                    }
                }
                s06.M(parcel, iV2);
                return new GoogleSignInAccount(iG4, strE, strE2, strE3, strE4, uri2, strE5, jH0, strE6, arrayListH2, strE7, strE8);
            case 28:
                int iV3 = s06.v0(parcel);
                int iG5 = 0;
                boolean zE0 = false;
                boolean zE1 = false;
                boolean zE2 = false;
                ArrayList arrayListH3 = null;
                Account account = null;
                String strE9 = null;
                String strE10 = null;
                String strE11 = null;
                while (parcel.dataPosition() < iV3) {
                    int i15 = parcel.readInt();
                    switch ((char) i15) {
                        case 1:
                            iG5 = s06.g0(parcel, i15);
                            break;
                        case 2:
                            arrayListH3 = s06.H(parcel, i15, Scope.CREATOR);
                            break;
                        case 3:
                            account = (Account) s06.C(parcel, i15, Account.CREATOR);
                            break;
                        case 4:
                            zE0 = s06.e0(parcel, i15);
                            break;
                        case 5:
                            zE1 = s06.e0(parcel, i15);
                            break;
                        case 6:
                            zE2 = s06.e0(parcel, i15);
                            break;
                        case 7:
                            strE9 = s06.E(parcel, i15);
                            break;
                        case '\b':
                            strE10 = s06.E(parcel, i15);
                            break;
                        case '\t':
                            arrayListH = s06.H(parcel, i15, v46.CREATOR);
                            break;
                        case '\n':
                            strE11 = s06.E(parcel, i15);
                            break;
                        default:
                            s06.q0(parcel, i15);
                            break;
                    }
                }
                s06.M(parcel, iV3);
                return new GoogleSignInOptions(iG5, arrayListH3, account, zE0, zE1, zE2, strE9, strE10, GoogleSignInOptions.e(arrayListH), strE11);
            default:
                int iV4 = s06.v0(parcel);
                String strE12 = null;
                while (parcel.dataPosition() < iV4) {
                    int i16 = parcel.readInt();
                    char c3 = (char) i16;
                    if (c3 == 1) {
                        arrayListF = s06.F(parcel, i16);
                    } else if (c3 != 2) {
                        s06.q0(parcel, i16);
                    } else {
                        strE12 = s06.E(parcel, i16);
                    }
                }
                s06.M(parcel, iV4);
                return new rik(strE12, arrayListF);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new j60[i];
            case 1:
                return new kg[i];
            case 2:
                return new q80[i];
            case 3:
                return new jv0[i];
            case 4:
                return new kv0[i];
            case 5:
                return new hd3[i];
            case 6:
                return new pl3[i];
            case 7:
                return new tx3[i];
            case 8:
                return new yr4[i];
            case 9:
                return new ds4[i];
            case 10:
                return new tq5[i];
            case 11:
                return new xq5[i];
            case 12:
                return new br5[i];
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new q57[i];
            case 14:
                return new b9a[i];
            case 15:
                return new ParcelImpl[i];
            case 16:
                return new a4b[i];
            case 17:
                return new xbb[i];
            case 18:
                return new hqb[i];
            case 19:
                return new gqb[i];
            case 20:
                return new sqb[i];
            case 21:
                return new uqb[i];
            case 22:
                return new rag[i];
            case 23:
                return new wag[i];
            case 24:
                return new lfi[i];
            case 25:
                return new v46[i];
            case 26:
                return new shk[i];
            case 27:
                return new GoogleSignInAccount[i];
            case 28:
                return new GoogleSignInOptions[i];
            default:
                return new rik[i];
        }
    }
}
