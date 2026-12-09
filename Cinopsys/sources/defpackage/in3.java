package defpackage;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.firebase.perf.metrics.Trace;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class in3 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ in3(byte b) {
        this.a = b;
    }

    public static void a(pw5 pw5Var, Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        int i2 = pw5Var.q;
        bn1.q0(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = pw5Var.t;
        bn1.q0(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = pw5Var.u;
        bn1.q0(parcel, 3, 4);
        parcel.writeInt(i4);
        bn1.k0(parcel, 4, pw5Var.v);
        bn1.h0(parcel, 5, pw5Var.w);
        bn1.m0(parcel, 6, pw5Var.x, i);
        bn1.e0(parcel, 7, pw5Var.y);
        bn1.j0(parcel, 8, pw5Var.z, i);
        bn1.m0(parcel, 10, pw5Var.A, i);
        bn1.m0(parcel, 11, pw5Var.B, i);
        boolean z = pw5Var.C;
        bn1.q0(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = pw5Var.D;
        bn1.q0(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = pw5Var.E;
        bn1.q0(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        bn1.k0(parcel, 15, pw5Var.F);
        bn1.s0(parcel, iR0);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ArrayList arrayListH = null;
        Bundle bundleU = null;
        String strE = null;
        String strE2 = null;
        String strE3 = null;
        Bundle bundleU2 = null;
        int iG0 = 0;
        switch (this.a) {
            case 0:
                parcel.getClass();
                return new jn3(parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0);
            case 1:
                return new hx3(parcel.readInt());
            case 2:
                return new b4b(parcel.readFloat());
            case 3:
                return new c4b(parcel.readInt());
            case 4:
                return new d4b(parcel.readLong());
            case 5:
                return new sbb(parcel);
            case 6:
                parcel.getClass();
                return new ujc(wjc.valueOf(parcel.readString()), parcel.readString());
            case 7:
                return new qbh(parcel.readLong(), parcel.readLong());
            case 8:
                return new Trace(parcel, false);
            case 9:
                int iV0 = s06.v0(parcel);
                while (parcel.dataPosition() < iV0) {
                    int i = parcel.readInt();
                    char c = (char) i;
                    if (c == 1) {
                        iG0 = s06.g0(parcel, i);
                    } else if (c != 2) {
                        s06.q0(parcel, i);
                    } else {
                        arrayListH = s06.H(parcel, i, yl9.CREATOR);
                    }
                }
                s06.M(parcel, iV0);
                return new syg(iG0, arrayListH);
            case 10:
                int iV1 = s06.v0(parcel);
                int iG1 = -1;
                long jH0 = 0;
                long jH1 = 0;
                String strE4 = null;
                String strE5 = null;
                int iG2 = 0;
                int iG3 = 0;
                int iG4 = 0;
                int iG5 = 0;
                while (parcel.dataPosition() < iV1) {
                    int i2 = parcel.readInt();
                    switch ((char) i2) {
                        case 1:
                            iG2 = s06.g0(parcel, i2);
                            break;
                        case 2:
                            iG3 = s06.g0(parcel, i2);
                            break;
                        case 3:
                            iG4 = s06.g0(parcel, i2);
                            break;
                        case 4:
                            jH0 = s06.h0(parcel, i2);
                            break;
                        case 5:
                            jH1 = s06.h0(parcel, i2);
                            break;
                        case 6:
                            strE4 = s06.E(parcel, i2);
                            break;
                        case 7:
                            strE5 = s06.E(parcel, i2);
                            break;
                        case '\b':
                            iG5 = s06.g0(parcel, i2);
                            break;
                        case '\t':
                            iG1 = s06.g0(parcel, i2);
                            break;
                        default:
                            s06.q0(parcel, i2);
                            break;
                    }
                }
                s06.M(parcel, iV1);
                return new yl9(iG2, iG3, iG4, jH0, jH1, strE4, strE5, iG5, iG1);
            case 11:
                int iV2 = s06.v0(parcel);
                PendingIntent pendingIntent = null;
                String strE6 = null;
                Integer numValueOf = null;
                int iG6 = 0;
                int iG7 = 0;
                while (parcel.dataPosition() < iV2) {
                    int i3 = parcel.readInt();
                    char c2 = (char) i3;
                    if (c2 == 1) {
                        iG6 = s06.g0(parcel, i3);
                    } else if (c2 == 2) {
                        iG7 = s06.g0(parcel, i3);
                    } else if (c2 == 3) {
                        pendingIntent = (PendingIntent) s06.C(parcel, i3, PendingIntent.CREATOR);
                    } else if (c2 == 4) {
                        strE6 = s06.E(parcel, i3);
                    } else if (c2 != 5) {
                        s06.q0(parcel, i3);
                    } else {
                        int iI0 = s06.i0(parcel, i3);
                        if (iI0 == 0) {
                            numValueOf = null;
                        } else {
                            s06.z0(parcel, iI0, 4);
                            numValueOf = Integer.valueOf(parcel.readInt());
                        }
                    }
                }
                s06.M(parcel, iV2);
                return new x43(iG6, iG7, pendingIntent, strE6, numValueOf);
            case 12:
                int iV3 = s06.v0(parcel);
                int iG8 = 0;
                boolean zE0 = false;
                boolean zE1 = false;
                int iG9 = 0;
                int iG10 = 0;
                while (parcel.dataPosition() < iV3) {
                    int i4 = parcel.readInt();
                    char c3 = (char) i4;
                    if (c3 == 1) {
                        iG8 = s06.g0(parcel, i4);
                    } else if (c3 == 2) {
                        zE0 = s06.e0(parcel, i4);
                    } else if (c3 == 3) {
                        zE1 = s06.e0(parcel, i4);
                    } else if (c3 == 4) {
                        iG9 = s06.g0(parcel, i4);
                    } else if (c3 != 5) {
                        s06.q0(parcel, i4);
                    } else {
                        iG10 = s06.g0(parcel, i4);
                    }
                }
                s06.M(parcel, iV3);
                return new fhd(iG8, zE0, zE1, iG9, iG10);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                int iV4 = s06.v0(parcel);
                while (parcel.dataPosition() < iV4) {
                    int i5 = parcel.readInt();
                    if (((char) i5) != 2) {
                        s06.q0(parcel, i5);
                    } else {
                        bundleU2 = s06.u(parcel, i5);
                    }
                }
                s06.M(parcel, iV4);
                return new wsk(bundleU2);
            case 14:
                int iV5 = s06.v0(parcel);
                long jH2 = -1;
                String strE7 = null;
                int iG11 = 0;
                boolean zE2 = false;
                while (parcel.dataPosition() < iV5) {
                    int i6 = parcel.readInt();
                    char c4 = (char) i6;
                    if (c4 == 1) {
                        strE7 = s06.E(parcel, i6);
                    } else if (c4 == 2) {
                        iG11 = s06.g0(parcel, i6);
                    } else if (c4 == 3) {
                        jH2 = s06.h0(parcel, i6);
                    } else if (c4 != 4) {
                        s06.q0(parcel, i6);
                    } else {
                        zE2 = s06.e0(parcel, i6);
                    }
                }
                s06.M(parcel, iV5);
                return new a85(iG11, jH2, strE7, zE2);
            case 15:
                int iV6 = s06.v0(parcel);
                long jH3 = 0;
                long jH4 = 0;
                String strE8 = null;
                wsk wskVar = null;
                String strE9 = null;
                while (parcel.dataPosition() < iV6) {
                    int i7 = parcel.readInt();
                    char c5 = (char) i7;
                    if (c5 == 2) {
                        strE8 = s06.E(parcel, i7);
                    } else if (c5 == 3) {
                        wskVar = (wsk) s06.C(parcel, i7, wsk.CREATOR);
                    } else if (c5 == 4) {
                        strE9 = s06.E(parcel, i7);
                    } else if (c5 == 5) {
                        jH3 = s06.h0(parcel, i7);
                    } else if (c5 != 6) {
                        s06.q0(parcel, i7);
                    } else {
                        jH4 = s06.h0(parcel, i7);
                    }
                }
                s06.M(parcel, iV6);
                return new itk(strE8, wskVar, strE9, jH3, jH4);
            case 16:
                int iV7 = s06.v0(parcel);
                while (parcel.dataPosition() < iV7) {
                    int i8 = parcel.readInt();
                    char c6 = (char) i8;
                    if (c6 == 1) {
                        iG0 = s06.g0(parcel, i8);
                    } else if (c6 != 2) {
                        s06.q0(parcel, i8);
                    } else {
                        strE3 = s06.E(parcel, i8);
                    }
                }
                s06.M(parcel, iV7);
                return new Scope(iG0, strE3);
            case 17:
                int iV8 = s06.v0(parcel);
                long jH5 = 0;
                long jH6 = 0;
                Bundle bundleU3 = null;
                String strE10 = null;
                boolean zE3 = false;
                while (parcel.dataPosition() < iV8) {
                    int i9 = parcel.readInt();
                    char c7 = (char) i9;
                    if (c7 == 1) {
                        jH5 = s06.h0(parcel, i9);
                    } else if (c7 == 2) {
                        jH6 = s06.h0(parcel, i9);
                    } else if (c7 == 3) {
                        zE3 = s06.e0(parcel, i9);
                    } else if (c7 == 7) {
                        bundleU3 = s06.u(parcel, i9);
                    } else if (c7 != '\b') {
                        s06.q0(parcel, i9);
                    } else {
                        strE10 = s06.E(parcel, i9);
                    }
                }
                s06.M(parcel, iV8);
                return new vwk(jH5, jH6, zE3, bundleU3, strE10);
            case 18:
                int iV9 = s06.v0(parcel);
                Intent intent = null;
                while (parcel.dataPosition() < iV9) {
                    int i10 = parcel.readInt();
                    char c8 = (char) i10;
                    if (c8 == 1) {
                        iG0 = s06.g0(parcel, i10);
                    } else if (c8 == 2) {
                        strE2 = s06.E(parcel, i10);
                    } else if (c8 != 3) {
                        s06.q0(parcel, i10);
                    } else {
                        intent = (Intent) s06.C(parcel, i10, Intent.CREATOR);
                    }
                }
                s06.M(parcel, iV9);
                return new xwk(iG0, strE2, intent);
            case 19:
                int iV10 = s06.v0(parcel);
                PendingIntent pendingIntent2 = null;
                x43 x43Var = null;
                while (parcel.dataPosition() < iV10) {
                    int i11 = parcel.readInt();
                    char c9 = (char) i11;
                    if (c9 == 1) {
                        iG0 = s06.g0(parcel, i11);
                    } else if (c9 == 2) {
                        strE = s06.E(parcel, i11);
                    } else if (c9 == 3) {
                        pendingIntent2 = (PendingIntent) s06.C(parcel, i11, PendingIntent.CREATOR);
                    } else if (c9 != 4) {
                        s06.q0(parcel, i11);
                    } else {
                        x43Var = (x43) s06.C(parcel, i11, x43.CREATOR);
                    }
                }
                s06.M(parcel, iV10);
                return new Status(iG0, strE, pendingIntent2, x43Var);
            case 20:
                int iV11 = s06.v0(parcel);
                a85[] a85VarArr = null;
                c53 c53Var = null;
                while (parcel.dataPosition() < iV11) {
                    int i12 = parcel.readInt();
                    char c10 = (char) i12;
                    if (c10 == 1) {
                        bundleU = s06.u(parcel, i12);
                    } else if (c10 == 2) {
                        a85VarArr = (a85[]) s06.G(parcel, i12, a85.CREATOR);
                    } else if (c10 == 3) {
                        iG0 = s06.g0(parcel, i12);
                    } else if (c10 != 4) {
                        s06.q0(parcel, i12);
                    } else {
                        c53Var = (c53) s06.C(parcel, i12, c53.CREATOR);
                    }
                }
                s06.M(parcel, iV11);
                e5l e5lVar = new e5l();
                e5lVar.q = bundleU;
                e5lVar.t = a85VarArr;
                e5lVar.u = iG0;
                e5lVar.v = c53Var;
                return e5lVar;
            case 21:
                int iV12 = s06.v0(parcel);
                Bundle bundle = new Bundle();
                Scope[] scopeArr = pw5.G;
                a85[] a85VarArr2 = pw5.H;
                a85[] a85VarArr3 = a85VarArr2;
                String strE11 = null;
                IBinder iBinderF0 = null;
                Account account = null;
                String strE12 = null;
                int iG12 = 0;
                int iG13 = 0;
                int iG14 = 0;
                boolean zE4 = false;
                int iG15 = 0;
                boolean zE5 = false;
                while (parcel.dataPosition() < iV12) {
                    int i13 = parcel.readInt();
                    switch ((char) i13) {
                        case 1:
                            iG12 = s06.g0(parcel, i13);
                            break;
                        case 2:
                            iG13 = s06.g0(parcel, i13);
                            break;
                        case 3:
                            iG14 = s06.g0(parcel, i13);
                            break;
                        case 4:
                            strE11 = s06.E(parcel, i13);
                            break;
                        case 5:
                            iBinderF0 = s06.f0(parcel, i13);
                            break;
                        case 6:
                            scopeArr = (Scope[]) s06.G(parcel, i13, Scope.CREATOR);
                            break;
                        case 7:
                            bundle = s06.u(parcel, i13);
                            break;
                        case '\b':
                            account = (Account) s06.C(parcel, i13, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            s06.q0(parcel, i13);
                            break;
                        case '\n':
                            a85VarArr2 = (a85[]) s06.G(parcel, i13, a85.CREATOR);
                            break;
                        case 11:
                            a85VarArr3 = (a85[]) s06.G(parcel, i13, a85.CREATOR);
                            break;
                        case '\f':
                            zE4 = s06.e0(parcel, i13);
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            iG15 = s06.g0(parcel, i13);
                            break;
                        case 14:
                            zE5 = s06.e0(parcel, i13);
                            break;
                        case 15:
                            strE12 = s06.E(parcel, i13);
                            break;
                    }
                }
                s06.M(parcel, iV12);
                return new pw5(iG12, iG13, iG14, strE11, iBinderF0, scopeArr, bundle, account, a85VarArr2, a85VarArr3, zE4, iG15, zE5, strE12);
            case 22:
                int iV13 = s06.v0(parcel);
                long jH7 = 0;
                String strE13 = null;
                Long lValueOf = null;
                Float fValueOf = null;
                String strE14 = null;
                String strE15 = null;
                Double dValueOf = null;
                int iG16 = 0;
                while (parcel.dataPosition() < iV13) {
                    int i14 = parcel.readInt();
                    switch ((char) i14) {
                        case 1:
                            iG16 = s06.g0(parcel, i14);
                            break;
                        case 2:
                            strE13 = s06.E(parcel, i14);
                            break;
                        case 3:
                            jH7 = s06.h0(parcel, i14);
                            break;
                        case 4:
                            int iI1 = s06.i0(parcel, i14);
                            if (iI1 != 0) {
                                s06.z0(parcel, iI1, 8);
                                lValueOf = Long.valueOf(parcel.readLong());
                            } else {
                                lValueOf = null;
                            }
                            break;
                        case 5:
                            int iI2 = s06.i0(parcel, i14);
                            if (iI2 != 0) {
                                s06.z0(parcel, iI2, 4);
                                fValueOf = Float.valueOf(parcel.readFloat());
                            } else {
                                fValueOf = null;
                            }
                            break;
                        case 6:
                            strE14 = s06.E(parcel, i14);
                            break;
                        case 7:
                            strE15 = s06.E(parcel, i14);
                            break;
                        case '\b':
                            int iI3 = s06.i0(parcel, i14);
                            if (iI3 != 0) {
                                s06.z0(parcel, iI3, 8);
                                dValueOf = Double.valueOf(parcel.readDouble());
                            } else {
                                dValueOf = null;
                            }
                            break;
                        default:
                            s06.q0(parcel, i14);
                            break;
                    }
                }
                s06.M(parcel, iV13);
                return new acl(iG16, strE13, jH7, lValueOf, fValueOf, strE14, strE15, dValueOf);
            default:
                int iV14 = s06.v0(parcel);
                String strE16 = "";
                String strE17 = strE16;
                String strE18 = strE17;
                String strE19 = strE18;
                int iG17 = 100;
                long jH8 = 0;
                long jH9 = 0;
                long jH10 = 0;
                long jH11 = 0;
                long jH12 = 0;
                long jH13 = 0;
                long jH14 = 0;
                long jH15 = 0;
                long jH16 = 0;
                long jH17 = 0;
                boolean zE6 = true;
                boolean zE7 = true;
                String strE20 = null;
                String strE21 = null;
                String strE22 = null;
                String strE23 = null;
                String strE24 = null;
                String strE25 = null;
                Boolean boolValueOf = null;
                ArrayList arrayListF = null;
                String strE26 = null;
                String strE27 = null;
                boolean zE8 = false;
                int iG18 = 0;
                boolean zE9 = false;
                boolean zE10 = false;
                int iG19 = 0;
                int iG20 = 0;
                boolean zE11 = false;
                long jH18 = -2147483648L;
                while (parcel.dataPosition() < iV14) {
                    int i15 = parcel.readInt();
                    switch ((char) i15) {
                        case 2:
                            strE20 = s06.E(parcel, i15);
                            break;
                        case 3:
                            strE21 = s06.E(parcel, i15);
                            break;
                        case 4:
                            strE22 = s06.E(parcel, i15);
                            break;
                        case 5:
                            strE23 = s06.E(parcel, i15);
                            break;
                        case 6:
                            jH8 = s06.h0(parcel, i15);
                            break;
                        case 7:
                            jH9 = s06.h0(parcel, i15);
                            break;
                        case '\b':
                            strE24 = s06.E(parcel, i15);
                            break;
                        case '\t':
                            zE6 = s06.e0(parcel, i15);
                            break;
                        case '\n':
                            zE8 = s06.e0(parcel, i15);
                            break;
                        case 11:
                            jH18 = s06.h0(parcel, i15);
                            break;
                        case '\f':
                            strE25 = s06.E(parcel, i15);
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        case 17:
                        case 19:
                        case 20:
                        case 24:
                        case '!':
                        default:
                            s06.q0(parcel, i15);
                            break;
                        case 14:
                            jH10 = s06.h0(parcel, i15);
                            break;
                        case 15:
                            iG18 = s06.g0(parcel, i15);
                            break;
                        case 16:
                            zE7 = s06.e0(parcel, i15);
                            break;
                        case 18:
                            zE9 = s06.e0(parcel, i15);
                            break;
                        case 21:
                            int iI4 = s06.i0(parcel, i15);
                            if (iI4 != 0) {
                                s06.z0(parcel, iI4, 4);
                                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
                            } else {
                                boolValueOf = null;
                            }
                            break;
                        case 22:
                            jH11 = s06.h0(parcel, i15);
                            break;
                        case 23:
                            arrayListF = s06.F(parcel, i15);
                            break;
                        case 25:
                            strE16 = s06.E(parcel, i15);
                            break;
                        case 26:
                            strE17 = s06.E(parcel, i15);
                            break;
                        case 27:
                            strE26 = s06.E(parcel, i15);
                            break;
                        case 28:
                            zE10 = s06.e0(parcel, i15);
                            break;
                        case 29:
                            jH12 = s06.h0(parcel, i15);
                            break;
                        case 30:
                            iG17 = s06.g0(parcel, i15);
                            break;
                        case 31:
                            strE18 = s06.E(parcel, i15);
                            break;
                        case ' ':
                            iG19 = s06.g0(parcel, i15);
                            break;
                        case '\"':
                            jH13 = s06.h0(parcel, i15);
                            break;
                        case '#':
                            strE27 = s06.E(parcel, i15);
                            break;
                        case '$':
                            strE19 = s06.E(parcel, i15);
                            break;
                        case '%':
                            jH14 = s06.h0(parcel, i15);
                            break;
                        case '&':
                            iG20 = s06.g0(parcel, i15);
                            break;
                        case '\'':
                            jH15 = s06.h0(parcel, i15);
                            break;
                        case '(':
                            jH16 = s06.h0(parcel, i15);
                            break;
                        case ')':
                            zE11 = s06.e0(parcel, i15);
                            break;
                        case '*':
                            jH17 = s06.h0(parcel, i15);
                            break;
                    }
                }
                s06.M(parcel, iV14);
                return new vel(strE20, strE21, strE22, strE23, jH8, jH9, strE24, zE6, zE8, jH18, strE25, jH10, iG18, zE7, zE9, boolValueOf, jH11, arrayListF, strE16, strE17, strE26, zE10, jH12, iG17, strE18, iG19, jH13, strE27, strE19, jH14, iG20, jH15, jH16, zE11, jH17);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new jn3[i];
            case 1:
                return new hx3[i];
            case 2:
                return new b4b[i];
            case 3:
                return new c4b[i];
            case 4:
                return new d4b[i];
            case 5:
                return new sbb[i];
            case 6:
                return new ujc[i];
            case 7:
                return new qbh[i];
            case 8:
                return new Trace[i];
            case 9:
                return new syg[i];
            case 10:
                return new yl9[i];
            case 11:
                return new x43[i];
            case 12:
                return new fhd[i];
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new wsk[i];
            case 14:
                return new a85[i];
            case 15:
                return new itk[i];
            case 16:
                return new Scope[i];
            case 17:
                return new vwk[i];
            case 18:
                return new xwk[i];
            case 19:
                return new Status[i];
            case 20:
                return new e5l[i];
            case 21:
                return new pw5[i];
            case 22:
                return new acl[i];
            default:
                return new vel[i];
        }
    }
}
