package defpackage;

import android.accounts.Account;
import android.app.PendingIntent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class wik implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ wik(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iG0 = 0;
        int iG1 = 0;
        boolean zE0 = false;
        int iG2 = 0;
        boolean zE1 = false;
        boolean zE2 = false;
        int iG3 = 0;
        int iG4 = 0;
        x43 x43Var = null;
        ArrayList arrayListH = null;
        ArrayList arrayListH2 = null;
        String strE = null;
        byte[] bArrV = null;
        byte[] bArrV2 = null;
        Bundle bundleU = null;
        ArrayList arrayListF = null;
        Bundle bundleU2 = null;
        byte[] bArrV3 = null;
        String strE2 = null;
        GoogleSignInAccount googleSignInAccount = null;
        Account account = null;
        switch (this.a) {
            case 0:
                int iV0 = s06.v0(parcel);
                djk djkVar = null;
                while (parcel.dataPosition() < iV0) {
                    int i = parcel.readInt();
                    char c = (char) i;
                    if (c == 1) {
                        iG0 = s06.g0(parcel, i);
                    } else if (c == 2) {
                        x43Var = (x43) s06.C(parcel, i, x43.CREATOR);
                    } else if (c != 3) {
                        s06.q0(parcel, i);
                    } else {
                        djkVar = (djk) s06.C(parcel, i, djk.CREATOR);
                    }
                }
                s06.M(parcel, iV0);
                return new vik(iG0, x43Var, djkVar);
            case 1:
                int iV1 = s06.v0(parcel);
                int iG5 = 0;
                GoogleSignInAccount googleSignInAccount2 = null;
                while (parcel.dataPosition() < iV1) {
                    int i2 = parcel.readInt();
                    char c2 = (char) i2;
                    if (c2 == 1) {
                        iG4 = s06.g0(parcel, i2);
                    } else if (c2 == 2) {
                        account = (Account) s06.C(parcel, i2, Account.CREATOR);
                    } else if (c2 == 3) {
                        iG5 = s06.g0(parcel, i2);
                    } else if (c2 != 4) {
                        s06.q0(parcel, i2);
                    } else {
                        googleSignInAccount2 = (GoogleSignInAccount) s06.C(parcel, i2, GoogleSignInAccount.CREATOR);
                    }
                }
                s06.M(parcel, iV1);
                return new bjk(iG4, account, iG5, googleSignInAccount2);
            case 2:
                int iV2 = s06.v0(parcel);
                int iG6 = 0;
                boolean zE3 = false;
                boolean zE4 = false;
                IBinder iBinderF0 = null;
                x43 x43Var2 = null;
                while (parcel.dataPosition() < iV2) {
                    int i3 = parcel.readInt();
                    char c3 = (char) i3;
                    if (c3 == 1) {
                        iG6 = s06.g0(parcel, i3);
                    } else if (c3 == 2) {
                        iBinderF0 = s06.f0(parcel, i3);
                    } else if (c3 == 3) {
                        x43Var2 = (x43) s06.C(parcel, i3, x43.CREATOR);
                    } else if (c3 == 4) {
                        zE3 = s06.e0(parcel, i3);
                    } else if (c3 != 5) {
                        s06.q0(parcel, i3);
                    } else {
                        zE4 = s06.e0(parcel, i3);
                    }
                }
                s06.M(parcel, iV2);
                return new djk(iG6, iBinderF0, x43Var2, zE3, zE4);
            case 3:
                int iV3 = s06.v0(parcel);
                boolean zE5 = false;
                boolean zE6 = false;
                boolean zE7 = false;
                boolean zE8 = false;
                int iG7 = 0;
                ArrayList arrayListH3 = null;
                String strE3 = null;
                Account account2 = null;
                String strE4 = null;
                String strE5 = null;
                Bundle bundleU3 = null;
                while (parcel.dataPosition() < iV3) {
                    int i4 = parcel.readInt();
                    switch ((char) i4) {
                        case 1:
                            arrayListH3 = s06.H(parcel, i4, Scope.CREATOR);
                            break;
                        case 2:
                            strE3 = s06.E(parcel, i4);
                            break;
                        case 3:
                            zE5 = s06.e0(parcel, i4);
                            break;
                        case 4:
                            zE6 = s06.e0(parcel, i4);
                            break;
                        case 5:
                            account2 = (Account) s06.C(parcel, i4, Account.CREATOR);
                            break;
                        case 6:
                            strE4 = s06.E(parcel, i4);
                            break;
                        case 7:
                            strE5 = s06.E(parcel, i4);
                            break;
                        case '\b':
                            zE7 = s06.e0(parcel, i4);
                            break;
                        case '\t':
                            bundleU3 = s06.u(parcel, i4);
                            break;
                        case '\n':
                            zE8 = s06.e0(parcel, i4);
                            break;
                        case 11:
                            iG7 = s06.g0(parcel, i4);
                            break;
                        default:
                            s06.q0(parcel, i4);
                            break;
                    }
                }
                s06.M(parcel, iV3);
                return new AuthorizationRequest(arrayListH3, strE3, zE5, zE6, account2, strE4, strE5, zE7, bundleU3, zE8, iG7);
            case 4:
                int iV4 = s06.v0(parcel);
                String strE6 = null;
                String strE7 = null;
                String strE8 = null;
                ArrayList arrayListF2 = null;
                GoogleSignInAccount googleSignInAccount3 = null;
                PendingIntent pendingIntent = null;
                Bundle bundleU4 = null;
                while (parcel.dataPosition() < iV4) {
                    int i5 = parcel.readInt();
                    switch ((char) i5) {
                        case 1:
                            strE6 = s06.E(parcel, i5);
                            break;
                        case 2:
                            strE7 = s06.E(parcel, i5);
                            break;
                        case 3:
                            strE8 = s06.E(parcel, i5);
                            break;
                        case 4:
                            arrayListF2 = s06.F(parcel, i5);
                            break;
                        case 5:
                            googleSignInAccount3 = (GoogleSignInAccount) s06.C(parcel, i5, GoogleSignInAccount.CREATOR);
                            break;
                        case 6:
                            pendingIntent = (PendingIntent) s06.C(parcel, i5, PendingIntent.CREATOR);
                            break;
                        case 7:
                            bundleU4 = s06.u(parcel, i5);
                            break;
                        default:
                            s06.q0(parcel, i5);
                            break;
                    }
                }
                s06.M(parcel, iV4);
                return new dm0(strE6, strE7, strE8, arrayListF2, googleSignInAccount3, pendingIntent, bundleU4);
            case 5:
                int iV5 = s06.v0(parcel);
                String strE9 = "";
                String strE10 = "";
                while (parcel.dataPosition() < iV5) {
                    int i6 = parcel.readInt();
                    char c4 = (char) i6;
                    if (c4 == 4) {
                        strE9 = s06.E(parcel, i6);
                    } else if (c4 == 7) {
                        googleSignInAccount = (GoogleSignInAccount) s06.C(parcel, i6, GoogleSignInAccount.CREATOR);
                    } else if (c4 != '\b') {
                        s06.q0(parcel, i6);
                    } else {
                        strE10 = s06.E(parcel, i6);
                    }
                }
                s06.M(parcel, iV5);
                return new SignInAccount(strE9, googleSignInAccount, strE10);
            case 6:
                int iV6 = s06.v0(parcel);
                GoogleSignInOptions googleSignInOptions = null;
                while (parcel.dataPosition() < iV6) {
                    int i7 = parcel.readInt();
                    char c5 = (char) i7;
                    if (c5 == 2) {
                        strE2 = s06.E(parcel, i7);
                    } else if (c5 != 5) {
                        s06.q0(parcel, i7);
                    } else {
                        googleSignInOptions = (GoogleSignInOptions) s06.C(parcel, i7, GoogleSignInOptions.CREATOR);
                    }
                }
                s06.M(parcel, iV6);
                return new SignInConfiguration(strE2, googleSignInOptions);
            case 7:
                int iV7 = s06.v0(parcel);
                String strE11 = null;
                while (parcel.dataPosition() < iV7) {
                    int i8 = parcel.readInt();
                    char c6 = (char) i8;
                    if (c6 == 1) {
                        bArrV3 = s06.v(parcel, i8);
                    } else if (c6 != 2) {
                        s06.q0(parcel, i8);
                    } else {
                        strE11 = s06.E(parcel, i8);
                    }
                }
                s06.M(parcel, iV7);
                return new tcd(strE11, bArrV3);
            case 8:
                int iV8 = s06.v0(parcel);
                long jH0 = 0;
                long jH1 = 0;
                int iG8 = 0;
                while (parcel.dataPosition() < iV8) {
                    int i9 = parcel.readInt();
                    char c7 = (char) i9;
                    if (c7 == 1) {
                        jH0 = s06.h0(parcel, i9);
                    } else if (c7 == 2) {
                        iG8 = s06.g0(parcel, i9);
                    } else if (c7 != 3) {
                        s06.q0(parcel, i9);
                    } else {
                        jH1 = s06.h0(parcel, i9);
                    }
                }
                s06.M(parcel, iV8);
                return new vnk(iG8, jH0, jH1);
            case 9:
                int iV9 = s06.v0(parcel);
                long jH2 = 0;
                long jH3 = 0;
                long jH4 = 0;
                boolean zE9 = false;
                String strE12 = null;
                String strE13 = null;
                acl aclVar = null;
                String strE14 = null;
                itk itkVar = null;
                itk itkVar2 = null;
                itk itkVar3 = null;
                while (parcel.dataPosition() < iV9) {
                    int i10 = parcel.readInt();
                    switch ((char) i10) {
                        case 2:
                            strE12 = s06.E(parcel, i10);
                            break;
                        case 3:
                            strE13 = s06.E(parcel, i10);
                            break;
                        case 4:
                            aclVar = (acl) s06.C(parcel, i10, acl.CREATOR);
                            break;
                        case 5:
                            jH2 = s06.h0(parcel, i10);
                            break;
                        case 6:
                            zE9 = s06.e0(parcel, i10);
                            break;
                        case 7:
                            strE14 = s06.E(parcel, i10);
                            break;
                        case '\b':
                            itkVar = (itk) s06.C(parcel, i10, itk.CREATOR);
                            break;
                        case '\t':
                            jH3 = s06.h0(parcel, i10);
                            break;
                        case '\n':
                            itkVar2 = (itk) s06.C(parcel, i10, itk.CREATOR);
                            break;
                        case 11:
                            jH4 = s06.h0(parcel, i10);
                            break;
                        case '\f':
                            itkVar3 = (itk) s06.C(parcel, i10, itk.CREATOR);
                            break;
                        default:
                            s06.q0(parcel, i10);
                            break;
                    }
                }
                s06.M(parcel, iV9);
                return new dpk(strE12, strE13, aclVar, jH2, zE9, strE14, itkVar, jH3, itkVar2, jH4, itkVar3);
            case 10:
                int iV10 = s06.v0(parcel);
                while (parcel.dataPosition() < iV10) {
                    int i11 = parcel.readInt();
                    if (((char) i11) != 1) {
                        s06.q0(parcel, i11);
                    } else {
                        bundleU2 = s06.u(parcel, i11);
                    }
                }
                s06.M(parcel, iV10);
                return new ask(bundleU2);
            case 11:
                int iV11 = s06.v0(parcel);
                long jH5 = 0;
                int iG9 = 0;
                String strE15 = null;
                String strE16 = null;
                while (parcel.dataPosition() < iV11) {
                    int i12 = parcel.readInt();
                    char c8 = (char) i12;
                    if (c8 == 2) {
                        strE15 = s06.E(parcel, i12);
                    } else if (c8 == 3) {
                        strE16 = s06.E(parcel, i12);
                    } else if (c8 == 4) {
                        iG9 = s06.g0(parcel, i12);
                    } else if (c8 != 5) {
                        s06.q0(parcel, i12);
                    } else {
                        jH5 = s06.h0(parcel, i12);
                    }
                }
                s06.M(parcel, iV11);
                return new msk(iG9, jH5, strE15, strE16);
            case 12:
                return new bkk((PendingIntent) parcel.readParcelable(xdd.class.getClassLoader()), parcel.readInt() != 0);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                int iV12 = s06.v0(parcel);
                boolean zE10 = true;
                int iG10 = 0;
                int iG11 = 0;
                while (parcel.dataPosition() < iV12) {
                    int i13 = parcel.readInt();
                    char c9 = (char) i13;
                    if (c9 == 1) {
                        iG3 = s06.g0(parcel, i13);
                    } else if (c9 == 2) {
                        iG10 = s06.g0(parcel, i13);
                    } else if (c9 == 3) {
                        iG11 = s06.g0(parcel, i13);
                    } else if (c9 != 4) {
                        s06.q0(parcel, i13);
                    } else {
                        zE10 = s06.e0(parcel, i13);
                    }
                }
                s06.M(parcel, iV12);
                return new aw2(iG3, iG10, iG11, zE10);
            case 14:
                int iV13 = s06.v0(parcel);
                while (parcel.dataPosition() < iV13) {
                    int i14 = parcel.readInt();
                    char c10 = (char) i14;
                    if (c10 == 1) {
                        arrayListF = s06.F(parcel, i14);
                    } else if (c10 != 2) {
                        s06.q0(parcel, i14);
                    } else {
                        zE2 = s06.e0(parcel, i14);
                    }
                }
                s06.M(parcel, iV13);
                return new scd(arrayListF, zE2);
            case 15:
                int iV14 = s06.v0(parcel);
                ArrayList arrayListH4 = null;
                while (parcel.dataPosition() < iV14) {
                    int i15 = parcel.readInt();
                    char c11 = (char) i15;
                    if (c11 == 1) {
                        bundleU = s06.u(parcel, i15);
                    } else if (c11 != 2) {
                        s06.q0(parcel, i15);
                    } else {
                        arrayListH4 = s06.H(parcel, i15, tcd.CREATOR);
                    }
                }
                s06.M(parcel, iV14);
                return new ucd(bundleU, arrayListH4);
            case 16:
                int iV15 = s06.v0(parcel);
                String strE17 = "com.google.android.gms.auth.blockstore.DEFAULT_BYTES_DATA_KEY";
                while (parcel.dataPosition() < iV15) {
                    int i16 = parcel.readInt();
                    char c12 = (char) i16;
                    if (c12 == 1) {
                        bArrV2 = s06.v(parcel, i16);
                    } else if (c12 == 2) {
                        zE1 = s06.e0(parcel, i16);
                    } else if (c12 != 3) {
                        s06.q0(parcel, i16);
                    } else {
                        strE17 = s06.E(parcel, i16);
                    }
                }
                s06.M(parcel, iV15);
                return new lag(bArrV2, zE1, strE17);
            case 17:
                int iV16 = s06.v0(parcel);
                boolean zE11 = false;
                boolean zE12 = false;
                int iG12 = 0;
                fhd fhdVar = null;
                int[] iArrB = null;
                int[] iArrB2 = null;
                while (parcel.dataPosition() < iV16) {
                    int i17 = parcel.readInt();
                    switch ((char) i17) {
                        case 1:
                            fhdVar = (fhd) s06.C(parcel, i17, fhd.CREATOR);
                            break;
                        case 2:
                            zE11 = s06.e0(parcel, i17);
                            break;
                        case 3:
                            zE12 = s06.e0(parcel, i17);
                            break;
                        case 4:
                            iArrB = s06.B(parcel, i17);
                            break;
                        case 5:
                            iG12 = s06.g0(parcel, i17);
                            break;
                        case 6:
                            iArrB2 = s06.B(parcel, i17);
                            break;
                        default:
                            s06.q0(parcel, i17);
                            break;
                    }
                }
                s06.M(parcel, iV16);
                return new c53(fhdVar, zE11, zE12, iArrB, iG12, iArrB2);
            case 18:
                int iV17 = s06.v0(parcel);
                g9l[] g9lVarArr = null;
                String[] strArr = null;
                while (parcel.dataPosition() < iV17) {
                    int i18 = parcel.readInt();
                    char c13 = (char) i18;
                    if (c13 == 2) {
                        iG2 = s06.g0(parcel, i18);
                    } else if (c13 == 3) {
                        g9lVarArr = (g9l[]) s06.G(parcel, i18, g9l.CREATOR);
                    } else if (c13 != 4) {
                        s06.q0(parcel, i18);
                    } else {
                        int iI0 = s06.i0(parcel, i18);
                        int iDataPosition = parcel.dataPosition();
                        if (iI0 == 0) {
                            strArr = null;
                        } else {
                            String[] strArrCreateStringArray = parcel.createStringArray();
                            parcel.setDataPosition(iDataPosition + iI0);
                            strArr = strArrCreateStringArray;
                        }
                    }
                }
                s06.M(parcel, iV17);
                return new t8l(iG2, g9lVarArr, strArr);
            case 19:
                int iV18 = s06.v0(parcel);
                long jH6 = 0;
                boolean zE13 = false;
                String strE18 = null;
                String strE19 = null;
                t8l[] t8lVarArr = null;
                byte[] bArrV4 = null;
                while (parcel.dataPosition() < iV18) {
                    int i19 = parcel.readInt();
                    switch ((char) i19) {
                        case 2:
                            strE18 = s06.E(parcel, i19);
                            break;
                        case 3:
                            strE19 = s06.E(parcel, i19);
                            break;
                        case 4:
                            t8lVarArr = (t8l[]) s06.G(parcel, i19, t8l.CREATOR);
                            break;
                        case 5:
                            zE13 = s06.e0(parcel, i19);
                            break;
                        case 6:
                            bArrV4 = s06.v(parcel, i19);
                            break;
                        case 7:
                            jH6 = s06.h0(parcel, i19);
                            break;
                        default:
                            s06.q0(parcel, i19);
                            break;
                    }
                }
                s06.M(parcel, iV18);
                return new w8l(strE18, strE19, t8lVarArr, zE13, bArrV4, jH6);
            case 20:
                int iV19 = s06.v0(parcel);
                while (parcel.dataPosition() < iV19) {
                    int i20 = parcel.readInt();
                    if (((char) i20) != 2) {
                        s06.q0(parcel, i20);
                    } else {
                        bArrV = s06.v(parcel, i20);
                    }
                }
                s06.M(parcel, iV19);
                return new b9l(bArrV);
            case 21:
                int iV20 = s06.v0(parcel);
                String strE20 = null;
                byte[] bArrV5 = null;
                byte[][] bArrW = null;
                byte[][] bArrW2 = null;
                byte[][] bArrW3 = null;
                byte[][] bArrW4 = null;
                int[] iArrB3 = null;
                byte[][] bArrW5 = null;
                int[] iArrB4 = null;
                byte[][] bArrW6 = null;
                while (parcel.dataPosition() < iV20) {
                    int i21 = parcel.readInt();
                    switch ((char) i21) {
                        case 2:
                            strE20 = s06.E(parcel, i21);
                            break;
                        case 3:
                            bArrV5 = s06.v(parcel, i21);
                            break;
                        case 4:
                            bArrW = s06.w(parcel, i21);
                            break;
                        case 5:
                            bArrW2 = s06.w(parcel, i21);
                            break;
                        case 6:
                            bArrW3 = s06.w(parcel, i21);
                            break;
                        case 7:
                            bArrW4 = s06.w(parcel, i21);
                            break;
                        case '\b':
                            iArrB3 = s06.B(parcel, i21);
                            break;
                        case '\t':
                            bArrW5 = s06.w(parcel, i21);
                            break;
                        case '\n':
                            iArrB4 = s06.B(parcel, i21);
                            break;
                        case 11:
                            bArrW6 = s06.w(parcel, i21);
                            break;
                        default:
                            s06.q0(parcel, i21);
                            break;
                    }
                }
                s06.M(parcel, iV20);
                return new e9l(strE20, bArrV5, bArrW, bArrW2, bArrW3, bArrW4, iArrB3, bArrW5, iArrB4, bArrW6);
            case 22:
                int iV21 = s06.v0(parcel);
                long jH7 = 0;
                double d = 0.0d;
                boolean zE14 = false;
                int iG13 = 0;
                int iG14 = 0;
                int iG15 = 0;
                String strE21 = null;
                String strE22 = null;
                byte[] bArrV6 = null;
                while (parcel.dataPosition() < iV21) {
                    int i22 = parcel.readInt();
                    switch ((char) i22) {
                        case 2:
                            strE21 = s06.E(parcel, i22);
                            break;
                        case 3:
                            jH7 = s06.h0(parcel, i22);
                            break;
                        case 4:
                            zE14 = s06.e0(parcel, i22);
                            break;
                        case 5:
                            s06.y0(parcel, i22, 8);
                            d = parcel.readDouble();
                            break;
                        case 6:
                            strE22 = s06.E(parcel, i22);
                            break;
                        case 7:
                            bArrV6 = s06.v(parcel, i22);
                            break;
                        case '\b':
                            iG13 = s06.g0(parcel, i22);
                            break;
                        case '\t':
                            iG14 = s06.g0(parcel, i22);
                            break;
                        case '\n':
                            iG15 = s06.g0(parcel, i22);
                            break;
                        default:
                            s06.q0(parcel, i22);
                            break;
                    }
                }
                s06.M(parcel, iV21);
                return new g9l(strE21, jH7, zE14, d, strE22, bArrV6, iG13, iG14, iG15);
            case 23:
                int iV22 = s06.v0(parcel);
                String strE23 = null;
                g9l g9lVar = null;
                while (parcel.dataPosition() < iV22) {
                    int i23 = parcel.readInt();
                    char c14 = (char) i23;
                    if (c14 == 2) {
                        strE = s06.E(parcel, i23);
                    } else if (c14 == 3) {
                        strE23 = s06.E(parcel, i23);
                    } else if (c14 == 4) {
                        g9lVar = (g9l) s06.C(parcel, i23, g9l.CREATOR);
                    } else if (c14 != 5) {
                        s06.q0(parcel, i23);
                    } else {
                        zE0 = s06.e0(parcel, i23);
                    }
                }
                s06.M(parcel, iV22);
                return new i9l(strE, strE23, g9lVar, zE0);
            case 24:
                int iV23 = s06.v0(parcel);
                while (parcel.dataPosition() < iV23) {
                    int i24 = parcel.readInt();
                    if (((char) i24) != 2) {
                        s06.q0(parcel, i24);
                    } else {
                        arrayListH2 = s06.H(parcel, i24, i9l.CREATOR);
                    }
                }
                s06.M(parcel, iV23);
                return new l9l(arrayListH2);
            case 25:
                int iV24 = s06.v0(parcel);
                int iG16 = 0;
                while (parcel.dataPosition() < iV24) {
                    int i25 = parcel.readInt();
                    char c15 = (char) i25;
                    if (c15 == 1) {
                        iG1 = s06.g0(parcel, i25);
                    } else if (c15 != 2) {
                        s06.q0(parcel, i25);
                    } else {
                        iG16 = s06.g0(parcel, i25);
                    }
                }
                s06.M(parcel, iV24);
                return new m9l(iG1, iG16);
            case 26:
                int iV25 = s06.v0(parcel);
                long jH8 = 0;
                long jH9 = 0;
                int iG17 = 0;
                byte[] bArrV7 = null;
                String strE24 = null;
                Bundle bundleU5 = null;
                String strE25 = null;
                while (parcel.dataPosition() < iV25) {
                    int i26 = parcel.readInt();
                    switch ((char) i26) {
                        case 1:
                            jH8 = s06.h0(parcel, i26);
                            break;
                        case 2:
                            bArrV7 = s06.v(parcel, i26);
                            break;
                        case 3:
                            strE24 = s06.E(parcel, i26);
                            break;
                        case 4:
                            bundleU5 = s06.u(parcel, i26);
                            break;
                        case 5:
                            iG17 = s06.g0(parcel, i26);
                            break;
                        case 6:
                            jH9 = s06.h0(parcel, i26);
                            break;
                        case 7:
                            strE25 = s06.E(parcel, i26);
                            break;
                        default:
                            s06.q0(parcel, i26);
                            break;
                    }
                }
                s06.M(parcel, iV25);
                return new xal(jH8, bArrV7, strE24, bundleU5, iG17, jH9, strE25);
            case 27:
                int iV26 = s06.v0(parcel);
                while (true) {
                    ArrayList arrayList = null;
                    while (true) {
                        if (parcel.dataPosition() >= iV26) {
                            s06.M(parcel, iV26);
                            return new yal(arrayList);
                        }
                        int i27 = parcel.readInt();
                        if (((char) i27) != 1) {
                            s06.q0(parcel, i27);
                        } else {
                            int iI1 = s06.i0(parcel, i27);
                            int iDataPosition2 = parcel.dataPosition();
                            if (iI1 != 0) {
                                ArrayList arrayList2 = new ArrayList();
                                int i28 = parcel.readInt();
                                for (int i29 = 0; i29 < i28; i29++) {
                                    arrayList2.add(Integer.valueOf(parcel.readInt()));
                                }
                                parcel.setDataPosition(iDataPosition2 + iI1);
                                arrayList = arrayList2;
                            }
                        }
                    }
                }
                break;
            case 28:
                int iV27 = s06.v0(parcel);
                while (parcel.dataPosition() < iV27) {
                    int i30 = parcel.readInt();
                    if (((char) i30) != 1) {
                        s06.q0(parcel, i30);
                    } else {
                        arrayListH = s06.H(parcel, i30, xal.CREATOR);
                    }
                }
                s06.M(parcel, iV27);
                return new abl(arrayListH);
            default:
                int iV28 = s06.v0(parcel);
                boolean zE15 = false;
                boolean zE16 = false;
                boolean zE17 = false;
                boolean zE18 = false;
                boolean zE19 = false;
                String strE26 = null;
                IBinder iBinderF1 = null;
                while (parcel.dataPosition() < iV28) {
                    int i31 = parcel.readInt();
                    switch ((char) i31) {
                        case 1:
                            strE26 = s06.E(parcel, i31);
                            break;
                        case 2:
                            zE15 = s06.e0(parcel, i31);
                            break;
                        case 3:
                            zE16 = s06.e0(parcel, i31);
                            break;
                        case 4:
                            iBinderF1 = s06.f0(parcel, i31);
                            break;
                        case 5:
                            zE17 = s06.e0(parcel, i31);
                            break;
                        case 6:
                            zE18 = s06.e0(parcel, i31);
                            break;
                        case 7:
                        default:
                            s06.q0(parcel, i31);
                            break;
                        case '\b':
                            zE19 = s06.e0(parcel, i31);
                            break;
                    }
                }
                s06.M(parcel, iV28);
                return new qcl(strE26, zE15, zE16, iBinderF1, zE17, zE18, zE19);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new vik[i];
            case 1:
                return new bjk[i];
            case 2:
                return new djk[i];
            case 3:
                return new AuthorizationRequest[i];
            case 4:
                return new dm0[i];
            case 5:
                return new SignInAccount[i];
            case 6:
                return new SignInConfiguration[i];
            case 7:
                return new tcd[i];
            case 8:
                return new vnk[i];
            case 9:
                return new dpk[i];
            case 10:
                return new ask[i];
            case 11:
                return new msk[i];
            case 12:
                return new xdd[i];
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new aw2[i];
            case 14:
                return new scd[i];
            case 15:
                return new ucd[i];
            case 16:
                return new lag[i];
            case 17:
                return new c53[i];
            case 18:
                return new t8l[i];
            case 19:
                return new w8l[i];
            case 20:
                return new b9l[i];
            case 21:
                return new e9l[i];
            case 22:
                return new g9l[i];
            case 23:
                return new i9l[i];
            case 24:
                return new l9l[i];
            case 25:
                return new m9l[i];
            case 26:
                return new xal[i];
            case 27:
                return new yal[i];
            case 28:
                return new abl[i];
            default:
                return new qcl[i];
        }
    }
}
