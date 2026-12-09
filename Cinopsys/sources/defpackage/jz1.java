package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import com.cinopsys.movieshows.R;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes2.dex */
public abstract class jz1 {
    public static jw6 a;
    public static jw6 b;
    public static jw6 c;
    public static jw6 d;

    public static String A(String str, String str2) {
        str.getClass();
        str2.getClass();
        try {
            gu3 gu3Var = gu3.a;
            if (gu3.s(str)) {
                return str2;
            }
            if (gu3.p(str)) {
                String strN = gu3.n(str);
                return strN != null ? strN : str;
            }
            o37 o37VarE = gu3.E(str);
            if (o37VarE == null) {
                return str;
            }
            if (rn3.b0(o37VarE, gu3.J()).a().equals(gu3.N())) {
                return gu3.j(o37VarE, gu3.c ? "HH:mm" : gu3.u("h:mm a", "hmm"));
            }
            return gu3.j(o37VarE, gu3.f("MMMd", "MMM d"));
        } catch (Exception unused) {
            return str;
        }
    }

    public static final jw6 B() {
        jw6 jw6Var = a;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.Checklist", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(22.0f, 7.0f);
        q6bVar.g(-9.0f);
        q6bVar.o(2.0f);
        q6bVar.g(9.0f);
        q6bVar.n(7.0f);
        q6bVar.c();
        q6bVar.j(22.0f, 15.0f);
        q6bVar.g(-9.0f);
        q6bVar.o(2.0f);
        q6bVar.g(9.0f);
        q6bVar.n(15.0f);
        q6bVar.c();
        q6bVar.j(5.54f, 11.0f);
        q6bVar.h(2.0f, 7.46f);
        q6bVar.i(1.41f, -1.41f);
        q6bVar.i(2.12f, 2.12f);
        q6bVar.i(4.24f, -4.24f);
        bvc.t(q6bVar, 1.41f, 1.41f, 5.54f, 11.0f);
        q6bVar.j(5.54f, 19.0f);
        q6bVar.h(2.0f, 15.46f);
        q6bVar.i(1.41f, -1.41f);
        q6bVar.i(2.12f, 2.12f);
        q6bVar.i(4.24f, -4.24f);
        bvc.t(q6bVar, 1.41f, 1.41f, 5.54f, 19.0f);
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        a = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 C() {
        jw6 jw6Var = b;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.CloudOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(24.0f, 15.0f);
        q6bVarI.e(0.0f, -2.64f, -2.05f, -4.78f, -4.65f, -4.96f);
        q6bVarI.d(18.67f, 6.59f, 15.64f, 4.0f, 12.0f, 4.0f);
        q6bVarI.e(-1.33f, 0.0f, -2.57f, 0.36f, -3.65f, 0.97f);
        q6bVarI.i(1.49f, 1.49f);
        q6bVarI.d(10.51f, 6.17f, 11.23f, 6.0f, 12.0f, 6.0f);
        q6bVarI.e(3.04f, 0.0f, 5.5f, 2.46f, 5.5f, 5.5f);
        q6bVarI.o(0.5f);
        q6bVarI.f(19.0f);
        q6bVarI.e(1.66f, 0.0f, 3.0f, 1.34f, 3.0f, 3.0f);
        q6bVarI.e(0.0f, 0.99f, -0.48f, 1.85f, -1.21f, 2.4f);
        q6bVarI.i(1.41f, 1.41f);
        q6bVarI.e(1.09f, -0.92f, 1.8f, -2.27f, 1.8f, -3.81f);
        lra.y(q6bVarI, 4.41f, 3.86f, 3.0f, 5.27f);
        q6bVarI.i(2.77f, 2.77f);
        q6bVarI.g(-0.42f);
        q6bVarI.d(2.34f, 8.36f, 0.0f, 10.91f, 0.0f, 14.0f);
        q6bVarI.e(0.0f, 3.31f, 2.69f, 6.0f, 6.0f, 6.0f);
        q6bVarI.g(11.73f);
        q6bVarI.i(2.0f, 2.0f);
        bvc.t(q6bVarI, 1.41f, -1.41f, 4.41f, 3.86f);
        q6bVarI.j(6.0f, 18.0f);
        q6bVarI.e(-2.21f, 0.0f, -4.0f, -1.79f, -4.0f, -4.0f);
        q6bVarI.m(1.79f, -4.0f, 4.0f, -4.0f);
        q6bVarI.g(1.73f);
        q6bVarI.i(8.0f, 8.0f);
        q6bVarI.f(6.0f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        b = jw6VarB;
        return jw6VarB;
    }

    public static final String[] D(p83 p83Var) {
        p83Var.getClass();
        return (String[]) ((du) p83Var).b.toArray(new String[0]);
    }

    public static final jw6 E() {
        jw6 jw6Var = d;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.EditCalendar", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(12.0f, 22.0f);
        q6bVar.f(5.0f);
        q6bVar.e(-1.11f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        q6bVar.h(3.01f, 6.0f);
        q6bVar.e(0.0f, -1.1f, 0.88f, -2.0f, 1.99f, -2.0f);
        q6bVar.g(1.0f);
        q6bVar.n(2.0f);
        q6bVar.g(2.0f);
        q6bVar.o(2.0f);
        q6bVar.g(8.0f);
        q6bVar.n(2.0f);
        q6bVar.g(2.0f);
        q6bVar.o(2.0f);
        q6bVar.g(1.0f);
        q6bVar.e(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        q6bVar.o(6.0f);
        q6bVar.g(-2.0f);
        q6bVar.o(-2.0f);
        q6bVar.f(5.0f);
        q6bVar.o(10.0f);
        q6bVar.g(7.0f);
        q6bVar.n(22.0f);
        q6bVar.c();
        q6bVar.j(22.13f, 16.99f);
        q6bVar.i(0.71f, -0.71f);
        q6bVar.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        q6bVar.i(-0.71f, -0.71f);
        q6bVar.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bvc.t(q6bVar, -0.71f, 0.71f, 22.13f, 16.99f);
        q6bVar.j(21.42f, 17.7f);
        q6bVar.i(-5.3f, 5.3f);
        q6bVar.f(14.0f);
        q6bVar.o(-2.12f);
        bvc.t(q6bVar, 5.3f, -5.3f, 21.42f, 17.7f);
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        d = jw6VarB;
        return jw6VarB;
    }

    public static String F(int i) {
        switch (i) {
            case -1:
                return "SUCCESS_CACHE";
            case 0:
                return "SUCCESS";
            case 1:
            case 9:
            case 11:
            case 12:
            default:
                return bjb.s(new StringBuilder(String.valueOf(i).length() + 21), "unknown status code: ", i);
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 10:
                return "DEVELOPER_ERROR";
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return "ERROR";
            case 14:
                return "INTERRUPTED";
            case 15:
                return "TIMEOUT";
            case 16:
                return "CANCELED";
            case 17:
                return "API_NOT_CONNECTED";
            case 18:
                return "DEAD_CLIENT";
            case 19:
                return "REMOTE_EXCEPTION";
            case 20:
                return "CONNECTION_SUSPENDED_DURING_CALL";
            case 21:
                return "RECONNECTION_TIMED_OUT_DURING_UPDATE";
            case 22:
                return "RECONNECTION_TIMED_OUT";
        }
    }

    public static final g9j G(long j) {
        int i = (int) (j & 4294967295L);
        if (i < 0) {
            return null;
        }
        return i == 0 ? g9j.q : g9j.t;
    }

    public static boolean H(int i) {
        switch (Character.getType(i)) {
            default:
                if (i != 36 && i != 43 && i != 94 && i != 96 && i != 124 && i != 126) {
                    switch (i) {
                        case 60:
                        case 61:
                        case 62:
                            break;
                        default:
                            return false;
                    }
                }
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
                return true;
        }
    }

    public static boolean I(int i) {
        return i == 9 || i == 10 || i == 12 || i == 13 || i == 32 || Character.getType(i) == 12;
    }

    public static final void J(float f, int i, hod hodVar) {
        float f2;
        final float f3;
        final float f4;
        final int i2;
        int i3;
        int i4;
        hodVar.r();
        Float fValueOf = Float.valueOf(0.0f);
        hodVar.n(k2g.V(f, 0, 6) * 4.0f, 50.0f, 118.0f);
        hodVar.y(0.0f, k2g.U(f, 0.25f, 2) * 0.8f);
        u6e.B(56.0f, -14402970, dbg.f0(0.35f, -14402970, -14018744), hodVar);
        mt0 mt0Var = hodVar.a;
        hod.a(hodVar, new float[]{44.0f, 83.0f, 50.0f, 81.0f, 56.0f, 83.0f, 58.0f, 89.0f, 53.0f, 94.0f, 50.0f, 92.0f, 47.0f, 94.0f, 42.0f, 89.0f}, -1, 0.0f, hod.C(81.0f, 94.0f, -1, -2501914, hodVar), 20);
        hod.a(hodVar, new float[]{50.0f, 26.0f, 76.0f, 36.0f, 80.0f, 60.0f, 76.0f, 72.0f, 34.0f, 84.0f, 18.0f, 78.0f, 18.0f, 58.0f, 24.0f, 36.0f}, mt0Var.g, 0.0f, null, 28);
        u6e.E(hodVar, 56.0f);
        u6e.D(hodVar, 56.0f, i, f, 0, new g22((byte) 26), 56);
        hodVar.r();
        hodVar.n(k2g.U(f, -0.2f, 1) * 14.0f, 76.0f, 65.5f);
        hod.x(hodVar, -14020, 1.3f, 0.0f, null, new g22((byte) 28), 12);
        float fM = k2g.M(k2g.B(f, 0.3f, 1), 0.3f, 0.24f);
        hodVar.t(74.0f, 66.5f, fM * 3.2f, fM, -1);
        hodVar.m();
        int i5 = mt0Var.a;
        Integer numValueOf = Integer.valueOf(mt0Var.i);
        Float fValueOf2 = Float.valueOf(0.45f);
        Integer numValueOf2 = Integer.valueOf(mt0Var.a);
        Float fValueOf3 = Float.valueOf(1.0f);
        hod.p(hodVar, new float[]{21.0f, 40.0f, 18.0f, 60.0f, 21.0f, 74.0f, 26.0f, 58.0f, 28.0f, 52.0f, 33.0f, 54.0f, 37.0f, 47.0f, 44.0f, 52.0f, 49.0f, 45.0f, 56.0f, 51.0f, 61.0f, 46.0f, 67.0f, 52.0f, 72.0f, 48.0f, 76.0f, 54.0f, 79.0f, 40.0f}, 2.0f, i5, 0.0f, hodVar.j(30.0f, 40.0f, 60.0f, 66.0f, fValueOf, numValueOf, fValueOf2, numValueOf2, fValueOf3, Integer.valueOf(mt0Var.g)), 8);
        hod.g(hodVar, -2604738, 0.0f, hodVar.j(78.0f, 44.0f, 92.0f, 64.0f, fValueOf, -2604738, fValueOf3, Integer.valueOf(dbg.f0(0.35f, -2604738, -14018744))), new c22(k2g.U(f, -0.1f, 2), k2g.U(f, -0.3f, 2), (byte) 15), 2);
        hod.g(hodVar, -2604738, 0.0f, hod.C(36.0f, 49.0f, dbg.f0(0.15f, -2604738, -1), dbg.f0(0.25f, -2604738, -14018744), hodVar), new g22((byte) 29), 2);
        float fD = b3.d(f, 0.6f, k2g.U(f, -0.15f, 1) * 3.0f, 4, 4);
        hodVar.r();
        hodVar.y(0.0f, -3.0f);
        float f5 = fD * 0.5f;
        float f6 = fD * 0.3f;
        hod.a(hodVar, new float[]{27.0f, 30.0f, 21.0f, 21.0f, 24.0f, 13.0f, 28.0f, 10.0f, 33.0f, 6.0f, 40.0f, 6.0f, 46.0f, 3.5f, 54.0f, 5.0f, 61.0f, (0.2f * fD) + 5.0f, f5 + 68.0f, f6 + 9.0f, (0.8f * fD) + 73.0f, (0.4f * fD) + 11.0f, 78.0f + fD, 16.0f + f5, (fD * 0.6f) + 68.0f, f6 + 13.0f, 58.0f, 11.0f, 47.0f, 11.0f, 39.0f, 14.0f, 33.0f, 20.0f, 32.0f, 30.0f}, -527898, 0.0f, hodVar.j(30.0f, 4.0f, 70.0f, 22.0f, fValueOf, -1, Float.valueOf(0.55f), -527898, fValueOf3, -4609586), 20);
        hod.a(hodVar, new float[]{31.0f, 30.0f, 36.0f, 18.0f, 50.0f, 13.0f, 64.0f, 18.0f, 69.0f, 30.0f}, -13884874, 0.0f, hod.C(13.0f, 30.0f, -11254690, -15528422, hodVar), 20);
        hod.g(hodVar, -13884874, 0.0f, hodVar.j(14.0f, 22.0f, 50.0f, 44.0f, fValueOf, -11254690, fValueOf3, -13884874), new i22((byte) 0), 2);
        hod.g(hodVar, -13884874, 0.0f, hodVar.j(50.0f, 28.0f, 88.0f, 40.0f, fValueOf, -13884874, fValueOf3, -15528422), new i22((byte) 1), 2);
        hod hodVar2 = hodVar;
        hod.x(hodVar2, -14020, 1.7f, 0.0f, hodVar2.j(10.0f, 24.0f, 90.0f, 24.0f, fValueOf, -5208, Float.valueOf(0.5f), -14020, fValueOf3, -4161508), new i22((byte) 2), 4);
        hod.b(hodVar2, 29.0f, 31.5f, 2.6f, -14020, 0.0f, hodVar2.l(28.0f, 30.5f, 3.0f, fValueOf, -3656, fValueOf3, -4161508), 16);
        hodVar2.m();
        u6e.c0(hodVar2, 56.0f, 26.0f, i, f);
        hodVar2.m();
        int i6 = 0;
        while (i6 < 2) {
            if (i6 == 0) {
                f3 = 91.0f;
                f2 = 26.0f;
                i2 = 5;
                f4 = 5.0f;
            } else {
                f2 = 20.0f;
                f3 = 98.0f;
                f4 = 4.5f;
                i2 = 7;
            }
            int i7 = i6 + 1;
            final float fB = (k2g.B(f, i6 * 0.3f, i7) * f2) + (-f2);
            if (i6 == 0) {
                i3 = -12935996;
                i4 = -14856326;
            } else {
                i3 = -10499104;
                i4 = -14386776;
            }
            final byte b2 = 0;
            final float f7 = f2;
            hod.g(hodVar2, i3, 0.0f, hod.C(f3 - f4, 104.0f, i3, i4, hodVar2), new gt5() { // from class: j22
                @Override // defpackage.gt5
                public final Object j(Object obj) {
                    byte b3 = b2;
                    woi woiVar = woi.a;
                    switch (b3) {
                        case 0:
                            god godVar = (god) obj;
                            godVar.getClass();
                            float f8 = fB;
                            godVar.e(f8, 108.0f);
                            float f9 = f3;
                            float f10 = f4;
                            godVar.d(f8, f9 - f10);
                            float f11 = f7;
                            byte b4 = i2;
                            jz1.w(godVar, f8, f9, f10, f11, b4);
                            godVar.d((b4 * f11) + f8, 108.0f);
                            godVar.m();
                            break;
                        default:
                            god godVar2 = (god) obj;
                            godVar2.getClass();
                            float f12 = f3;
                            float f13 = f4;
                            float f14 = fB;
                            godVar2.e(f14, f12 - f13);
                            jz1.w(godVar2, f14, f12, f13, f7, i2);
                            break;
                    }
                    return woiVar;
                }
            }, 2);
            final byte b3 = 1;
            hodVar2 = hodVar;
            hod.x(hodVar2, -1, 1.2f, i6 == 0 ? 0.5f : 0.85f, null, new gt5() { // from class: j22
                @Override // defpackage.gt5
                public final Object j(Object obj) {
                    byte b4 = b3;
                    woi woiVar = woi.a;
                    switch (b4) {
                        case 0:
                            god godVar = (god) obj;
                            godVar.getClass();
                            float f8 = fB;
                            godVar.e(f8, 108.0f);
                            float f9 = f3;
                            float f10 = f4;
                            godVar.d(f8, f9 - f10);
                            float f11 = f7;
                            byte b5 = i2;
                            jz1.w(godVar, f8, f9, f10, f11, b5);
                            godVar.d((b5 * f11) + f8, 108.0f);
                            godVar.m();
                            break;
                        default:
                            god godVar2 = (god) obj;
                            godVar2.getClass();
                            float f12 = f3;
                            float f13 = f4;
                            float f14 = fB;
                            godVar2.e(f14, f12 - f13);
                            jz1.w(godVar2, f14, f12, f13, f7, i2);
                            break;
                    }
                    return woiVar;
                }
            }, 8);
            i6 = i7;
        }
    }

    public static final void K(float f, int i, hod hodVar) {
        int i2;
        hod hodVar2 = hodVar;
        Float fValueOf = Float.valueOf(1.0f);
        mt0 mt0Var = hodVar2.a;
        int i3 = mt0Var.a;
        Float fValueOf2 = Float.valueOf(0.0f);
        float fL = k2g.L(f, 0, 6);
        byte b2 = 0;
        hod.e(hodVar2, 50.0f, 93.0f, 26.0f, 4.0f, -14018744, 0.25f, null, 64);
        hodVar2.r();
        float f2 = 50.0f;
        hodVar2.n(((float) Math.sin(fL)) * 2.2f, 50.0f, 92.0f);
        float[] fArr = {28.0f, 50.0f, 9.5f, 72.0f, 50.0f, 9.5f, 38.0f, 40.0f, 11.0f, 62.0f, 40.0f, 11.0f, 50.0f, 32.0f, 11.5f, 50.0f, 47.0f, 11.0f, 32.0f, 43.0f, 7.5f, 68.0f, 43.0f, 7.5f};
        int i4 = 0;
        while (true) {
            i2 = 10;
            if (i4 >= 8) {
                break;
            }
            int i5 = i4 * 3;
            float f3 = fArr[i5];
            float[] fArr2 = fArr;
            float fSin = (((float) Math.sin((2.0f * fL) + i4)) * 1.3f) + fArr[i5 + 1];
            float f4 = fArr2[i5 + 2];
            float f5 = 0.2f * f4;
            float f6 = 0.3f * f4;
            hod.a(hodVar2, new float[]{f3 - f4, (0.1f * f4) + fSin, f3 - (f4 * 0.6f), fSin - (0.85f * f4), f3 + f5, fSin - f4, f3 + f4, fSin - f6, (0.8f * f4) + f3, (0.7f * f4) + fSin, f3 - f5, (0.9f * f4) + fSin}, -3114, 0.0f, hodVar2.l(f3 - f6, fSin - (0.4f * f4), f4 * 1.4f, fValueOf2, -1, Float.valueOf(0.6f), -3114, fValueOf, -865158), 20);
            float f7 = 0.35f * f4;
            hodVar2 = hodVar;
            hod.b(hodVar2, f3 + f7, fSin + f7, f4 * 0.32f, -14020, 0.5f, null, 32);
            i4++;
            fArr = fArr2;
            f2 = f2;
        }
        int i6 = 4;
        float f8 = f2;
        int i7 = 2;
        int i8 = 0;
        while (i8 < i7) {
            float fB = k2g.B(f, i8 * 0.5f, i7);
            float f9 = i8 == 0 ? -1.0f : 1.0f;
            float f10 = (((18.0f * fB) + 6.0f) * f9) + f8;
            float f11 = 34.0f - ((1.0f - fB) * (104.0f * fB));
            float fZ = 1.0f - k2g.z((fB - 0.78f) / 0.22f);
            hodVar2.r();
            hodVar2.n(fB * 300.0f * f9, f10, f11);
            float f12 = f10 - 2.0f;
            float[] fArr3 = new float[i2];
            fArr3[0] = f10 - 5.0f;
            fArr3[1] = f11;
            fArr3[2] = f12;
            fArr3[3] = f11 - 5.0f;
            fArr3[i6] = f10 + 4.0f;
            fArr3[5] = f11 - 4.0f;
            fArr3[6] = f10 + 5.0f;
            fArr3[7] = f11 + 2.0f;
            fArr3[8] = f10;
            fArr3[9] = 5.0f + f11;
            int i9 = i6;
            Number[] numberArr = new Number[i9];
            numberArr[0] = fValueOf2;
            numberArr[1] = -1;
            numberArr[2] = fValueOf;
            numberArr[3] = -865158;
            hod.a(hodVar2, fArr3, -3114, fZ, hodVar2.l(f12, f11 - 2.0f, 7.0f, numberArr), 16);
            hodVar.m();
            i8++;
            hodVar2 = hodVar;
            i2 = i2;
            i6 = i9;
            i7 = 2;
        }
        int i10 = i7;
        int i11 = i6;
        float[] fArr4 = {25.0f, 37.5f, 50.0f, 62.5f, 75.0f};
        float[] fArr5 = {32.0f, 41.0f, 50.0f, 59.0f, 68.0f};
        int i12 = 0;
        while (i12 < i11) {
            hod.g(hodVar, i12 % 2 == 0 ? i3 : -1, 0.0f, null, new i32(fArr4, i12, fArr5, b2), 6);
            i12++;
            b2 = 0;
        }
        Integer numValueOf = Integer.valueOf(dbg.B(-14018744, 0.0f));
        Float fValueOf3 = Float.valueOf(0.55f);
        Integer numValueOf2 = Integer.valueOf(dbg.B(-14018744, 0.0f));
        Number[] numberArr2 = new Number[6];
        numberArr2[0] = fValueOf2;
        numberArr2[1] = numValueOf;
        numberArr2[i10] = fValueOf3;
        numberArr2[3] = numValueOf2;
        numberArr2[i11] = fValueOf;
        numberArr2[5] = -14018744;
        ht0 ht0VarJ = hodVar.j(25.0f, 0.0f, 75.0f, 0.0f, numberArr2);
        god godVar = new god(hodVar);
        godVar.e(25.0f, 56.0f);
        godVar.d(75.0f, 56.0f);
        b3.u(godVar, 68.0f, 92.0f, 32.0f, 92.0f);
        hodVar.b.add(new du0(godVar.c(), -14018744, 0.0f, 0.22f, ht0VarJ));
        hod.g(hodVar, -1, 0.35f, null, new b32((byte) 27), 4);
        hod.q(hodVar, 22.0f, 51.0f, 56.0f, 9.0f, 4.5f, mt0Var.g, 0.0f, hod.C(51.0f, 60.0f, i3, mt0Var.h, hodVar), 64);
        hod.x(hodVar, -1, 1.2f, 0.5f, null, new b32((byte) 28), 8);
        hod.e(hodVar, 50.0f, 74.0f, 15.5f, 13.0f, mt0Var.h, 0.0f, null, 96);
        Number[] numberArr3 = new Number[i11];
        numberArr3[0] = fValueOf2;
        numberArr3[1] = -1;
        numberArr3[i10] = fValueOf;
        numberArr3[3] = -3114;
        hod.e(hodVar, 50.0f, 74.0f, 13.5f, 11.0f, -3114, 0.0f, hodVar.l(46.0f, 70.0f, 16.0f, numberArr3), 32);
        u6e.a0(75.0f, 12.0f, f, i, -14412257, hodVar);
        hodVar.m();
    }

    public static final void L(float f, int i, hod hodVar) {
        hod hodVar2 = hodVar;
        Float fValueOf = Float.valueOf(1.0f);
        mt0 mt0Var = hodVar2.a;
        Float fValueOf2 = Float.valueOf(0.0f);
        byte b2 = 0;
        float fCos = 0.5f - (((float) Math.cos(k2g.L(f, 0, 6))) * 0.5f);
        int i2 = 0;
        while (true) {
            byte b3 = 3;
            byte b4 = 1;
            if (i2 >= 3) {
                hodVar.d(50.0f, 93.0f, 34.0f, 4.5f, -14018744, 0.3f, hodVar.h(50.0f, 93.0f, 34.0f, 1.0f, -14018744));
                hodVar.r();
                hodVar.y(0.0f, k2g.U(f, 0.25f, 1) * 0.8f);
                hod.e(hodVar, 50.0f, 52.0f, 37.0f, 9.0f, mt0Var.h, 0.0f, null, 96);
                hod.e(hodVar, 50.0f, 53.0f, 34.0f, 7.4f, -1002406, 0.0f, hodVar.l(44.0f, 50.0f, 34.0f, fValueOf2, -9846, fValueOf, -2520530), 32);
                hod.q(hodVar, 58.0f, 38.0f, 11.0f, 15.0f, 1.5f, -14730708, 0.0f, hod.C(38.0f, 53.0f, -13806528, -15456739, hodVar), 64);
                hod.e(hodVar, 33.0f, 51.0f, 8.5f, 5.6f, -1, 0.0f, hodVar.l(31.0f, 49.0f, 9.0f, fValueOf2, -1, fValueOf, -923946), 32);
                hod.e(hodVar, 33.4f, 51.4f, 4.4f, 3.0f, -23506, 0.0f, hodVar.l(33.0f, 51.0f, 4.4f, fValueOf2, -14246, fValueOf, -2066414), 32);
                hod.e(hodVar, 48.0f, 54.0f, 6.0f, 3.6f, -1, 0.0f, null, 96);
                hod.x(hodVar, -36975, 1.1f, 0.0f, null, new b32((byte) 29), 12);
                hod.g(hodVar, -10697621, 0.0f, null, new h32(b2), 6);
                float f2 = 44.0f - (13.0f * fCos);
                hod.x(hodVar, -6490, 1.5f, 0.0f, null, new x22(f2, (byte) 10), 12);
                hodVar.r();
                hodVar.n((-fCos) * 6.0f, 80.0f, 20.0f);
                hodVar.k(66.0f, f2 - 1.0f, 88.0f, 6.0f, 2.3f, 1.0f, -8762838);
                hodVar.k(70.0f, f2, 92.0f, 10.0f, 2.3f, 1.0f, -7644620);
                hodVar.m();
                hod.g(hodVar, mt0Var.a, 0.0f, hodVar.j(14.0f, 54.0f, 86.0f, 92.0f, fValueOf2, Integer.valueOf(mt0Var.i), Float.valueOf(0.45f), Integer.valueOf(mt0Var.a), fValueOf, Integer.valueOf(mt0Var.h)), new h32(b4), 2);
                hod.x(hodVar, -1, 1.6f, 0.75f, null, new h32((byte) 2), 8);
                hod.x(hodVar, -1, 2.0f, 0.4f, null, new h32(b3), 8);
                hod.q(hodVar, 38.0f, 90.0f, 24.0f, 3.5f, 1.75f, mt0Var.h, 0.0f, null, 192);
                u6e.a0(77.5f, 13.0f, f, i, mt0Var.l, hodVar);
                hodVar.m();
                return;
            }
            float f3 = i2;
            float fB = k2g.B(f, f3 / 3.0f, 1);
            hod.x(hodVar2, -1, 2.8f, (mt0Var.e ? 0.55f : 0.75f) * ((float) Math.sin(fB * 3.1415927f)), null, new r22((((float) Math.sin(6.2831855f * fB)) * 2.5f) + (f3 * 15.0f) + 35.0f, 40.0f - (22.0f * fB), (byte) 13), 8);
            i2++;
            hodVar2 = hodVar;
        }
    }

    public static byte[] M(InputStream inputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 < 0) {
                ds.r(bjb.C(i, "Not enough bytes to read: "));
                return null;
            }
            i2 += i3;
        }
        return bArr;
    }

    public static byte[] N(FileInputStream fileInputStream, int i, int i2) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i2];
            byte[] bArr2 = new byte[2048];
            int i3 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i3 < i) {
                int i4 = fileInputStream.read(bArr2);
                if (i4 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i + " bytes");
                }
                inflater.setInput(bArr2, 0, i4);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i2 - iInflate);
                    i3 += i4;
                } catch (DataFormatException e) {
                    throw new IllegalStateException(e.getMessage());
                }
            }
            if (i3 == i) {
                if (!inflater.finished()) {
                    throw new IllegalStateException("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i + " actual=" + i3);
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    public static long O(InputStream inputStream, int i) throws IOException {
        byte[] bArrM = M(inputStream, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j += ((long) (bArrM[i2] & 255)) << (i2 << 3);
        }
        return j;
    }

    public static void P(Drawable drawable, ColorStateList colorStateList) {
        drawable.setTintList(colorStateList);
    }

    public static void Q(Drawable drawable, PorterDuff.Mode mode) {
        drawable.setTintMode(mode);
    }

    public static int R(int i, int i2, CharSequence charSequence) {
        while (i < i2) {
            char cCharAt = charSequence.charAt(i);
            if (cCharAt != '\t' && cCharAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static int S(int i, int i2, CharSequence charSequence) {
        while (i >= i2) {
            char cCharAt = charSequence.charAt(i);
            if (cCharAt != '\t' && cCharAt != ' ') {
                return i;
            }
            i--;
        }
        return i2 - 1;
    }

    public static final void T(god godVar, float f, float f2, float f3, int i, float f4, float f5) {
        int i2 = i << 1;
        for (int i3 = 0; i3 < i2; i3++) {
            float f6 = i3 % 2 == 0 ? f3 : f3 * f4;
            double d2 = ((((i3 * 180.0f) / i) + ((-90.0f) + f5)) * 3.1415927f) / 180.0f;
            float fCos = (((float) Math.cos(d2)) * f6) + f;
            float fSin = (f6 * ((float) Math.sin(d2))) + f2;
            if (i3 == 0) {
                godVar.e(fCos, fSin);
            } else {
                godVar.d(fCos, fSin);
            }
        }
        godVar.m();
    }

    public static final void V(float f, int i, hod hodVar) {
        Float fValueOf = Float.valueOf(0.45f);
        float f2 = 1.0f;
        Float fValueOf2 = Float.valueOf(1.0f);
        Float fValueOf3 = Float.valueOf(0.0f);
        mt0 mt0Var = hodVar.a;
        boolean z = mt0Var.e;
        int i2 = mt0Var.g;
        int i3 = 0;
        while (true) {
            float f3 = f2;
            if (i3 >= 4) {
                int i4 = i2;
                float fU = k2g.U(f, 0.25f, 1) * 1.2f;
                hodVar.r();
                hodVar.y(0.0f, fU);
                hodVar.n(k2g.V(f, 0, 6) * f3, 50.0f, 106.0f);
                float fU2 = k2g.U(f, 0.0f, 3);
                float fU3 = k2g.U(f, -0.15f, 3);
                float fU4 = k2g.U(f, -0.3f, 3);
                float fU5 = k2g.U(f, -0.45f, 3);
                float fU6 = k2g.U(f, -0.2f, 3);
                int i5 = mt0Var.a;
                hod.g(hodVar, i5, 0.0f, hodVar.j(30.0f, 82.0f, 100.0f, 56.0f, fValueOf3, Integer.valueOf(i5), fValueOf, Integer.valueOf(i4), fValueOf2, Integer.valueOf(mt0Var.h)), new h22(fU6, fU2, fU3, fU4, fU5, (byte) 0), 2);
                int i6 = mt0Var.h;
                hod.g(hodVar, i6, 0.0f, hodVar.j(70.0f, 72.0f, 96.0f, 40.0f, fValueOf3, Integer.valueOf(dbg.f0(0.3f, i6, -14018744)), fValueOf2, Integer.valueOf(i4)), new c22(fU5, fU4, (byte) 13), 2);
                hod.x(hodVar, -2848, 1.2f, 0.45f, null, new c22(fU5, fU4, (byte) 14), 8);
                hod.x(hodVar, mt0Var.h, 1.6f, 0.4f, null, new p30(fU3, fU4, fU6, (byte) 24), 8);
                u6e.B(52.0f, -13875532, dbg.f0(0.45f, -13875532, -14018744), hodVar);
                hod.g(hodVar, -14020, 0.0f, hodVar.l(33.0f, 79.0f, 40.0f, fValueOf3, -3656, Float.valueOf(0.3f), -14020, fValueOf2, -4161508), new g22((byte) 21), 2);
                hod.b(hodVar, 50.0f, 90.0f, 7.5f, -11835434, 0.0f, hodVar.l(47.0f, 87.0f, 9.0f, fValueOf3, -8744208, fValueOf2, -14008674), 16);
                hod.g(hodVar, -14020, 0.0f, hodVar.j(42.0f, 96.0f, 56.0f, 84.0f, fValueOf3, -1013220, fValueOf2, -3920), new g22((byte) 22), 2);
                hod.a(hodVar, new float[]{50.0f, 21.0f, 76.0f, 32.0f, 82.0f, 54.0f, 76.0f, 66.0f, 26.0f, 66.0f, 20.0f, 54.0f, 24.0f, 32.0f}, mt0Var.g, 0.0f, null, 28);
                u6e.E(hodVar, 52.0f);
                hod.g(hodVar, -14669986, 0.0f, hodVar.j(30.0f, 43.0f, 66.0f, 64.0f, fValueOf3, -12958048, fValueOf2, -14669986), new g22((byte) 23), 2);
                hod.x(hodVar, -1, 1.0f, 0.3f, null, new g22((byte) 24), 8);
                u6e.D(hodVar, 52.0f, i, f, mt0Var.g, null, 432);
                float fU7 = k2g.U(f, 0.1f, 3) * 2.0f;
                float fU8 = k2g.U(f, 0.3f, 3) * 2.0f;
                hod.p(hodVar, new float[]{22.0f, 56.0f, 19.0f, 42.0f, 25.0f, 28.0f, 37.0f, 19.0f, 52.0f, 16.0f, 66.0f, 18.0f, 90.0f + fU7, (fU7 * 0.5f) + 14.0f, 74.0f, 27.0f, 96.0f + fU8, (fU8 * 0.5f) + 30.0f, 79.0f, 38.0f, (k2g.U(f, 0.5f, 3) * 1.6f) + 92.0f, 47.0f, 78.0f, 49.0f, 77.0f, 58.0f, 73.0f, 45.0f, 68.0f, 52.0f, 62.0f, 41.0f, 56.0f, 49.0f, 50.0f, 39.0f, 43.0f, 47.0f, 38.0f, 39.0f, 31.0f, 50.0f, 28.0f, 46.0f}, 2.2f, mt0Var.a, 0.0f, hodVar.j(30.0f, 16.0f, 70.0f, 54.0f, fValueOf3, Integer.valueOf(mt0Var.i), fValueOf, Integer.valueOf(mt0Var.a), fValueOf2, Integer.valueOf(i4)), 8);
                hod.x(hodVar, -1, 1.8f, 0.5f, null, new g22((byte) 25), 8);
                u6e.c0(hodVar, 52.0f, 26.0f, i, f);
                hodVar.m();
                return;
            }
            float fB = k2g.B(f, i3 / 4.0f, 2);
            float f4 = (132.0f * fB) - 32.0f;
            float f5 = new float[]{18.0f, 36.0f, 58.0f, 80.0f}[i3];
            hodVar.k(f4, f5, new float[]{20.0f, 28.0f, 16.0f, 24.0f}[i3] + f4, f5, 2.0f, ((float) Math.sin(fB * 3.1415927f)) * (z != 0 ? 0.75f : 0.3f), z ? -1 : -14018744);
            i3++;
            z = z;
            f2 = f3;
            i2 = i2;
        }
    }

    public static final m58 W(String str) {
        Object next;
        str.getClass();
        ws4 ws4Var = m58.y;
        g2 g2VarE = tb2.e(ws4Var, ws4Var);
        do {
            if (!g2VarE.hasNext()) {
                next = null;
                break;
            }
            next = g2VarE.next();
        } while (!((m58) next).q.equals(str));
        m58 m58Var = (m58) next;
        return m58Var == null ? m58.t : m58Var;
    }

    public static final s58 X(String str) {
        Object next;
        str.getClass();
        ws4 ws4Var = s58.v;
        g2 g2VarE = tb2.e(ws4Var, ws4Var);
        do {
            if (!g2VarE.hasNext()) {
                next = null;
                break;
            }
            next = g2VarE.next();
        } while (!((s58) next).q.equals(str));
        s58 s58Var = (s58) next;
        return s58Var == null ? s58.t : s58Var;
    }

    public static final t58 Y(String str) {
        Object next;
        str.getClass();
        ws4 ws4Var = t58.w;
        g2 g2VarE = tb2.e(ws4Var, ws4Var);
        do {
            if (!g2VarE.hasNext()) {
                next = null;
                break;
            }
            next = g2VarE.next();
        } while (!((t58) next).q.equals(str));
        t58 t58Var = (t58) next;
        return t58Var == null ? t58.t : t58Var;
    }

    public static final long Z(long j, long j2) {
        int iE;
        int iG = h5h.g(j);
        int iF = h5h.f(j);
        if ((h5h.g(j2) < h5h.f(j)) && (h5h.g(j) < h5h.f(j2))) {
            if (h5h.a(j2, j)) {
                iG = h5h.g(j2);
                iF = iG;
            } else {
                if (h5h.a(j, j2)) {
                    iE = h5h.e(j2);
                } else {
                    int iG2 = h5h.g(j2);
                    if (iG >= h5h.f(j2) || iG2 > iG) {
                        iF = h5h.g(j2);
                    } else {
                        iG = h5h.g(j2);
                        iE = h5h.e(j2);
                    }
                }
                iF -= iE;
            }
        } else if (iF > h5h.g(j2)) {
            iG -= h5h.e(j2);
            iE = h5h.e(j2);
            iF -= iE;
        }
        return ual.c(iG, iF);
    }

    public static final void a(int i, et5 et5Var, et5 et5Var2, uu5 uu5Var, boolean z) {
        boolean z2;
        f0d f0dVarW;
        iz1 iz1Var;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1293132810);
        int i2 = (uu5Var2.i(et5Var) ? 4 : 2) | i | (uu5Var2.i(et5Var2) ? 32 : 16);
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            if (et5Var == null && et5Var2 == null) {
                f0dVarW = uu5Var2.w();
                if (f0dVarW == null) {
                    return;
                } else {
                    iz1Var = new iz1(et5Var, et5Var2, z, i, (byte) 0);
                }
            } else {
                z2 = z;
                Object objT = uu5Var2.T();
                jy1 jy1Var = a13.a;
                if (objT == jy1Var) {
                    objT = tl8.B(Boolean.FALSE);
                    uu5Var2.t0(objT);
                }
                e4a e4aVar = (e4a) objT;
                wa9 wa9VarC = tn1.c(xe8.u, false);
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                sr9 sr9VarP = pr9.q;
                sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarP);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(ci7.l0);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(akd.y, uu5Var2, wa9VarC);
                tl8.P(akd.x, uu5Var2, scbVarM);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF0);
                Object objT2 = uu5Var2.T();
                if (objT2 == jy1Var) {
                    objT2 = new rd(e4aVar, (byte) 19);
                    uu5Var2.t0(objT2);
                }
                et5 et5Var3 = (et5) objT2;
                if (z2) {
                    sr9VarP = ttf.p(sr9VarP, 32.0f);
                }
                ick.g(et5Var3, sr9VarP, false, null, null, null, ul8.N(-87529062, new x10((byte) 3, z2), uu5Var2), uu5Var, 1572870, 60);
                uu5Var2 = uu5Var;
                boolean zBooleanValue = ((Boolean) e4aVar.getValue()).booleanValue();
                Object objT3 = uu5Var2.T();
                if (objT3 == jy1Var) {
                    objT3 = new rd(e4aVar, (byte) 20);
                    uu5Var2.t0(objT3);
                }
                cz1.e(zBooleanValue, (et5) objT3, null, 0L, ul8.N(1684752529, new qa0(et5Var, et5Var2, e4aVar, false, (byte) 5), uu5Var2), uu5Var2, 24624);
                uu5Var2.r(true);
            }
            f0dVarW.d = iz1Var;
        }
        z2 = z;
        uu5Var2.b0();
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            iz1Var = new iz1(et5Var, et5Var2, z2, i, (byte) 1);
            f0dVarW.d = iz1Var;
        }
    }

    public static final rrc a0(rrc rrcVar, rb9 rb9Var) {
        if (rb9Var == null) {
            return rrcVar;
        }
        String str = rrcVar.c;
        if (str == null) {
            str = rb9Var.m;
        }
        String str2 = str;
        String str3 = rrcVar.d;
        if (str3 == null) {
            str3 = rb9Var.n;
        }
        String str4 = rrcVar.a;
        String str5 = rrcVar.b;
        int i = rrcVar.e;
        boolean z = rrcVar.f;
        Integer num = rrcVar.g;
        boolean z2 = rrcVar.h;
        str4.getClass();
        str5.getClass();
        return new rrc(str4, str5, str2, str3, i, z, num, z2);
    }

    public static final void b(final String str, final String str2, final String str3, final Integer num, final String str4, final gt5 gt5Var, final boolean z, final et5 et5Var, final et5 et5Var2, final wh9 wh9Var, final Integer num2, final String str5, final String str6, uu5 uu5Var, final int i) {
        str.getClass();
        str4.getClass();
        gt5Var.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(795057561);
        int i2 = (uu5Var.g(str) ? 4 : 2) | i | (uu5Var.g(str2) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(str3) ? 256 : 128;
        }
        int i3 = i2 | (uu5Var.g(num) ? 2048 : 1024) | (uu5Var.g(str4) ? 16384 : 8192) | (uu5Var.i(gt5Var) ? 131072 : 65536) | (uu5Var.h(z) ? 1048576 : 524288) | (uu5Var.i(et5Var) ? 8388608 : 4194304) | (uu5Var.i(et5Var2) ? 67108864 : 33554432);
        if ((i & 805306368) == 0) {
            i3 |= uu5Var.e(wh9Var == null ? -1 : wh9Var.ordinal()) ? 536870912 : 268435456;
        }
        int i4 = uu5Var.g(num2) ? 4 : 2;
        int i5 = 16;
        if (uu5Var.g(str5)) {
            i5 = 32;
        }
        int i6 = i4 | i5 | (uu5Var.g(str6) ? 256 : 128);
        int i7 = i3;
        if (uu5Var.Y(i7 & 1, ((i3 & 306783379) == 306783378 && (i6 & 147) == 146) ? false : true)) {
            String strR = e77.R(wh9Var, num2, str2, str5, uu5Var, ((i6 << 6) & 7168) | ((i7 >> 27) & 14) | ((i6 << 3) & 112) | ((i7 << 3) & 896));
            boolean z2 = ((i7 & 3670016) == 1048576) | ((i7 & 234881024) == 67108864);
            Object objT = uu5Var.T();
            if (z2 || objT == a13.a) {
                objT = new k20((byte) 1, et5Var2, z);
                uu5Var.t0(objT);
            }
            qf2.a((et5) objT, null, null, 0L, null, null, null, ul8.N(2054241504, new a62(str6, et5Var, z, str4, gt5Var, strR, str, str3, num), uu5Var), uu5Var, 12582912, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: b62
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i | 1);
                    jz1.b(str, str2, str3, num, str4, gt5Var, z, et5Var, et5Var2, wh9Var, num2, str5, str6, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final e0d b0(e0d e0dVar, rb9 rb9Var) {
        if (rb9Var == null) {
            return e0dVar;
        }
        String str = e0dVar.c;
        if (str == null) {
            str = rb9Var.m;
        }
        String str2 = str;
        String str3 = e0dVar.d;
        if (str3 == null) {
            str3 = rb9Var.n;
        }
        String str4 = e0dVar.a;
        String str5 = e0dVar.b;
        String str6 = e0dVar.e;
        boolean z = e0dVar.f;
        Integer num = e0dVar.g;
        boolean z2 = e0dVar.h;
        str4.getClass();
        str5.getClass();
        return new e0d(str4, str5, str2, str3, str6, z, num, z2);
    }

    public static final void c(int i, uu5 uu5Var) {
        uu5 uu5Var2;
        uu5Var.k0(344450381);
        if (uu5Var.Y(i & 1, i != 0)) {
            uu5Var2 = uu5Var;
            r4c.a(ttf.p(pr9.q, 18.0f), ((pl8) uu5Var.k(sl8.a)).a.b, 2.0f, 0L, 0, 0.0f, uu5Var2, 384, 56);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nz(i, (byte) 21);
        }
    }

    public static final void c0(float f, int i, hod hodVar) {
        float fSin;
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        mt0 mt0Var = hodVar.a;
        int i2 = mt0Var.i;
        hod.g(hodVar, mt0Var.e ? -5720 : -1529542, 0.85f, null, new e22(f, (byte) 20), 4);
        hodVar.r();
        hodVar.n(k2g.V(f, 0, 6) * 1.4f, 50.0f, 106.0f);
        u6e.B(57.0f, -12898410, dbg.f0(0.35f, -12898410, -14018744), hodVar);
        hod.x(hodVar, -14020, 1.4f, 0.0f, null, new g22((byte) 27), 12);
        hod.b(hodVar, 50.0f, 91.0f, 3.6f, -14020, 0.0f, hodVar.l(48.6f, 89.6f, 4.4f, fValueOf2, -1, Float.valueOf(0.45f), -14020, fValueOf, -4031982), 16);
        hod.b(hodVar, 50.0f, 91.0f, 1.8f, mt0Var.a, 0.0f, hodVar.l(49.4f, 90.3f, 2.2f, fValueOf2, Integer.valueOf(i2), fValueOf, Integer.valueOf(mt0Var.h)), 16);
        hod.a(hodVar, new float[]{50.0f, 27.0f, 76.0f, 35.0f, 82.0f, 59.0f, 81.0f, 79.0f, 72.0f, 87.0f, 28.0f, 87.0f, 19.0f, 79.0f, 18.0f, 59.0f, 24.0f, 35.0f}, mt0Var.g, 0.0f, null, 28);
        u6e.E(hodVar, 57.0f);
        u6e.D(hodVar, 57.0f, i, f, 0, null, 312);
        hod.p(hodVar, new float[]{20.0f, 40.0f, 16.0f, 62.0f, 21.0f, 82.0f, 27.0f, 66.0f, 26.5f, 53.0f, 32.0f, 50.5f, 38.0f, 44.0f, 42.0f, 52.0f, 50.0f, 44.0f, 56.0f, 51.0f, 63.0f, 44.0f, 69.0f, 52.0f, 73.0f, 47.0f, 73.5f, 66.0f, 79.0f, 82.0f, 84.0f, 62.0f, 80.0f, 40.0f}, 2.4f, mt0Var.a, 0.0f, hodVar.j(30.0f, 36.0f, 70.0f, 84.0f, fValueOf2, Integer.valueOf(i2), Float.valueOf(0.4f), Integer.valueOf(mt0Var.a), fValueOf, Integer.valueOf(mt0Var.g)), 8);
        hodVar.d(50.0f, 47.0f, 27.0f, 4.5f, -14018744, 0.35f, hodVar.h(50.0f, 47.0f, 27.0f, 1.0f, -14018744));
        hodVar.r();
        hodVar.n((k2g.U(f, -0.12f, 1) * 1.2f) - 4.0f, 50.0f, 41.0f);
        hod.e(hodVar, 50.0f, 41.0f, 33.0f, 6.6f, -12307280, 0.0f, hodVar.j(24.0f, 35.0f, 70.0f, 48.0f, fValueOf2, -8688400, Float.valueOf(0.5f), -12307280, fValueOf, -14805160), 32);
        float fC = b3.c(f, -0.2f, 1.6f, 77.0f, 2);
        float fC2 = b3.c(f, -0.1f, 3.0f, 22.0f, 2);
        hod.g(hodVar, -12307280, 0.0f, hodVar.j(34.0f, 14.0f, 70.0f, 40.0f, fValueOf2, -8688400, Float.valueOf(0.55f), -12307280, fValueOf, -14805160), new c22(fC, fC2, (byte) 17), 2);
        hod.g(hodVar, -14020, 0.0f, null, new e22(b3.d(f, 0.5f, 0.5f, 3, 4), (byte) 22), 6);
        hod.x(hodVar, -14020, 3.0f, 0.0f, hodVar.j(32.0f, 38.0f, 68.0f, 38.0f, fValueOf2, -8054, fValueOf, -3110374), new i22((byte) 12), 4);
        hod.v(hodVar, fC + 1.0f, 3.0f + fC2, 2.8f, -14020, k2g.U(f, -0.3f, 2) * 15.0f, hodVar.l(fC, fC2 + 2.0f, 3.2f, fValueOf2, -1, fValueOf, -14020), 48);
        hodVar.m();
        float fCos = 25.0f + (((float) Math.cos(k2g.L(f, 2, 4))) * 0.8f);
        float fSin2 = 88.0f + (((float) Math.sin(k2g.L(f, 2, 4))) * 0.8f);
        double dU = (((k2g.U(f, 0.25f, 2) * 5.0f) - 100.0f) * 3.1415927f) / 180.0f;
        float fCos2 = (((float) Math.cos(dU)) * 25.0f) + fCos;
        float fSin3 = (((float) Math.sin(dU)) * 25.0f) + fSin2;
        hod.x(hodVar, -11916254, 2.4f, 0.0f, null, new it0(fCos, fSin2, fCos2, fSin3, (byte) 6), 12);
        hod.e(hodVar, fCos, fSin2, 3.4f, 3.8f, mt0Var.b, 0.0f, hodVar.l(fCos - 1.0f, fSin2 - 1.0f, 4.2f, fValueOf2, Integer.valueOf(mt0Var.k), fValueOf, Integer.valueOf(mt0Var.b)), 32);
        hod.g(hodVar, -12898410, 0.0f, hodVar.j(18.0f, 90.0f, 34.0f, 104.0f, fValueOf2, Integer.valueOf(dbg.f0(0.22f, -12898410, -1)), fValueOf, Integer.valueOf(dbg.f0(0.3f, -12898410, -14018744))), new i22((byte) 13), 2);
        hod.x(hodVar, -14020, 1.5f, 0.0f, null, new i22((byte) 14), 12);
        float fB = k2g.B(f, 0.57f, 2);
        float f2 = fB / 0.55f;
        float f3 = f2 > 1.0f ? 1.0f : f2;
        float f4 = (fB - 0.45f) / 0.55f;
        float f5 = f4 >= 0.0f ? f4 : 0.0f;
        float fMin = Math.min(1.0f, Math.min(fB / 0.1f, (1.0f - fB) / 0.14f));
        float[] fArr = new float[24];
        for (int i3 = 0; i3 < 24; i3++) {
            float f6 = (((f3 - f5) * (i3 / 2)) / 11.0f) + f5;
            float f7 = 34.0f * f6;
            float f8 = f6 * 6.2831855f;
            if (i3 % 2 == 0) {
                double d2 = f8;
                fSin = (((f7 - (((float) Math.sin(d2)) * 7.5f)) * 0.3f) + fCos2) - (((1.0f - ((float) Math.cos(d2))) * 7.5f) * 0.954f);
            } else {
                double d3 = f8;
                fSin = (fSin3 - ((f7 - (((float) Math.sin(d3)) * 7.5f)) * 0.954f)) - (((1.0f - ((float) Math.cos(d3))) * 7.5f) * 0.3f);
            }
            fArr[i3] = fSin;
        }
        hod.x(hodVar, -14020, 3.6f, fMin * 0.4f, null, new y02(fArr, (byte) 15), 8);
        hod.x(hodVar, -2344, 1.3f, fMin, null, new y02(fArr, (byte) 16), 8);
        hod.b(hodVar, fCos2, fSin3, 6.0f, -14020, 0.0f, hodVar.h(fCos2, fSin3, 6.0f, 0.75f, -8054), 16);
        hodVar.t(fCos2, fSin3, b3.d(f, 0.6f, 3.2f, 4, 4), 1.0f, -1);
        float f9 = 34.0f * f3;
        double d4 = f3 * 6.2831855f;
        hodVar.t((((f9 - (((float) Math.sin(d4)) * 7.5f)) * 0.3f) + fCos2) - (((1.0f - ((float) Math.cos(d4))) * 7.5f) * 0.954f), (fSin3 - ((f9 - (((float) Math.sin(d4)) * 7.5f)) * 0.954f)) - (((1.0f - ((float) Math.cos(d4))) * 7.5f) * 0.3f), 2.6f, fMin, -1);
        u6e.c0(hodVar, 57.0f, 26.0f, i, f);
        hodVar.m();
    }

    public static final void d(vx5 vx5Var, mf5 mf5Var, uu5 uu5Var, int i) {
        uu5Var.k0(-525156579);
        if ((((uu5Var.g(vx5Var) ? 4 : 2) | i | (uu5Var.i(mf5Var) ? 32 : 16)) & 19) == 18 && uu5Var.G()) {
            uu5Var.b0();
        } else {
            uu5Var.d0();
            if ((i & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = fg2.z;
                uu5Var.t0(objT);
            }
            et5 et5Var = (et5) ((fu5) objT);
            uu5Var.j0(-1115894518);
            uu5Var.j0(1886828752);
            if (!(uu5Var.a instanceof cd0)) {
                ayc.K();
                throw null;
            }
            uu5Var.g0();
            if (uu5Var.T) {
                uu5Var.l(new eg2(et5Var, (byte) 0));
            } else {
                uu5Var.w0();
            }
            tl8.P(new nz((byte) 23), uu5Var, vx5Var);
            tl8.P(new nz((byte) 24), uu5Var, mf5Var);
            uu5Var.r(true);
            uu5Var.r(false);
            uu5Var.r(false);
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bd2(vx5Var, mf5Var, i, (byte) 15);
        }
    }

    public static void d0(OutputStream outputStream, long j, int i) throws IOException {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((j >> (i2 << 3)) & 255);
        }
        outputStream.write(bArr);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0218  */
    /* JADX WARN: Code duplicated, block: B:105:0x024d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0251  */
    /* JADX WARN: Code duplicated, block: B:109:0x0264 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:113:0x027f  */
    /* JADX WARN: Code duplicated, block: B:116:0x031d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0338  */
    /* JADX WARN: Code duplicated, block: B:120:0x0362  */
    /* JADX WARN: Code duplicated, block: B:123:0x036e  */
    /* JADX WARN: Code duplicated, block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:59:0x009f  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:79:0x0122  */
    /* JADX WARN: Code duplicated, block: B:82:0x0170  */
    /* JADX WARN: Code duplicated, block: B:83:0x0174  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:98:0x01f9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:99:0x01fb  */
    public static final void e(String str, String str2, sr9 sr9Var, Integer num, cz2 cz2Var, cz2 cz2Var2, uu5 uu5Var, int i, int i2) {
        int i3;
        sr9 sr9Var2;
        int i4;
        Integer num2;
        int i5;
        int i6;
        cz2 cz2Var3;
        int i7;
        boolean z;
        sr9 sr9Var3;
        Integer num3;
        cz2 cz2Var4;
        f0d f0dVarW;
        pr9 pr9Var;
        sr9 sr9Var4;
        cz2 cz2Var5;
        cz2 cz2Var6;
        tj2 tj2Var;
        boolean zContains;
        float f;
        int i8;
        boolean z2;
        za7 za7Var;
        aid aidVar;
        int i9;
        boolean z3;
        boolean z4;
        Object objT;
        jy1 jy1Var;
        Object objT2;
        String str3;
        cz2 cz2Var7;
        boolean z5;
        int i10;
        uu5 uu5Var2 = uu5Var;
        str2.getClass();
        uu5Var2.k0(-1159715644);
        if ((i & 6) == 0) {
            i3 = (uu5Var2.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var2.g(str2) ? 32 : 16;
        }
        int i11 = i2 & 4;
        if (i11 == 0) {
            if ((i & 384) == 0) {
                sr9Var2 = sr9Var;
                i3 |= uu5Var2.g(sr9Var2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    num2 = num;
                    if (uu5Var2.g(num2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        cz2Var3 = cz2Var;
                        if (uu5Var2.i(cz2Var3)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    if ((196608 & i) == 0) {
                        if (uu5Var2.i(cz2Var2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i3 |= i10;
                    }
                    if ((74899 & i3) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (uu5Var2.Y(i3 & 1, z)) {
                        pr9Var = pr9.q;
                        if (i11 != 0) {
                            sr9Var4 = pr9Var;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i4 != 0) {
                            num2 = null;
                        }
                        if (i6 != 0) {
                            cz2Var5 = d77.w;
                        } else {
                            cz2Var5 = cz2Var3;
                        }
                        wzi wziVarA = zl9.a(uu5Var2);
                        Integer num4 = num2;
                        cz2Var6 = cz2Var5;
                        tj2Var = (tj2) d26.R(r1d.a(tj2.class), wziVarA, null, (szi) uu5Var2.k(zl9.a), v76.I(wziVarA), uu5Var2);
                        zContains = ((Set) zsk.B(tj2Var.c, uu5Var2).getValue()).contains(str);
                        boolean z6 = !zContains;
                        if (zContains) {
                            f = -90.0f;
                        } else {
                            f = 0.0f;
                        }
                        i8 = i3;
                        zz zzVarB = b00.b(f, ayc.o0(200, 0, null, 6), "sectionChevron", null, uu5Var, 3072, 20);
                        sr9 sr9VarG0 = leg.G0(ttf.f(sr9Var4, 1.0f), 16.0f, ((cf4) b00.a(zContains ? 8.0f : 16.0f, ayc.o0(200, 0, null, 6), "sectionPadding", uu5Var, 384, 8).getValue()).q);
                        bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                        int iHashCode = Long.hashCode(uu5Var.U);
                        scb scbVarM = uu5Var.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
                        u03.d.getClass();
                        uu5Var.m0();
                        z2 = uu5Var.T;
                        za7Var = ci7.l0;
                        if (z2) {
                            uu5Var.l(za7Var);
                        } else {
                            uu5Var.w0();
                        }
                        e00 e00Var = akd.y;
                        tl8.P(e00Var, uu5Var, bo2VarA);
                        e00 e00Var2 = akd.x;
                        tl8.P(e00Var2, uu5Var, scbVarM);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        e00 e00Var3 = akd.z;
                        tl8.P(e00Var3, uu5Var, numValueOf);
                        tl8.K(uu5Var);
                        e00 e00Var4 = akd.w;
                        tl8.P(e00Var4, uu5Var, sr9VarF0);
                        qg1 qg1Var = xe8.E;
                        ce0 ce0Var = jn4.a;
                        xhd xhdVarA = uhd.a(ce0Var, qg1Var, uu5Var, 48);
                        int iHashCode2 = Long.hashCode(uu5Var.U);
                        scb scbVarM2 = uu5Var.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var, pr9Var);
                        uu5Var.m0();
                        sr9 sr9Var5 = sr9Var4;
                        if (uu5Var.T) {
                            uu5Var.l(za7Var);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(e00Var, uu5Var, xhdVarA);
                        tl8.P(e00Var2, uu5Var, scbVarM2);
                        tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
                        tl8.P(e00Var4, uu5Var, sr9VarF1);
                        aidVar = aid.a;
                        sr9 sr9VarB = aidVar.b(1.0f, pr9Var, true);
                        if (zContains) {
                            i9 = R.string.expand;
                        } else {
                            i9 = R.string.collapse;
                        }
                        String strD0 = ual.d0(i9, uu5Var);
                        boolean zI = uu5Var.i(tj2Var);
                        if ((i8 & 14) == 4) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = zI | z3;
                        objT = uu5Var.T();
                        jy1Var = a13.a;
                        if (z4 || objT == jy1Var) {
                            objT = new m12(tj2Var, str, (byte) 3);
                            uu5Var.t0(objT);
                        }
                        sr9 sr9VarQ = ayc.q(sr9VarB, false, strD0, null, (et5) objT, 13);
                        objT2 = uu5Var.T();
                        if (objT2 == jy1Var) {
                            objT2 = new v52((byte) 8);
                            uu5Var.t0(objT2);
                        }
                        sr9 sr9VarH0 = leg.H0(a8e.b(sr9VarQ, false, (gt5) objT2), 0.0f, 8.0f, 1);
                        xhd xhdVarA2 = uhd.a(ce0Var, qg1Var, uu5Var, 48);
                        int iHashCode3 = Long.hashCode(uu5Var.U);
                        scb scbVarM3 = uu5Var.m();
                        sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarH0);
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(za7Var);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(e00Var, uu5Var, xhdVarA2);
                        tl8.P(e00Var2, uu5Var, scbVarM3);
                        tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
                        tl8.P(e00Var4, uu5Var, sr9VarF2);
                        if (zContains || num4 == null || num4.intValue() <= 0) {
                            str3 = str2;
                        } else {
                            str3 = str2 + " · " + num4;
                        }
                        zk4 zk4Var = sl8.a;
                        r4h.b(str3, null, ((pl8) uu5Var.k(zk4Var)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.h, uu5Var, 1572864, 0, 131002);
                        uu5Var2 = uu5Var;
                        rs6.a(qt.A(), null, aab.n0(ttf.p(leg.J0(pr9Var, 4.0f, 0.0f, 0.0f, 0.0f, 14), 20.0f), ((Number) zzVarB.getValue()).floatValue()), ((pl8) uu5Var2.k(zk4Var)).a.s, uu5Var2, 48, 0);
                        ayc.k(uu5Var2, aidVar.b(1.0f, pr9Var, true));
                        uu5Var2.r(true);
                        if (zContains) {
                            cz2Var7 = cz2Var6;
                            z5 = false;
                            uu5Var2.i0(768537528);
                        } else {
                            uu5Var2.i0(994622548);
                            cz2Var7 = cz2Var6;
                            cz2Var7.g(aidVar, uu5Var2, Integer.valueOf(6 | ((i8 >> 9) & 112)));
                            z5 = false;
                        }
                        uu5Var2.r(z5);
                        byte b2 = 1;
                        uu5Var2.r(true);
                        hz1.h(z6, null, ul8.N(-29975457, new i20(cz2Var2, b2), uu5Var2), uu5Var2, 384);
                        uu5Var2.r(true);
                        cz2Var4 = cz2Var7;
                        num3 = num4;
                        sr9Var3 = sr9Var5;
                    } else {
                        uu5Var2.b0();
                        sr9Var3 = sr9Var2;
                        num3 = num2;
                        cz2Var4 = cz2Var3;
                    }
                    f0dVarW = uu5Var2.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new t20(str, str2, sr9Var3, num3, cz2Var4, cz2Var2, i, i2);
                    }
                }
                i3 |= 24576;
                cz2Var3 = cz2Var;
                if ((196608 & i) == 0) {
                    if (uu5Var2.i(cz2Var2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (uu5Var2.Y(i3 & 1, z)) {
                    pr9Var = pr9.q;
                    if (i11 != 0) {
                        sr9Var4 = pr9Var;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i4 != 0) {
                        num2 = null;
                    }
                    if (i6 != 0) {
                        cz2Var5 = d77.w;
                    } else {
                        cz2Var5 = cz2Var3;
                    }
                    wzi wziVarA2 = zl9.a(uu5Var2);
                    Integer num5 = num2;
                    cz2Var6 = cz2Var5;
                    tj2Var = (tj2) d26.R(r1d.a(tj2.class), wziVarA2, null, (szi) uu5Var2.k(zl9.a), v76.I(wziVarA2), uu5Var2);
                    zContains = ((Set) zsk.B(tj2Var.c, uu5Var2).getValue()).contains(str);
                    boolean z7 = !zContains;
                    if (zContains) {
                        f = 0.0f;
                    } else {
                        f = -90.0f;
                    }
                    i8 = i3;
                    zz zzVarB2 = b00.b(f, ayc.o0(200, 0, null, 6), "sectionChevron", null, uu5Var, 3072, 20);
                    sr9 sr9VarG1 = leg.G0(ttf.f(sr9Var4, 1.0f), 16.0f, ((cf4) b00.a(zContains ? 8.0f : 16.0f, ayc.o0(200, 0, null, 6), "sectionPadding", uu5Var, 384, 8).getValue()).q);
                    bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                    int iHashCode4 = Long.hashCode(uu5Var.U);
                    scb scbVarM4 = uu5Var.m();
                    sr9 sr9VarF3 = v7h.f0(uu5Var, sr9VarG1);
                    u03.d.getClass();
                    uu5Var.m0();
                    z2 = uu5Var.T;
                    za7Var = ci7.l0;
                    if (z2) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    e00 e00Var5 = akd.y;
                    tl8.P(e00Var5, uu5Var, bo2VarA2);
                    e00 e00Var6 = akd.x;
                    tl8.P(e00Var6, uu5Var, scbVarM4);
                    Integer numValueOf2 = Integer.valueOf(iHashCode4);
                    e00 e00Var7 = akd.z;
                    tl8.P(e00Var7, uu5Var, numValueOf2);
                    tl8.K(uu5Var);
                    e00 e00Var8 = akd.w;
                    tl8.P(e00Var8, uu5Var, sr9VarF3);
                    qg1 qg1Var2 = xe8.E;
                    ce0 ce0Var2 = jn4.a;
                    xhd xhdVarA3 = uhd.a(ce0Var2, qg1Var2, uu5Var, 48);
                    int iHashCode5 = Long.hashCode(uu5Var.U);
                    scb scbVarM5 = uu5Var.m();
                    sr9 sr9VarF4 = v7h.f0(uu5Var, pr9Var);
                    uu5Var.m0();
                    sr9 sr9Var6 = sr9Var4;
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var5, uu5Var, xhdVarA3);
                    tl8.P(e00Var6, uu5Var, scbVarM5);
                    tb2.x(iHashCode5, uu5Var, e00Var7, uu5Var);
                    tl8.P(e00Var8, uu5Var, sr9VarF4);
                    aidVar = aid.a;
                    sr9 sr9VarB2 = aidVar.b(1.0f, pr9Var, true);
                    if (zContains) {
                        i9 = R.string.collapse;
                    } else {
                        i9 = R.string.expand;
                    }
                    String strD1 = ual.d0(i9, uu5Var);
                    boolean zI2 = uu5Var.i(tj2Var);
                    if ((i8 & 14) == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zI2 | z3;
                    objT = uu5Var.T();
                    jy1Var = a13.a;
                    if (z4) {
                        objT = new m12(tj2Var, str, (byte) 3);
                        uu5Var.t0(objT);
                    } else {
                        objT = new m12(tj2Var, str, (byte) 3);
                        uu5Var.t0(objT);
                    }
                    sr9 sr9VarQ2 = ayc.q(sr9VarB2, false, strD1, null, (et5) objT, 13);
                    objT2 = uu5Var.T();
                    if (objT2 == jy1Var) {
                        objT2 = new v52((byte) 8);
                        uu5Var.t0(objT2);
                    }
                    sr9 sr9VarH1 = leg.H0(a8e.b(sr9VarQ2, false, (gt5) objT2), 0.0f, 8.0f, 1);
                    xhd xhdVarA4 = uhd.a(ce0Var2, qg1Var2, uu5Var, 48);
                    int iHashCode6 = Long.hashCode(uu5Var.U);
                    scb scbVarM6 = uu5Var.m();
                    sr9 sr9VarF5 = v7h.f0(uu5Var, sr9VarH1);
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var5, uu5Var, xhdVarA4);
                    tl8.P(e00Var6, uu5Var, scbVarM6);
                    tb2.x(iHashCode6, uu5Var, e00Var7, uu5Var);
                    tl8.P(e00Var8, uu5Var, sr9VarF5);
                    if (zContains) {
                        str3 = str2;
                    } else {
                        str3 = str2;
                    }
                    zk4 zk4Var2 = sl8.a;
                    r4h.b(str3, null, ((pl8) uu5Var.k(zk4Var2)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var2)).b.h, uu5Var, 1572864, 0, 131002);
                    uu5Var2 = uu5Var;
                    rs6.a(qt.A(), null, aab.n0(ttf.p(leg.J0(pr9Var, 4.0f, 0.0f, 0.0f, 0.0f, 14), 20.0f), ((Number) zzVarB2.getValue()).floatValue()), ((pl8) uu5Var2.k(zk4Var2)).a.s, uu5Var2, 48, 0);
                    ayc.k(uu5Var2, aidVar.b(1.0f, pr9Var, true));
                    uu5Var2.r(true);
                    if (zContains) {
                        uu5Var2.i0(994622548);
                        cz2Var7 = cz2Var6;
                        cz2Var7.g(aidVar, uu5Var2, Integer.valueOf(6 | ((i8 >> 9) & 112)));
                        z5 = false;
                    } else {
                        cz2Var7 = cz2Var6;
                        z5 = false;
                        uu5Var2.i0(768537528);
                    }
                    uu5Var2.r(z5);
                    byte b3 = 1;
                    uu5Var2.r(true);
                    hz1.h(z7, null, ul8.N(-29975457, new i20(cz2Var2, b3), uu5Var2), uu5Var2, 384);
                    uu5Var2.r(true);
                    cz2Var4 = cz2Var7;
                    num3 = num5;
                    sr9Var3 = sr9Var6;
                } else {
                    uu5Var2.b0();
                    sr9Var3 = sr9Var2;
                    num3 = num2;
                    cz2Var4 = cz2Var3;
                }
                f0dVarW = uu5Var2.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new t20(str, str2, sr9Var3, num3, cz2Var4, cz2Var2, i, i2);
                }
            }
            i3 |= 3072;
            num2 = num;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    cz2Var3 = cz2Var;
                    if (uu5Var2.i(cz2Var3)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((196608 & i) == 0) {
                    if (uu5Var2.i(cz2Var2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (uu5Var2.Y(i3 & 1, z)) {
                    pr9Var = pr9.q;
                    if (i11 != 0) {
                        sr9Var4 = pr9Var;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i4 != 0) {
                        num2 = null;
                    }
                    if (i6 != 0) {
                        cz2Var5 = d77.w;
                    } else {
                        cz2Var5 = cz2Var3;
                    }
                    wzi wziVarA3 = zl9.a(uu5Var2);
                    Integer num6 = num2;
                    cz2Var6 = cz2Var5;
                    tj2Var = (tj2) d26.R(r1d.a(tj2.class), wziVarA3, null, (szi) uu5Var2.k(zl9.a), v76.I(wziVarA3), uu5Var2);
                    zContains = ((Set) zsk.B(tj2Var.c, uu5Var2).getValue()).contains(str);
                    boolean z8 = !zContains;
                    if (zContains) {
                        f = 0.0f;
                    } else {
                        f = -90.0f;
                    }
                    i8 = i3;
                    zz zzVarB3 = b00.b(f, ayc.o0(200, 0, null, 6), "sectionChevron", null, uu5Var, 3072, 20);
                    sr9 sr9VarG2 = leg.G0(ttf.f(sr9Var4, 1.0f), 16.0f, ((cf4) b00.a(zContains ? 8.0f : 16.0f, ayc.o0(200, 0, null, 6), "sectionPadding", uu5Var, 384, 8).getValue()).q);
                    bo2 bo2VarA3 = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                    int iHashCode7 = Long.hashCode(uu5Var.U);
                    scb scbVarM7 = uu5Var.m();
                    sr9 sr9VarF6 = v7h.f0(uu5Var, sr9VarG2);
                    u03.d.getClass();
                    uu5Var.m0();
                    z2 = uu5Var.T;
                    za7Var = ci7.l0;
                    if (z2) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    e00 e00Var9 = akd.y;
                    tl8.P(e00Var9, uu5Var, bo2VarA3);
                    e00 e00Var10 = akd.x;
                    tl8.P(e00Var10, uu5Var, scbVarM7);
                    Integer numValueOf3 = Integer.valueOf(iHashCode7);
                    e00 e00Var11 = akd.z;
                    tl8.P(e00Var11, uu5Var, numValueOf3);
                    tl8.K(uu5Var);
                    e00 e00Var12 = akd.w;
                    tl8.P(e00Var12, uu5Var, sr9VarF6);
                    qg1 qg1Var3 = xe8.E;
                    ce0 ce0Var3 = jn4.a;
                    xhd xhdVarA5 = uhd.a(ce0Var3, qg1Var3, uu5Var, 48);
                    int iHashCode8 = Long.hashCode(uu5Var.U);
                    scb scbVarM8 = uu5Var.m();
                    sr9 sr9VarF7 = v7h.f0(uu5Var, pr9Var);
                    uu5Var.m0();
                    sr9 sr9Var7 = sr9Var4;
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var9, uu5Var, xhdVarA5);
                    tl8.P(e00Var10, uu5Var, scbVarM8);
                    tb2.x(iHashCode8, uu5Var, e00Var11, uu5Var);
                    tl8.P(e00Var12, uu5Var, sr9VarF7);
                    aidVar = aid.a;
                    sr9 sr9VarB3 = aidVar.b(1.0f, pr9Var, true);
                    if (zContains) {
                        i9 = R.string.collapse;
                    } else {
                        i9 = R.string.expand;
                    }
                    String strD2 = ual.d0(i9, uu5Var);
                    boolean zI3 = uu5Var.i(tj2Var);
                    if ((i8 & 14) == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zI3 | z3;
                    objT = uu5Var.T();
                    jy1Var = a13.a;
                    if (z4) {
                        objT = new m12(tj2Var, str, (byte) 3);
                        uu5Var.t0(objT);
                    } else {
                        objT = new m12(tj2Var, str, (byte) 3);
                        uu5Var.t0(objT);
                    }
                    sr9 sr9VarQ3 = ayc.q(sr9VarB3, false, strD2, null, (et5) objT, 13);
                    objT2 = uu5Var.T();
                    if (objT2 == jy1Var) {
                        objT2 = new v52((byte) 8);
                        uu5Var.t0(objT2);
                    }
                    sr9 sr9VarH2 = leg.H0(a8e.b(sr9VarQ3, false, (gt5) objT2), 0.0f, 8.0f, 1);
                    xhd xhdVarA6 = uhd.a(ce0Var3, qg1Var3, uu5Var, 48);
                    int iHashCode9 = Long.hashCode(uu5Var.U);
                    scb scbVarM9 = uu5Var.m();
                    sr9 sr9VarF8 = v7h.f0(uu5Var, sr9VarH2);
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var9, uu5Var, xhdVarA6);
                    tl8.P(e00Var10, uu5Var, scbVarM9);
                    tb2.x(iHashCode9, uu5Var, e00Var11, uu5Var);
                    tl8.P(e00Var12, uu5Var, sr9VarF8);
                    if (zContains) {
                        str3 = str2;
                    } else {
                        str3 = str2;
                    }
                    zk4 zk4Var3 = sl8.a;
                    r4h.b(str3, null, ((pl8) uu5Var.k(zk4Var3)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var3)).b.h, uu5Var, 1572864, 0, 131002);
                    uu5Var2 = uu5Var;
                    rs6.a(qt.A(), null, aab.n0(ttf.p(leg.J0(pr9Var, 4.0f, 0.0f, 0.0f, 0.0f, 14), 20.0f), ((Number) zzVarB3.getValue()).floatValue()), ((pl8) uu5Var2.k(zk4Var3)).a.s, uu5Var2, 48, 0);
                    ayc.k(uu5Var2, aidVar.b(1.0f, pr9Var, true));
                    uu5Var2.r(true);
                    if (zContains) {
                        uu5Var2.i0(994622548);
                        cz2Var7 = cz2Var6;
                        cz2Var7.g(aidVar, uu5Var2, Integer.valueOf(6 | ((i8 >> 9) & 112)));
                        z5 = false;
                    } else {
                        cz2Var7 = cz2Var6;
                        z5 = false;
                        uu5Var2.i0(768537528);
                    }
                    uu5Var2.r(z5);
                    byte b4 = 1;
                    uu5Var2.r(true);
                    hz1.h(z8, null, ul8.N(-29975457, new i20(cz2Var2, b4), uu5Var2), uu5Var2, 384);
                    uu5Var2.r(true);
                    cz2Var4 = cz2Var7;
                    num3 = num6;
                    sr9Var3 = sr9Var7;
                } else {
                    uu5Var2.b0();
                    sr9Var3 = sr9Var2;
                    num3 = num2;
                    cz2Var4 = cz2Var3;
                }
                f0dVarW = uu5Var2.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new t20(str, str2, sr9Var3, num3, cz2Var4, cz2Var2, i, i2);
                }
            }
            i3 |= 24576;
            cz2Var3 = cz2Var;
            if ((196608 & i) == 0) {
                if (uu5Var2.i(cz2Var2)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i3 |= i10;
            }
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var2.Y(i3 & 1, z)) {
                pr9Var = pr9.q;
                if (i11 != 0) {
                    sr9Var4 = pr9Var;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i4 != 0) {
                    num2 = null;
                }
                if (i6 != 0) {
                    cz2Var5 = d77.w;
                } else {
                    cz2Var5 = cz2Var3;
                }
                wzi wziVarA4 = zl9.a(uu5Var2);
                Integer num7 = num2;
                cz2Var6 = cz2Var5;
                tj2Var = (tj2) d26.R(r1d.a(tj2.class), wziVarA4, null, (szi) uu5Var2.k(zl9.a), v76.I(wziVarA4), uu5Var2);
                zContains = ((Set) zsk.B(tj2Var.c, uu5Var2).getValue()).contains(str);
                boolean z9 = !zContains;
                if (zContains) {
                    f = 0.0f;
                } else {
                    f = -90.0f;
                }
                i8 = i3;
                zz zzVarB4 = b00.b(f, ayc.o0(200, 0, null, 6), "sectionChevron", null, uu5Var, 3072, 20);
                sr9 sr9VarG3 = leg.G0(ttf.f(sr9Var4, 1.0f), 16.0f, ((cf4) b00.a(zContains ? 8.0f : 16.0f, ayc.o0(200, 0, null, 6), "sectionPadding", uu5Var, 384, 8).getValue()).q);
                bo2 bo2VarA4 = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                int iHashCode10 = Long.hashCode(uu5Var.U);
                scb scbVarM10 = uu5Var.m();
                sr9 sr9VarF9 = v7h.f0(uu5Var, sr9VarG3);
                u03.d.getClass();
                uu5Var.m0();
                z2 = uu5Var.T;
                za7Var = ci7.l0;
                if (z2) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                e00 e00Var13 = akd.y;
                tl8.P(e00Var13, uu5Var, bo2VarA4);
                e00 e00Var14 = akd.x;
                tl8.P(e00Var14, uu5Var, scbVarM10);
                Integer numValueOf4 = Integer.valueOf(iHashCode10);
                e00 e00Var15 = akd.z;
                tl8.P(e00Var15, uu5Var, numValueOf4);
                tl8.K(uu5Var);
                e00 e00Var16 = akd.w;
                tl8.P(e00Var16, uu5Var, sr9VarF9);
                qg1 qg1Var4 = xe8.E;
                ce0 ce0Var4 = jn4.a;
                xhd xhdVarA7 = uhd.a(ce0Var4, qg1Var4, uu5Var, 48);
                int iHashCode11 = Long.hashCode(uu5Var.U);
                scb scbVarM11 = uu5Var.m();
                sr9 sr9VarF10 = v7h.f0(uu5Var, pr9Var);
                uu5Var.m0();
                sr9 sr9Var8 = sr9Var4;
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var13, uu5Var, xhdVarA7);
                tl8.P(e00Var14, uu5Var, scbVarM11);
                tb2.x(iHashCode11, uu5Var, e00Var15, uu5Var);
                tl8.P(e00Var16, uu5Var, sr9VarF10);
                aidVar = aid.a;
                sr9 sr9VarB4 = aidVar.b(1.0f, pr9Var, true);
                if (zContains) {
                    i9 = R.string.collapse;
                } else {
                    i9 = R.string.expand;
                }
                String strD3 = ual.d0(i9, uu5Var);
                boolean zI4 = uu5Var.i(tj2Var);
                if ((i8 & 14) == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zI4 | z3;
                objT = uu5Var.T();
                jy1Var = a13.a;
                if (z4) {
                    objT = new m12(tj2Var, str, (byte) 3);
                    uu5Var.t0(objT);
                } else {
                    objT = new m12(tj2Var, str, (byte) 3);
                    uu5Var.t0(objT);
                }
                sr9 sr9VarQ4 = ayc.q(sr9VarB4, false, strD3, null, (et5) objT, 13);
                objT2 = uu5Var.T();
                if (objT2 == jy1Var) {
                    objT2 = new v52((byte) 8);
                    uu5Var.t0(objT2);
                }
                sr9 sr9VarH3 = leg.H0(a8e.b(sr9VarQ4, false, (gt5) objT2), 0.0f, 8.0f, 1);
                xhd xhdVarA8 = uhd.a(ce0Var4, qg1Var4, uu5Var, 48);
                int iHashCode12 = Long.hashCode(uu5Var.U);
                scb scbVarM12 = uu5Var.m();
                sr9 sr9VarF11 = v7h.f0(uu5Var, sr9VarH3);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var13, uu5Var, xhdVarA8);
                tl8.P(e00Var14, uu5Var, scbVarM12);
                tb2.x(iHashCode12, uu5Var, e00Var15, uu5Var);
                tl8.P(e00Var16, uu5Var, sr9VarF11);
                if (zContains) {
                    str3 = str2;
                } else {
                    str3 = str2;
                }
                zk4 zk4Var4 = sl8.a;
                r4h.b(str3, null, ((pl8) uu5Var.k(zk4Var4)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var4)).b.h, uu5Var, 1572864, 0, 131002);
                uu5Var2 = uu5Var;
                rs6.a(qt.A(), null, aab.n0(ttf.p(leg.J0(pr9Var, 4.0f, 0.0f, 0.0f, 0.0f, 14), 20.0f), ((Number) zzVarB4.getValue()).floatValue()), ((pl8) uu5Var2.k(zk4Var4)).a.s, uu5Var2, 48, 0);
                ayc.k(uu5Var2, aidVar.b(1.0f, pr9Var, true));
                uu5Var2.r(true);
                if (zContains) {
                    uu5Var2.i0(994622548);
                    cz2Var7 = cz2Var6;
                    cz2Var7.g(aidVar, uu5Var2, Integer.valueOf(6 | ((i8 >> 9) & 112)));
                    z5 = false;
                } else {
                    cz2Var7 = cz2Var6;
                    z5 = false;
                    uu5Var2.i0(768537528);
                }
                uu5Var2.r(z5);
                byte b5 = 1;
                uu5Var2.r(true);
                hz1.h(z9, null, ul8.N(-29975457, new i20(cz2Var2, b5), uu5Var2), uu5Var2, 384);
                uu5Var2.r(true);
                cz2Var4 = cz2Var7;
                num3 = num7;
                sr9Var3 = sr9Var8;
            } else {
                uu5Var2.b0();
                sr9Var3 = sr9Var2;
                num3 = num2;
                cz2Var4 = cz2Var3;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new t20(str, str2, sr9Var3, num3, cz2Var4, cz2Var2, i, i2);
            }
        }
        i3 |= 384;
        sr9Var2 = sr9Var;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                num2 = num;
                if (uu5Var2.g(num2)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    cz2Var3 = cz2Var;
                    if (uu5Var2.i(cz2Var3)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((196608 & i) == 0) {
                    if (uu5Var2.i(cz2Var2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (uu5Var2.Y(i3 & 1, z)) {
                    pr9Var = pr9.q;
                    if (i11 != 0) {
                        sr9Var4 = pr9Var;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i4 != 0) {
                        num2 = null;
                    }
                    if (i6 != 0) {
                        cz2Var5 = d77.w;
                    } else {
                        cz2Var5 = cz2Var3;
                    }
                    wzi wziVarA5 = zl9.a(uu5Var2);
                    Integer num8 = num2;
                    cz2Var6 = cz2Var5;
                    tj2Var = (tj2) d26.R(r1d.a(tj2.class), wziVarA5, null, (szi) uu5Var2.k(zl9.a), v76.I(wziVarA5), uu5Var2);
                    zContains = ((Set) zsk.B(tj2Var.c, uu5Var2).getValue()).contains(str);
                    boolean z10 = !zContains;
                    if (zContains) {
                        f = 0.0f;
                    } else {
                        f = -90.0f;
                    }
                    i8 = i3;
                    zz zzVarB5 = b00.b(f, ayc.o0(200, 0, null, 6), "sectionChevron", null, uu5Var, 3072, 20);
                    sr9 sr9VarG4 = leg.G0(ttf.f(sr9Var4, 1.0f), 16.0f, ((cf4) b00.a(zContains ? 8.0f : 16.0f, ayc.o0(200, 0, null, 6), "sectionPadding", uu5Var, 384, 8).getValue()).q);
                    bo2 bo2VarA5 = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                    int iHashCode13 = Long.hashCode(uu5Var.U);
                    scb scbVarM13 = uu5Var.m();
                    sr9 sr9VarF12 = v7h.f0(uu5Var, sr9VarG4);
                    u03.d.getClass();
                    uu5Var.m0();
                    z2 = uu5Var.T;
                    za7Var = ci7.l0;
                    if (z2) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    e00 e00Var17 = akd.y;
                    tl8.P(e00Var17, uu5Var, bo2VarA5);
                    e00 e00Var18 = akd.x;
                    tl8.P(e00Var18, uu5Var, scbVarM13);
                    Integer numValueOf5 = Integer.valueOf(iHashCode13);
                    e00 e00Var19 = akd.z;
                    tl8.P(e00Var19, uu5Var, numValueOf5);
                    tl8.K(uu5Var);
                    e00 e00Var110 = akd.w;
                    tl8.P(e00Var110, uu5Var, sr9VarF12);
                    qg1 qg1Var5 = xe8.E;
                    ce0 ce0Var5 = jn4.a;
                    xhd xhdVarA9 = uhd.a(ce0Var5, qg1Var5, uu5Var, 48);
                    int iHashCode14 = Long.hashCode(uu5Var.U);
                    scb scbVarM14 = uu5Var.m();
                    sr9 sr9VarF13 = v7h.f0(uu5Var, pr9Var);
                    uu5Var.m0();
                    sr9 sr9Var9 = sr9Var4;
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var17, uu5Var, xhdVarA9);
                    tl8.P(e00Var18, uu5Var, scbVarM14);
                    tb2.x(iHashCode14, uu5Var, e00Var19, uu5Var);
                    tl8.P(e00Var110, uu5Var, sr9VarF13);
                    aidVar = aid.a;
                    sr9 sr9VarB5 = aidVar.b(1.0f, pr9Var, true);
                    if (zContains) {
                        i9 = R.string.collapse;
                    } else {
                        i9 = R.string.expand;
                    }
                    String strD4 = ual.d0(i9, uu5Var);
                    boolean zI5 = uu5Var.i(tj2Var);
                    if ((i8 & 14) == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zI5 | z3;
                    objT = uu5Var.T();
                    jy1Var = a13.a;
                    if (z4) {
                        objT = new m12(tj2Var, str, (byte) 3);
                        uu5Var.t0(objT);
                    } else {
                        objT = new m12(tj2Var, str, (byte) 3);
                        uu5Var.t0(objT);
                    }
                    sr9 sr9VarQ5 = ayc.q(sr9VarB5, false, strD4, null, (et5) objT, 13);
                    objT2 = uu5Var.T();
                    if (objT2 == jy1Var) {
                        objT2 = new v52((byte) 8);
                        uu5Var.t0(objT2);
                    }
                    sr9 sr9VarH4 = leg.H0(a8e.b(sr9VarQ5, false, (gt5) objT2), 0.0f, 8.0f, 1);
                    xhd xhdVarA10 = uhd.a(ce0Var5, qg1Var5, uu5Var, 48);
                    int iHashCode15 = Long.hashCode(uu5Var.U);
                    scb scbVarM15 = uu5Var.m();
                    sr9 sr9VarF14 = v7h.f0(uu5Var, sr9VarH4);
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var17, uu5Var, xhdVarA10);
                    tl8.P(e00Var18, uu5Var, scbVarM15);
                    tb2.x(iHashCode15, uu5Var, e00Var19, uu5Var);
                    tl8.P(e00Var110, uu5Var, sr9VarF14);
                    if (zContains) {
                        str3 = str2;
                    } else {
                        str3 = str2;
                    }
                    zk4 zk4Var5 = sl8.a;
                    r4h.b(str3, null, ((pl8) uu5Var.k(zk4Var5)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var5)).b.h, uu5Var, 1572864, 0, 131002);
                    uu5Var2 = uu5Var;
                    rs6.a(qt.A(), null, aab.n0(ttf.p(leg.J0(pr9Var, 4.0f, 0.0f, 0.0f, 0.0f, 14), 20.0f), ((Number) zzVarB5.getValue()).floatValue()), ((pl8) uu5Var2.k(zk4Var5)).a.s, uu5Var2, 48, 0);
                    ayc.k(uu5Var2, aidVar.b(1.0f, pr9Var, true));
                    uu5Var2.r(true);
                    if (zContains) {
                        uu5Var2.i0(994622548);
                        cz2Var7 = cz2Var6;
                        cz2Var7.g(aidVar, uu5Var2, Integer.valueOf(6 | ((i8 >> 9) & 112)));
                        z5 = false;
                    } else {
                        cz2Var7 = cz2Var6;
                        z5 = false;
                        uu5Var2.i0(768537528);
                    }
                    uu5Var2.r(z5);
                    byte b6 = 1;
                    uu5Var2.r(true);
                    hz1.h(z10, null, ul8.N(-29975457, new i20(cz2Var2, b6), uu5Var2), uu5Var2, 384);
                    uu5Var2.r(true);
                    cz2Var4 = cz2Var7;
                    num3 = num8;
                    sr9Var3 = sr9Var9;
                } else {
                    uu5Var2.b0();
                    sr9Var3 = sr9Var2;
                    num3 = num2;
                    cz2Var4 = cz2Var3;
                }
                f0dVarW = uu5Var2.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new t20(str, str2, sr9Var3, num3, cz2Var4, cz2Var2, i, i2);
                }
            }
            i3 |= 24576;
            cz2Var3 = cz2Var;
            if ((196608 & i) == 0) {
                if (uu5Var2.i(cz2Var2)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i3 |= i10;
            }
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var2.Y(i3 & 1, z)) {
                pr9Var = pr9.q;
                if (i11 != 0) {
                    sr9Var4 = pr9Var;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i4 != 0) {
                    num2 = null;
                }
                if (i6 != 0) {
                    cz2Var5 = d77.w;
                } else {
                    cz2Var5 = cz2Var3;
                }
                wzi wziVarA6 = zl9.a(uu5Var2);
                Integer num9 = num2;
                cz2Var6 = cz2Var5;
                tj2Var = (tj2) d26.R(r1d.a(tj2.class), wziVarA6, null, (szi) uu5Var2.k(zl9.a), v76.I(wziVarA6), uu5Var2);
                zContains = ((Set) zsk.B(tj2Var.c, uu5Var2).getValue()).contains(str);
                boolean z11 = !zContains;
                if (zContains) {
                    f = 0.0f;
                } else {
                    f = -90.0f;
                }
                i8 = i3;
                zz zzVarB6 = b00.b(f, ayc.o0(200, 0, null, 6), "sectionChevron", null, uu5Var, 3072, 20);
                sr9 sr9VarG5 = leg.G0(ttf.f(sr9Var4, 1.0f), 16.0f, ((cf4) b00.a(zContains ? 8.0f : 16.0f, ayc.o0(200, 0, null, 6), "sectionPadding", uu5Var, 384, 8).getValue()).q);
                bo2 bo2VarA6 = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                int iHashCode16 = Long.hashCode(uu5Var.U);
                scb scbVarM16 = uu5Var.m();
                sr9 sr9VarF15 = v7h.f0(uu5Var, sr9VarG5);
                u03.d.getClass();
                uu5Var.m0();
                z2 = uu5Var.T;
                za7Var = ci7.l0;
                if (z2) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                e00 e00Var111 = akd.y;
                tl8.P(e00Var111, uu5Var, bo2VarA6);
                e00 e00Var112 = akd.x;
                tl8.P(e00Var112, uu5Var, scbVarM16);
                Integer numValueOf6 = Integer.valueOf(iHashCode16);
                e00 e00Var113 = akd.z;
                tl8.P(e00Var113, uu5Var, numValueOf6);
                tl8.K(uu5Var);
                e00 e00Var114 = akd.w;
                tl8.P(e00Var114, uu5Var, sr9VarF15);
                qg1 qg1Var6 = xe8.E;
                ce0 ce0Var6 = jn4.a;
                xhd xhdVarA11 = uhd.a(ce0Var6, qg1Var6, uu5Var, 48);
                int iHashCode17 = Long.hashCode(uu5Var.U);
                scb scbVarM17 = uu5Var.m();
                sr9 sr9VarF16 = v7h.f0(uu5Var, pr9Var);
                uu5Var.m0();
                sr9 sr9Var10 = sr9Var4;
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var111, uu5Var, xhdVarA11);
                tl8.P(e00Var112, uu5Var, scbVarM17);
                tb2.x(iHashCode17, uu5Var, e00Var113, uu5Var);
                tl8.P(e00Var114, uu5Var, sr9VarF16);
                aidVar = aid.a;
                sr9 sr9VarB6 = aidVar.b(1.0f, pr9Var, true);
                if (zContains) {
                    i9 = R.string.collapse;
                } else {
                    i9 = R.string.expand;
                }
                String strD5 = ual.d0(i9, uu5Var);
                boolean zI6 = uu5Var.i(tj2Var);
                if ((i8 & 14) == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zI6 | z3;
                objT = uu5Var.T();
                jy1Var = a13.a;
                if (z4) {
                    objT = new m12(tj2Var, str, (byte) 3);
                    uu5Var.t0(objT);
                } else {
                    objT = new m12(tj2Var, str, (byte) 3);
                    uu5Var.t0(objT);
                }
                sr9 sr9VarQ6 = ayc.q(sr9VarB6, false, strD5, null, (et5) objT, 13);
                objT2 = uu5Var.T();
                if (objT2 == jy1Var) {
                    objT2 = new v52((byte) 8);
                    uu5Var.t0(objT2);
                }
                sr9 sr9VarH5 = leg.H0(a8e.b(sr9VarQ6, false, (gt5) objT2), 0.0f, 8.0f, 1);
                xhd xhdVarA12 = uhd.a(ce0Var6, qg1Var6, uu5Var, 48);
                int iHashCode18 = Long.hashCode(uu5Var.U);
                scb scbVarM18 = uu5Var.m();
                sr9 sr9VarF17 = v7h.f0(uu5Var, sr9VarH5);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var111, uu5Var, xhdVarA12);
                tl8.P(e00Var112, uu5Var, scbVarM18);
                tb2.x(iHashCode18, uu5Var, e00Var113, uu5Var);
                tl8.P(e00Var114, uu5Var, sr9VarF17);
                if (zContains) {
                    str3 = str2;
                } else {
                    str3 = str2;
                }
                zk4 zk4Var6 = sl8.a;
                r4h.b(str3, null, ((pl8) uu5Var.k(zk4Var6)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var6)).b.h, uu5Var, 1572864, 0, 131002);
                uu5Var2 = uu5Var;
                rs6.a(qt.A(), null, aab.n0(ttf.p(leg.J0(pr9Var, 4.0f, 0.0f, 0.0f, 0.0f, 14), 20.0f), ((Number) zzVarB6.getValue()).floatValue()), ((pl8) uu5Var2.k(zk4Var6)).a.s, uu5Var2, 48, 0);
                ayc.k(uu5Var2, aidVar.b(1.0f, pr9Var, true));
                uu5Var2.r(true);
                if (zContains) {
                    uu5Var2.i0(994622548);
                    cz2Var7 = cz2Var6;
                    cz2Var7.g(aidVar, uu5Var2, Integer.valueOf(6 | ((i8 >> 9) & 112)));
                    z5 = false;
                } else {
                    cz2Var7 = cz2Var6;
                    z5 = false;
                    uu5Var2.i0(768537528);
                }
                uu5Var2.r(z5);
                byte b7 = 1;
                uu5Var2.r(true);
                hz1.h(z11, null, ul8.N(-29975457, new i20(cz2Var2, b7), uu5Var2), uu5Var2, 384);
                uu5Var2.r(true);
                cz2Var4 = cz2Var7;
                num3 = num9;
                sr9Var3 = sr9Var10;
            } else {
                uu5Var2.b0();
                sr9Var3 = sr9Var2;
                num3 = num2;
                cz2Var4 = cz2Var3;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new t20(str, str2, sr9Var3, num3, cz2Var4, cz2Var2, i, i2);
            }
        }
        i3 |= 3072;
        num2 = num;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                cz2Var3 = cz2Var;
                if (uu5Var2.i(cz2Var3)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            if ((196608 & i) == 0) {
                if (uu5Var2.i(cz2Var2)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i3 |= i10;
            }
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var2.Y(i3 & 1, z)) {
                pr9Var = pr9.q;
                if (i11 != 0) {
                    sr9Var4 = pr9Var;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i4 != 0) {
                    num2 = null;
                }
                if (i6 != 0) {
                    cz2Var5 = d77.w;
                } else {
                    cz2Var5 = cz2Var3;
                }
                wzi wziVarA7 = zl9.a(uu5Var2);
                Integer num10 = num2;
                cz2Var6 = cz2Var5;
                tj2Var = (tj2) d26.R(r1d.a(tj2.class), wziVarA7, null, (szi) uu5Var2.k(zl9.a), v76.I(wziVarA7), uu5Var2);
                zContains = ((Set) zsk.B(tj2Var.c, uu5Var2).getValue()).contains(str);
                boolean z12 = !zContains;
                if (zContains) {
                    f = 0.0f;
                } else {
                    f = -90.0f;
                }
                i8 = i3;
                zz zzVarB7 = b00.b(f, ayc.o0(200, 0, null, 6), "sectionChevron", null, uu5Var, 3072, 20);
                sr9 sr9VarG6 = leg.G0(ttf.f(sr9Var4, 1.0f), 16.0f, ((cf4) b00.a(zContains ? 8.0f : 16.0f, ayc.o0(200, 0, null, 6), "sectionPadding", uu5Var, 384, 8).getValue()).q);
                bo2 bo2VarA7 = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                int iHashCode19 = Long.hashCode(uu5Var.U);
                scb scbVarM19 = uu5Var.m();
                sr9 sr9VarF18 = v7h.f0(uu5Var, sr9VarG6);
                u03.d.getClass();
                uu5Var.m0();
                z2 = uu5Var.T;
                za7Var = ci7.l0;
                if (z2) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                e00 e00Var115 = akd.y;
                tl8.P(e00Var115, uu5Var, bo2VarA7);
                e00 e00Var116 = akd.x;
                tl8.P(e00Var116, uu5Var, scbVarM19);
                Integer numValueOf7 = Integer.valueOf(iHashCode19);
                e00 e00Var117 = akd.z;
                tl8.P(e00Var117, uu5Var, numValueOf7);
                tl8.K(uu5Var);
                e00 e00Var118 = akd.w;
                tl8.P(e00Var118, uu5Var, sr9VarF18);
                qg1 qg1Var7 = xe8.E;
                ce0 ce0Var7 = jn4.a;
                xhd xhdVarA13 = uhd.a(ce0Var7, qg1Var7, uu5Var, 48);
                int iHashCode110 = Long.hashCode(uu5Var.U);
                scb scbVarM110 = uu5Var.m();
                sr9 sr9VarF19 = v7h.f0(uu5Var, pr9Var);
                uu5Var.m0();
                sr9 sr9Var11 = sr9Var4;
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var115, uu5Var, xhdVarA13);
                tl8.P(e00Var116, uu5Var, scbVarM110);
                tb2.x(iHashCode110, uu5Var, e00Var117, uu5Var);
                tl8.P(e00Var118, uu5Var, sr9VarF19);
                aidVar = aid.a;
                sr9 sr9VarB7 = aidVar.b(1.0f, pr9Var, true);
                if (zContains) {
                    i9 = R.string.collapse;
                } else {
                    i9 = R.string.expand;
                }
                String strD6 = ual.d0(i9, uu5Var);
                boolean zI7 = uu5Var.i(tj2Var);
                if ((i8 & 14) == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zI7 | z3;
                objT = uu5Var.T();
                jy1Var = a13.a;
                if (z4) {
                    objT = new m12(tj2Var, str, (byte) 3);
                    uu5Var.t0(objT);
                } else {
                    objT = new m12(tj2Var, str, (byte) 3);
                    uu5Var.t0(objT);
                }
                sr9 sr9VarQ7 = ayc.q(sr9VarB7, false, strD6, null, (et5) objT, 13);
                objT2 = uu5Var.T();
                if (objT2 == jy1Var) {
                    objT2 = new v52((byte) 8);
                    uu5Var.t0(objT2);
                }
                sr9 sr9VarH6 = leg.H0(a8e.b(sr9VarQ7, false, (gt5) objT2), 0.0f, 8.0f, 1);
                xhd xhdVarA14 = uhd.a(ce0Var7, qg1Var7, uu5Var, 48);
                int iHashCode111 = Long.hashCode(uu5Var.U);
                scb scbVarM111 = uu5Var.m();
                sr9 sr9VarF110 = v7h.f0(uu5Var, sr9VarH6);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var115, uu5Var, xhdVarA14);
                tl8.P(e00Var116, uu5Var, scbVarM111);
                tb2.x(iHashCode111, uu5Var, e00Var117, uu5Var);
                tl8.P(e00Var118, uu5Var, sr9VarF110);
                if (zContains) {
                    str3 = str2;
                } else {
                    str3 = str2;
                }
                zk4 zk4Var7 = sl8.a;
                r4h.b(str3, null, ((pl8) uu5Var.k(zk4Var7)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var7)).b.h, uu5Var, 1572864, 0, 131002);
                uu5Var2 = uu5Var;
                rs6.a(qt.A(), null, aab.n0(ttf.p(leg.J0(pr9Var, 4.0f, 0.0f, 0.0f, 0.0f, 14), 20.0f), ((Number) zzVarB7.getValue()).floatValue()), ((pl8) uu5Var2.k(zk4Var7)).a.s, uu5Var2, 48, 0);
                ayc.k(uu5Var2, aidVar.b(1.0f, pr9Var, true));
                uu5Var2.r(true);
                if (zContains) {
                    uu5Var2.i0(994622548);
                    cz2Var7 = cz2Var6;
                    cz2Var7.g(aidVar, uu5Var2, Integer.valueOf(6 | ((i8 >> 9) & 112)));
                    z5 = false;
                } else {
                    cz2Var7 = cz2Var6;
                    z5 = false;
                    uu5Var2.i0(768537528);
                }
                uu5Var2.r(z5);
                byte b8 = 1;
                uu5Var2.r(true);
                hz1.h(z12, null, ul8.N(-29975457, new i20(cz2Var2, b8), uu5Var2), uu5Var2, 384);
                uu5Var2.r(true);
                cz2Var4 = cz2Var7;
                num3 = num10;
                sr9Var3 = sr9Var11;
            } else {
                uu5Var2.b0();
                sr9Var3 = sr9Var2;
                num3 = num2;
                cz2Var4 = cz2Var3;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new t20(str, str2, sr9Var3, num3, cz2Var4, cz2Var2, i, i2);
            }
        }
        i3 |= 24576;
        cz2Var3 = cz2Var;
        if ((196608 & i) == 0) {
            if (uu5Var2.i(cz2Var2)) {
                i10 = 131072;
            } else {
                i10 = 65536;
            }
            i3 |= i10;
        }
        if ((74899 & i3) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var2.Y(i3 & 1, z)) {
            pr9Var = pr9.q;
            if (i11 != 0) {
                sr9Var4 = pr9Var;
            } else {
                sr9Var4 = sr9Var2;
            }
            if (i4 != 0) {
                num2 = null;
            }
            if (i6 != 0) {
                cz2Var5 = d77.w;
            } else {
                cz2Var5 = cz2Var3;
            }
            wzi wziVarA8 = zl9.a(uu5Var2);
            Integer num11 = num2;
            cz2Var6 = cz2Var5;
            tj2Var = (tj2) d26.R(r1d.a(tj2.class), wziVarA8, null, (szi) uu5Var2.k(zl9.a), v76.I(wziVarA8), uu5Var2);
            zContains = ((Set) zsk.B(tj2Var.c, uu5Var2).getValue()).contains(str);
            boolean z13 = !zContains;
            if (zContains) {
                f = 0.0f;
            } else {
                f = -90.0f;
            }
            i8 = i3;
            zz zzVarB8 = b00.b(f, ayc.o0(200, 0, null, 6), "sectionChevron", null, uu5Var, 3072, 20);
            sr9 sr9VarG7 = leg.G0(ttf.f(sr9Var4, 1.0f), 16.0f, ((cf4) b00.a(zContains ? 8.0f : 16.0f, ayc.o0(200, 0, null, 6), "sectionPadding", uu5Var, 384, 8).getValue()).q);
            bo2 bo2VarA8 = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode112 = Long.hashCode(uu5Var.U);
            scb scbVarM112 = uu5Var.m();
            sr9 sr9VarF111 = v7h.f0(uu5Var, sr9VarG7);
            u03.d.getClass();
            uu5Var.m0();
            z2 = uu5Var.T;
            za7Var = ci7.l0;
            if (z2) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var119 = akd.y;
            tl8.P(e00Var119, uu5Var, bo2VarA8);
            e00 e00Var1110 = akd.x;
            tl8.P(e00Var1110, uu5Var, scbVarM112);
            Integer numValueOf8 = Integer.valueOf(iHashCode112);
            e00 e00Var1111 = akd.z;
            tl8.P(e00Var1111, uu5Var, numValueOf8);
            tl8.K(uu5Var);
            e00 e00Var1112 = akd.w;
            tl8.P(e00Var1112, uu5Var, sr9VarF111);
            qg1 qg1Var8 = xe8.E;
            ce0 ce0Var8 = jn4.a;
            xhd xhdVarA15 = uhd.a(ce0Var8, qg1Var8, uu5Var, 48);
            int iHashCode113 = Long.hashCode(uu5Var.U);
            scb scbVarM113 = uu5Var.m();
            sr9 sr9VarF112 = v7h.f0(uu5Var, pr9Var);
            uu5Var.m0();
            sr9 sr9Var12 = sr9Var4;
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var119, uu5Var, xhdVarA15);
            tl8.P(e00Var1110, uu5Var, scbVarM113);
            tb2.x(iHashCode113, uu5Var, e00Var1111, uu5Var);
            tl8.P(e00Var1112, uu5Var, sr9VarF112);
            aidVar = aid.a;
            sr9 sr9VarB8 = aidVar.b(1.0f, pr9Var, true);
            if (zContains) {
                i9 = R.string.collapse;
            } else {
                i9 = R.string.expand;
            }
            String strD7 = ual.d0(i9, uu5Var);
            boolean zI8 = uu5Var.i(tj2Var);
            if ((i8 & 14) == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = zI8 | z3;
            objT = uu5Var.T();
            jy1Var = a13.a;
            if (z4) {
                objT = new m12(tj2Var, str, (byte) 3);
                uu5Var.t0(objT);
            } else {
                objT = new m12(tj2Var, str, (byte) 3);
                uu5Var.t0(objT);
            }
            sr9 sr9VarQ8 = ayc.q(sr9VarB8, false, strD7, null, (et5) objT, 13);
            objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = new v52((byte) 8);
                uu5Var.t0(objT2);
            }
            sr9 sr9VarH7 = leg.H0(a8e.b(sr9VarQ8, false, (gt5) objT2), 0.0f, 8.0f, 1);
            xhd xhdVarA16 = uhd.a(ce0Var8, qg1Var8, uu5Var, 48);
            int iHashCode114 = Long.hashCode(uu5Var.U);
            scb scbVarM114 = uu5Var.m();
            sr9 sr9VarF113 = v7h.f0(uu5Var, sr9VarH7);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var119, uu5Var, xhdVarA16);
            tl8.P(e00Var1110, uu5Var, scbVarM114);
            tb2.x(iHashCode114, uu5Var, e00Var1111, uu5Var);
            tl8.P(e00Var1112, uu5Var, sr9VarF113);
            if (zContains) {
                str3 = str2;
            } else {
                str3 = str2;
            }
            zk4 zk4Var8 = sl8.a;
            r4h.b(str3, null, ((pl8) uu5Var.k(zk4Var8)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var8)).b.h, uu5Var, 1572864, 0, 131002);
            uu5Var2 = uu5Var;
            rs6.a(qt.A(), null, aab.n0(ttf.p(leg.J0(pr9Var, 4.0f, 0.0f, 0.0f, 0.0f, 14), 20.0f), ((Number) zzVarB8.getValue()).floatValue()), ((pl8) uu5Var2.k(zk4Var8)).a.s, uu5Var2, 48, 0);
            ayc.k(uu5Var2, aidVar.b(1.0f, pr9Var, true));
            uu5Var2.r(true);
            if (zContains) {
                uu5Var2.i0(994622548);
                cz2Var7 = cz2Var6;
                cz2Var7.g(aidVar, uu5Var2, Integer.valueOf(6 | ((i8 >> 9) & 112)));
                z5 = false;
            } else {
                cz2Var7 = cz2Var6;
                z5 = false;
                uu5Var2.i0(768537528);
            }
            uu5Var2.r(z5);
            byte b9 = 1;
            uu5Var2.r(true);
            hz1.h(z13, null, ul8.N(-29975457, new i20(cz2Var2, b9), uu5Var2), uu5Var2, 384);
            uu5Var2.r(true);
            cz2Var4 = cz2Var7;
            num3 = num11;
            sr9Var3 = sr9Var12;
        } else {
            uu5Var2.b0();
            sr9Var3 = sr9Var2;
            num3 = num2;
            cz2Var4 = cz2Var3;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new t20(str, str2, sr9Var3, num3, cz2Var4, cz2Var2, i, i2);
        }
    }

    public static void e0(ByteArrayOutputStream byteArrayOutputStream, int i) throws IOException {
        d0(byteArrayOutputStream, i, 2);
    }

    public static final void f(final ry1 ry1Var, final String str, final boolean z, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final gt5 gt5Var, final gt5 gt5Var2, final et5 et5Var, final et5 et5Var2, final et5 et5Var3, final et5 et5Var4, final et5 et5Var5, final sr9 sr9Var, final long j, final euh euhVar, final et5 et5Var6, final et5 et5Var7, uu5 uu5Var, final int i, final int i2) {
        int i3;
        ck5 ck5Var;
        gt5Var.getClass();
        gt5Var2.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        et5Var3.getClass();
        et5Var4.getClass();
        et5Var5.getClass();
        uu5Var.k0(1666150532);
        int i4 = i | (uu5Var.i(ry1Var) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.h(z2) ? 2048 : 1024) | (uu5Var.h(z3) ? 16384 : 8192) | (uu5Var.h(z4) ? 131072 : 65536) | (uu5Var.h(z5) ? 1048576 : 524288) | (uu5Var.i(gt5Var) ? 8388608 : 4194304) | (uu5Var.i(gt5Var2) ? 67108864 : 33554432) | (uu5Var.i(et5Var) ? 536870912 : 268435456);
        if ((i2 & 6) == 0) {
            i3 = i2 | (uu5Var.i(et5Var2) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.i(et5Var3) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var.i(et5Var4) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= uu5Var.i(et5Var5) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= uu5Var.f(j) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i3 |= uu5Var.i(euhVar) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i3 |= uu5Var.i(et5Var6) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i3 |= uu5Var.i(et5Var7) ? 67108864 : 33554432;
        }
        int i5 = i3;
        if (uu5Var.Y(i4 & 1, ((i4 & 306783379) == 306783378 && (38347923 & i5) == 38347922) ? false : true)) {
            uu5Var.d0();
            if ((i & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            boolean z6 = (ry1Var instanceof ip2) || (ry1Var instanceof gp2);
            final boolean z7 = ((xcg.X0(str) && euhVar == null) || z2 || ez1.F(ry1Var, str, z, euhVar)) ? false : true;
            WeakHashMap weakHashMap = mak.w;
            rz rzVar = e9e.j(uu5Var).c;
            final boolean zBooleanValue = ((Boolean) tl8.N(Boolean.valueOf(rzVar.e().d > 0), uu5Var).getValue()).booleanValue();
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = fk2.g(uu5Var);
            }
            ck5 ck5Var2 = (ck5) objT;
            e1g e1gVar = (e1g) uu5Var.k(x13.m);
            Object objT2 = uu5Var.T();
            if (objT2 == obj) {
                int length = str.length();
                objT2 = tl8.B(new c4h(4, ual.c(length, length), str));
                uu5Var.t0(objT2);
            }
            final e4a e4aVar = (e4a) objT2;
            boolean z8 = (i4 & 112) == 32;
            int i6 = i4 & 3670016;
            boolean z9 = z8 | (i6 == 1048576);
            Object objT3 = uu5Var.T();
            if (z9 || objT3 == obj) {
                objT3 = new a0(str, z5, e4aVar, (ja3) null);
                uu5Var.t0(objT3);
            }
            jn4.h((ut5) objT3, uu5Var, str);
            Boolean boolValueOf = Boolean.valueOf(z5);
            boolean z10 = (i6 == 1048576) | ((i5 & 7168) == 2048);
            Object objT4 = uu5Var.T();
            if (z10 || objT4 == obj) {
                objT4 = new ml0(z5, et5Var5, e4aVar, (ja3) null);
                uu5Var.t0(objT4);
            }
            jn4.h((ut5) objT4, uu5Var, boolValueOf);
            Boolean boolValueOf2 = Boolean.valueOf(z4);
            boolean zG = ((i4 & 458752) == 131072) | uu5Var.g(e1gVar) | ((i5 & 896) == 256);
            Object objT5 = uu5Var.T();
            if (zG || objT5 == obj) {
                ck5Var = ck5Var2;
                objT5 = new c0(z4, ck5Var, e1gVar, et5Var4, (ja3) null);
                uu5Var.t0(objT5);
            } else {
                ck5Var = ck5Var2;
            }
            jn4.h((ut5) objT5, uu5Var, boolValueOf2);
            final boolean z11 = z6;
            final ck5 ck5Var3 = ck5Var;
            gjg.a(ttf.f(sr9Var, 1.0f), null, j, 0L, 0.0f, 0.0f, null, ul8.N(-1411108449, new ut5() { // from class: bp2
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v19 */
                /* JADX WARN: Type inference failed for: r0v2 */
                /* JADX WARN: Type inference failed for: r0v3, types: [byte, int] */
                /* JADX WARN: Type inference failed for: r11v10 */
                /* JADX WARN: Type inference failed for: r11v6 */
                /* JADX WARN: Type inference failed for: r11v7 */
                /* JADX WARN: Type inference failed for: r3v14, types: [boolean] */
                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    boolean z12;
                    uu5 uu5Var2;
                    uu5 uu5Var3;
                    e00 e00Var;
                    e00 e00Var2;
                    boolean z13;
                    uu5 uu5Var4;
                    e4a e4aVar2;
                    e00 e00Var3;
                    e00 e00Var4;
                    dl6 dl6Var;
                    e00 e00Var5;
                    e00 e00Var6;
                    pr9 pr9Var;
                    za7 za7Var;
                    ?? r0;
                    uu5 uu5Var5;
                    boolean z14;
                    long jC;
                    uu5 uu5Var6;
                    boolean z15;
                    int i7;
                    int i8;
                    boolean z16;
                    uu5 uu5Var7;
                    uu5 uu5Var8 = (uu5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    if (uu5Var8.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                        pr9 pr9Var2 = pr9.q;
                        sr9 sr9VarR = hoe.R(ttf.f(pr9Var2, 1.0f));
                        bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var8, 0);
                        int iHashCode = Long.hashCode(uu5Var8.U);
                        scb scbVarM = uu5Var8.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var8, sr9VarR);
                        u03.d.getClass();
                        uu5Var8.m0();
                        boolean z17 = uu5Var8.T;
                        za7 za7Var2 = ci7.l0;
                        if (z17) {
                            uu5Var8.l(za7Var2);
                        } else {
                            uu5Var8.w0();
                        }
                        e00 e00Var7 = akd.y;
                        tl8.P(e00Var7, uu5Var8, bo2VarA);
                        e00 e00Var8 = akd.x;
                        tl8.P(e00Var8, uu5Var8, scbVarM);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        e00 e00Var9 = akd.z;
                        tl8.P(e00Var9, uu5Var8, numValueOf);
                        tl8.K(uu5Var8);
                        e00 e00Var10 = akd.w;
                        tl8.P(e00Var10, uu5Var8, sr9VarF0);
                        wr4 wr4VarA = qr4.d(null, 15).a(qr4.f(null, 0.0f, 3));
                        h15 h15VarA = qr4.m(null, 15).a(qr4.g(null, 0.0f, 3));
                        ry1 ry1Var2 = ry1Var;
                        cz2 cz2VarN = ul8.N(-1079916783, new nb(ry1Var2, et5Var2, (byte) 16), uu5Var8);
                        boolean z18 = z11;
                        ul8.f(z18, null, wr4VarA, h15VarA, null, cz2VarN, uu5Var8, 1600518, 18);
                        if (z18) {
                            uu5Var8.i0(-256958157);
                            uu5Var8.r(false);
                            z12 = false;
                        } else {
                            uu5Var8.i0(-1393762334);
                            z12 = !((Boolean) uu5Var8.k(n86.a)).booleanValue();
                            uu5Var8.r(false);
                        }
                        if (z12) {
                            uu5Var8.i0(-256910443);
                            jz1.l(null, 0.5f, wl2.c(0.5f, ((pl8) uu5Var8.k(sl8.a)).a.B), uu5Var8, 48, 1);
                            uu5 uu5Var9 = uu5Var8;
                            uu5Var9.r(false);
                            uu5Var2 = uu5Var9;
                        } else {
                            uu5Var8.i0(-256738951);
                            uu5Var8.r(false);
                            uu5Var2 = uu5Var8;
                        }
                        euh euhVar2 = euhVar;
                        if (euhVar2 != null) {
                            uu5Var2.i0(-256693226);
                            uu5 uu5Var10 = uu5Var2;
                            za7Var2 = za7Var2;
                            hz1.v(euhVar2, et5Var7, leg.J0(pr9Var2, 16.0f, 8.0f, 0.0f, 0.0f, 12), 0.0f, uu5Var10, 384, 8);
                            uu5 uu5Var11 = uu5Var10;
                            uu5Var11.r(false);
                            uu5Var3 = uu5Var11;
                        } else {
                            uu5Var2.i0(-256475079);
                            uu5Var2.r(false);
                            uu5Var3 = uu5Var2;
                        }
                        boolean z19 = zBooleanValue;
                        boolean z20 = z3;
                        boolean z21 = z19 && z20;
                        wr4 wr4VarA2 = qr4.d(null, 15).a(qr4.f(null, 0.0f, 3));
                        h15 h15VarA2 = qr4.m(null, 15).a(qr4.g(null, 0.0f, 3));
                        boolean z22 = z;
                        boolean z23 = z2;
                        ul8.f(z21, null, wr4VarA2, h15VarA2, null, ul8.N(-2145723462, new dp2(z22, z23, gt5Var2), uu5Var3), uu5Var3, 1600518, 18);
                        sr9 sr9VarG0 = leg.G0(ttf.f(pr9Var2, 1.0f), 8.0f, 6.0f);
                        xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var3, 48);
                        int iHashCode2 = Long.hashCode(uu5Var3.U);
                        scb scbVarM2 = uu5Var3.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarG0);
                        uu5Var3.m0();
                        if (uu5Var3.T) {
                            uu5Var3.l(za7Var2);
                        } else {
                            uu5Var3.w0();
                        }
                        tl8.P(e00Var7, uu5Var3, xhdVarA);
                        tl8.P(e00Var8, uu5Var3, scbVarM2);
                        tb2.x(iHashCode2, uu5Var3, e00Var9, uu5Var3);
                        tl8.P(e00Var10, uu5Var3, sr9VarF1);
                        if (z20) {
                            uu5Var3.i0(1614303481);
                            uu5 uu5Var12 = uu5Var3;
                            z13 = z23;
                            e00Var2 = e00Var10;
                            e00Var = e00Var9;
                            ick.g(et5Var3, ttf.p(pr9Var2, 40.0f), false, null, null, null, ihk.i, uu5Var12, 1572864, 60);
                            uu5 uu5Var13 = uu5Var12;
                            et5 et5Var8 = et5Var6;
                            if (et5Var8 != null) {
                                uu5Var13.i0(1614906741);
                                ick.g(et5Var8, ttf.p(pr9Var2, 40.0f), !z13, null, null, null, ul8.N(651597169, new f6(euhVar2, (byte) 13), uu5Var13), uu5Var13, 1572864, 56);
                                uu5 uu5Var14 = uu5Var13;
                                z16 = false;
                                uu5Var14.r(false);
                                uu5Var7 = uu5Var14;
                            } else {
                                z16 = false;
                                uu5Var13.i0(1615735805);
                                uu5Var13.r(false);
                                uu5Var7 = uu5Var13;
                            }
                            ayc.k(uu5Var7, ttf.t(pr9Var2, 4.0f));
                            uu5Var7.r(z16);
                            uu5Var4 = uu5Var7;
                        } else {
                            e00Var = e00Var9;
                            e00Var2 = e00Var10;
                            z13 = z23;
                            uu5Var3.i0(1615814173);
                            uu5Var3.r(false);
                            uu5Var4 = uu5Var3;
                        }
                        sr9 sr9VarG = dtk.g(new xj7(1.0f, true), new z3g(24.0f, 24.0f, 24.0f, 24.0f));
                        long jC2 = wl2.c(0.5f, akd.n(uu5Var4).r);
                        dl6 dl6Var2 = qt.e;
                        sr9 sr9VarG1 = leg.G0(v76.w(sr9VarG, jC2, dl6Var2), 14.0f, 10.0f);
                        wa9 wa9VarC = tn1.c(xe8.x, false);
                        int iHashCode3 = Long.hashCode(uu5Var4.U);
                        scb scbVarM3 = uu5Var4.m();
                        sr9 sr9VarF2 = v7h.f0(uu5Var4, sr9VarG1);
                        uu5Var4.m0();
                        if (uu5Var4.T) {
                            uu5Var4.l(za7Var2);
                        } else {
                            uu5Var4.w0();
                        }
                        tl8.P(e00Var7, uu5Var4, wa9VarC);
                        tl8.P(e00Var8, uu5Var4, scbVarM3);
                        e00 e00Var11 = e00Var;
                        tb2.x(iHashCode3, uu5Var4, e00Var11, uu5Var4);
                        e00 e00Var12 = e00Var2;
                        tl8.P(e00Var12, uu5Var4, sr9VarF2);
                        e4a e4aVar3 = e4aVar;
                        if (((c4h) e4aVar3.getValue()).a.t.length() == 0) {
                            uu5Var4.i0(-467081581);
                            if (z20) {
                                z15 = false;
                                if (ry1Var2 instanceof ip2) {
                                    i7 = -466889350;
                                    i8 = R.string.write_reply_hint;
                                } else {
                                    i7 = -466779238;
                                    i8 = R.string.add_comment_hint;
                                }
                            } else {
                                i7 = -467040134;
                                i8 = R.string.login_to_comment;
                                z15 = false;
                            }
                            uu5 uu5Var15 = uu5Var4;
                            e4aVar2 = e4aVar3;
                            e00Var3 = e00Var11;
                            boolean z24 = z15;
                            pr9Var = pr9Var2;
                            za7Var = za7Var2;
                            e00Var4 = e00Var12;
                            dl6Var = dl6Var2;
                            e00Var6 = e00Var7;
                            e00Var5 = e00Var8;
                            r4h.b(cg5.l(uu5Var4, i7, i8, uu5Var4, z15), null, wl2.c(0.6f, akd.n(uu5Var4).s), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var4).k, uu5Var15, 0, 0, 131066);
                            uu5 uu5Var16 = uu5Var15;
                            uu5Var16.r(z24);
                            r0 = z24;
                            uu5Var5 = uu5Var16;
                        } else {
                            e4aVar2 = e4aVar3;
                            e00Var3 = e00Var11;
                            e00Var4 = e00Var12;
                            dl6Var = dl6Var2;
                            e00Var5 = e00Var8;
                            e00Var6 = e00Var7;
                            pr9Var = pr9Var2;
                            za7Var = za7Var2;
                            r0 = 0;
                            uu5Var4.i0(-466460093);
                            uu5Var4.r(false);
                            uu5Var5 = uu5Var4;
                        }
                        c4h c4hVar = (c4h) e4aVar2.getValue();
                        pr9 pr9Var3 = pr9Var;
                        sr9 sr9VarD = d77.d(ttf.j(ttf.f(pr9Var3, 1.0f), 20.0f, 0.0f, 2), ck5Var3);
                        ?? r11 = (!z20 || z13) ? r0 : 1;
                        t5h t5hVarA = t5h.a(akd.o(uu5Var5).k, akd.n(uu5Var5).q, 0L, null, null, 0L, null, 0L, null, null, 0, 16777214);
                        h1g h1gVar = new h1g(akd.n(uu5Var5).a);
                        xd7 xd7Var = new xd7(r0, r0, 4, 119);
                        boolean z25 = z7;
                        boolean zH = uu5Var5.h(z25);
                        et5 et5Var9 = et5Var;
                        boolean zG2 = zH | uu5Var5.g(et5Var9);
                        Object objT6 = uu5Var5.T();
                        jy1 jy1Var = a13.a;
                        if (zG2 || objT6 == jy1Var) {
                            objT6 = new ep2(r0, et5Var9, z25);
                            uu5Var5.t0(objT6);
                        }
                        vd7 vd7Var = new vd7(null, null, null, (gt5) objT6, 31);
                        gt5 gt5Var3 = gt5Var;
                        boolean zG3 = uu5Var5.g(gt5Var3);
                        Object objT7 = uu5Var5.T();
                        if (zG3 || objT7 == jy1Var) {
                            objT7 = new fp2(gt5Var3, e4aVar2, r0);
                            uu5Var5.t0(objT7);
                        }
                        uu5 uu5Var17 = uu5Var5;
                        dbg.h(c4hVar, (gt5) objT7, sr9VarD, r11, t5hVarA, xd7Var, vd7Var, true, 0, 0, null, null, null, h1gVar, null, uu5Var17, 102236160, 0, 48656);
                        uu5 uu5Var18 = uu5Var17;
                        uu5Var18.r(true);
                        ayc.k(uu5Var18, ttf.t(pr9Var3, 8.0f));
                        sr9 sr9VarG2 = dtk.g(ttf.p(pr9Var3, 48.0f), khd.a);
                        if (z25) {
                            uu5Var18.i0(1618360668);
                            jC = akd.n(uu5Var18).a;
                            z14 = false;
                            uu5Var18.r(false);
                        } else {
                            z14 = false;
                            uu5Var18.i0(1618463433);
                            jC = wl2.c(0.3f, akd.n(uu5Var18).a);
                            uu5Var18.r(false);
                        }
                        sr9 sr9VarW = v76.w(sr9VarG2, jC, dl6Var);
                        wa9 wa9VarC2 = tn1.c(xe8.y, z14);
                        int iHashCode4 = Long.hashCode(uu5Var18.U);
                        scb scbVarM4 = uu5Var18.m();
                        sr9 sr9VarF3 = v7h.f0(uu5Var18, sr9VarW);
                        uu5Var18.m0();
                        if (uu5Var18.T) {
                            uu5Var18.l(za7Var);
                        } else {
                            uu5Var18.w0();
                        }
                        tl8.P(e00Var6, uu5Var18, wa9VarC2);
                        tl8.P(e00Var5, uu5Var18, scbVarM4);
                        tb2.x(iHashCode4, uu5Var18, e00Var3, uu5Var18);
                        tl8.P(e00Var4, uu5Var18, sr9VarF3);
                        if (z13 != 0) {
                            uu5Var18.i0(717576645);
                            r4c.a(ttf.p(pr9Var3, 18.0f), akd.n(uu5Var18).b, 2.0f, 0L, 0, 0.0f, uu5Var18, 384, 56);
                            uu5 uu5Var19 = uu5Var18;
                            uu5Var19.r(z14);
                            uu5Var6 = uu5Var19;
                        } else {
                            uu5Var18.i0(717891760);
                            ick.g(et5Var9, ttf.p(pr9Var3, 40.0f), z25, null, null, null, ul8.N(-311587674, new x10((byte) 4, z25), uu5Var18), uu5Var18, 1572864, 56);
                            uu5Var18.r(z14);
                            uu5Var6 = uu5Var18;
                        }
                        lra.x(uu5Var6, true, true, true);
                    } else {
                        uu5Var8.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, ((i5 >> 9) & 896) | 12582912, 122);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(str, z, z2, z3, z4, z5, gt5Var, gt5Var2, et5Var, et5Var2, et5Var3, et5Var4, et5Var5, sr9Var, j, euhVar, et5Var6, et5Var7, i, i2) { // from class: cp2
                public final /* synthetic */ gt5 A;
                public final /* synthetic */ et5 B;
                public final /* synthetic */ et5 C;
                public final /* synthetic */ et5 D;
                public final /* synthetic */ et5 E;
                public final /* synthetic */ et5 F;
                public final /* synthetic */ sr9 G;
                public final /* synthetic */ long H;
                public final /* synthetic */ euh I;
                public final /* synthetic */ et5 J;
                public final /* synthetic */ et5 K;
                public final /* synthetic */ int L;
                public final /* synthetic */ String t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ boolean w;
                public final /* synthetic */ boolean x;
                public final /* synthetic */ boolean y;
                public final /* synthetic */ gt5 z;

                {
                    this.L = i2;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iK = nal.K(1);
                    int iK2 = nal.K(this.L);
                    jz1.f(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, (uu5) obj2, iK, iK2);
                    return woi.a;
                }
            };
        }
    }

    public static final du g(String str) {
        return new du(ual.a0(str));
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0225  */
    /* JADX WARN: Code duplicated, block: B:73:0x022e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0232  */
    public static final void h(ArrayList arrayList, Set set, boolean z, ut5 ut5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        jy1 jy1Var;
        float f;
        Set set2 = set;
        uu5 uu5Var2 = uu5Var;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        set2.getClass();
        ut5Var.getClass();
        uu5Var2.k0(-1761663336);
        int i2 = i | (uu5Var2.g(arrayList) ? 4 : 2) | (uu5Var2.g(set2) ? 32 : 16) | (uu5Var2.h(z) ? 256 : 128) | (uu5Var2.i(ut5Var) ? 2048 : 1024) | 24576;
        if (uu5Var2.Y(i2 & 1, (i2 & 9363) != 9362)) {
            Object objT = uu5Var2.T();
            jy1 jy1Var2 = a13.a;
            if (objT == jy1Var2) {
                objT = new io1();
                uu5Var2.t0(objT);
            }
            io1 io1Var = (io1) objT;
            Boolean boolValueOf = Boolean.valueOf(z);
            int i3 = i2 & 896;
            boolean zI = (i3 == 256) | uu5Var2.i(io1Var);
            Object objT2 = uu5Var2.T();
            if (zI || objT2 == jy1Var2) {
                objT2 = new qa3(z, io1Var, null, (byte) 0);
                uu5Var2.t0(objT2);
            }
            jn4.h((ut5) objT2, uu5Var2, boolValueOf);
            int i4 = ((w04) uu5Var2.k(x13.e)).r0() > 1.3f ? 1 : 2;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarB = dok.b(ttf.f(pr9Var, 1.0f), io1Var);
            be0 be0Var = jn4.c;
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            int i5 = i4;
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarB);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z2 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z2) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var4, uu5Var2, bo2VarA);
            tl8.P(e00Var3, uu5Var2, scbVarM);
            tb2.x(iHashCode, uu5Var2, e00Var2, uu5Var2);
            tl8.P(e00Var, uu5Var2, sr9VarF0);
            int i6 = i3;
            jy1 jy1Var3 = jy1Var2;
            int i7 = i2;
            int i8 = i5;
            pr9 pr9Var2 = pr9Var;
            a7e.o0(ual.d0(R.string.backend_copy_section_title, uu5Var2), ual.d0(R.string.backend_copy_section_body, uu5Var2), ttf.f(pr9Var, 1.0f), uu5Var2, 384, 0);
            float f2 = 8.0f;
            bo2 bo2VarA2 = zn2.a(new ee0(8.0f, true, new ds()), pg1Var, uu5Var2, 6);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, pr9Var2);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var4, uu5Var2, bo2VarA2);
            tl8.P(e00Var3, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var2, uu5Var2);
            tl8.P(e00Var, uu5Var2, sr9VarF1);
            uu5Var2.i0(902466189);
            ArrayList arrayListD0 = ql2.D0(arrayList, i8);
            int size = arrayListD0.size();
            int i9 = 0;
            while (i9 < size) {
                int i10 = i9 + 1;
                List list = (List) arrayListD0.get(i9);
                xhd xhdVarA = uhd.a(new ee0(f2, true, new ds()), xe8.D, uu5Var2, 6);
                e00 e00Var5 = e00Var;
                int iHashCode3 = Long.hashCode(uu5Var2.U);
                scb scbVarM3 = uu5Var2.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var2, pr9Var2);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var4, uu5Var2, xhdVarA);
                tl8.P(e00Var3, uu5Var2, scbVarM3);
                tb2.x(iHashCode3, uu5Var2, e00Var2, uu5Var2);
                e00 e00Var6 = e00Var5;
                Iterator itP = b3.p(uu5Var2, sr9VarF2, e00Var6, -595689390, list);
                while (itP.hasNext()) {
                    wv0 wv0Var = (wv0) itP.next();
                    int i11 = size;
                    boolean zContains = set2.contains(wv0Var);
                    pr9 pr9Var3 = pr9Var2;
                    int i12 = i7;
                    boolean zE = ((i12 & 7168) == 2048) | uu5Var2.e(wv0Var.ordinal());
                    Object objT3 = uu5Var2.T();
                    if (zE) {
                        jy1Var = jy1Var3;
                    } else {
                        jy1Var = jy1Var3;
                        if (objT3 != jy1Var) {
                        }
                        gt5 gt5Var = (gt5) objT3;
                        int i13 = i8;
                        if (1.0f <= 0.0d) {
                            h17.a("invalid weight; must be greater than zero");
                        }
                        if (1.0f > Float.MAX_VALUE) {
                            f = Float.MAX_VALUE;
                        } else {
                            f = 1.0f;
                        }
                        xj7 xj7Var = new xj7(f, true);
                        int i14 = i6;
                        i(wv0Var, zContains, z, gt5Var, xj7Var, uu5Var, i14);
                        set2 = set;
                        size = i11;
                        list = list;
                        uu5Var2 = uu5Var;
                        i8 = i13;
                        e00Var6 = e00Var6;
                        itP = itP;
                        pr9Var2 = pr9Var3;
                        i7 = i12;
                        jy1Var3 = jy1Var;
                        i6 = i14;
                    }
                    objT3 = new zh1(ut5Var, wv0Var, (byte) 10);
                    uu5Var2.t0(objT3);
                    gt5 gt5Var2 = (gt5) objT3;
                    int i15 = i8;
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    if (1.0f > Float.MAX_VALUE) {
                        f = Float.MAX_VALUE;
                    } else {
                        f = 1.0f;
                    }
                    xj7 xj7Var2 = new xj7(f, true);
                    int i16 = i6;
                    i(wv0Var, zContains, z, gt5Var2, xj7Var2, uu5Var, i16);
                    set2 = set;
                    size = i11;
                    list = list;
                    uu5Var2 = uu5Var;
                    i8 = i15;
                    e00Var6 = e00Var6;
                    itP = itP;
                    pr9Var2 = pr9Var3;
                    i7 = i12;
                    jy1Var3 = jy1Var;
                    i6 = i16;
                }
                pr9 pr9Var4 = pr9Var2;
                int i17 = i8;
                int i18 = size;
                e00 e00Var7 = e00Var6;
                int i19 = i6;
                int i20 = i7;
                jy1 jy1Var4 = jy1Var3;
                boolean z3 = false;
                uu5Var2.r(false);
                uu5Var2.i0(-595676787);
                int size2 = i17 - list.size();
                int i21 = 0;
                while (i21 < size2) {
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    ayc.k(uu5Var2, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                    i21++;
                    z3 = false;
                }
                uu5Var2.r(z3);
                uu5Var2.r(true);
                set2 = set;
                size = i18;
                i8 = i17;
                jy1Var3 = jy1Var4;
                e00Var = e00Var7;
                pr9Var2 = pr9Var4;
                i7 = i20;
                f2 = 8.0f;
                i6 = i19;
                i9 = i10;
            }
            lra.x(uu5Var2, false, true, true);
            sr9Var2 = pr9Var2;
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ob((Object) arrayList, (Object) set, z, (qt5) ut5Var, sr9Var2, i, (byte) 6);
        }
    }

    public static final void i(wv0 wv0Var, boolean z, boolean z2, gt5 gt5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        long jL0;
        uu5Var.k0(483629883);
        if ((i & 6) == 0) {
            i2 = (uu5Var.e(wv0Var.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.h(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.i(gt5Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 16384 : 8192;
        }
        int i3 = i2;
        if (uu5Var.Y(i3 & 1, (i3 & 9363) != 9362)) {
            String strN = e77.n(wv0Var, uu5Var);
            String strE0 = ual.e0(R.string.backend_copy_activity, new Object[]{strN}, uu5Var);
            if (z2) {
                uu5Var.i0(911861294);
                jL0 = wl2.c(0.18f, ((pl8) uu5Var.k(sl8.a)).a.a);
            } else {
                uu5Var.i0(911862090);
                jL0 = dbg.l0(uu5Var);
            }
            uu5Var.r(false);
            sr9 sr9VarV0 = o7g.v0(v76.w(b3.h(14.0f, 14.0f, 14.0f, 14.0f, ttf.j(sr9Var, 56.0f, 0.0f, 2)), ((wl2) lsf.a(jL0, null, "copyCellFlash", uu5Var, 384, 10).getValue()).a, qt.e), z, new hgd(2), gt5Var);
            boolean zG = uu5Var.g(strE0);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (zG || objT == obj) {
                objT = new u6(strE0, (byte) 18);
                uu5Var.t0(objT);
            }
            sr9 sr9VarJ0 = leg.J0(a8e.b(sr9VarV0, false, (gt5) objT), 12.0f, 0.0f, 8.0f, 0.0f, 10);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z3 = uu5Var.T;
            et5 et5Var = ci7.l0;
            if (z3) {
                uu5Var.l(et5Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            a7e.n(new ykg(wv0Var), 22.0f, uu5Var, 48);
            pr9 pr9Var = pr9.q;
            ayc.k(uu5Var, ttf.t(pr9Var, 8.0f));
            long j = ((pl8) uu5Var.k(sl8.a)).a.q;
            long jD = qt.D(14);
            po5 po5Var = po5.z;
            xj7 xj7Var = new xj7(1.0f, true);
            Object objT2 = uu5Var.T();
            if (objT2 == obj) {
                objT2 = new v52((byte) 19);
                uu5Var.t0(objT2);
            }
            r4h.b(strN, a8e.a(xj7Var, (gt5) objT2), j, null, jD, null, po5Var, 0L, null, null, 0L, 2, false, 1, 0, null, null, uu5Var, 1597440, 24960, 241576);
            ayc.k(uu5Var, ttf.t(pr9Var, 6.0f));
            sr9 sr9VarQ = ttf.q(pr9Var, 42.0f, 26.0f);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarQ);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(et5Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            hoe.s(z, null, q7b.i0(ttf.m(pr9Var, 52.0f, 32.0f), 0.8f, 0.8f), false, null, uu5Var, ((i3 >> 3) & 14) | 432, 120);
            uu5Var.r(true);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pa3((Object) wv0Var, z, z2, (qt5) gt5Var, sr9Var, i, (byte) 0);
        }
    }

    public static final void j(final String str, final boolean z, final et5 et5Var, final et5 et5Var2, sr9 sr9Var, uu5 uu5Var, final int i) {
        final sr9 sr9Var2;
        str.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(31880092);
        int i2 = (uu5Var.g(str) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= uu5Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(et5Var) ? 256 : 128;
        }
        int i3 = i2 | (uu5Var.i(et5Var2) ? 2048 : 1024) | 24576;
        if (uu5Var.Y(i3 & 1, (i3 & 9363) != 9362)) {
            pr9 pr9Var = pr9.q;
            cz1.v(true, z, ual.d0(R.string.list_delete_title, uu5Var), ual.e0(R.string.list_delete_confirmation, new Object[]{str}, uu5Var), et5Var2, et5Var, pr9Var, null, uu5Var, (i3 & 112) | 6 | ((i3 << 3) & 57344) | ((i3 << 9) & 458752) | 1572864, 128);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: j04
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    jz1.j(str, z, et5Var, et5Var2, sr9Var2, (uu5) obj, nal.K(i | 1));
                    return woi.a;
                }
            };
        }
    }

    public static final void k(lhe lheVar, et5 et5Var, et5 et5Var2, et5 et5Var3, et5 et5Var4, et5 et5Var5, et5 et5Var6, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        lheVar.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        et5Var3.getClass();
        et5Var4.getClass();
        et5Var5.getClass();
        et5Var6.getClass();
        uu5Var.k0(1567727826);
        int i2 = i | (uu5Var.g(lheVar) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(et5Var2) ? 256 : 128) | (uu5Var.i(et5Var3) ? 2048 : 1024) | (uu5Var.i(et5Var4) ? 16384 : 8192) | (uu5Var.i(et5Var5) ? 131072 : 65536) | (uu5Var.i(et5Var6) ? 1048576 : 524288);
        if (uu5Var.Y(i2 & 1, (4793491 & i2) != 4793490)) {
            boolean zW0 = a7e.W0(uu5Var);
            sr9Var2 = sr9Var;
            gjg.a(ttf.f(sr9Var2, 1.0f), new z3g(16.0f, 16.0f, 16.0f, 16.0f), zW0 ? wl2.c(0.022f, -4294967296L) : wl2.c(0.012f, -72057594037927936L), 0L, 0.0f, 0.0f, h8e.c(1.0f, zW0 ? wl2.c(0.1f, -4294967296L) : wl2.c(0.09f, -72057594037927936L)), ul8.N(-2021883859, new t34(et5Var3, lheVar, et5Var, et5Var2, et5Var6, et5Var4, et5Var5), uu5Var), uu5Var, 12582912, 56);
        } else {
            sr9Var2 = sr9Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new fl1(lheVar, et5Var, et5Var2, et5Var3, et5Var4, et5Var5, et5Var6, sr9Var2, i, (byte) 3);
        }
    }

    public static final void l(sr9 sr9Var, float f, long j, uu5 uu5Var, int i, int i2) {
        int i3;
        long jE;
        float f2;
        float f3;
        uu5Var.k0(75144485);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (uu5Var.g(sr9Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= uu5Var.d(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            jE = j;
            i3 |= ((i2 & 4) == 0 && uu5Var.f(jE)) ? 256 : 128;
        } else {
            jE = j;
        }
        boolean z = true;
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                if (i4 != 0) {
                    sr9Var = pr9.q;
                }
                f3 = i5 != 0 ? 1.0f : f;
                if ((i2 & 4) != 0) {
                    jE = dn2.e(24, uu5Var);
                    i3 &= -897;
                }
            } else {
                uu5Var.b0();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
                f3 = f;
            }
            uu5Var.s();
            sr9 sr9VarH = ttf.h(ttf.f(sr9Var, 1.0f), f3);
            boolean z2 = (i3 & 112) == 32;
            if ((((i3 & 896) ^ 384) <= 256 || !uu5Var.f(jE)) && (i3 & 384) != 256) {
                z = false;
            }
            boolean z3 = z2 | z;
            Object objT = uu5Var.T();
            if (z3 || objT == a13.a) {
                objT = new ud4(f3, jE);
                uu5Var.t0(objT);
            }
            bn1.a(sr9VarH, (gt5) objT, uu5Var, 0);
            f2 = f3;
        } else {
            uu5Var.b0();
            f2 = f;
        }
        sr9 sr9Var2 = sr9Var;
        long j2 = jE;
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new vd4(sr9Var2, f2, j2, i, i2);
        }
    }

    public static final void n(of4 of4Var, hf4 hf4Var) {
        of4Var.D(hf4Var);
        of4Var.L0(hf4Var);
    }

    public static final void o(uhi uhiVar, gt5 gt5Var) {
        if (gt5Var.j(uhiVar) != thi.q) {
            return;
        }
        ick.K0(uhiVar, gt5Var);
    }

    public static final Object p(pjc pjcVar, dkc dkcVar) {
        byte b2 = 1;
        fy1 fy1Var = new fy1(1, ayc.J(dkcVar));
        fy1Var.w();
        ek1 ek1Var = new ek1(fy1Var, b2);
        ek1 ek1Var2 = new ek1(fy1Var, (byte) 2);
        j27 j27Var = new j27((Object) ek1Var2, (Object) ek1Var, (byte) 19);
        vkc vkcVar = pjcVar.q;
        String str = vkcVar.h0;
        if (str != null) {
            ek1Var2.j(str);
        } else {
            vkcVar.u.l(new xva(vkcVar, j27Var, (byte) 15), new njc(j27Var, b2));
        }
        return fy1Var.t();
    }

    public static final void q(float f, int i, hod hodVar) {
        Float fValueOf = Float.valueOf(0.0f);
        float fC = k2g.C(f, 2, 4);
        float fZ = k2g.z(fC / 0.45f) - k2g.z((fC - 0.62f) / 0.08f);
        float fM = k2g.M(fC, 0.72f, 0.16f);
        hodVar.d(50.0f, 92.0f, 30.0f, 4.0f, -14018744, 0.28f, hodVar.h(50.0f, 92.0f, 30.0f, 1.0f, -14018744));
        hodVar.r();
        final boolean z = false;
        hodVar.n(((k2g.V(f, 0, 6) * 1.5f) - 4.0f) - (1.5f * fM), 50.0f, 90.0f);
        hodVar.y(0.0f, 1.2f * fM);
        mt0 mt0Var = hodVar.a;
        int i2 = mt0Var.a;
        Integer numValueOf = Integer.valueOf(mt0Var.i);
        Float fValueOf2 = Float.valueOf(0.45f);
        Integer numValueOf2 = Integer.valueOf(mt0Var.a);
        Float fValueOf3 = Float.valueOf(1.0f);
        final boolean z2 = true;
        hod.q(hodVar, 17.0f, 40.0f, 66.0f, 49.0f, 6.0f, i2, 0.0f, hodVar.j(17.0f, 40.0f, 83.0f, 89.0f, fValueOf, numValueOf, fValueOf2, numValueOf2, fValueOf3, Integer.valueOf(mt0Var.h)), 64);
        hod.q(hodVar, 17.0f, 40.0f, 66.0f, 3.0f, 1.5f, -1, 0.3f, null, 128);
        hod.q(hodVar, 20.0f, 46.0f, 60.0f, 40.0f, 4.0f, mt0Var.h, 0.35f, null, 128);
        final float f2 = 34.0f;
        hod.q(hodVar, 17.0f, 34.0f, 66.0f, 8.0f, 2.0f, -1, 0.0f, hod.C(34.0f, 42.0f, -1, -1777428, hodVar), 64);
        final float f3 = 17.0f;
        final float f4 = 8.0f;
        hod.g(hodVar, -14412257, 0.0f, null, new gt5() { // from class: g32
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                float f5;
                god godVar = (god) obj;
                godVar.getClass();
                for (int i3 = 0; i3 < 4; i3++) {
                    float f6 = (i3 * 14.0f) + f3 + 4.0f;
                    boolean z3 = z2;
                    float f7 = f2;
                    float f8 = f4;
                    if (z3) {
                        float f9 = f8 + f7;
                        godVar.e(f6, f9);
                        godVar.d(7.0f + f6, f9);
                        f5 = 12.0f + f6;
                    } else {
                        godVar.e(f6, f7);
                        godVar.d(7.0f + f6, f7);
                        f5 = 12.0f + f6;
                        f7 += f8;
                    }
                    godVar.d(f5, f7);
                    godVar.d(f6 + 5.0f, f7);
                    godVar.m();
                }
                return woi.a;
            }
        }, 6);
        hod.g(hodVar, -3114, 0.55f, null, new h32(hodVar, (byte) 4), 4);
        hod.e(hodVar, 50.0f, 64.0f, 17.0f, 13.5f, -3114, 0.0f, hodVar.l(46.0f, 60.0f, 19.0f, fValueOf, -1, fValueOf3, -3114), 32);
        u6e.a0(65.0f, 13.0f, f, i, -14412257, hodVar);
        hodVar.r();
        hodVar.n((-fZ) * 24.0f, 19.0f, 34.0f);
        final float f5 = 25.0f;
        hod.q(hodVar, 17.0f, 25.0f, 66.0f, 8.5f, 2.0f, -1, 0.0f, hod.C(25.0f, 33.5f, -1, -1777428, hodVar), 64);
        final float f6 = 8.5f;
        hod.g(hodVar, -14412257, 0.0f, null, new gt5() { // from class: g32
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                float f7;
                god godVar = (god) obj;
                godVar.getClass();
                for (int i3 = 0; i3 < 4; i3++) {
                    float f8 = (i3 * 14.0f) + f3 + 4.0f;
                    boolean z3 = z;
                    float f9 = f5;
                    float f10 = f6;
                    if (z3) {
                        float f11 = f10 + f9;
                        godVar.e(f8, f11);
                        godVar.d(7.0f + f8, f11);
                        f7 = 12.0f + f8;
                    } else {
                        godVar.e(f8, f9);
                        godVar.d(7.0f + f8, f9);
                        f7 = 12.0f + f8;
                        f9 += f10;
                    }
                    godVar.d(f7, f9);
                    godVar.d(f8 + 5.0f, f9);
                    godVar.m();
                }
                return woi.a;
            }
        }, 6);
        hod.q(hodVar, 17.0f, 31.5f, 66.0f, 2.0f, 1.0f, -14018744, 0.25f, null, 128);
        hodVar.m();
        hod.b(hodVar, 19.5f, 34.0f, 3.0f, -14020, 0.0f, hodVar.l(18.5f, 33.0f, 3.5f, fValueOf, -1, Float.valueOf(0.5f), -14020, fValueOf3, -5211628), 16);
        float f7 = fM * 0.95f;
        hod.g(hodVar, -1, f7, null, new x22(fM, (byte) 11), 4);
        hodVar.t(87.0f, 22.0f, (fM + 0.4f) * 4.0f, f7, -14020);
        hodVar.m();
    }

    public static final m58 r(m58 m58Var, boolean z, boolean z2) {
        m58Var.getClass();
        int iOrdinal = m58Var.ordinal();
        if (iOrdinal != 0) {
            m58 m58Var2 = m58.t;
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        qp3.c();
                        return null;
                    }
                } else if (!z) {
                    return m58Var2;
                }
            } else if (!z2) {
                return m58Var2;
            }
        }
        return m58Var;
    }

    public static byte[] s(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            deflater.end();
            throw th3;
        }
    }

    public static long t(int i, g9j g9jVar) {
        int i2 = zh3.a[g9jVar.ordinal()];
        int i3 = -1;
        if (i2 != -1) {
            i3 = 1;
            if (i2 == 1) {
                i3 = 0;
            } else if (i2 != 2) {
                qp3.c();
                return 0L;
            }
        }
        return (((long) i) << 32) | (((long) i3) & 4294967295L);
    }

    public static final boolean u(nf4 nf4Var, long j) {
        if (!nf4Var.q.F) {
            return false;
        }
        b27 b27Var = (b27) rn3.S(nf4Var).Y.d;
        if (!b27Var.w0.F) {
            return false;
        }
        long jY = b27Var.Y(0L);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jY >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jY & 4294967295L));
        long j2 = nf4Var.J;
        float f = ((int) (j2 >> 32)) + fIntBitsToFloat;
        float f2 = ((int) (j2 & 4294967295L)) + fIntBitsToFloat2;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
        if (fIntBitsToFloat > fIntBitsToFloat3 || fIntBitsToFloat3 > f) {
            return false;
        }
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L));
        return fIntBitsToFloat2 <= fIntBitsToFloat4 && fIntBitsToFloat4 <= f2;
    }

    public static final void v(float f, int i, hod hodVar) {
        Float fValueOf = Float.valueOf(0.45f);
        Float fValueOf2 = Float.valueOf(0.5f);
        Float fValueOf3 = Float.valueOf(1.0f);
        Float fValueOf4 = Float.valueOf(0.0f);
        hod.b(hodVar, 20.0f, 20.0f, 52.0f, -15253, 0.0f, hodVar.h(20.0f, 18.0f, 52.0f, 0.35f, -15253), 16);
        mt0 mt0Var = hodVar.a;
        hod.g(hodVar, mt0Var.e ? -6480 : -3569094, b3.d(f, 0.4f, 0.4f, 2, 4), null, new e22(f, (byte) 21), 4);
        float fCos = (((float) Math.cos(k2g.L(f, 3, 4))) * 3.0f) + 86.0f;
        float fSin = (((float) Math.sin(k2g.L(f, 3, 4))) * 2.4f) + 64.0f;
        float fC = b3.c(f, 0.25f, 13.0f, -14.0f, 3);
        float fD = b3.d(f, 0.12f, 0.34f, 3, 4);
        float fSqrt = 1.0f / ((float) Math.sqrt(fD));
        hodVar.r();
        hodVar.n(fC, fCos, fSin);
        hodVar.s(1.0f, fD, fCos, fSin);
        hod.x(hodVar, -6656452, 2.4f * fSqrt, 0.0f, null, new c22(fCos, fSin, (byte) 20), 12);
        hodVar.m();
        hodVar.r();
        hodVar.n(k2g.V(f, 0, 6) * 1.4f, 50.0f, 106.0f);
        u6e.B(57.0f, -11568968, dbg.f0(0.35f, -11568968, -14018744), hodVar);
        hod.g(hodVar, -9550288, 0.0f, hodVar.j(20.0f, 83.0f, 80.0f, 104.0f, fValueOf4, Integer.valueOf(dbg.f0(0.15f, -9550288, -1)), fValueOf3, Integer.valueOf(dbg.f0(0.35f, -9550288, -14018744))), new i22((byte) 3), 2);
        hod.g(hodVar, -14020, 0.0f, hodVar.l(32.5f, 87.5f, 6.0f, fValueOf4, -3656, fValueOf2, -14020, fValueOf3, -4161508), new i22((byte) 4), 2);
        float fM = k2g.M(k2g.B(f, 0.5f, 1), 0.5f, 0.3f);
        hodVar.t(36.0f, 87.0f, fM * 4.5f, fM, -1);
        hod.g(hodVar, -2604738, 0.0f, hod.C(79.0f, 97.0f, dbg.f0(0.12f, -2604738, -1), dbg.f0(0.3f, -2604738, -14018744), hodVar), new i22((byte) 5), 2);
        hod.g(hodVar, -1, 0.75f, null, new i22((byte) 6), 4);
        hod.a(hodVar, new float[]{50.0f, 27.0f, 76.0f, 35.0f, 80.0f, 61.0f, 74.0f, 73.0f, 26.0f, 73.0f, 20.0f, 61.0f, 24.0f, 35.0f}, mt0Var.g, 0.0f, null, 28);
        u6e.E(hodVar, 57.0f);
        u6e.D(hodVar, 57.0f, i, f, 0, null, 312);
        hod.p(hodVar, new float[]{20.0f, 39.0f, 19.0f, 59.0f, 23.0f, 69.0f, 26.0f, 55.0f, 30.0f, 51.0f, 34.0f, 54.0f, 39.0f, 47.0f, 45.0f, 53.0f, 51.0f, 46.0f, 57.0f, 53.0f, 62.0f, 47.0f, 67.0f, 54.0f, 71.0f, 51.0f, 74.0f, 55.0f, 77.0f, 69.0f, 81.0f, 59.0f, 80.0f, 39.0f}, 2.0f, mt0Var.a, 0.0f, hodVar.j(36.0f, 39.0f, 60.0f, 65.0f, fValueOf4, Integer.valueOf(mt0Var.i), fValueOf, Integer.valueOf(mt0Var.a), fValueOf3, Integer.valueOf(mt0Var.g)), 8);
        hodVar.d(50.0f, 49.0f, 26.0f, 4.0f, -14018744, 0.3f, hodVar.h(50.0f, 49.0f, 26.0f, 1.0f, -14018744));
        hodVar.r();
        hodVar.y(0.0f, -5.0f);
        hodVar.n(b3.c(f, -0.1f, 1.5f, -5.0f, 1), 50.0f, 45.0f);
        hod.g(hodVar, -6002630, 0.0f, hodVar.j(32.0f, 14.0f, 68.0f, 44.0f, fValueOf4, -2581920, fValueOf2, -6002630, fValueOf3, -10866146), new i22((byte) 7), 2);
        hod.x(hodVar, -10866146, 1.4f, 0.45f, null, new i22((byte) 8), 8);
        hod.g(hodVar, -12901352, 0.0f, null, new i22((byte) 9), 6);
        hod.a(hodVar, new float[]{8.0f, 30.0f, 22.0f, 39.0f, 50.0f, 42.5f, 78.0f, 39.0f, 92.0f, 30.0f, 89.0f, 38.0f, 76.0f, 46.0f, 50.0f, 50.0f, 24.0f, 46.0f, 11.0f, 38.0f}, -6002630, 0.0f, hodVar.j(20.0f, 30.0f, 60.0f, 52.0f, fValueOf4, -2581920, fValueOf, -6002630, fValueOf3, -10866146), 4);
        hod.x(hodVar, -7496, 1.2f, 0.5f, null, new i22((byte) 10), 8);
        hodVar.m();
        float f2 = 13.0f * fD;
        double d2 = (fC * 3.1415927f) / 180.0f;
        hod.x(hodVar, -6656452, 2.4f, 0.0f, null, new c22(fCos - (((float) Math.sin(d2)) * f2), (f2 * ((float) Math.cos(d2))) + fSin, (byte) 16), 12);
        hodVar.r();
        hodVar.n(fC, fCos, fSin);
        hodVar.s(1.0f, fD, fCos, fSin);
        hod.x(hodVar, -6656452, fSqrt * 2.8f, 0.0f, null, new c22(fCos, fSin, (byte) 18), 12);
        hod.x(hodVar, -1917826, fSqrt * 1.5f, 0.0f, null, new c22(fCos, fSin, (byte) 19), 12);
        hod.x(hodVar, -2858, fSqrt * 1.0f, ((float) Math.sin(k2g.C(f, 3, 4) * 3.1415927f)) * 0.9f, null, new p30(fCos, fSin, f, (byte) 25), 8);
        hodVar.m();
        u6e.c0(hodVar, 57.0f, 26.0f, i, f);
        hodVar.m();
    }

    public static final void w(god godVar, float f, float f2, float f3, float f4, int i) {
        int i2 = 0;
        while (i2 < i) {
            float f5 = (i2 * f4) + f;
            god godVar2 = godVar;
            float f6 = f2;
            godVar2.h(b3.e(godVar2, (0.08f * f4) + f5, f6, (0.4f * f4) + f5, f2, f4, 0.9f, f5), f6, f5 + f4, f6 - f3);
            i2++;
            godVar = godVar2;
            f2 = f6;
        }
    }

    public static final String x() {
        String country = Locale.getDefault().getCountry();
        country.getClass();
        return country;
    }

    public static final void y(bjd bjdVar) {
        bjdVar.getClass();
        pw7 pw7VarW = bn1.w();
        jjd jjdVarF0 = bjdVar.f0("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (jjdVarF0.Z()) {
            try {
                pw7VarW.add(jjdVarF0.L(0));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    bv3.l(jjdVarF0, th);
                    throw th2;
                }
            }
        }
        bv3.l(jjdVarF0, null);
        ListIterator listIterator = bn1.n(pw7VarW).listIterator(0);
        while (true) {
            ow7 ow7Var = (ow7) listIterator;
            if (!ow7Var.hasNext()) {
                return;
            }
            String str = (String) ow7Var.next();
            if (edg.E0(str, "room_fts_content_sync_", false)) {
                qt.u(bjdVar, "DROP TRIGGER IF EXISTS ".concat(str));
            }
        }
    }

    public static int z(char c2, CharSequence charSequence, int i) {
        int length = charSequence.length();
        while (i < length) {
            if (charSequence.charAt(i) == c2) {
                return i;
            }
            i++;
        }
        return -1;
    }
}
