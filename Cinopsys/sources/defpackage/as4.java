package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Build;
import android.util.Log;
import android.view.View;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.glance.appwidget.AsyncRequestWorker;
import com.cinopsys.movieshows.R;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class as4 {
    public static jw6 a;
    public static jw6 b;
    public static hv c;
    public static fs d;
    public static oy1 e;
    public static jw6 f;
    public static jw6 g;
    public static jw6 h;

    public static IOException A(File file, IOException iOException) {
        StringBuilder sb = new StringBuilder("Inoperable file:");
        try {
            sb.append(" canonical[" + file.getCanonicalPath() + "] freeSpace[" + file.getFreeSpace() + "]");
        } catch (IOException unused) {
            sb.append(" failed to attach additional metadata");
        }
        return new IOException(sb.toString(), iOException);
    }

    public static IOException B(File file, IOException iOException) {
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            return A(file, iOException);
        }
        if (!parentFile.exists()) {
            return A(file, iOException);
        }
        if (parentFile.isFile()) {
            if (parentFile.canRead()) {
                return parentFile.canWrite() ? A(file, iOException) : A(file, iOException);
            }
            return parentFile.canWrite() ? A(file, iOException) : A(file, iOException);
        }
        if (parentFile.canRead()) {
            return parentFile.canWrite() ? A(file, iOException) : A(file, iOException);
        }
        return parentFile.canWrite() ? A(file, iOException) : A(file, iOException);
    }

    public static final void C(kg2 kg2Var, Object obj) {
        kg2Var.getClass();
        if (kg2Var.e(obj)) {
            obj.getClass();
            return;
        }
        throw new ClassCastException("Value cannot be cast to " + kg2Var.c());
    }

    public static void D(BufferedReader bufferedReader) {
        if (bufferedReader != null) {
            try {
                bufferedReader.close();
            } catch (IOException unused) {
            }
        }
    }

    public static final long E(rx4 rx4Var) {
        int iOrdinal = rx4Var.ordinal();
        if (iOrdinal == 0) {
            return -1785447969718272L;
        }
        if (iOrdinal == 1) {
            return -58972091407400960L;
        }
        if (iOrdinal == 2 || iOrdinal == 3) {
            return -4666327348281344L;
        }
        if (iOrdinal == 4) {
            return -16281396385415168L;
        }
        qp3.c();
        return 0L;
    }

    public static int F(int i, int i2, nl9 nl9Var, oki[] okiVarArr, ml9 ml9Var, ml9 ml9Var2) {
        int iF;
        int iF2;
        boolean z = i < okiVarArr.length && okiVarArr[i] != null;
        boolean z2 = i2 < okiVarArr.length && okiVarArr[i2] != null;
        if (z) {
            iF = okiVarArr[i].a().f();
        } else {
            nl9Var.d(ml9Var, i);
            iF = ml9Var.f();
        }
        if (z2) {
            iF2 = okiVarArr[i2].a().f();
        } else {
            nl9Var.d(ml9Var2, i2);
            iF2 = ml9Var2.f();
        }
        int iMin = Math.min(iF, iF2);
        for (int i3 = 0; i3 < iMin; i3++) {
            int iD = z ? okiVarArr[i].a().d(i3) : ml9Var.d(i3);
            int iD2 = z2 ? okiVarArr[i2].a().d(i3) : ml9Var2.d(i3);
            if (iD != iD2) {
                return iD < iD2 ? -1 : 1;
            }
        }
        return Integer.compare(iF, iF2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long[] G(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            jArr[i] = iArr[i];
        }
        return jArr;
    }

    public static final long H(long j) {
        return ((float) ick.D(bf3.e(-72057594037927936L), bf3.e(j))) >= ((float) ick.D(bf3.e(-4294967296L), bf3.e(j))) ? -72057594037927936L : -4294967296L;
    }

    public static final void I(ph4 ph4Var, long j, float f2, float f3, long j2, gdg gdgVar, float f4) {
        float f5 = gdgVar.a;
        float f6 = f2 - f5;
        float f7 = f6 / 2.0f;
        long jH = rma.h(j, (((long) Float.floatToRawIntBits(f7)) << 32) | (((long) Float.floatToRawIntBits(f7)) & 4294967295L));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L);
        float f8 = f3 - (f5 / 2.0f);
        if (f8 < 0.0f) {
            f8 = 0.0f;
        }
        ph4.H(ph4Var, j2, jH, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f8)) << 32) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L), gdgVar, f4, 192);
    }

    public static final float J(float f2) {
        return f2 * 0.18f;
    }

    public static final String K(String str) {
        str.getClass();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (P(cCharAt)) {
                sb.append(cCharAt);
            } else if (cCharAt == ' ') {
                sb.append('+');
            } else {
                int i2 = i;
                while (i2 < str.length() && !P(str.charAt(i2)) && str.charAt(i2) != ' ') {
                    i2++;
                }
                for (byte b2 : edg.v0(str.substring(i, i2))) {
                    sb.append('%');
                    sb.append("0123456789ABCDEF".charAt((b2 & 255) >> 4));
                    sb.append("0123456789ABCDEF".charAt(b2 & 15));
                }
                i = i2;
            }
            i++;
        }
        return sb.toString();
    }

    public static final jw6 L() {
        jw6 jw6Var = f;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.IosShare", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarJ = b3.j(16.0f, 5.0f, -1.42f, 1.42f);
        q6bVarJ.i(-1.59f, -1.59f);
        q6bVarJ.h(12.99f, 16.0f);
        q6bVarJ.g(-1.98f);
        q6bVarJ.h(11.01f, 4.83f);
        q6bVarJ.h(9.42f, 6.42f);
        q6bVarJ.h(8.0f, 5.0f);
        tb2.B(q6bVarJ, 4.0f, -4.0f, 4.0f, 4.0f);
        q6bVarJ.j(20.0f, 10.0f);
        q6bVarJ.o(11.0f);
        q6bVarJ.e(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        q6bVarJ.h(6.0f, 23.0f);
        q6bVarJ.e(-1.11f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        q6bVarJ.h(4.0f, 10.0f);
        q6bVarJ.e(0.0f, -1.11f, 0.89f, -2.0f, 2.0f, -2.0f);
        q6bVarJ.g(3.0f);
        q6bVarJ.o(2.0f);
        q6bVarJ.h(6.0f, 10.0f);
        q6bVarJ.o(11.0f);
        q6bVarJ.g(12.0f);
        q6bVarJ.h(18.0f, 10.0f);
        q6bVarJ.g(-3.0f);
        q6bVarJ.h(15.0f, 8.0f);
        q6bVarJ.g(3.0f);
        q6bVarJ.e(1.1f, 0.0f, 2.0f, 0.89f, 2.0f, 2.0f);
        q6bVarJ.c();
        iw6.a(iw6Var, q6bVarJ.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        f = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 M() {
        jw6 jw6Var = g;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("AutoMirrored.Outlined.KeyboardArrowRight", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new x6b(8.59f, 16.59f));
        arrayList.add(new w6b(13.17f, 12.0f));
        arrayList.add(new w6b(8.59f, 7.41f));
        arrayList.add(new w6b(10.0f, 6.0f));
        arrayList.add(new e7b(6.0f, 6.0f));
        arrayList.add(new e7b(-6.0f, 6.0f));
        arrayList.add(new e7b(-1.41f, -1.41f));
        arrayList.add(t6b.c);
        iw6.a(iw6Var, arrayList, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        g = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 N() {
        jw6 jw6Var = h;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.Language", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(11.99f, 2.0f);
        q6bVarI.d(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        q6bVarI.m(4.47f, 10.0f, 9.99f, 10.0f);
        q6bVarI.d(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
        q6bVarI.l(17.52f, 2.0f, 11.99f, 2.0f);
        q6bVarI.c();
        q6bVarI.j(18.92f, 8.0f);
        q6bVarI.g(-2.95f);
        q6bVarI.e(-0.32f, -1.25f, -0.78f, -2.45f, -1.38f, -3.56f);
        q6bVarI.e(1.84f, 0.63f, 3.37f, 1.91f, 4.33f, 3.56f);
        q6bVarI.c();
        q6bVarI.j(12.0f, 4.04f);
        q6bVarI.e(0.83f, 1.2f, 1.48f, 2.53f, 1.91f, 3.96f);
        q6bVarI.g(-3.82f);
        q6bVarI.e(0.43f, -1.43f, 1.08f, -2.76f, 1.91f, -3.96f);
        q6bVarI.c();
        q6bVarI.j(4.26f, 14.0f);
        q6bVarI.d(4.1f, 13.36f, 4.0f, 12.69f, 4.0f, 12.0f);
        q6bVarI.m(0.1f, -1.36f, 0.26f, -2.0f);
        q6bVarI.g(3.38f);
        q6bVarI.e(-0.08f, 0.66f, -0.14f, 1.32f, -0.14f, 2.0f);
        q6bVarI.m(0.06f, 1.34f, 0.14f, 2.0f);
        tb2.y(q6bVarI, 4.26f, 14.0f, 5.08f, 16.0f);
        q6bVarI.g(2.95f);
        q6bVarI.e(0.32f, 1.25f, 0.78f, 2.45f, 1.38f, 3.56f);
        q6bVarI.e(-1.84f, -0.63f, -3.37f, -1.9f, -4.33f, -3.56f);
        lra.y(q6bVarI, 8.03f, 8.0f, 5.08f, 8.0f);
        q6bVarI.e(0.96f, -1.66f, 2.49f, -2.93f, 4.33f, -3.56f);
        q6bVarI.d(8.81f, 5.55f, 8.35f, 6.75f, 8.03f, 8.0f);
        q6bVarI.c();
        q6bVarI.j(12.0f, 19.96f);
        q6bVarI.e(-0.83f, -1.2f, -1.48f, -2.53f, -1.91f, -3.96f);
        q6bVarI.g(3.82f);
        q6bVarI.e(-0.43f, 1.43f, -1.08f, 2.76f, -1.91f, 3.96f);
        lra.y(q6bVarI, 14.34f, 14.0f, 9.66f, 14.0f);
        q6bVarI.e(-0.09f, -0.66f, -0.16f, -1.32f, -0.16f, -2.0f);
        q6bVarI.m(0.07f, -1.35f, 0.16f, -2.0f);
        q6bVarI.g(4.68f);
        q6bVarI.e(0.09f, 0.65f, 0.16f, 1.32f, 0.16f, 2.0f);
        q6bVarI.m(-0.07f, 1.34f, -0.16f, 2.0f);
        q6bVarI.c();
        q6bVarI.j(14.59f, 19.56f);
        q6bVarI.e(0.6f, -1.11f, 1.06f, -2.31f, 1.38f, -3.56f);
        q6bVarI.g(2.95f);
        q6bVarI.e(-0.96f, 1.65f, -2.49f, 2.93f, -4.33f, 3.56f);
        q6bVarI.c();
        q6bVarI.j(16.36f, 14.0f);
        q6bVarI.e(0.08f, -0.66f, 0.14f, -1.32f, 0.14f, -2.0f);
        q6bVarI.m(-0.06f, -1.34f, -0.14f, -2.0f);
        q6bVarI.g(3.38f);
        q6bVarI.e(0.16f, 0.64f, 0.26f, 1.31f, 0.26f, 2.0f);
        q6bVarI.m(-0.1f, 1.36f, -0.26f, 2.0f);
        q6bVarI.g(-3.38f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        h = jw6VarB;
        return jw6VarB;
    }

    public static final boolean O(int i) {
        return i == 1 || i == 2;
    }

    public static final boolean P(char c2) {
        if ('a' <= c2 && c2 < '{') {
            return true;
        }
        if ('A' > c2 || c2 >= '[') {
            return ('0' <= c2 && c2 < ':') || c2 == '.' || c2 == '-' || c2 == '*' || c2 == '_';
        }
        return true;
    }

    public static final boolean Q(char c2) {
        if ('a' <= c2 && c2 < '{') {
            return true;
        }
        if ('A' > c2 || c2 >= '[') {
            return ('0' <= c2 && c2 < ':') || xcg.L0("_-!.~'()*", c2);
        }
        return true;
    }

    public static final int R(rx4 rx4Var) {
        int iOrdinal = rx4Var.ordinal();
        if (iOrdinal == 0) {
            return R.string.episode_type_series_premiere;
        }
        if (iOrdinal == 1) {
            return R.string.episode_type_season_premiere;
        }
        if (iOrdinal == 2) {
            return R.string.episode_type_mid_season_finale;
        }
        if (iOrdinal == 3) {
            return R.string.episode_type_season_finale;
        }
        if (iOrdinal == 4) {
            return R.string.episode_type_series_finale;
        }
        qp3.c();
        return 0;
    }

    public static void S(String str) {
        if (Log.isLoggable("InstallReferrerClient", 2)) {
            Log.v("InstallReferrerClient", str);
        }
    }

    public static void T(String str) {
        if (Log.isLoggable("InstallReferrerClient", 5)) {
            Log.w("InstallReferrerClient", str);
        }
    }

    public static final boolean U(Context context, gt5 gt5Var) {
        if (!vo5.a.get() && (!e77.i(Build.MANUFACTURER, "vivo") || Build.VERSION.SDK_INT >= 35)) {
            return false;
        }
        ri7 ri7VarX = ej7.x();
        gt5Var.j(ri7VarX);
        ej7 ej7Var = (ej7) ri7VarX.b();
        context.getClass();
        gck gckVarE = gck.e(context);
        gckVarE.getClass();
        lpa lpaVar = new lpa(AsyncRequestWorker.class);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            int iA = ej7Var.a(null);
            byte[] bArr = new byte[iA];
            Logger logger = mj2.b;
            jj2 jj2Var = new jj2(iA, bArr);
            ej7Var.l(jj2Var);
            if (jj2Var.y() != 0) {
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            linkedHashMap.put("request", sp3.b(bArr));
            ln3 ln3Var = new ln3(linkedHashMap);
            ick.C0(ln3Var);
            gckVarE.b(((lpa) lpaVar.h(ln3Var)).b());
            lpa lpaVar2 = (lpa) new lpa(AsyncRequestWorker.class).g(3650L, TimeUnit.DAYS);
            lpaVar2.c.j = new f63(new eaa(null), taa.q, true, false, false, false, -1L, -1L, ql2.D1(new LinkedHashSet()));
            gckVarE.d("updateRequestWorkerKeepEnabled", y05.t, (mpa) lpaVar2.b());
            return true;
        } catch (IOException e2) {
            throw new RuntimeException("Serializing " + ej7.class.getName() + " to a byte array threw an IOException (should never happen).", e2);
        }
    }

    public static final zv6 V(zv6 zv6Var, boolean z) {
        if (!z) {
            return zv6Var;
        }
        wp1 wp1VarY = zv6Var.Y();
        return (wp1VarY.n(0L, hv3.b) || wp1VarY.n(0L, hv3.a)) ? ual.b(new qyc(new mr5(zv6Var.Y())), zv6Var.getFileSystem()) : zv6Var;
    }

    public static void W(int[] iArr, nl9 nl9Var, oki[] okiVarArr, ml9 ml9Var, ml9 ml9Var2, int i, int i2) {
        if (i >= i2) {
            return;
        }
        int i3 = (i + i2) >>> 1;
        if (F(iArr[i3], iArr[i], nl9Var, okiVarArr, ml9Var, ml9Var2) < 0) {
            int i4 = iArr[i];
            iArr[i] = iArr[i3];
            iArr[i3] = i4;
        }
        if (F(iArr[i2], iArr[i], nl9Var, okiVarArr, ml9Var, ml9Var2) < 0) {
            int i5 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i5;
        }
        if (F(iArr[i2], iArr[i3], nl9Var, okiVarArr, ml9Var, ml9Var2) < 0) {
            int i6 = iArr[i3];
            iArr[i3] = iArr[i2];
            iArr[i2] = i6;
        }
        int i7 = iArr[i3];
        iArr[i3] = iArr[i2];
        iArr[i2] = i7;
        int i8 = i - 1;
        for (int i9 = i; i9 < i2; i9++) {
            if (F(iArr[i9], i7, nl9Var, okiVarArr, ml9Var, ml9Var2) < 0) {
                i8++;
                int i10 = iArr[i8];
                iArr[i8] = iArr[i9];
                iArr[i9] = i10;
            }
        }
        int i11 = i8 + 1;
        int i12 = iArr[i11];
        iArr[i11] = iArr[i2];
        iArr[i2] = i12;
        W(iArr, nl9Var, okiVarArr, ml9Var, ml9Var2, i, i8);
        W(iArr, nl9Var, okiVarArr, ml9Var, ml9Var2, i8 + 2, i2);
    }

    public static final jz5 X(az5 az5Var, float f2, long j) {
        return s06.m0(az5Var, f2).a(new jy5(1.0f, j, 0L, j));
    }

    public static final float Y(float f2, float f3) {
        if (f3 <= 0.0f) {
            return 0.0f;
        }
        return (1.0f - (1.0f / (((f2 * 0.55f) / f3) + 1.0f))) * f3;
    }

    public static boolean Z(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null && bArr.length >= bArr2.length) {
            for (int i = 0; i < bArr2.length; i++) {
                if (bArr[i] == bArr2[i]) {
                }
            }
            return true;
        }
        return false;
    }

    public static final void a(et5 et5Var, boolean z, long j, ea6 ea6Var, gt5 gt5Var, uu5 uu5Var, int i) {
        uu5Var.k0(-1604304463);
        int i2 = i | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.f(j) ? 2048 : 1024) | (uu5Var.i(gt5Var) ? 131072 : 65536);
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = tb2.h(uu5Var);
            }
            c3a c3aVar = (c3a) objT;
            n86.a(((i2 >> 6) & 14) | 48, ul8.N(1732572183, new du6(qgl.b0(c3aVar, z ? 1.1f : 1.0f, uu5Var, 6, 0), gt5Var, et5Var, c3aVar, z, ea6Var, j), uu5Var), uu5Var, z);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gx(et5Var, z, j, ea6Var, gt5Var, i);
        }
    }

    public static final w35 a0(v35 v35Var, wh9 wh9Var, String str, String str2) {
        v35Var.getClass();
        Integer num = v35Var.o;
        Integer num2 = (num == null || num.intValue() <= 0) ? null : num;
        return new w35(v35Var.a, v35Var.e, wh9Var, v35Var.c, v35Var.d, str, str2, null, null, null, v35Var.h, v35Var.i, v35Var.j, v35Var.k, null, v35Var.b, Integer.valueOf(v35Var.f), v35Var.g, v35Var.l, v35Var.m, v35Var.n, num2, num2 != null ? v35Var.p : null, 16896);
    }

    public static final void b(int i, uu5 uu5Var, sr9 sr9Var) {
        sr9 sr9Var2;
        uu5Var.k0(-1785754147);
        int i2 = i | 6;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            String strD0 = ual.d0(R.string.badge_caught_up, uu5Var);
            t5h t5hVar = ((pl8) uu5Var.k(sl8.a)).b.o;
            po5 po5Var = po5.A;
            jhd jhdVarB = khd.b(4.0f);
            pr9 pr9Var = pr9.q;
            r4h.b(strD0, leg.G0(v76.w(pr9Var, -71912943834365952L, jhdVarB), 6.0f, 2.0f), -4294967296L, null, 0L, null, po5Var, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVar, uu5Var, 1573248, 24960, 110520);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new db(sr9Var2, i, (byte) 7);
        }
    }

    public static final w35 b0(jgb jgbVar, n45 n45Var) {
        String str;
        int i;
        String str2;
        Long l;
        String str3 = jgbVar.b;
        if (str3 == null) {
            return null;
        }
        Integer num = jgbVar.c;
        wh9 wh9Var = wh9.z;
        String str4 = jgbVar.f;
        String str5 = jgbVar.g;
        if (n45Var == null || (str = n45Var.c) == null) {
            str = "";
        }
        String str6 = str;
        if (n45Var != null) {
            String str7 = n45Var.d;
            i = n45Var.e;
            l = n45Var.f;
            str2 = str7;
        } else {
            i = 0;
            str2 = null;
            l = null;
        }
        return new w35(str3, num, wh9Var, str4, null, str5, null, null, null, null, str6, str2, i, l, null, null, null, null, false, false, false, null, null, 8372800);
    }

    public static final void c(int i, uu5 uu5Var, sr9 sr9Var) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1371916115);
        int i2 = i | (uu5Var.g(sr9Var) ? 4 : 2);
        if (uu5Var2.Y(i2 & 1, (i2 & 3) != 2)) {
            sr9 sr9VarW = v76.w(ttf.f(sr9Var, 1.0f), wl2.c(0.85f, -71912943834365952L), qt.e);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarW);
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
            r4h.b(ual.d0(R.string.badge_caught_up, uu5Var2), leg.H0(pr9.q, 0.0f, 3.0f, 1), -4294967296L, null, 0L, null, po5.A, 0L, null, new xyg(3), 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.o, uu5Var, 1573296, 24960, 109496);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new db(sr9Var, i, (byte) 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0059  */
    /* JADX WARN: Code duplicated, block: B:35:0x006a  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f1  */
    public static final ne6 c0(mui muiVar) {
        fxh fxhVar;
        Integer num;
        String strValueOf;
        fxh fxhVar2;
        Integer num2;
        String str;
        Integer num3;
        Integer numValueOf;
        Integer num4;
        Integer num5;
        Double d2;
        Double d3;
        bzh bzhVar;
        yyh yyhVar;
        yyh yyhVar2;
        yyh yyhVar3;
        yyh yyhVar4;
        muiVar.getClass();
        hai haiVar = muiVar.g;
        l1i l1iVar = muiVar.e;
        ixh ixhVar = muiVar.f;
        String str2 = muiVar.h;
        String str3 = muiVar.b;
        String str4 = muiVar.c;
        String str5 = muiVar.d;
        if (!muiVar.g() ? ixhVar == null || (fxhVar = ixhVar.d) == null || (num = fxhVar.a) == null || (strValueOf = String.valueOf(num.intValue())) == null : l1iVar == null || (yyhVar4 = l1iVar.c) == null || (strValueOf = String.valueOf(yyhVar4.a)) == null) {
            strValueOf = "0";
        }
        if (muiVar.g()) {
            if (l1iVar == null || (yyhVar3 = l1iVar.c) == null) {
                num2 = null;
            } else {
                num2 = yyhVar3.d;
            }
        } else if (ixhVar == null || (fxhVar2 = ixhVar.d) == null) {
            num2 = null;
        } else {
            num2 = fxhVar2.d;
        }
        if (muiVar.g()) {
            if (l1iVar != null) {
                str = l1iVar.a;
            } else {
                str = null;
            }
        } else if (ixhVar != null) {
            str = ixhVar.c;
        } else {
            str = null;
        }
        Integer num6 = l1iVar != null ? l1iVar.b : null;
        String strValueOf2 = (haiVar == null || (yyhVar2 = haiVar.c) == null) ? null : String.valueOf(yyhVar2.a);
        Integer num7 = (haiVar == null || (yyhVar = haiVar.c) == null) ? null : yyhVar.d;
        String str6 = haiVar != null ? haiVar.a : null;
        if (ixhVar != null) {
            Integer numValueOf2 = Integer.valueOf(ixhVar.a);
            numValueOf = Integer.valueOf(ixhVar.b);
            num3 = numValueOf2;
        } else {
            num3 = null;
            numValueOf = null;
        }
        if (muiVar.g()) {
            if (l1iVar != null) {
                num4 = l1iVar.f;
                num5 = num4;
            } else {
                num5 = null;
            }
        } else if (ixhVar != null) {
            num4 = ixhVar.f;
            num5 = num4;
        } else {
            num5 = null;
        }
        String strD = (ixhVar == null || (bzhVar = ixhVar.h) == null) ? null : bzhVar.d();
        String strC = muiVar.c();
        String strB = muiVar.g() ? muiVar.b() : muiVar.d();
        if (muiVar.g()) {
            if (l1iVar != null) {
                d2 = l1iVar.k;
                d3 = d2;
            } else {
                d3 = null;
            }
        } else if (ixhVar != null) {
            d2 = ixhVar.g;
            d3 = d2;
        } else {
            d3 = null;
        }
        return new ne6(str2, str3, str4, str5, strValueOf, num2, str, num6, strValueOf2, num7, str6, null, num3, numValueOf, num5, strD, strC, strB, d3, false, null, null);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:63:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:68:0x0204  */
    /* JADX WARN: Code duplicated, block: B:74:0x028c  */
    public static final void d(String str, gt5 gt5Var, String str2, sr9 sr9Var, et5 et5Var, uu5 uu5Var, int i) {
        jy1 jy1Var;
        boolean z;
        Object objT;
        e4a e4aVar;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        gt5Var.getClass();
        str2.getClass();
        uu5Var2.k0(-382947400);
        int i2 = (uu5Var2.g(str) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= uu5Var2.i(gt5Var) ? 32 : 16;
        }
        int i3 = i2 | (uu5Var2.g(str2) ? 256 : 128);
        if ((i & 3072) == 0) {
            i3 |= uu5Var2.g(sr9Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= uu5Var2.i(et5Var) ? 16384 : 8192;
        }
        if (uu5Var2.Y(i3 & 1, (i3 & 9363) != 9362)) {
            zk4 zk4Var = sl8.a;
            long j = ((pl8) uu5Var2.k(zk4Var)).a.r;
            long j2 = ((pl8) uu5Var2.k(zk4Var)).a.q;
            long j3 = ((pl8) uu5Var2.k(zk4Var)).a.s;
            e1g e1gVar = (e1g) uu5Var2.k(x13.m);
            Object objT2 = uu5Var2.T();
            jy1 jy1Var2 = a13.a;
            if (objT2 == jy1Var2) {
                int length = str.length();
                objT2 = tl8.B(new c4h(4, ual.c(length, length), str));
                uu5Var2.t0(objT2);
            }
            e4a e4aVar2 = (e4a) objT2;
            boolean z2 = (i3 & 14) == 4;
            Object objT3 = uu5Var2.T();
            if (z2 || objT3 == jy1Var2) {
                objT3 = new oc5(str, e4aVar2, null, (byte) 0);
                uu5Var2.t0(objT3);
            }
            jn4.h((ut5) objT3, uu5Var2, str);
            sr9 sr9VarH0 = leg.H0(v76.w(b3.h(8.0f, 8.0f, 8.0f, 8.0f, ttf.h(sr9Var, 40.0f)), m26.i(qf2.g(j, uu5Var2), uu5Var2), qt.e), 12.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH0);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, xhdVarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            jw6 jw6VarQ = q7b.Q();
            pr9 pr9Var = pr9.q;
            rs6.a(jw6VarQ, null, ttf.p(pr9Var, 20.0f), j3, uu5Var2, 48, 0);
            ayc.k(uu5Var2, ttf.t(pr9Var, 8.0f));
            c4h c4hVar = (c4h) e4aVar2.getValue();
            xj7 xj7Var = new xj7(1.0f, true);
            t5h t5hVarA = t5h.a(((pl8) uu5Var2.k(zk4Var)).b.k, j2, 0L, null, null, 0L, null, 0L, null, null, 0, 16777214);
            h1g h1gVar = new h1g(j2);
            xd7 xd7Var = new xd7(0, 0, 7, 119);
            boolean zG = uu5Var2.g(e1gVar);
            Object objT4 = uu5Var2.T();
            if (zG) {
                jy1Var = jy1Var2;
            } else {
                jy1Var = jy1Var2;
                if (objT4 != jy1Var) {
                }
                vd7 vd7Var = new vd7((gt5) objT4, null, null, null, 62);
                if ((i3 & 112) == 32) {
                    z = true;
                } else {
                    z = false;
                }
                objT = uu5Var2.T();
                if (!z || objT == jy1Var) {
                    e4aVar = e4aVar2;
                    objT = new fp2(gt5Var, e4aVar, (byte) 10);
                    uu5Var2.t0(objT);
                } else {
                    e4aVar = e4aVar2;
                }
                dbg.h(c4hVar, (gt5) objT, xj7Var, false, t5hVarA, xd7Var, vd7Var, true, 0, 0, null, null, null, h1gVar, ul8.N(2050806809, new nc5(str2, j3, e4aVar, (byte) 0), uu5Var2), uu5Var2, 102236160, 196608, 15896);
                uu5Var2 = uu5Var2;
                if (str.length() > 0 || et5Var == null) {
                    uu5Var2.i0(-1098093690);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-1098530945);
                    ick.g(et5Var, ttf.p(pr9Var, 32.0f), false, null, null, null, ul8.N(-1452605931, new e11(j3, (byte) 1), uu5Var2), uu5Var2, ((i3 >> 12) & 14) | 1572864, 60);
                    uu5Var2 = uu5Var2;
                    uu5Var2.r(false);
                }
                uu5Var2.r(true);
            }
            objT4 = new h21(e1gVar, (byte) 1);
            uu5Var2.t0(objT4);
            vd7 vd7Var2 = new vd7((gt5) objT4, null, null, null, 62);
            if ((i3 & 112) == 32) {
                z = true;
            } else {
                z = false;
            }
            objT = uu5Var2.T();
            if (z) {
                e4aVar = e4aVar2;
                objT = new fp2(gt5Var, e4aVar, (byte) 10);
                uu5Var2.t0(objT);
            } else {
                e4aVar = e4aVar2;
                objT = new fp2(gt5Var, e4aVar, (byte) 10);
                uu5Var2.t0(objT);
            }
            dbg.h(c4hVar, (gt5) objT, xj7Var, false, t5hVarA, xd7Var, vd7Var2, true, 0, 0, null, null, null, h1gVar, ul8.N(2050806809, new nc5(str2, j3, e4aVar, (byte) 0), uu5Var2), uu5Var2, 102236160, 196608, 15896);
            uu5Var2 = uu5Var2;
            if (str.length() > 0) {
                uu5Var2.i0(-1098093690);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1098093690);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lz0((Object) str, (Object) gt5Var, str2, (Object) sr9Var, et5Var, i, (byte) 3);
        }
    }

    public static final ujc d0(v66 v66Var) {
        zw0 zw0Var;
        wjc wjcVar;
        v66Var.getClass();
        Integer num = v66Var.j;
        String str = v66Var.k;
        if (str == null) {
            str = "";
        }
        if (num != null) {
            int iIntValue = num.intValue();
            zw0.Companion.getClass();
            zw0[] zw0VarArrValues = zw0.values();
            int length = zw0VarArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    zw0Var = null;
                    break;
                }
                zw0Var = zw0VarArrValues[i];
                if (zw0Var.a() == iIntValue) {
                    break;
                }
                i++;
            }
            if (zw0Var != null) {
                switch (iy4.a[zw0Var.ordinal()]) {
                    case 1:
                        wjcVar = wjc.StoreProblemError;
                        break;
                    case 2:
                        wjcVar = wjc.ReceiptAlreadyInUseError;
                        break;
                    case 3:
                        wjcVar = wjc.InvalidReceiptError;
                        break;
                    case 4:
                    case 5:
                    case 6:
                        wjcVar = wjc.InvalidCredentialsError;
                        break;
                    case 7:
                    case 8:
                        wjcVar = wjc.PurchaseInvalidError;
                        break;
                    case 9:
                    case 10:
                        wjcVar = wjc.InvalidAppUserIdError;
                        break;
                    case 11:
                        wjcVar = wjc.StoreProblemError;
                        break;
                    case 12:
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        wjcVar = wjc.ConfigurationError;
                        break;
                    case 14:
                        wjcVar = wjc.StoreProblemError;
                        break;
                    case 15:
                        wjcVar = wjc.IneligibleError;
                        break;
                    case 16:
                    case 17:
                        wjcVar = wjc.InvalidSubscriberAttributesError;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                        wjcVar = wjc.UnexpectedBackendResponseError;
                        break;
                    case 22:
                    case 23:
                        wjcVar = wjc.OperationAlreadyInProgressError;
                        break;
                    case 24:
                        wjcVar = wjc.PaymentPendingError;
                        break;
                    case 25:
                        wjcVar = wjc.ConfigurationError;
                        break;
                    case 26:
                        wjcVar = wjc.UnsupportedError;
                        break;
                    case 27:
                        wjcVar = wjc.PurchaseInvalidError;
                        break;
                    case 28:
                        wjcVar = wjc.ProductAlreadyPurchasedError;
                        break;
                    case 29:
                        wjcVar = wjc.PurchaseInvalidError;
                        break;
                    default:
                        qp3.c();
                        return null;
                }
                return new ujc(wjcVar, str);
            }
        }
        wjc wjcVar2 = wjc.UnknownBackendError;
        StringBuilder sb = new StringBuilder("Backend Code: ");
        Object obj = num;
        if (num == null) {
            obj = "N/A";
        }
        sb.append(obj);
        sb.append(" - ");
        sb.append(str);
        return new ujc(wjcVar2, sb.toString());
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0273  */
    /* JADX WARN: Code duplicated, block: B:103:0x0293 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:106:0x0299  */
    /* JADX WARN: Code duplicated, block: B:109:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:110:0x0326  */
    /* JADX WARN: Code duplicated, block: B:113:0x0337  */
    /* JADX WARN: Code duplicated, block: B:114:0x0371  */
    /* JADX WARN: Code duplicated, block: B:116:0x037c  */
    /* JADX WARN: Code duplicated, block: B:117:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:119:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:122:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x0089  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x0097  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:79:0x0122  */
    /* JADX WARN: Code duplicated, block: B:80:0x0136  */
    /* JADX WARN: Code duplicated, block: B:83:0x0170  */
    /* JADX WARN: Code duplicated, block: B:84:0x0173  */
    /* JADX WARN: Code duplicated, block: B:87:0x018e  */
    /* JADX WARN: Code duplicated, block: B:90:0x01a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:92:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:95:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:96:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:99:0x026d  */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, ml4, pg1] */
    /* JADX WARN: Type inference failed for: r2v7 */
    public static final void e(String str, boolean z, et5 et5Var, sr9 sr9Var, boolean z2, jw6 jw6Var, uu5 uu5Var, int i, int i2) {
        int i3;
        sr9 sr9Var2;
        int i4;
        boolean z3;
        int i5;
        int i6;
        jw6 jw6Var2;
        int i7;
        int i8;
        boolean z4;
        sr9 sr9Var3;
        boolean z5;
        jw6 jw6Var3;
        f0d f0dVarW;
        pr9 pr9Var;
        boolean z6;
        jw6 jw6Var4;
        z3g z3gVar;
        zk4 zk4Var;
        long j;
        long jG;
        zz zzVarA;
        long j2;
        zz zzVarA2;
        zz zzVarA3;
        float f2;
        float f3;
        zz zzVarA4;
        Object objT;
        c3a c3aVar;
        c30 c30VarB0;
        et5 et5Var2;
        t5h t5hVar;
        uu5 uu5Var2;
        ?? r2;
        sr9 sr9Var4;
        sr9 sr9VarP;
        boolean z7;
        jw6 jw6Var5;
        uu5 uu5Var3 = uu5Var;
        str.getClass();
        et5Var.getClass();
        uu5Var3.k0(-210453874);
        int i9 = 2;
        if ((i & 6) == 0) {
            i3 = (uu5Var3.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var3.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var3.i(et5Var) ? 256 : 128;
        }
        int i10 = i2 & 8;
        if (i10 == 0) {
            if ((i & 3072) == 0) {
                sr9Var2 = sr9Var;
                i3 |= uu5Var3.g(sr9Var2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    z3 = z2;
                    if (uu5Var3.h(z3)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((196608 & i) == 0) {
                        jw6Var2 = jw6Var;
                        if (uu5Var3.g(jw6Var2)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                        i3 |= i7;
                    }
                    i8 = i3;
                    if ((i8 & 74899) != 74898) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (uu5Var3.Y(i8 & 1, z4)) {
                        pr9Var = pr9.q;
                        if (i10 != 0) {
                            sr9Var2 = pr9Var;
                        }
                        if (i4 != 0) {
                            z6 = false;
                        } else {
                            z6 = z3;
                        }
                        if (i6 != 0) {
                            jw6Var4 = null;
                        } else {
                            jw6Var4 = jw6Var2;
                        }
                        z3gVar = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
                        zk4Var = sl8.a;
                        j = ((pl8) uu5Var3.k(zk4Var)).a.r;
                        long j3 = ((pl8) uu5Var3.k(zk4Var)).a.s;
                        if (z) {
                            uu5Var3.i0(1021484889);
                            jG = ((hc2) uu5Var3.k(p6h.g)).j;
                            uu5Var3.r(false);
                        } else {
                            uu5Var3.i0(1021549648);
                            jG = qf2.g(wl2.c(0.5f, j), uu5Var3);
                            uu5Var3.r(false);
                        }
                        zzVarA = lsf.a(jG, pp6.z(), "toggleChipBackground", uu5Var3, 384, 8);
                        if (z) {
                            uu5Var3.i0(1021783543);
                            j2 = ((hc2) uu5Var3.k(p6h.g)).k;
                            uu5Var3.r(false);
                        } else {
                            uu5Var3.i0(1021849945);
                            j2 = ((pl8) uu5Var3.k(zk4Var)).a.q;
                            uu5Var3.r(false);
                        }
                        zzVarA2 = lsf.a(j2, pp6.z(), "toggleChipContent", uu5Var3, 384, 8);
                        zzVarA3 = lsf.a(qf2.f(z, uu5Var3), pp6.z(), "toggleChipBorder", uu5Var3, 384, 8);
                        f2 = 1.0f;
                        if (z) {
                            f2 = 0.0f;
                            f3 = 0.0f;
                        } else {
                            f3 = 0.0f;
                        }
                        float f4 = f3;
                        zzVarA4 = b00.a(f2, pp6.z(), "toggleChipBorderWidth", uu5Var, 384, 8);
                        objT = uu5Var.T();
                        if (objT == a13.a) {
                            objT = tb2.h(uu5Var);
                        }
                        c3aVar = (c3a) objT;
                        c30VarB0 = qgl.b0(c3aVar, 0.92f, uu5Var, 54, 0);
                        vm1 vm1VarE0 = qgl.e0(z, et5Var, uu5Var);
                        if (z6 && jw6Var4 == null) {
                            et5Var2 = vm1VarE0;
                        } else {
                            et5Var2 = et5Var;
                        }
                        t5hVar = ((pl8) uu5Var.k(zk4Var)).b.m;
                        if (uu5Var.k(m26.b) != null) {
                            uu5Var.i0(1023037865);
                            sr9Var4 = sr9Var2;
                            uu5Var2 = uu5Var;
                            sr9 sr9VarM = m26.m(pr9Var, et5Var2, z, false, uu5Var2, 4);
                            uu5Var2.r(false);
                            sr9VarP = sr9VarM;
                            i9 = 2;
                            r2 = 0;
                        } else {
                            uu5Var2 = uu5Var;
                            r2 = 0;
                            sr9Var4 = sr9Var2;
                            uu5Var2.i0(1023161462);
                            uu5Var2.r(false);
                            float fFloatValue = ((Number) c30VarB0.t.getValue()).floatValue();
                            sr9VarP = ayc.p(ual.d(v76.w(dtk.g(q7b.i0(pr9Var, fFloatValue, fFloatValue), z3gVar), ((wl2) zzVarA.getValue()).a, qt.e), ((cf4) zzVarA4.getValue()).q, ((wl2) zzVarA3.getValue()).a, z3gVar), c3aVar, sfd.a(false, 0.0f, 0L, null, 255), false, null, null, et5Var2, 28);
                        }
                        sr9 sr9VarH0 = leg.H0(ttf.j(sr9Var4.K(sr9VarP), 36.0f, f4, i9), 12.0f, f4, i9);
                        xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
                        int iHashCode = Long.hashCode(uu5Var2.U);
                        scb scbVarM = uu5Var2.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH0);
                        u03.d.getClass();
                        uu5Var2.m0();
                        if (uu5Var2.T) {
                            uu5Var2.l(ci7.l0);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(akd.y, uu5Var2, xhdVarA);
                        tl8.P(akd.x, uu5Var2, scbVarM);
                        tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                        tl8.K(uu5Var2);
                        tl8.P(akd.w, uu5Var2, sr9VarF0);
                        if (z || z6 || jw6Var4 != null) {
                            z7 = false;
                        } else {
                            z7 = true;
                        }
                        wr4 wr4VarA = qr4.f(ayc.o0(150, 0, r2, 6), f4, i9).a(qr4.b(ayc.e0(1.0f, 1500.0f, r2, 4), r2, 14));
                        h15 h15VarA = qr4.g(ayc.o0(150, 0, r2, 6), f4, 2).a(qr4.j(ayc.e0(1.0f, 1500.0f, r2, 4), r2, 14));
                        cz2 cz2VarN = ul8.N(573244874, new c20(zzVarA2, (byte) 1), uu5Var2);
                        uu5 uu5Var4 = uu5Var2;
                        sr9Var3 = sr9Var4;
                        ul8.e(z7, null, wr4VarA, h15VarA, null, cz2VarN, uu5Var4, 1572870, 18);
                        uu5Var3 = uu5Var4;
                        if (jw6Var4 != null) {
                            uu5Var3.i0(-1574727249);
                            jw6 jw6Var6 = jw6Var4;
                            rs6.a(jw6Var6, null, ttf.p(pr9Var, 20.0f), ((wl2) zzVarA2.getValue()).a, uu5Var, ((i8 >> 15) & 14) | 432, 0);
                            jw6Var5 = jw6Var6;
                            uu5Var3 = uu5Var;
                            uu5Var3.r(false);
                        } else {
                            jw6Var5 = jw6Var4;
                            uu5Var3.i0(-1574603280);
                            uu5Var3.r(false);
                        }
                        if (str.length() > 0) {
                            uu5Var3.i0(-1574551603);
                            r4h.b(str, null, ((wl2) zzVarA2.getValue()).a, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, i8 & 14, 0, 131066);
                            uu5Var3 = uu5Var;
                            uu5Var3.r(false);
                        } else {
                            uu5Var3.i0(-1574354288);
                            uu5Var3.r(false);
                        }
                        if (z6) {
                            uu5Var3.i0(-1574319630);
                            ayc.k(uu5Var3, ttf.t(pr9Var, 4.0f));
                            uu5 uu5Var5 = uu5Var3;
                            rs6.a(qt.A(), null, ttf.p(pr9Var, 18.0f), ((wl2) zzVarA2.getValue()).a, uu5Var5, 432, 0);
                            uu5Var3 = uu5Var5;
                            uu5Var3.r(false);
                        } else {
                            uu5Var3.i0(-1574044784);
                            uu5Var3.r(false);
                        }
                        uu5Var3.r(true);
                        z5 = z6;
                        jw6Var3 = jw6Var5;
                    } else {
                        uu5Var3.b0();
                        sr9Var3 = sr9Var2;
                        z5 = z3;
                        jw6Var3 = jw6Var2;
                    }
                    f0dVarW = uu5Var3.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new jc5(str, z, et5Var, sr9Var3, z5, jw6Var3, i, i2);
                    }
                }
                i3 |= 196608;
                jw6Var2 = jw6Var;
                i8 = i3;
                if ((i8 & 74899) != 74898) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (uu5Var3.Y(i8 & 1, z4)) {
                    pr9Var = pr9.q;
                    if (i10 != 0) {
                        sr9Var2 = pr9Var;
                    }
                    if (i4 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    if (i6 != 0) {
                        jw6Var4 = null;
                    } else {
                        jw6Var4 = jw6Var2;
                    }
                    z3gVar = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
                    zk4Var = sl8.a;
                    j = ((pl8) uu5Var3.k(zk4Var)).a.r;
                    long j4 = ((pl8) uu5Var3.k(zk4Var)).a.s;
                    if (z) {
                        uu5Var3.i0(1021484889);
                        jG = ((hc2) uu5Var3.k(p6h.g)).j;
                        uu5Var3.r(false);
                    } else {
                        uu5Var3.i0(1021549648);
                        jG = qf2.g(wl2.c(0.5f, j), uu5Var3);
                        uu5Var3.r(false);
                    }
                    zzVarA = lsf.a(jG, pp6.z(), "toggleChipBackground", uu5Var3, 384, 8);
                    if (z) {
                        uu5Var3.i0(1021783543);
                        j2 = ((hc2) uu5Var3.k(p6h.g)).k;
                        uu5Var3.r(false);
                    } else {
                        uu5Var3.i0(1021849945);
                        j2 = ((pl8) uu5Var3.k(zk4Var)).a.q;
                        uu5Var3.r(false);
                    }
                    zzVarA2 = lsf.a(j2, pp6.z(), "toggleChipContent", uu5Var3, 384, 8);
                    zzVarA3 = lsf.a(qf2.f(z, uu5Var3), pp6.z(), "toggleChipBorder", uu5Var3, 384, 8);
                    f2 = 1.0f;
                    if (z) {
                        f2 = 0.0f;
                        f3 = 0.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    float f5 = f3;
                    zzVarA4 = b00.a(f2, pp6.z(), "toggleChipBorderWidth", uu5Var, 384, 8);
                    objT = uu5Var.T();
                    if (objT == a13.a) {
                        objT = tb2.h(uu5Var);
                    }
                    c3aVar = (c3a) objT;
                    c30VarB0 = qgl.b0(c3aVar, 0.92f, uu5Var, 54, 0);
                    vm1 vm1VarE1 = qgl.e0(z, et5Var, uu5Var);
                    if (z6) {
                        et5Var2 = et5Var;
                    } else {
                        et5Var2 = et5Var;
                    }
                    t5hVar = ((pl8) uu5Var.k(zk4Var)).b.m;
                    if (uu5Var.k(m26.b) != null) {
                        uu5Var.i0(1023037865);
                        sr9Var4 = sr9Var2;
                        uu5Var2 = uu5Var;
                        sr9 sr9VarM2 = m26.m(pr9Var, et5Var2, z, false, uu5Var2, 4);
                        uu5Var2.r(false);
                        sr9VarP = sr9VarM2;
                        i9 = 2;
                        r2 = 0;
                    } else {
                        uu5Var2 = uu5Var;
                        r2 = 0;
                        sr9Var4 = sr9Var2;
                        uu5Var2.i0(1023161462);
                        uu5Var2.r(false);
                        float fFloatValue2 = ((Number) c30VarB0.t.getValue()).floatValue();
                        sr9VarP = ayc.p(ual.d(v76.w(dtk.g(q7b.i0(pr9Var, fFloatValue2, fFloatValue2), z3gVar), ((wl2) zzVarA.getValue()).a, qt.e), ((cf4) zzVarA4.getValue()).q, ((wl2) zzVarA3.getValue()).a, z3gVar), c3aVar, sfd.a(false, 0.0f, 0L, null, 255), false, null, null, et5Var2, 28);
                    }
                    sr9 sr9VarH1 = leg.H0(ttf.j(sr9Var4.K(sr9VarP), 36.0f, f5, i9), 12.0f, f5, i9);
                    xhd xhdVarA2 = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
                    int iHashCode2 = Long.hashCode(uu5Var2.U);
                    scb scbVarM2 = uu5Var2.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarH1);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(ci7.l0);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, xhdVarA2);
                    tl8.P(akd.x, uu5Var2, scbVarM2);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF1);
                    if (z) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    wr4 wr4VarA2 = qr4.f(ayc.o0(150, 0, r2, 6), f5, i9).a(qr4.b(ayc.e0(1.0f, 1500.0f, r2, 4), r2, 14));
                    h15 h15VarA2 = qr4.g(ayc.o0(150, 0, r2, 6), f5, 2).a(qr4.j(ayc.e0(1.0f, 1500.0f, r2, 4), r2, 14));
                    cz2 cz2VarN2 = ul8.N(573244874, new c20(zzVarA2, (byte) 1), uu5Var2);
                    uu5 uu5Var6 = uu5Var2;
                    sr9Var3 = sr9Var4;
                    ul8.e(z7, null, wr4VarA2, h15VarA2, null, cz2VarN2, uu5Var6, 1572870, 18);
                    uu5Var3 = uu5Var6;
                    if (jw6Var4 != null) {
                        uu5Var3.i0(-1574727249);
                        jw6 jw6Var7 = jw6Var4;
                        rs6.a(jw6Var7, null, ttf.p(pr9Var, 20.0f), ((wl2) zzVarA2.getValue()).a, uu5Var, ((i8 >> 15) & 14) | 432, 0);
                        jw6Var5 = jw6Var7;
                        uu5Var3 = uu5Var;
                        uu5Var3.r(false);
                    } else {
                        jw6Var5 = jw6Var4;
                        uu5Var3.i0(-1574603280);
                        uu5Var3.r(false);
                    }
                    if (str.length() > 0) {
                        uu5Var3.i0(-1574551603);
                        r4h.b(str, null, ((wl2) zzVarA2.getValue()).a, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, i8 & 14, 0, 131066);
                        uu5Var3 = uu5Var;
                        uu5Var3.r(false);
                    } else {
                        uu5Var3.i0(-1574354288);
                        uu5Var3.r(false);
                    }
                    if (z6) {
                        uu5Var3.i0(-1574319630);
                        ayc.k(uu5Var3, ttf.t(pr9Var, 4.0f));
                        uu5 uu5Var7 = uu5Var3;
                        rs6.a(qt.A(), null, ttf.p(pr9Var, 18.0f), ((wl2) zzVarA2.getValue()).a, uu5Var7, 432, 0);
                        uu5Var3 = uu5Var7;
                        uu5Var3.r(false);
                    } else {
                        uu5Var3.i0(-1574044784);
                        uu5Var3.r(false);
                    }
                    uu5Var3.r(true);
                    z5 = z6;
                    jw6Var3 = jw6Var5;
                } else {
                    uu5Var3.b0();
                    sr9Var3 = sr9Var2;
                    z5 = z3;
                    jw6Var3 = jw6Var2;
                }
                f0dVarW = uu5Var3.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new jc5(str, z, et5Var, sr9Var3, z5, jw6Var3, i, i2);
                }
            }
            i3 |= 24576;
            z3 = z2;
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    jw6Var2 = jw6Var;
                    if (uu5Var3.g(jw6Var2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                i8 = i3;
                if ((i8 & 74899) != 74898) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (uu5Var3.Y(i8 & 1, z4)) {
                    pr9Var = pr9.q;
                    if (i10 != 0) {
                        sr9Var2 = pr9Var;
                    }
                    if (i4 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    if (i6 != 0) {
                        jw6Var4 = null;
                    } else {
                        jw6Var4 = jw6Var2;
                    }
                    z3gVar = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
                    zk4Var = sl8.a;
                    j = ((pl8) uu5Var3.k(zk4Var)).a.r;
                    long j5 = ((pl8) uu5Var3.k(zk4Var)).a.s;
                    if (z) {
                        uu5Var3.i0(1021484889);
                        jG = ((hc2) uu5Var3.k(p6h.g)).j;
                        uu5Var3.r(false);
                    } else {
                        uu5Var3.i0(1021549648);
                        jG = qf2.g(wl2.c(0.5f, j), uu5Var3);
                        uu5Var3.r(false);
                    }
                    zzVarA = lsf.a(jG, pp6.z(), "toggleChipBackground", uu5Var3, 384, 8);
                    if (z) {
                        uu5Var3.i0(1021783543);
                        j2 = ((hc2) uu5Var3.k(p6h.g)).k;
                        uu5Var3.r(false);
                    } else {
                        uu5Var3.i0(1021849945);
                        j2 = ((pl8) uu5Var3.k(zk4Var)).a.q;
                        uu5Var3.r(false);
                    }
                    zzVarA2 = lsf.a(j2, pp6.z(), "toggleChipContent", uu5Var3, 384, 8);
                    zzVarA3 = lsf.a(qf2.f(z, uu5Var3), pp6.z(), "toggleChipBorder", uu5Var3, 384, 8);
                    f2 = 1.0f;
                    if (z) {
                        f2 = 0.0f;
                        f3 = 0.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    float f6 = f3;
                    zzVarA4 = b00.a(f2, pp6.z(), "toggleChipBorderWidth", uu5Var, 384, 8);
                    objT = uu5Var.T();
                    if (objT == a13.a) {
                        objT = tb2.h(uu5Var);
                    }
                    c3aVar = (c3a) objT;
                    c30VarB0 = qgl.b0(c3aVar, 0.92f, uu5Var, 54, 0);
                    vm1 vm1VarE2 = qgl.e0(z, et5Var, uu5Var);
                    if (z6) {
                        et5Var2 = et5Var;
                    } else {
                        et5Var2 = et5Var;
                    }
                    t5hVar = ((pl8) uu5Var.k(zk4Var)).b.m;
                    if (uu5Var.k(m26.b) != null) {
                        uu5Var.i0(1023037865);
                        sr9Var4 = sr9Var2;
                        uu5Var2 = uu5Var;
                        sr9 sr9VarM3 = m26.m(pr9Var, et5Var2, z, false, uu5Var2, 4);
                        uu5Var2.r(false);
                        sr9VarP = sr9VarM3;
                        i9 = 2;
                        r2 = 0;
                    } else {
                        uu5Var2 = uu5Var;
                        r2 = 0;
                        sr9Var4 = sr9Var2;
                        uu5Var2.i0(1023161462);
                        uu5Var2.r(false);
                        float fFloatValue3 = ((Number) c30VarB0.t.getValue()).floatValue();
                        sr9VarP = ayc.p(ual.d(v76.w(dtk.g(q7b.i0(pr9Var, fFloatValue3, fFloatValue3), z3gVar), ((wl2) zzVarA.getValue()).a, qt.e), ((cf4) zzVarA4.getValue()).q, ((wl2) zzVarA3.getValue()).a, z3gVar), c3aVar, sfd.a(false, 0.0f, 0L, null, 255), false, null, null, et5Var2, 28);
                    }
                    sr9 sr9VarH2 = leg.H0(ttf.j(sr9Var4.K(sr9VarP), 36.0f, f6, i9), 12.0f, f6, i9);
                    xhd xhdVarA3 = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
                    int iHashCode3 = Long.hashCode(uu5Var2.U);
                    scb scbVarM3 = uu5Var2.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarH2);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(ci7.l0);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, xhdVarA3);
                    tl8.P(akd.x, uu5Var2, scbVarM3);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode3));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF2);
                    if (z) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    wr4 wr4VarA3 = qr4.f(ayc.o0(150, 0, r2, 6), f6, i9).a(qr4.b(ayc.e0(1.0f, 1500.0f, r2, 4), r2, 14));
                    h15 h15VarA3 = qr4.g(ayc.o0(150, 0, r2, 6), f6, 2).a(qr4.j(ayc.e0(1.0f, 1500.0f, r2, 4), r2, 14));
                    cz2 cz2VarN3 = ul8.N(573244874, new c20(zzVarA2, (byte) 1), uu5Var2);
                    uu5 uu5Var8 = uu5Var2;
                    sr9Var3 = sr9Var4;
                    ul8.e(z7, null, wr4VarA3, h15VarA3, null, cz2VarN3, uu5Var8, 1572870, 18);
                    uu5Var3 = uu5Var8;
                    if (jw6Var4 != null) {
                        uu5Var3.i0(-1574727249);
                        jw6 jw6Var8 = jw6Var4;
                        rs6.a(jw6Var8, null, ttf.p(pr9Var, 20.0f), ((wl2) zzVarA2.getValue()).a, uu5Var, ((i8 >> 15) & 14) | 432, 0);
                        jw6Var5 = jw6Var8;
                        uu5Var3 = uu5Var;
                        uu5Var3.r(false);
                    } else {
                        jw6Var5 = jw6Var4;
                        uu5Var3.i0(-1574603280);
                        uu5Var3.r(false);
                    }
                    if (str.length() > 0) {
                        uu5Var3.i0(-1574551603);
                        r4h.b(str, null, ((wl2) zzVarA2.getValue()).a, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, i8 & 14, 0, 131066);
                        uu5Var3 = uu5Var;
                        uu5Var3.r(false);
                    } else {
                        uu5Var3.i0(-1574354288);
                        uu5Var3.r(false);
                    }
                    if (z6) {
                        uu5Var3.i0(-1574319630);
                        ayc.k(uu5Var3, ttf.t(pr9Var, 4.0f));
                        uu5 uu5Var9 = uu5Var3;
                        rs6.a(qt.A(), null, ttf.p(pr9Var, 18.0f), ((wl2) zzVarA2.getValue()).a, uu5Var9, 432, 0);
                        uu5Var3 = uu5Var9;
                        uu5Var3.r(false);
                    } else {
                        uu5Var3.i0(-1574044784);
                        uu5Var3.r(false);
                    }
                    uu5Var3.r(true);
                    z5 = z6;
                    jw6Var3 = jw6Var5;
                } else {
                    uu5Var3.b0();
                    sr9Var3 = sr9Var2;
                    z5 = z3;
                    jw6Var3 = jw6Var2;
                }
                f0dVarW = uu5Var3.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new jc5(str, z, et5Var, sr9Var3, z5, jw6Var3, i, i2);
                }
            }
            i3 |= 196608;
            jw6Var2 = jw6Var;
            i8 = i3;
            if ((i8 & 74899) != 74898) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var3.Y(i8 & 1, z4)) {
                pr9Var = pr9.q;
                if (i10 != 0) {
                    sr9Var2 = pr9Var;
                }
                if (i4 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                if (i6 != 0) {
                    jw6Var4 = null;
                } else {
                    jw6Var4 = jw6Var2;
                }
                z3gVar = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
                zk4Var = sl8.a;
                j = ((pl8) uu5Var3.k(zk4Var)).a.r;
                long j6 = ((pl8) uu5Var3.k(zk4Var)).a.s;
                if (z) {
                    uu5Var3.i0(1021484889);
                    jG = ((hc2) uu5Var3.k(p6h.g)).j;
                    uu5Var3.r(false);
                } else {
                    uu5Var3.i0(1021549648);
                    jG = qf2.g(wl2.c(0.5f, j), uu5Var3);
                    uu5Var3.r(false);
                }
                zzVarA = lsf.a(jG, pp6.z(), "toggleChipBackground", uu5Var3, 384, 8);
                if (z) {
                    uu5Var3.i0(1021783543);
                    j2 = ((hc2) uu5Var3.k(p6h.g)).k;
                    uu5Var3.r(false);
                } else {
                    uu5Var3.i0(1021849945);
                    j2 = ((pl8) uu5Var3.k(zk4Var)).a.q;
                    uu5Var3.r(false);
                }
                zzVarA2 = lsf.a(j2, pp6.z(), "toggleChipContent", uu5Var3, 384, 8);
                zzVarA3 = lsf.a(qf2.f(z, uu5Var3), pp6.z(), "toggleChipBorder", uu5Var3, 384, 8);
                f2 = 1.0f;
                if (z) {
                    f2 = 0.0f;
                    f3 = 0.0f;
                } else {
                    f3 = 0.0f;
                }
                float f7 = f3;
                zzVarA4 = b00.a(f2, pp6.z(), "toggleChipBorderWidth", uu5Var, 384, 8);
                objT = uu5Var.T();
                if (objT == a13.a) {
                    objT = tb2.h(uu5Var);
                }
                c3aVar = (c3a) objT;
                c30VarB0 = qgl.b0(c3aVar, 0.92f, uu5Var, 54, 0);
                vm1 vm1VarE3 = qgl.e0(z, et5Var, uu5Var);
                if (z6) {
                    et5Var2 = et5Var;
                } else {
                    et5Var2 = et5Var;
                }
                t5hVar = ((pl8) uu5Var.k(zk4Var)).b.m;
                if (uu5Var.k(m26.b) != null) {
                    uu5Var.i0(1023037865);
                    sr9Var4 = sr9Var2;
                    uu5Var2 = uu5Var;
                    sr9 sr9VarM4 = m26.m(pr9Var, et5Var2, z, false, uu5Var2, 4);
                    uu5Var2.r(false);
                    sr9VarP = sr9VarM4;
                    i9 = 2;
                    r2 = 0;
                } else {
                    uu5Var2 = uu5Var;
                    r2 = 0;
                    sr9Var4 = sr9Var2;
                    uu5Var2.i0(1023161462);
                    uu5Var2.r(false);
                    float fFloatValue4 = ((Number) c30VarB0.t.getValue()).floatValue();
                    sr9VarP = ayc.p(ual.d(v76.w(dtk.g(q7b.i0(pr9Var, fFloatValue4, fFloatValue4), z3gVar), ((wl2) zzVarA.getValue()).a, qt.e), ((cf4) zzVarA4.getValue()).q, ((wl2) zzVarA3.getValue()).a, z3gVar), c3aVar, sfd.a(false, 0.0f, 0L, null, 255), false, null, null, et5Var2, 28);
                }
                sr9 sr9VarH3 = leg.H0(ttf.j(sr9Var4.K(sr9VarP), 36.0f, f7, i9), 12.0f, f7, i9);
                xhd xhdVarA4 = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
                int iHashCode4 = Long.hashCode(uu5Var2.U);
                scb scbVarM4 = uu5Var2.m();
                sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarH3);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(ci7.l0);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(akd.y, uu5Var2, xhdVarA4);
                tl8.P(akd.x, uu5Var2, scbVarM4);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode4));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF3);
                if (z) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                wr4 wr4VarA4 = qr4.f(ayc.o0(150, 0, r2, 6), f7, i9).a(qr4.b(ayc.e0(1.0f, 1500.0f, r2, 4), r2, 14));
                h15 h15VarA4 = qr4.g(ayc.o0(150, 0, r2, 6), f7, 2).a(qr4.j(ayc.e0(1.0f, 1500.0f, r2, 4), r2, 14));
                cz2 cz2VarN4 = ul8.N(573244874, new c20(zzVarA2, (byte) 1), uu5Var2);
                uu5 uu5Var10 = uu5Var2;
                sr9Var3 = sr9Var4;
                ul8.e(z7, null, wr4VarA4, h15VarA4, null, cz2VarN4, uu5Var10, 1572870, 18);
                uu5Var3 = uu5Var10;
                if (jw6Var4 != null) {
                    uu5Var3.i0(-1574727249);
                    jw6 jw6Var9 = jw6Var4;
                    rs6.a(jw6Var9, null, ttf.p(pr9Var, 20.0f), ((wl2) zzVarA2.getValue()).a, uu5Var, ((i8 >> 15) & 14) | 432, 0);
                    jw6Var5 = jw6Var9;
                    uu5Var3 = uu5Var;
                    uu5Var3.r(false);
                } else {
                    jw6Var5 = jw6Var4;
                    uu5Var3.i0(-1574603280);
                    uu5Var3.r(false);
                }
                if (str.length() > 0) {
                    uu5Var3.i0(-1574551603);
                    r4h.b(str, null, ((wl2) zzVarA2.getValue()).a, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, i8 & 14, 0, 131066);
                    uu5Var3 = uu5Var;
                    uu5Var3.r(false);
                } else {
                    uu5Var3.i0(-1574354288);
                    uu5Var3.r(false);
                }
                if (z6) {
                    uu5Var3.i0(-1574319630);
                    ayc.k(uu5Var3, ttf.t(pr9Var, 4.0f));
                    uu5 uu5Var11 = uu5Var3;
                    rs6.a(qt.A(), null, ttf.p(pr9Var, 18.0f), ((wl2) zzVarA2.getValue()).a, uu5Var11, 432, 0);
                    uu5Var3 = uu5Var11;
                    uu5Var3.r(false);
                } else {
                    uu5Var3.i0(-1574044784);
                    uu5Var3.r(false);
                }
                uu5Var3.r(true);
                z5 = z6;
                jw6Var3 = jw6Var5;
            } else {
                uu5Var3.b0();
                sr9Var3 = sr9Var2;
                z5 = z3;
                jw6Var3 = jw6Var2;
            }
            f0dVarW = uu5Var3.w();
            if (f0dVarW != null) {
                f0dVarW.d = new jc5(str, z, et5Var, sr9Var3, z5, jw6Var3, i, i2);
            }
        }
        i3 |= 3072;
        sr9Var2 = sr9Var;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                z3 = z2;
                if (uu5Var3.h(z3)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    jw6Var2 = jw6Var;
                    if (uu5Var3.g(jw6Var2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                i8 = i3;
                if ((i8 & 74899) != 74898) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (uu5Var3.Y(i8 & 1, z4)) {
                    pr9Var = pr9.q;
                    if (i10 != 0) {
                        sr9Var2 = pr9Var;
                    }
                    if (i4 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    if (i6 != 0) {
                        jw6Var4 = null;
                    } else {
                        jw6Var4 = jw6Var2;
                    }
                    z3gVar = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
                    zk4Var = sl8.a;
                    j = ((pl8) uu5Var3.k(zk4Var)).a.r;
                    long j7 = ((pl8) uu5Var3.k(zk4Var)).a.s;
                    if (z) {
                        uu5Var3.i0(1021484889);
                        jG = ((hc2) uu5Var3.k(p6h.g)).j;
                        uu5Var3.r(false);
                    } else {
                        uu5Var3.i0(1021549648);
                        jG = qf2.g(wl2.c(0.5f, j), uu5Var3);
                        uu5Var3.r(false);
                    }
                    zzVarA = lsf.a(jG, pp6.z(), "toggleChipBackground", uu5Var3, 384, 8);
                    if (z) {
                        uu5Var3.i0(1021783543);
                        j2 = ((hc2) uu5Var3.k(p6h.g)).k;
                        uu5Var3.r(false);
                    } else {
                        uu5Var3.i0(1021849945);
                        j2 = ((pl8) uu5Var3.k(zk4Var)).a.q;
                        uu5Var3.r(false);
                    }
                    zzVarA2 = lsf.a(j2, pp6.z(), "toggleChipContent", uu5Var3, 384, 8);
                    zzVarA3 = lsf.a(qf2.f(z, uu5Var3), pp6.z(), "toggleChipBorder", uu5Var3, 384, 8);
                    f2 = 1.0f;
                    if (z) {
                        f2 = 0.0f;
                        f3 = 0.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    float f8 = f3;
                    zzVarA4 = b00.a(f2, pp6.z(), "toggleChipBorderWidth", uu5Var, 384, 8);
                    objT = uu5Var.T();
                    if (objT == a13.a) {
                        objT = tb2.h(uu5Var);
                    }
                    c3aVar = (c3a) objT;
                    c30VarB0 = qgl.b0(c3aVar, 0.92f, uu5Var, 54, 0);
                    vm1 vm1VarE4 = qgl.e0(z, et5Var, uu5Var);
                    if (z6) {
                        et5Var2 = et5Var;
                    } else {
                        et5Var2 = et5Var;
                    }
                    t5hVar = ((pl8) uu5Var.k(zk4Var)).b.m;
                    if (uu5Var.k(m26.b) != null) {
                        uu5Var.i0(1023037865);
                        sr9Var4 = sr9Var2;
                        uu5Var2 = uu5Var;
                        sr9 sr9VarM5 = m26.m(pr9Var, et5Var2, z, false, uu5Var2, 4);
                        uu5Var2.r(false);
                        sr9VarP = sr9VarM5;
                        i9 = 2;
                        r2 = 0;
                    } else {
                        uu5Var2 = uu5Var;
                        r2 = 0;
                        sr9Var4 = sr9Var2;
                        uu5Var2.i0(1023161462);
                        uu5Var2.r(false);
                        float fFloatValue5 = ((Number) c30VarB0.t.getValue()).floatValue();
                        sr9VarP = ayc.p(ual.d(v76.w(dtk.g(q7b.i0(pr9Var, fFloatValue5, fFloatValue5), z3gVar), ((wl2) zzVarA.getValue()).a, qt.e), ((cf4) zzVarA4.getValue()).q, ((wl2) zzVarA3.getValue()).a, z3gVar), c3aVar, sfd.a(false, 0.0f, 0L, null, 255), false, null, null, et5Var2, 28);
                    }
                    sr9 sr9VarH4 = leg.H0(ttf.j(sr9Var4.K(sr9VarP), 36.0f, f8, i9), 12.0f, f8, i9);
                    xhd xhdVarA5 = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
                    int iHashCode5 = Long.hashCode(uu5Var2.U);
                    scb scbVarM5 = uu5Var2.m();
                    sr9 sr9VarF4 = v7h.f0(uu5Var2, sr9VarH4);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(ci7.l0);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, xhdVarA5);
                    tl8.P(akd.x, uu5Var2, scbVarM5);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode5));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF4);
                    if (z) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    wr4 wr4VarA5 = qr4.f(ayc.o0(150, 0, r2, 6), f8, i9).a(qr4.b(ayc.e0(1.0f, 1500.0f, r2, 4), r2, 14));
                    h15 h15VarA5 = qr4.g(ayc.o0(150, 0, r2, 6), f8, 2).a(qr4.j(ayc.e0(1.0f, 1500.0f, r2, 4), r2, 14));
                    cz2 cz2VarN5 = ul8.N(573244874, new c20(zzVarA2, (byte) 1), uu5Var2);
                    uu5 uu5Var12 = uu5Var2;
                    sr9Var3 = sr9Var4;
                    ul8.e(z7, null, wr4VarA5, h15VarA5, null, cz2VarN5, uu5Var12, 1572870, 18);
                    uu5Var3 = uu5Var12;
                    if (jw6Var4 != null) {
                        uu5Var3.i0(-1574727249);
                        jw6 jw6Var10 = jw6Var4;
                        rs6.a(jw6Var10, null, ttf.p(pr9Var, 20.0f), ((wl2) zzVarA2.getValue()).a, uu5Var, ((i8 >> 15) & 14) | 432, 0);
                        jw6Var5 = jw6Var10;
                        uu5Var3 = uu5Var;
                        uu5Var3.r(false);
                    } else {
                        jw6Var5 = jw6Var4;
                        uu5Var3.i0(-1574603280);
                        uu5Var3.r(false);
                    }
                    if (str.length() > 0) {
                        uu5Var3.i0(-1574551603);
                        r4h.b(str, null, ((wl2) zzVarA2.getValue()).a, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, i8 & 14, 0, 131066);
                        uu5Var3 = uu5Var;
                        uu5Var3.r(false);
                    } else {
                        uu5Var3.i0(-1574354288);
                        uu5Var3.r(false);
                    }
                    if (z6) {
                        uu5Var3.i0(-1574319630);
                        ayc.k(uu5Var3, ttf.t(pr9Var, 4.0f));
                        uu5 uu5Var13 = uu5Var3;
                        rs6.a(qt.A(), null, ttf.p(pr9Var, 18.0f), ((wl2) zzVarA2.getValue()).a, uu5Var13, 432, 0);
                        uu5Var3 = uu5Var13;
                        uu5Var3.r(false);
                    } else {
                        uu5Var3.i0(-1574044784);
                        uu5Var3.r(false);
                    }
                    uu5Var3.r(true);
                    z5 = z6;
                    jw6Var3 = jw6Var5;
                } else {
                    uu5Var3.b0();
                    sr9Var3 = sr9Var2;
                    z5 = z3;
                    jw6Var3 = jw6Var2;
                }
                f0dVarW = uu5Var3.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new jc5(str, z, et5Var, sr9Var3, z5, jw6Var3, i, i2);
                }
            }
            i3 |= 196608;
            jw6Var2 = jw6Var;
            i8 = i3;
            if ((i8 & 74899) != 74898) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var3.Y(i8 & 1, z4)) {
                pr9Var = pr9.q;
                if (i10 != 0) {
                    sr9Var2 = pr9Var;
                }
                if (i4 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                if (i6 != 0) {
                    jw6Var4 = null;
                } else {
                    jw6Var4 = jw6Var2;
                }
                z3gVar = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
                zk4Var = sl8.a;
                j = ((pl8) uu5Var3.k(zk4Var)).a.r;
                long j8 = ((pl8) uu5Var3.k(zk4Var)).a.s;
                if (z) {
                    uu5Var3.i0(1021484889);
                    jG = ((hc2) uu5Var3.k(p6h.g)).j;
                    uu5Var3.r(false);
                } else {
                    uu5Var3.i0(1021549648);
                    jG = qf2.g(wl2.c(0.5f, j), uu5Var3);
                    uu5Var3.r(false);
                }
                zzVarA = lsf.a(jG, pp6.z(), "toggleChipBackground", uu5Var3, 384, 8);
                if (z) {
                    uu5Var3.i0(1021783543);
                    j2 = ((hc2) uu5Var3.k(p6h.g)).k;
                    uu5Var3.r(false);
                } else {
                    uu5Var3.i0(1021849945);
                    j2 = ((pl8) uu5Var3.k(zk4Var)).a.q;
                    uu5Var3.r(false);
                }
                zzVarA2 = lsf.a(j2, pp6.z(), "toggleChipContent", uu5Var3, 384, 8);
                zzVarA3 = lsf.a(qf2.f(z, uu5Var3), pp6.z(), "toggleChipBorder", uu5Var3, 384, 8);
                f2 = 1.0f;
                if (z) {
                    f2 = 0.0f;
                    f3 = 0.0f;
                } else {
                    f3 = 0.0f;
                }
                float f9 = f3;
                zzVarA4 = b00.a(f2, pp6.z(), "toggleChipBorderWidth", uu5Var, 384, 8);
                objT = uu5Var.T();
                if (objT == a13.a) {
                    objT = tb2.h(uu5Var);
                }
                c3aVar = (c3a) objT;
                c30VarB0 = qgl.b0(c3aVar, 0.92f, uu5Var, 54, 0);
                vm1 vm1VarE5 = qgl.e0(z, et5Var, uu5Var);
                if (z6) {
                    et5Var2 = et5Var;
                } else {
                    et5Var2 = et5Var;
                }
                t5hVar = ((pl8) uu5Var.k(zk4Var)).b.m;
                if (uu5Var.k(m26.b) != null) {
                    uu5Var.i0(1023037865);
                    sr9Var4 = sr9Var2;
                    uu5Var2 = uu5Var;
                    sr9 sr9VarM6 = m26.m(pr9Var, et5Var2, z, false, uu5Var2, 4);
                    uu5Var2.r(false);
                    sr9VarP = sr9VarM6;
                    i9 = 2;
                    r2 = 0;
                } else {
                    uu5Var2 = uu5Var;
                    r2 = 0;
                    sr9Var4 = sr9Var2;
                    uu5Var2.i0(1023161462);
                    uu5Var2.r(false);
                    float fFloatValue6 = ((Number) c30VarB0.t.getValue()).floatValue();
                    sr9VarP = ayc.p(ual.d(v76.w(dtk.g(q7b.i0(pr9Var, fFloatValue6, fFloatValue6), z3gVar), ((wl2) zzVarA.getValue()).a, qt.e), ((cf4) zzVarA4.getValue()).q, ((wl2) zzVarA3.getValue()).a, z3gVar), c3aVar, sfd.a(false, 0.0f, 0L, null, 255), false, null, null, et5Var2, 28);
                }
                sr9 sr9VarH5 = leg.H0(ttf.j(sr9Var4.K(sr9VarP), 36.0f, f9, i9), 12.0f, f9, i9);
                xhd xhdVarA6 = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
                int iHashCode6 = Long.hashCode(uu5Var2.U);
                scb scbVarM6 = uu5Var2.m();
                sr9 sr9VarF5 = v7h.f0(uu5Var2, sr9VarH5);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(ci7.l0);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(akd.y, uu5Var2, xhdVarA6);
                tl8.P(akd.x, uu5Var2, scbVarM6);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode6));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF5);
                if (z) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                wr4 wr4VarA6 = qr4.f(ayc.o0(150, 0, r2, 6), f9, i9).a(qr4.b(ayc.e0(1.0f, 1500.0f, r2, 4), r2, 14));
                h15 h15VarA6 = qr4.g(ayc.o0(150, 0, r2, 6), f9, 2).a(qr4.j(ayc.e0(1.0f, 1500.0f, r2, 4), r2, 14));
                cz2 cz2VarN6 = ul8.N(573244874, new c20(zzVarA2, (byte) 1), uu5Var2);
                uu5 uu5Var14 = uu5Var2;
                sr9Var3 = sr9Var4;
                ul8.e(z7, null, wr4VarA6, h15VarA6, null, cz2VarN6, uu5Var14, 1572870, 18);
                uu5Var3 = uu5Var14;
                if (jw6Var4 != null) {
                    uu5Var3.i0(-1574727249);
                    jw6 jw6Var11 = jw6Var4;
                    rs6.a(jw6Var11, null, ttf.p(pr9Var, 20.0f), ((wl2) zzVarA2.getValue()).a, uu5Var, ((i8 >> 15) & 14) | 432, 0);
                    jw6Var5 = jw6Var11;
                    uu5Var3 = uu5Var;
                    uu5Var3.r(false);
                } else {
                    jw6Var5 = jw6Var4;
                    uu5Var3.i0(-1574603280);
                    uu5Var3.r(false);
                }
                if (str.length() > 0) {
                    uu5Var3.i0(-1574551603);
                    r4h.b(str, null, ((wl2) zzVarA2.getValue()).a, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, i8 & 14, 0, 131066);
                    uu5Var3 = uu5Var;
                    uu5Var3.r(false);
                } else {
                    uu5Var3.i0(-1574354288);
                    uu5Var3.r(false);
                }
                if (z6) {
                    uu5Var3.i0(-1574319630);
                    ayc.k(uu5Var3, ttf.t(pr9Var, 4.0f));
                    uu5 uu5Var15 = uu5Var3;
                    rs6.a(qt.A(), null, ttf.p(pr9Var, 18.0f), ((wl2) zzVarA2.getValue()).a, uu5Var15, 432, 0);
                    uu5Var3 = uu5Var15;
                    uu5Var3.r(false);
                } else {
                    uu5Var3.i0(-1574044784);
                    uu5Var3.r(false);
                }
                uu5Var3.r(true);
                z5 = z6;
                jw6Var3 = jw6Var5;
            } else {
                uu5Var3.b0();
                sr9Var3 = sr9Var2;
                z5 = z3;
                jw6Var3 = jw6Var2;
            }
            f0dVarW = uu5Var3.w();
            if (f0dVarW != null) {
                f0dVarW.d = new jc5(str, z, et5Var, sr9Var3, z5, jw6Var3, i, i2);
            }
        }
        i3 |= 24576;
        z3 = z2;
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                jw6Var2 = jw6Var;
                if (uu5Var3.g(jw6Var2)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            i8 = i3;
            if ((i8 & 74899) != 74898) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var3.Y(i8 & 1, z4)) {
                pr9Var = pr9.q;
                if (i10 != 0) {
                    sr9Var2 = pr9Var;
                }
                if (i4 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                if (i6 != 0) {
                    jw6Var4 = null;
                } else {
                    jw6Var4 = jw6Var2;
                }
                z3gVar = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
                zk4Var = sl8.a;
                j = ((pl8) uu5Var3.k(zk4Var)).a.r;
                long j9 = ((pl8) uu5Var3.k(zk4Var)).a.s;
                if (z) {
                    uu5Var3.i0(1021484889);
                    jG = ((hc2) uu5Var3.k(p6h.g)).j;
                    uu5Var3.r(false);
                } else {
                    uu5Var3.i0(1021549648);
                    jG = qf2.g(wl2.c(0.5f, j), uu5Var3);
                    uu5Var3.r(false);
                }
                zzVarA = lsf.a(jG, pp6.z(), "toggleChipBackground", uu5Var3, 384, 8);
                if (z) {
                    uu5Var3.i0(1021783543);
                    j2 = ((hc2) uu5Var3.k(p6h.g)).k;
                    uu5Var3.r(false);
                } else {
                    uu5Var3.i0(1021849945);
                    j2 = ((pl8) uu5Var3.k(zk4Var)).a.q;
                    uu5Var3.r(false);
                }
                zzVarA2 = lsf.a(j2, pp6.z(), "toggleChipContent", uu5Var3, 384, 8);
                zzVarA3 = lsf.a(qf2.f(z, uu5Var3), pp6.z(), "toggleChipBorder", uu5Var3, 384, 8);
                f2 = 1.0f;
                if (z) {
                    f2 = 0.0f;
                    f3 = 0.0f;
                } else {
                    f3 = 0.0f;
                }
                float f10 = f3;
                zzVarA4 = b00.a(f2, pp6.z(), "toggleChipBorderWidth", uu5Var, 384, 8);
                objT = uu5Var.T();
                if (objT == a13.a) {
                    objT = tb2.h(uu5Var);
                }
                c3aVar = (c3a) objT;
                c30VarB0 = qgl.b0(c3aVar, 0.92f, uu5Var, 54, 0);
                vm1 vm1VarE6 = qgl.e0(z, et5Var, uu5Var);
                if (z6) {
                    et5Var2 = et5Var;
                } else {
                    et5Var2 = et5Var;
                }
                t5hVar = ((pl8) uu5Var.k(zk4Var)).b.m;
                if (uu5Var.k(m26.b) != null) {
                    uu5Var.i0(1023037865);
                    sr9Var4 = sr9Var2;
                    uu5Var2 = uu5Var;
                    sr9 sr9VarM7 = m26.m(pr9Var, et5Var2, z, false, uu5Var2, 4);
                    uu5Var2.r(false);
                    sr9VarP = sr9VarM7;
                    i9 = 2;
                    r2 = 0;
                } else {
                    uu5Var2 = uu5Var;
                    r2 = 0;
                    sr9Var4 = sr9Var2;
                    uu5Var2.i0(1023161462);
                    uu5Var2.r(false);
                    float fFloatValue7 = ((Number) c30VarB0.t.getValue()).floatValue();
                    sr9VarP = ayc.p(ual.d(v76.w(dtk.g(q7b.i0(pr9Var, fFloatValue7, fFloatValue7), z3gVar), ((wl2) zzVarA.getValue()).a, qt.e), ((cf4) zzVarA4.getValue()).q, ((wl2) zzVarA3.getValue()).a, z3gVar), c3aVar, sfd.a(false, 0.0f, 0L, null, 255), false, null, null, et5Var2, 28);
                }
                sr9 sr9VarH6 = leg.H0(ttf.j(sr9Var4.K(sr9VarP), 36.0f, f10, i9), 12.0f, f10, i9);
                xhd xhdVarA7 = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
                int iHashCode7 = Long.hashCode(uu5Var2.U);
                scb scbVarM7 = uu5Var2.m();
                sr9 sr9VarF6 = v7h.f0(uu5Var2, sr9VarH6);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(ci7.l0);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(akd.y, uu5Var2, xhdVarA7);
                tl8.P(akd.x, uu5Var2, scbVarM7);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode7));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF6);
                if (z) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                wr4 wr4VarA7 = qr4.f(ayc.o0(150, 0, r2, 6), f10, i9).a(qr4.b(ayc.e0(1.0f, 1500.0f, r2, 4), r2, 14));
                h15 h15VarA7 = qr4.g(ayc.o0(150, 0, r2, 6), f10, 2).a(qr4.j(ayc.e0(1.0f, 1500.0f, r2, 4), r2, 14));
                cz2 cz2VarN7 = ul8.N(573244874, new c20(zzVarA2, (byte) 1), uu5Var2);
                uu5 uu5Var16 = uu5Var2;
                sr9Var3 = sr9Var4;
                ul8.e(z7, null, wr4VarA7, h15VarA7, null, cz2VarN7, uu5Var16, 1572870, 18);
                uu5Var3 = uu5Var16;
                if (jw6Var4 != null) {
                    uu5Var3.i0(-1574727249);
                    jw6 jw6Var12 = jw6Var4;
                    rs6.a(jw6Var12, null, ttf.p(pr9Var, 20.0f), ((wl2) zzVarA2.getValue()).a, uu5Var, ((i8 >> 15) & 14) | 432, 0);
                    jw6Var5 = jw6Var12;
                    uu5Var3 = uu5Var;
                    uu5Var3.r(false);
                } else {
                    jw6Var5 = jw6Var4;
                    uu5Var3.i0(-1574603280);
                    uu5Var3.r(false);
                }
                if (str.length() > 0) {
                    uu5Var3.i0(-1574551603);
                    r4h.b(str, null, ((wl2) zzVarA2.getValue()).a, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, i8 & 14, 0, 131066);
                    uu5Var3 = uu5Var;
                    uu5Var3.r(false);
                } else {
                    uu5Var3.i0(-1574354288);
                    uu5Var3.r(false);
                }
                if (z6) {
                    uu5Var3.i0(-1574319630);
                    ayc.k(uu5Var3, ttf.t(pr9Var, 4.0f));
                    uu5 uu5Var17 = uu5Var3;
                    rs6.a(qt.A(), null, ttf.p(pr9Var, 18.0f), ((wl2) zzVarA2.getValue()).a, uu5Var17, 432, 0);
                    uu5Var3 = uu5Var17;
                    uu5Var3.r(false);
                } else {
                    uu5Var3.i0(-1574044784);
                    uu5Var3.r(false);
                }
                uu5Var3.r(true);
                z5 = z6;
                jw6Var3 = jw6Var5;
            } else {
                uu5Var3.b0();
                sr9Var3 = sr9Var2;
                z5 = z3;
                jw6Var3 = jw6Var2;
            }
            f0dVarW = uu5Var3.w();
            if (f0dVarW != null) {
                f0dVarW.d = new jc5(str, z, et5Var, sr9Var3, z5, jw6Var3, i, i2);
            }
        }
        i3 |= 196608;
        jw6Var2 = jw6Var;
        i8 = i3;
        if ((i8 & 74899) != 74898) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (uu5Var3.Y(i8 & 1, z4)) {
            pr9Var = pr9.q;
            if (i10 != 0) {
                sr9Var2 = pr9Var;
            }
            if (i4 != 0) {
                z6 = false;
            } else {
                z6 = z3;
            }
            if (i6 != 0) {
                jw6Var4 = null;
            } else {
                jw6Var4 = jw6Var2;
            }
            z3gVar = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
            zk4Var = sl8.a;
            j = ((pl8) uu5Var3.k(zk4Var)).a.r;
            long j10 = ((pl8) uu5Var3.k(zk4Var)).a.s;
            if (z) {
                uu5Var3.i0(1021484889);
                jG = ((hc2) uu5Var3.k(p6h.g)).j;
                uu5Var3.r(false);
            } else {
                uu5Var3.i0(1021549648);
                jG = qf2.g(wl2.c(0.5f, j), uu5Var3);
                uu5Var3.r(false);
            }
            zzVarA = lsf.a(jG, pp6.z(), "toggleChipBackground", uu5Var3, 384, 8);
            if (z) {
                uu5Var3.i0(1021783543);
                j2 = ((hc2) uu5Var3.k(p6h.g)).k;
                uu5Var3.r(false);
            } else {
                uu5Var3.i0(1021849945);
                j2 = ((pl8) uu5Var3.k(zk4Var)).a.q;
                uu5Var3.r(false);
            }
            zzVarA2 = lsf.a(j2, pp6.z(), "toggleChipContent", uu5Var3, 384, 8);
            zzVarA3 = lsf.a(qf2.f(z, uu5Var3), pp6.z(), "toggleChipBorder", uu5Var3, 384, 8);
            f2 = 1.0f;
            if (z) {
                f2 = 0.0f;
                f3 = 0.0f;
            } else {
                f3 = 0.0f;
            }
            float f11 = f3;
            zzVarA4 = b00.a(f2, pp6.z(), "toggleChipBorderWidth", uu5Var, 384, 8);
            objT = uu5Var.T();
            if (objT == a13.a) {
                objT = tb2.h(uu5Var);
            }
            c3aVar = (c3a) objT;
            c30VarB0 = qgl.b0(c3aVar, 0.92f, uu5Var, 54, 0);
            vm1 vm1VarE7 = qgl.e0(z, et5Var, uu5Var);
            if (z6) {
                et5Var2 = et5Var;
            } else {
                et5Var2 = et5Var;
            }
            t5hVar = ((pl8) uu5Var.k(zk4Var)).b.m;
            if (uu5Var.k(m26.b) != null) {
                uu5Var.i0(1023037865);
                sr9Var4 = sr9Var2;
                uu5Var2 = uu5Var;
                sr9 sr9VarM8 = m26.m(pr9Var, et5Var2, z, false, uu5Var2, 4);
                uu5Var2.r(false);
                sr9VarP = sr9VarM8;
                i9 = 2;
                r2 = 0;
            } else {
                uu5Var2 = uu5Var;
                r2 = 0;
                sr9Var4 = sr9Var2;
                uu5Var2.i0(1023161462);
                uu5Var2.r(false);
                float fFloatValue8 = ((Number) c30VarB0.t.getValue()).floatValue();
                sr9VarP = ayc.p(ual.d(v76.w(dtk.g(q7b.i0(pr9Var, fFloatValue8, fFloatValue8), z3gVar), ((wl2) zzVarA.getValue()).a, qt.e), ((cf4) zzVarA4.getValue()).q, ((wl2) zzVarA3.getValue()).a, z3gVar), c3aVar, sfd.a(false, 0.0f, 0L, null, 255), false, null, null, et5Var2, 28);
            }
            sr9 sr9VarH7 = leg.H0(ttf.j(sr9Var4.K(sr9VarP), 36.0f, f11, i9), 12.0f, f11, i9);
            xhd xhdVarA8 = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode8 = Long.hashCode(uu5Var2.U);
            scb scbVarM8 = uu5Var2.m();
            sr9 sr9VarF7 = v7h.f0(uu5Var2, sr9VarH7);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, xhdVarA8);
            tl8.P(akd.x, uu5Var2, scbVarM8);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode8));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF7);
            if (z) {
                z7 = false;
            } else {
                z7 = false;
            }
            wr4 wr4VarA8 = qr4.f(ayc.o0(150, 0, r2, 6), f11, i9).a(qr4.b(ayc.e0(1.0f, 1500.0f, r2, 4), r2, 14));
            h15 h15VarA8 = qr4.g(ayc.o0(150, 0, r2, 6), f11, 2).a(qr4.j(ayc.e0(1.0f, 1500.0f, r2, 4), r2, 14));
            cz2 cz2VarN8 = ul8.N(573244874, new c20(zzVarA2, (byte) 1), uu5Var2);
            uu5 uu5Var18 = uu5Var2;
            sr9Var3 = sr9Var4;
            ul8.e(z7, null, wr4VarA8, h15VarA8, null, cz2VarN8, uu5Var18, 1572870, 18);
            uu5Var3 = uu5Var18;
            if (jw6Var4 != null) {
                uu5Var3.i0(-1574727249);
                jw6 jw6Var13 = jw6Var4;
                rs6.a(jw6Var13, null, ttf.p(pr9Var, 20.0f), ((wl2) zzVarA2.getValue()).a, uu5Var, ((i8 >> 15) & 14) | 432, 0);
                jw6Var5 = jw6Var13;
                uu5Var3 = uu5Var;
                uu5Var3.r(false);
            } else {
                jw6Var5 = jw6Var4;
                uu5Var3.i0(-1574603280);
                uu5Var3.r(false);
            }
            if (str.length() > 0) {
                uu5Var3.i0(-1574551603);
                r4h.b(str, null, ((wl2) zzVarA2.getValue()).a, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, i8 & 14, 0, 131066);
                uu5Var3 = uu5Var;
                uu5Var3.r(false);
            } else {
                uu5Var3.i0(-1574354288);
                uu5Var3.r(false);
            }
            if (z6) {
                uu5Var3.i0(-1574319630);
                ayc.k(uu5Var3, ttf.t(pr9Var, 4.0f));
                uu5 uu5Var19 = uu5Var3;
                rs6.a(qt.A(), null, ttf.p(pr9Var, 18.0f), ((wl2) zzVarA2.getValue()).a, uu5Var19, 432, 0);
                uu5Var3 = uu5Var19;
                uu5Var3.r(false);
            } else {
                uu5Var3.i0(-1574044784);
                uu5Var3.r(false);
            }
            uu5Var3.r(true);
            z5 = z6;
            jw6Var3 = jw6Var5;
        } else {
            uu5Var3.b0();
            sr9Var3 = sr9Var2;
            z5 = z3;
            jw6Var3 = jw6Var2;
        }
        f0dVarW = uu5Var3.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jc5(str, z, et5Var, sr9Var3, z5, jw6Var3, i, i2);
        }
    }

    public static final ujc e0(Exception exc) {
        String localizedMessage;
        if ((exc instanceof JSONException) || (exc instanceof IOException)) {
            return new ujc(wjc.NetworkError, exc.getLocalizedMessage());
        }
        if (exc instanceof SecurityException) {
            return new ujc(wjc.InsufficientPermissionsError, ((SecurityException) exc).getLocalizedMessage());
        }
        if (exc instanceof g2f) {
            return new ujc(wjc.SignatureVerificationError, ((g2f) exc).getLocalizedMessage());
        }
        if (!(exc instanceof wja)) {
            return new ujc(wjc.UnknownError, exc.getLocalizedMessage());
        }
        wjc wjcVar = wjc.UnknownError;
        StringBuilder sb = new StringBuilder("In some devices, there seems to be an error when trying to parse the error response. Original error message: ");
        Throwable cause = exc.getCause();
        if (cause == null || (localizedMessage = cause.getLocalizedMessage()) == null) {
            localizedMessage = ((wja) exc).getLocalizedMessage();
        }
        sb.append(localizedMessage);
        return new ujc(wjcVar, sb.toString());
    }

    public static final void f(int i, uu5 uu5Var, sr9 sr9Var, String str) {
        uu5Var.k0(691787884);
        int i2 = (uu5Var.g(str) ? 4 : 2) | i | (uu5Var.g(sr9Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            rx4.t.getClass();
            rx4 rx4VarI = er4.i(str);
            if (rx4VarI == null) {
                f0d f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new md(str, sr9Var, i, (byte) 6);
                    return;
                }
                return;
            }
            r4h.b(ual.d0(R(rx4VarI), uu5Var), leg.G0(v76.w(sr9Var, E(rx4VarI), khd.b(4.0f)), 6.0f, 2.0f), -4294967296L, null, 0L, null, po5.A, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var.k(sl8.a)).b.o, uu5Var, 1573248, 24960, 110520);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW2 = uu5Var.w();
        if (f0dVarW2 != null) {
            f0dVarW2.d = new md(str, sr9Var, i, (byte) 7);
        }
    }

    public static final String f0(float f2) {
        if (Float.isNaN(f2)) {
            return "NaN";
        }
        if (Float.isInfinite(f2)) {
            return f2 < 0.0f ? "-Infinity" : "Infinity";
        }
        float f3 = f2 * 10.0f;
        int i = (int) f3;
        if (f3 - i >= 0.5f) {
            i++;
        }
        return String.valueOf(i / 10.0f);
    }

    public static final void g(int i, uu5 uu5Var, sr9 sr9Var, String str) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1801751114);
        byte b2 = 4;
        int i2 = (uu5Var2.g(str) ? 4 : 2) | i | (uu5Var.g(sr9Var) ? 32 : 16);
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            rx4.t.getClass();
            rx4 rx4VarI = er4.i(str);
            if (rx4VarI == null) {
                f0d f0dVarW = uu5Var2.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new md(str, sr9Var, i, b2);
                    return;
                }
                return;
            }
            sr9 sr9VarW = v76.w(ttf.f(sr9Var, 1.0f), wl2.c(0.85f, E(rx4VarI)), qt.e);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarW);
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
            r4h.b(ual.d0(R(rx4VarI), uu5Var2), leg.H0(pr9.q, 0.0f, 3.0f, 1), -4294967296L, null, 0L, null, po5.A, 0L, null, new xyg(3), 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.o, uu5Var, 1573296, 24960, 109496);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW2 = uu5Var2.w();
        if (f0dVarW2 != null) {
            f0dVarW2.d = new md(str, sr9Var, i, (byte) 5);
        }
    }

    public static final String g0(String str) {
        int i;
        str.getClass();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < str.length(); i2 = i) {
            if (Q(str.charAt(i2))) {
                i = i2 + 1;
                sb.append(str.charAt(i2));
            } else {
                i = i2;
                while (i < str.length() && !Q(str.charAt(i))) {
                    i++;
                }
                for (byte b2 : edg.v0(str.substring(i2, i))) {
                    sb.append('%');
                    sb.append("0123456789ABCDEF".charAt((b2 & 255) >> 4));
                    sb.append("0123456789ABCDEF".charAt(b2 & 15));
                }
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0373  */
    /* JADX WARN: Code duplicated, block: B:103:0x037b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0388  */
    /* JADX WARN: Code duplicated, block: B:107:0x0390  */
    /* JADX WARN: Code duplicated, block: B:109:0x039a  */
    /* JADX WARN: Code duplicated, block: B:111:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:114:0x03af  */
    /* JADX WARN: Code duplicated, block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x0097  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:63:0x0101  */
    /* JADX WARN: Code duplicated, block: B:65:0x0107  */
    /* JADX WARN: Code duplicated, block: B:68:0x014b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0168  */
    /* JADX WARN: Code duplicated, block: B:72:0x0170  */
    /* JADX WARN: Code duplicated, block: B:73:0x0184  */
    /* JADX WARN: Code duplicated, block: B:75:0x018a  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:87:0x025b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0265  */
    /* JADX WARN: Code duplicated, block: B:93:0x0271  */
    /* JADX WARN: Code duplicated, block: B:95:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:97:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:99:0x034a  */
    public static final void h(rl5 rl5Var, et5 et5Var, et5 et5Var2, sr9 sr9Var, boolean z, uu5 uu5Var, int i, int i2) {
        int i3;
        boolean z2;
        int i4;
        boolean z3;
        sr9 sr9Var2;
        boolean z4;
        f0d f0dVarW;
        boolean z5;
        ol5 ol5Var;
        boolean zEquals;
        Object objT;
        pl5 pl5Var;
        jy1 jy1Var;
        e4a e4aVar;
        rl5 rl5Var2;
        boolean zI;
        ql5 ql5Var;
        nl5 nl5Var;
        long j;
        zz zzVarA;
        nl5 nl5Var2;
        long j2;
        nl5 nl5Var3;
        zz zzVarA2;
        boolean zI2;
        pr9 pr9Var;
        pr9 pr9Var2;
        Object objT2;
        boolean z6;
        boolean z7;
        uu5 uu5Var2 = uu5Var;
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var2.k0(1048980433);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? uu5Var2.g(rl5Var) : uu5Var2.i(rl5Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var2.i(et5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var2.i(et5Var2) ? 256 : 128;
        }
        int i5 = i3 | 3072;
        int i6 = i2 & 16;
        if (i6 == 0) {
            if ((i & 24576) == 0) {
                z2 = z;
                i5 |= uu5Var2.h(z2) ? 16384 : 8192;
            }
            i4 = i5;
            if ((i4 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var2.Y(i4 & 1, z3)) {
                if (i6 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                ol5Var = ol5.a;
                zEquals = rl5Var.equals(ol5Var);
                objT = uu5Var2.T();
                pl5Var = pl5.a;
                jy1Var = a13.a;
                if (objT == jy1Var) {
                    objT = tl8.B(pl5Var);
                    uu5Var2.t0(objT);
                }
                e4aVar = (e4a) objT;
                if (!zEquals) {
                    e4aVar.setValue(rl5Var);
                }
                rl5Var2 = (rl5) e4aVar.getValue();
                zI = e77.i(rl5Var2, pl5Var);
                ql5Var = ql5.a;
                nl5Var = nl5.a;
                if (zI) {
                    uu5Var2.i0(-1247097160);
                    j = ((pl8) uu5Var2.k(sl8.a)).a.a;
                    uu5Var2.r(false);
                } else if (e77.i(rl5Var2, nl5Var)) {
                    uu5Var2.i0(-1247095009);
                    j = ((hc2) uu5Var2.k(p6h.g)).j;
                    uu5Var2.r(false);
                } else if (e77.i(rl5Var2, ql5Var)) {
                    uu5Var2.i0(-1247092289);
                    j = ((pl8) uu5Var2.k(sl8.a)).a.r;
                    uu5Var2.r(false);
                } else {
                    if (e77.i(rl5Var2, ol5Var)) {
                        throw q8k.g(-1247099463, uu5Var2, false);
                    }
                    uu5Var2.i0(-1247089832);
                    j = ((pl8) uu5Var2.k(sl8.a)).a.p;
                    uu5Var2.r(false);
                }
                zzVarA = lsf.a(j, ayc.o0(200, 0, null, 6), "containerColor", uu5Var2, 384, 8);
                if (e77.i(rl5Var2, pl5Var)) {
                    uu5Var2.i0(-1247081958);
                    long j3 = ((pl8) uu5Var2.k(sl8.a)).a.b;
                    uu5Var2.r(false);
                    j2 = j3;
                    nl5Var2 = nl5Var;
                } else {
                    nl5Var2 = nl5Var;
                    if (e77.i(rl5Var2, nl5Var2)) {
                        uu5Var2.i0(-1247079743);
                        j2 = ((hc2) uu5Var2.k(p6h.g)).k;
                        uu5Var2.r(false);
                    } else if (e77.i(rl5Var2, ql5Var)) {
                        uu5Var2.i0(-1247076959);
                        j2 = ((pl8) uu5Var2.k(sl8.a)).a.s;
                        uu5Var2.r(false);
                    } else {
                        if (e77.i(rl5Var2, ol5Var)) {
                            throw q8k.g(-1247084255, uu5Var2, false);
                        }
                        uu5Var2.i0(-1247074438);
                        j2 = ((pl8) uu5Var2.k(sl8.a)).a.q;
                        uu5Var2.r(false);
                    }
                }
                nl5Var3 = nl5Var2;
                zzVarA2 = lsf.a(j2, ayc.o0(200, 0, null, 6), "contentColor", uu5Var2, 384, 8);
                zI2 = e77.i(rl5Var2, pl5Var);
                pr9Var = pr9.q;
                if (zI2) {
                    uu5Var2.i0(-4417679);
                    if (z5 || zEquals) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    s1b s1bVar = new s1b(16.0f, 8.0f, 16.0f, 8.0f);
                    s1b s1bVar2 = qr1.a;
                    pr9Var2 = pr9Var;
                    rpe.j(et5Var, pr9Var2, z7, null, qr1.b(((wl2) zzVarA.getValue()).a, ((wl2) zzVarA2.getValue()).a, ((wl2) zzVarA.getValue()).a, ((wl2) zzVarA2.getValue()).a, uu5Var2, 0), null, null, s1bVar, null, ul8.N(1769251177, new u10((byte) 8, zEquals), uu5Var2), uu5Var, ((i4 >> 6) & 112) | ((i4 >> 3) & 14) | 817889280, 360);
                    uu5Var.r(false);
                    uu5Var2 = uu5Var;
                } else {
                    pr9Var2 = pr9Var;
                    if (e77.i(rl5Var2, nl5Var3)) {
                        uu5Var2.i0(-3751210);
                        if (z5 || zEquals) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        s1b s1bVar3 = new s1b(16.0f, 8.0f, 16.0f, 8.0f);
                        s1b s1bVar4 = qr1.a;
                        int i7 = i4 >> 6;
                        uu5Var2 = uu5Var2;
                        rpe.l(et5Var2, pr9Var2, z6, null, qr1.f(((pl8) uu5Var2.k(sl8.a)).a).a(((wl2) zzVarA.getValue()).a, ((wl2) zzVarA2.getValue()).a, ((wl2) zzVarA.getValue()).a, ((wl2) zzVarA2.getValue()).a), qr1.c(30), s1bVar3, ul8.N(-2108388098, new u10((byte) 9, zEquals), uu5Var2), uu5Var2, (i7 & 14) | 817889280 | (i7 & 112), 328);
                        uu5Var2.r(false);
                    } else if (e77.i(rl5Var2, ql5Var)) {
                        uu5Var2.i0(-2955905);
                        s1b s1bVar5 = new s1b(16.0f, 8.0f, 16.0f, 8.0f);
                        ll1 ll1VarC = h8e.c(1.0f, wl2.c(0.5f, ((pl8) uu5Var2.k(sl8.a)).a.A));
                        s1b s1bVar6 = qr1.a;
                        jq1 jq1VarJ = qr1.j(((wl2) zzVarA.getValue()).a, ((wl2) zzVarA2.getValue()).a, ((wl2) zzVarA.getValue()).a, ((wl2) zzVarA2.getValue()).a, uu5Var2, 0);
                        objT2 = uu5Var2.T();
                        if (objT2 == jy1Var) {
                            objT2 = new ee4((byte) 27);
                            uu5Var2.t0(objT2);
                        }
                        pr9Var2 = pr9Var2;
                        rpe.u((et5) objT2, pr9Var2, false, null, jq1VarJ, ll1VarC, s1bVar5, null, f81.E, uu5Var, ((i4 >> 6) & 112) | 817889670, 296);
                        uu5Var2 = uu5Var;
                        uu5Var2.r(false);
                    } else {
                        uu5Var2 = uu5Var2;
                        pr9Var2 = pr9Var2;
                        if (e77.i(rl5Var2, ol5Var)) {
                            throw q8k.g(-1247068729, uu5Var2, false);
                        }
                        uu5Var2.i0(-1246992587);
                        uu5Var2.r(false);
                    }
                }
                sr9Var2 = pr9Var2;
                z4 = z5;
            } else {
                uu5Var2.b0();
                sr9Var2 = sr9Var;
                z4 = z2;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ux1(rl5Var, et5Var, et5Var2, sr9Var2, z4, i, i2, (byte) 1);
            }
        }
        i5 = i3 | 27648;
        z2 = z;
        i4 = i5;
        if ((i4 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var2.Y(i4 & 1, z3)) {
            if (i6 != 0) {
                z5 = true;
            } else {
                z5 = z2;
            }
            ol5Var = ol5.a;
            zEquals = rl5Var.equals(ol5Var);
            objT = uu5Var2.T();
            pl5Var = pl5.a;
            jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(pl5Var);
                uu5Var2.t0(objT);
            }
            e4aVar = (e4a) objT;
            if (!zEquals) {
                e4aVar.setValue(rl5Var);
            }
            rl5Var2 = (rl5) e4aVar.getValue();
            zI = e77.i(rl5Var2, pl5Var);
            ql5Var = ql5.a;
            nl5Var = nl5.a;
            if (zI) {
                uu5Var2.i0(-1247097160);
                j = ((pl8) uu5Var2.k(sl8.a)).a.a;
                uu5Var2.r(false);
            } else if (e77.i(rl5Var2, nl5Var)) {
                uu5Var2.i0(-1247095009);
                j = ((hc2) uu5Var2.k(p6h.g)).j;
                uu5Var2.r(false);
            } else if (e77.i(rl5Var2, ql5Var)) {
                uu5Var2.i0(-1247092289);
                j = ((pl8) uu5Var2.k(sl8.a)).a.r;
                uu5Var2.r(false);
            } else {
                if (e77.i(rl5Var2, ol5Var)) {
                    throw q8k.g(-1247099463, uu5Var2, false);
                }
                uu5Var2.i0(-1247089832);
                j = ((pl8) uu5Var2.k(sl8.a)).a.p;
                uu5Var2.r(false);
            }
            zzVarA = lsf.a(j, ayc.o0(200, 0, null, 6), "containerColor", uu5Var2, 384, 8);
            if (e77.i(rl5Var2, pl5Var)) {
                uu5Var2.i0(-1247081958);
                long j4 = ((pl8) uu5Var2.k(sl8.a)).a.b;
                uu5Var2.r(false);
                j2 = j4;
                nl5Var2 = nl5Var;
            } else {
                nl5Var2 = nl5Var;
                if (e77.i(rl5Var2, nl5Var2)) {
                    uu5Var2.i0(-1247079743);
                    j2 = ((hc2) uu5Var2.k(p6h.g)).k;
                    uu5Var2.r(false);
                } else if (e77.i(rl5Var2, ql5Var)) {
                    uu5Var2.i0(-1247076959);
                    j2 = ((pl8) uu5Var2.k(sl8.a)).a.s;
                    uu5Var2.r(false);
                } else {
                    if (e77.i(rl5Var2, ol5Var)) {
                        throw q8k.g(-1247084255, uu5Var2, false);
                    }
                    uu5Var2.i0(-1247074438);
                    j2 = ((pl8) uu5Var2.k(sl8.a)).a.q;
                    uu5Var2.r(false);
                }
            }
            nl5Var3 = nl5Var2;
            zzVarA2 = lsf.a(j2, ayc.o0(200, 0, null, 6), "contentColor", uu5Var2, 384, 8);
            zI2 = e77.i(rl5Var2, pl5Var);
            pr9Var = pr9.q;
            if (zI2) {
                uu5Var2.i0(-4417679);
                if (z5) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                s1b s1bVar7 = new s1b(16.0f, 8.0f, 16.0f, 8.0f);
                s1b s1bVar8 = qr1.a;
                pr9Var2 = pr9Var;
                rpe.j(et5Var, pr9Var2, z7, null, qr1.b(((wl2) zzVarA.getValue()).a, ((wl2) zzVarA2.getValue()).a, ((wl2) zzVarA.getValue()).a, ((wl2) zzVarA2.getValue()).a, uu5Var2, 0), null, null, s1bVar7, null, ul8.N(1769251177, new u10((byte) 8, zEquals), uu5Var2), uu5Var, ((i4 >> 6) & 112) | ((i4 >> 3) & 14) | 817889280, 360);
                uu5Var.r(false);
                uu5Var2 = uu5Var;
            } else {
                pr9Var2 = pr9Var;
                if (e77.i(rl5Var2, nl5Var3)) {
                    uu5Var2.i0(-3751210);
                    if (z5) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    s1b s1bVar9 = new s1b(16.0f, 8.0f, 16.0f, 8.0f);
                    s1b s1bVar10 = qr1.a;
                    int i8 = i4 >> 6;
                    uu5Var2 = uu5Var2;
                    rpe.l(et5Var2, pr9Var2, z6, null, qr1.f(((pl8) uu5Var2.k(sl8.a)).a).a(((wl2) zzVarA.getValue()).a, ((wl2) zzVarA2.getValue()).a, ((wl2) zzVarA.getValue()).a, ((wl2) zzVarA2.getValue()).a), qr1.c(30), s1bVar9, ul8.N(-2108388098, new u10((byte) 9, zEquals), uu5Var2), uu5Var2, (i8 & 14) | 817889280 | (i8 & 112), 328);
                    uu5Var2.r(false);
                } else if (e77.i(rl5Var2, ql5Var)) {
                    uu5Var2.i0(-2955905);
                    s1b s1bVar11 = new s1b(16.0f, 8.0f, 16.0f, 8.0f);
                    ll1 ll1VarC2 = h8e.c(1.0f, wl2.c(0.5f, ((pl8) uu5Var2.k(sl8.a)).a.A));
                    s1b s1bVar12 = qr1.a;
                    jq1 jq1VarJ2 = qr1.j(((wl2) zzVarA.getValue()).a, ((wl2) zzVarA2.getValue()).a, ((wl2) zzVarA.getValue()).a, ((wl2) zzVarA2.getValue()).a, uu5Var2, 0);
                    objT2 = uu5Var2.T();
                    if (objT2 == jy1Var) {
                        objT2 = new ee4((byte) 27);
                        uu5Var2.t0(objT2);
                    }
                    pr9Var2 = pr9Var2;
                    rpe.u((et5) objT2, pr9Var2, false, null, jq1VarJ2, ll1VarC2, s1bVar11, null, f81.E, uu5Var, ((i4 >> 6) & 112) | 817889670, 296);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                } else {
                    uu5Var2 = uu5Var2;
                    pr9Var2 = pr9Var2;
                    if (e77.i(rl5Var2, ol5Var)) {
                        throw q8k.g(-1247068729, uu5Var2, false);
                    }
                    uu5Var2.i0(-1246992587);
                    uu5Var2.r(false);
                }
            }
            sr9Var2 = pr9Var2;
            z4 = z5;
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
            z4 = z2;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ux1(rl5Var, et5Var, et5Var2, sr9Var2, z4, i, i2, (byte) 1);
        }
    }

    public static final void i(String str, boolean z, uu5 uu5Var, int i) {
        boolean z2;
        boolean z3;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(2078549092);
        int i2 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.h(z) ? 32 : 16);
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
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
            r4h.b(str, h8e.k(pr9Var, z ? 0.0f : 1.0f), 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.m, uu5Var, (i2 & 14) | 1572864, 0, 131004);
            z2 = z;
            uu5Var2 = uu5Var;
            if (z2) {
                uu5Var2.i0(234542323);
                r4c.a(ttf.p(pr9Var, 16.0f), ((wl2) uu5Var2.k(a73.a)).a, 2.0f, 0L, 0, 0.0f, uu5Var2, 390, 56);
                z3 = false;
            } else {
                z3 = false;
                uu5Var2.i0(234650916);
            }
            uu5Var2.r(z3);
            uu5Var2.r(true);
        } else {
            z2 = z;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new c11((byte) 6, i, str, z2);
        }
    }

    public static final void j(final mx6 mx6Var, final int i, final t8g t8gVar, final et5 et5Var, sr9 sr9Var, float f2, float f3, mx6 mx6Var2, mx6 mx6Var3, mx6 mx6Var4, mx6 mx6Var5, Integer num, Integer num2, Integer num3, gt5 gt5Var, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        final float f4;
        float f5;
        final mx6 mx6Var6;
        int i5;
        int i6;
        char c2;
        int i7;
        int i8;
        int i9;
        int i10;
        final sr9 sr9Var2;
        final mx6 mx6Var7;
        final mx6 mx6Var8;
        final Integer num4;
        final Integer num5;
        final Integer num6;
        final gt5 gt5Var2;
        final float f6;
        final mx6 mx6Var9;
        final mx6 mx6Var10;
        char c3;
        final float f7;
        Integer numValueOf;
        long j;
        mx6 mx6Var11;
        c5h c5hVar;
        c5h c5hVar2;
        t5h t5hVar;
        float fFloatValue;
        mx6Var.getClass();
        t8gVar.getClass();
        et5Var.getClass();
        uu5Var.k0(-233496790);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var.g(mx6Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i11 = i4 | (uu5Var.g(t8gVar) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i11 |= uu5Var.i(et5Var) ? 2048 : 1024;
        }
        int i12 = i3 & 16;
        if (i12 != 0) {
            i11 |= 24576;
        } else if ((i2 & 24576) == 0) {
            i11 |= uu5Var.g(sr9Var) ? 16384 : 8192;
        }
        int i13 = i3 & 32;
        if (i13 != 0) {
            i11 |= 196608;
            f4 = f2;
        } else {
            f4 = f2;
            if ((i2 & 196608) == 0) {
                i11 |= uu5Var.d(f4) ? 131072 : 65536;
            }
        }
        int i14 = i3 & 64;
        if (i14 != 0) {
            i11 |= 1572864;
            f5 = f3;
        } else {
            f5 = f3;
            if ((i2 & 1572864) == 0) {
                i11 |= uu5Var.d(f5) ? 1048576 : 524288;
            }
        }
        int i15 = i3 & 128;
        if (i15 != 0) {
            i11 |= 12582912;
            mx6Var6 = mx6Var2;
        } else {
            mx6Var6 = mx6Var2;
            if ((i2 & 12582912) == 0) {
                i11 |= uu5Var.g(mx6Var6) ? 8388608 : 4194304;
            }
        }
        int i16 = i3 & 256;
        if (i16 != 0) {
            i5 = i11 | 100663296;
        } else {
            i5 = i11 | (uu5Var.g(mx6Var3) ? 67108864 : 33554432);
        }
        int i17 = i3 & 512;
        if (i17 != 0) {
            i6 = 805306368;
        } else {
            i6 = uu5Var.g(mx6Var4) ? 536870912 : 268435456;
        }
        int i18 = i5 | i6;
        int i19 = i3 & 1024;
        if (i19 != 0) {
            c2 = 6;
        } else {
            c2 = uu5Var.g(mx6Var5) ? (char) 4 : (char) 2;
        }
        int i20 = i3 & 2048;
        if (i20 != 0) {
            i7 = c2 | '0';
        } else {
            i7 = c2 | (uu5Var.g(num) ? ' ' : (char) 16);
        }
        int i21 = i7;
        int i22 = i3 & 4096;
        if (i22 != 0) {
            i8 = i21 | 384;
        } else {
            i8 = i21 | (uu5Var.g(num2) ? 256 : 128);
        }
        int i23 = i3 & 8192;
        if (i23 != 0) {
            i9 = i8 | 3072;
        } else {
            i9 = i8 | (uu5Var.g(num3) ? 2048 : 1024);
        }
        int i24 = i3 & 16384;
        if (i24 != 0) {
            i10 = i9 | 24576;
        } else {
            i10 = i9 | (uu5Var.i(gt5Var) ? 16384 : 8192);
        }
        if (uu5Var.Y(i18 & 1, ((i18 & 306783379) == 306783378 && (i10 & 9363) == 9362) ? false : true)) {
            sr9 sr9Var3 = i12 != 0 ? pr9.q : sr9Var;
            final float f8 = i13 != 0 ? 4.0f : f4;
            if (i14 != 0) {
                f7 = 8.0f;
                c3 = ' ';
            } else {
                c3 = ' ';
                f7 = f5;
            }
            dvf dvfVar = dvf.t;
            if (i15 != 0) {
                mx6Var6 = dvfVar;
            }
            mx6 mx6Var12 = i16 != 0 ? dvfVar : mx6Var3;
            final mx6 mx6Var13 = i17 != 0 ? null : mx6Var4;
            final mx6 mx6Var14 = i19 != 0 ? null : mx6Var5;
            final Integer num7 = i20 != 0 ? null : num;
            final Integer num8 = i22 != 0 ? null : num2;
            Integer num9 = i23 != 0 ? null : num3;
            gt5 gt5Var3 = i24 != 0 ? null : gt5Var;
            char c4 = c3;
            egc egcVar = sl8.a;
            t5h t5hVarA = t5h.a(((pl8) uu5Var.k(egcVar)).b.o, 0L, 0L, null, null, 0L, null, 0L, null, null, 0, 16777151);
            final gt5 gt5Var4 = gt5Var3;
            long j2 = ((pl8) uu5Var.k(egcVar)).a.q;
            final long j3 = ((pl8) uu5Var.k(egcVar)).a.s;
            c5h c5hVarS = zsk.S(0, 1, uu5Var);
            final w04 w04Var = (w04) uu5Var.k(x13.e);
            float fY0 = w04Var.y0(4.0f);
            boolean zG = ((i18 & 234881024) == 67108864) | uu5Var.g(c5hVarS) | uu5Var.g(t5hVarA) | uu5Var.d(fY0);
            Object objT = uu5Var.T();
            c5h c5hVar3 = c5hVarS;
            Object obj = a13.a;
            if (zG || objT == obj) {
                Iterator<E> it = mx6Var12.iterator();
                if (it.hasNext()) {
                    t5h t5hVar2 = t5hVarA;
                    numValueOf = Integer.valueOf((int) (c5h.a(c5hVar3, (String) it.next(), t5hVar2, false, 0, 0L, null, null, 2044).c >> c4));
                    while (it.hasNext()) {
                        long j4 = j2;
                        mx6 mx6Var15 = mx6Var12;
                        c5h c5hVar4 = c5hVar3;
                        t5h t5hVar3 = t5hVar2;
                        Integer numValueOf2 = Integer.valueOf((int) (c5h.a(c5hVar3, (String) it.next(), t5hVar2, false, 0, 0L, null, null, 2044).c >> c4));
                        if (numValueOf.compareTo(numValueOf2) < 0) {
                            numValueOf = numValueOf2;
                        }
                        c5hVar3 = c5hVar4;
                        mx6Var12 = mx6Var15;
                        t5hVar2 = t5hVar3;
                        j2 = j4;
                    }
                    t5hVarA = t5hVar2;
                } else {
                    numValueOf = null;
                }
                j = j2;
                mx6Var11 = mx6Var12;
                c5hVar = c5hVar3;
                objT = Float.valueOf(numValueOf != null ? numValueOf.intValue() + fY0 : 0.0f);
                uu5Var.t0(objT);
            } else {
                j = j2;
                mx6Var11 = mx6Var12;
                c5hVar = c5hVar3;
            }
            final float fFloatValue2 = ((Number) objT).floatValue();
            boolean zG2 = ((i18 & 29360128) == 8388608) | uu5Var.g(c5hVar) | uu5Var.g(t5hVarA) | uu5Var.d(fY0);
            Object objT2 = uu5Var.T();
            if (zG2 || objT2 == obj) {
                if (((k0) mx6Var6).isEmpty()) {
                    c5hVar2 = c5hVar;
                    t5hVar = t5hVarA;
                    fFloatValue = 0.0f;
                } else {
                    Iterator it2 = ql2.g1(mx6Var6, "0").iterator();
                    if (!it2.hasNext()) {
                        w46.b();
                        return;
                    }
                    c5hVar2 = c5hVar;
                    t5hVar = t5hVarA;
                    long j5 = 4294967295L;
                    Integer numValueOf3 = Integer.valueOf((int) (c5h.a(c5hVar2, (String) it2.next(), t5hVar, false, 0, 0L, null, null, 2044).c & 4294967295L));
                    while (it2.hasNext()) {
                        long j6 = j5;
                        Integer numValueOf4 = Integer.valueOf((int) (c5h.a(c5hVar2, (String) it2.next(), t5hVar, false, 0, 0L, null, null, 2044).c & j6));
                        j5 = j6;
                        if (numValueOf3.compareTo(numValueOf4) < 0) {
                            numValueOf3 = numValueOf4;
                        }
                    }
                    fFloatValue = numValueOf3.floatValue() + fY0;
                }
                objT2 = Float.valueOf(fFloatValue);
                uu5Var.t0(objT2);
            } else {
                c5hVar2 = c5hVar;
                t5hVar = t5hVarA;
            }
            final float fFloatValue3 = ((Number) objT2).floatValue();
            final zz zzVarB = b00.b(num9 != null ? 1.0f : 0.0f, ayc.o0(150, 0, null, 6), "heatDim", null, uu5Var, 3072, 20);
            final e4a e4aVarN = tl8.N(num9, uu5Var);
            final e4a e4aVarN2 = tl8.N(gt5Var4, uu5Var);
            final e4a e4aVarN3 = tl8.N(mx6Var, uu5Var);
            final eh7 eh7Var = (eh7) uu5Var.k(x13.j);
            final mx6 mx6Var16 = mx6Var11;
            final Integer num10 = num9;
            final long j7 = j;
            final c5h c5hVar5 = c5hVar2;
            final t5h t5hVar4 = t5hVar;
            qt.a(ttf.f(sr9Var3, 1.0f), null, ul8.N(765726336, new vt5() { // from class: eb6
                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.vt5
                public final Object g(Object obj2, Object obj3, Object obj4) {
                    sr9 sr9VarB;
                    ao1 ao1Var = (ao1) obj2;
                    uu5 uu5Var2 = (uu5) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ao1Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= uu5Var2.g(ao1Var) ? 4 : 2;
                    }
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                        w04 w04Var2 = w04Var;
                        float fY1 = w04Var2.y0(f8);
                        float fH = g63.h(ao1Var.b);
                        float f9 = fFloatValue2;
                        byte b2 = i;
                        float f10 = ((fH - f9) + fY1) / b2;
                        mx6 mx6Var17 = mx6Var;
                        int iB = ((((k0) mx6Var17).b() + b2) - 1) / b2;
                        float f11 = fFloatValue3;
                        db6 db6Var = new db6(f9, f11, f10, fY1, b2, iB, eh7Var);
                        pr9 pr9Var = pr9.q;
                        gt5 gt5Var5 = gt5Var4;
                        Object obj5 = a13.a;
                        if (gt5Var5 == null) {
                            uu5Var2.i0(1182369474);
                            uu5Var2.r(false);
                            sr9VarB = pr9Var;
                        } else {
                            uu5Var2.i0(1182416687);
                            boolean zG3 = uu5Var2.g(db6Var);
                            e4a e4aVar = e4aVarN3;
                            boolean zG4 = zG3 | uu5Var2.g(e4aVar);
                            e4a e4aVar2 = e4aVarN2;
                            boolean zG5 = zG4 | uu5Var2.g(e4aVar2);
                            Object objT3 = uu5Var2.T();
                            if (zG5 || objT3 == obj5) {
                                objT3 = new kk0(db6Var, e4aVar, e4aVar2, (byte) 1);
                                uu5Var2.t0(objT3);
                            }
                            sr9VarB = rjg.b(pr9Var, db6Var, (PointerInputEventHandler) objT3);
                            uu5Var2.r(false);
                        }
                        sr9 sr9VarK = ttf.h(ttf.f(pr9Var, 1.0f), w04Var2.k0(((iB * f10) + f11) - fY1)).K(sr9VarB);
                        wa9 wa9VarC = tn1.c(xe8.u, false);
                        int iHashCode = Long.hashCode(uu5Var2.U);
                        scb scbVarM = uu5Var2.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarK);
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
                        sr9 sr9VarB2 = yn1.a.b(pr9Var);
                        Object objT4 = uu5Var2.T();
                        if (objT4 == obj5) {
                            objT4 = new sp5((byte) 12);
                            uu5Var2.t0(objT4);
                        }
                        sr9 sr9VarA = a8e.a(sr9VarB2, (gt5) objT4);
                        boolean zG6 = uu5Var2.g(mx6Var17);
                        t8g t8gVar2 = t8gVar;
                        boolean zG7 = zG6 | uu5Var2.g(t8gVar2);
                        Integer num11 = num8;
                        boolean zG8 = zG7 | uu5Var2.g(num11);
                        c5h c5hVar6 = c5hVar5;
                        boolean zG9 = zG8 | uu5Var2.g(c5hVar6);
                        t5h t5hVar5 = t5hVar4;
                        boolean zG10 = zG9 | uu5Var2.g(t5hVar5) | uu5Var2.g(db6Var);
                        Integer num12 = num7;
                        boolean zG11 = zG10 | uu5Var2.g(num12);
                        float f12 = f7;
                        boolean zD = zG11 | uu5Var2.d(f12);
                        long j8 = j7;
                        boolean zF = zD | uu5Var2.f(j8);
                        mx6 mx6Var18 = mx6Var6;
                        boolean zG12 = zF | uu5Var2.g(mx6Var18);
                        mx6 mx6Var19 = mx6Var16;
                        boolean zG13 = zG12 | uu5Var2.g(mx6Var19);
                        et5 et5Var2 = et5Var;
                        boolean zG14 = zG13 | uu5Var2.g(et5Var2);
                        e4a e4aVar3 = e4aVarN;
                        boolean zG15 = zG14 | uu5Var2.g(e4aVar3);
                        zz zzVar = zzVarB;
                        boolean zG16 = zG15 | uu5Var2.g(zzVar);
                        long j9 = j3;
                        boolean zF2 = zG16 | uu5Var2.f(j9);
                        Object objT5 = uu5Var2.T();
                        if (zF2 || objT5 == obj5) {
                            objT5 = new pn2(mx6Var17, num12, num11, f12, t8gVar2, j8, mx6Var18, mx6Var19, c5hVar6, t5hVar5, db6Var, et5Var2, e4aVar3, zzVar, j9);
                            uu5Var2.t0(objT5);
                        }
                        ayc.k(uu5Var2, bv3.s(sr9VarA, (gt5) objT5));
                        as4.l(db6Var, mx6Var17, mx6Var13, mx6Var14, num10, gt5Var5, uu5Var2, 0);
                        uu5Var2.r(true);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 3072, 6);
            mx6Var7 = mx6Var16;
            f4 = f8;
            mx6Var9 = mx6Var6;
            num5 = num8;
            num4 = num7;
            f6 = f7;
            gt5Var2 = gt5Var4;
            mx6Var8 = mx6Var13;
            mx6Var10 = mx6Var14;
            num6 = num10;
            sr9Var2 = sr9Var3;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            mx6Var7 = mx6Var3;
            mx6Var8 = mx6Var4;
            num4 = num;
            num5 = num2;
            num6 = num3;
            gt5Var2 = gt5Var;
            f6 = f5;
            mx6Var9 = mx6Var6;
            mx6Var10 = mx6Var5;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: hb6
                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iK = nal.K(i2 | 1);
                    as4.j(mx6Var, i, t8gVar, et5Var, sr9Var2, f4, f6, mx6Var9, mx6Var7, mx6Var8, mx6Var10, num4, num5, num6, gt5Var2, (uu5) obj2, iK, i3);
                    return woi.a;
                }
            };
        }
    }

    public static final void k(final t8g t8gVar, final sr9 sr9Var, final String str, uu5 uu5Var, final int i) {
        f0d f0dVarW;
        ut5 ut5Var;
        uu5 uu5Var2 = uu5Var;
        t8gVar.getClass();
        uu5Var2.k0(156562379);
        int i2 = i | (uu5Var2.g(t8gVar) ? 4 : 2) | (uu5Var2.g(sr9Var) ? 32 : 16) | (uu5Var2.g(str) ? 256 : 128);
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            if (str == null) {
                f0dVarW = uu5Var2.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 0;
                ut5Var = new ut5(t8gVar, sr9Var, str, i, b2) { // from class: ib6
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ t8g t;
                    public final /* synthetic */ sr9 u;
                    public final /* synthetic */ String v;

                    {
                        this.q = b2;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b3 = this.q;
                        woi woiVar = woi.a;
                        String str2 = this.v;
                        sr9 sr9Var2 = this.u;
                        t8g t8gVar2 = this.t;
                        uu5 uu5Var3 = (uu5) obj;
                        ((Integer) obj2).getClass();
                        switch (b3) {
                            case 0:
                                as4.k(t8gVar2, sr9Var2, str2, uu5Var3, nal.K(1));
                                break;
                            default:
                                as4.k(t8gVar2, sr9Var2, str2, uu5Var3, nal.K(1));
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                zk4 zk4Var = sl8.a;
                t5h t5hVarA = t5h.a(((pl8) uu5Var2.k(zk4Var)).b.o, 0L, 0L, null, null, 0L, null, 0L, null, null, 0, 16777151);
                Object objT = uu5Var2.T();
                if (objT == a13.a) {
                    objT = new sp5((byte) 11);
                    uu5Var2.t0(objT);
                }
                sr9 sr9VarA = a8e.a(sr9Var, (gt5) objT);
                xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var2, 54);
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarA);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(ci7.l0);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(akd.y, uu5Var2, xhdVarA);
                tl8.P(akd.x, uu5Var2, scbVarM);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF0);
                o(t8gVar.j, true, uu5Var2, 48);
                r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVarA, uu5Var2, (i2 >> 6) & 14, 0, 131066);
                uu5Var2 = uu5Var2;
                uu5Var2.r(true);
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var2.b0();
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final byte b3 = 1;
            ut5Var = new ut5(t8gVar, sr9Var, str, i, b3) { // from class: ib6
                public final /* synthetic */ byte q;
                public final /* synthetic */ t8g t;
                public final /* synthetic */ sr9 u;
                public final /* synthetic */ String v;

                {
                    this.q = b3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    String str2 = this.v;
                    sr9 sr9Var2 = this.u;
                    t8g t8gVar2 = this.t;
                    uu5 uu5Var3 = (uu5) obj;
                    ((Integer) obj2).getClass();
                    switch (b4) {
                        case 0:
                            as4.k(t8gVar2, sr9Var2, str2, uu5Var3, nal.K(1));
                            break;
                        default:
                            as4.k(t8gVar2, sr9Var2, str2, uu5Var3, nal.K(1));
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r15v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r29v0, types: [uu5] */
    /* JADX WARN: Type inference failed for: r7v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2, types: [byte] */
    /* JADX WARN: Type inference failed for: r8v20, types: [int] */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static final void l(final db6 db6Var, mx6 mx6Var, mx6 mx6Var2, mx6 mx6Var3, Integer num, gt5 gt5Var, uu5 uu5Var, int i) {
        float f2;
        Object obj;
        float f3;
        ?? r15;
        ?? r16;
        gt5 gt5Var2 = gt5Var;
        uu5Var.k0(-997574934);
        int i2 = 2;
        int i3 = 4;
        Integer num2 = num;
        int i4 = i | (uu5Var.g(db6Var) ? 4 : 2) | (uu5Var.g(mx6Var) ? 32 : 16) | (uu5Var.g(mx6Var2) ? 256 : 128) | (uu5Var.g(mx6Var3) ? 2048 : 1024) | (uu5Var.g(num2) ? 16384 : 8192) | (uu5Var.i(gt5Var2) ? 131072 : 65536);
        final ?? r8 = 0;
        if (uu5Var.Y(i4 & 1, (i4 & 74899) != 74898)) {
            float fK0 = ((w04) uu5Var.k(x13.e)).k0(db6Var.c);
            Object obj2 = a13.a;
            if (mx6Var2 == null) {
                uu5Var.i0(-1875820515);
                uu5Var.r(false);
                f2 = fK0;
                obj = obj2;
                r16 = 0;
            } else {
                uu5Var.i0(-1875820514);
                final int i5 = 0;
                for (Object obj3 : mx6Var2) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        bn1.b0();
                        throw null;
                    }
                    String str = (String) obj3;
                    cb6 cb6Var = (cb6) ql2.N0(i5, mx6Var);
                    if (cb6Var == null || str.length() == 0) {
                        f3 = fK0;
                        obj2 = obj2;
                        r15 = r8;
                    } else {
                        ?? r17 = (gt5Var2 == null || cb6Var.a < 0) ? r8 : 1;
                        int i7 = ((i4 & 14) == i3 ? 1 : r8) | (uu5Var.e(i5) ? 1 : 0);
                        Object objT = uu5Var.T();
                        Object obj4 = objT;
                        if (i7 != 0 || objT == obj2) {
                            gt5 gt5Var3 = new gt5() { // from class: jb6
                                @Override // defpackage.gt5
                                public final Object j(Object obj5) {
                                    byte b2 = r8;
                                    int i8 = i5;
                                    db6 db6Var2 = db6Var;
                                    w04 w04Var = (w04) obj5;
                                    switch (b2) {
                                        case 0:
                                            w04Var.getClass();
                                            return new r47((((long) ul8.R(((i8 % db6Var2.e) * db6Var2.c) + db6Var2.a)) << 32) | (((long) ul8.R(db6Var2.a(i8))) & 4294967295L));
                                        default:
                                            w04Var.getClass();
                                            return new r47(((long) ul8.R(db6Var2.a(i8 * db6Var2.e))) & 4294967295L);
                                    }
                                }
                            };
                            uu5Var.t0(gt5Var3);
                            obj4 = gt5Var3;
                        }
                        sr9 sr9VarH = wpa.h(ttf.p(tl8.E((gt5) obj4), fK0), r17, i2);
                        boolean zG = uu5Var.g(str) | uu5Var.h(r17) | uu5Var.e(i5) | ((i4 & 57344) == 16384) | ((i4 & 458752) == 131072);
                        Object objT2 = uu5Var.T();
                        if (zG || objT2 == obj2) {
                            f3 = fK0;
                            ?? r7 = r17;
                            r15 = 0;
                            kb6 kb6Var = new kb6(str, r7, i5, num2, gt5Var2, (byte) 0);
                            uu5Var.t0(kb6Var);
                            objT2 = kb6Var;
                        } else {
                            f3 = fK0;
                            r15 = 0;
                        }
                        tn1.a(r15 == true ? 1 : 0, uu5Var, a8e.b(sr9VarH, r15, (gt5) objT2));
                    }
                    num2 = num;
                    gt5Var2 = gt5Var;
                    fK0 = f3;
                    obj2 = obj2;
                    r8 = r15;
                    i5 = i6;
                    i2 = 2;
                    i3 = 4;
                }
                f2 = fK0;
                obj = obj2;
                ?? r18 = r8;
                uu5Var.r(r18);
                r16 = r18;
            }
            if (mx6Var3 == null) {
                uu5Var.i0(-1874942316);
                uu5Var.r(r16);
            } else {
                uu5Var.i0(-1874942315);
                final ?? r9 = r16;
                for (Object obj5 : mx6Var3) {
                    int i8 = r9 + 1;
                    if (r9 < 0) {
                        bn1.b0();
                        throw null;
                    }
                    String str2 = (String) obj5;
                    int i9 = ((i4 & 14) == 4 ? 1 : r16) | (uu5Var.e(r9) ? 1 : 0);
                    Object objT3 = uu5Var.T();
                    Object obj6 = objT3;
                    if (i9 != 0 || objT3 == obj) {
                        final byte b2 = 1;
                        gt5 gt5Var4 = new gt5() { // from class: jb6
                            @Override // defpackage.gt5
                            public final Object j(Object obj7) {
                                byte b3 = b2;
                                int i10 = r9;
                                db6 db6Var2 = db6Var;
                                w04 w04Var = (w04) obj7;
                                switch (b3) {
                                    case 0:
                                        w04Var.getClass();
                                        return new r47((((long) ul8.R(((i10 % db6Var2.e) * db6Var2.c) + db6Var2.a)) << 32) | (((long) ul8.R(db6Var2.a(i10))) & 4294967295L));
                                    default:
                                        w04Var.getClass();
                                        return new r47(((long) ul8.R(db6Var2.a(i10 * db6Var2.e))) & 4294967295L);
                                }
                            }
                        };
                        uu5Var.t0(gt5Var4);
                        obj6 = gt5Var4;
                    }
                    sr9 sr9VarH2 = ttf.h(ttf.f(tl8.E((gt5) obj6), 1.0f), f2);
                    boolean zG2 = uu5Var.g(str2);
                    Object objT4 = uu5Var.T();
                    if (zG2 || objT4 == obj) {
                        objT4 = new u6(str2, (byte) 29);
                        uu5Var.t0(objT4);
                    }
                    tn1.a(r16, uu5Var, a8e.b(sr9VarH2, r16, (gt5) objT4));
                    r9 = i8;
                }
                uu5Var.r(r16);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pg0((Object) db6Var, mx6Var, (Object) mx6Var2, (Object) mx6Var3, (Object) num, (Object) gt5Var, i, (byte) 7);
        }
    }

    public static final void m(final dw6 dw6Var, final boolean z, final boolean z2, final long j, final ea6 ea6Var, final et5 et5Var, final et5 et5Var2, uu5 uu5Var, final int i) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1300105114);
        byte b2 = 16;
        int i2 = i | (uu5Var2.e(dw6Var.ordinal()) ? 4 : 2) | (uu5Var2.h(z) ? 32 : 16) | (uu5Var2.h(z2) ? 256 : 128) | (uu5Var2.f(j) ? 2048 : 1024) | (uu5Var2.i(et5Var2) ? 1048576 : 524288);
        byte b3 = 1;
        if (uu5Var2.Y(i2 & 1, (599187 & i2) != 599186)) {
            sr9 sr9VarG0 = leg.G0(ttf.f(pr9.q, 1.0f), 16.0f, 16.0f);
            xhd xhdVarA = uhd.a(new ee0(16.0f, true, new cc(xe8.H, b3)), xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, xhdVarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            Object objT = uu5Var2.T();
            if (objT == a13.a) {
                objT = tb2.h(uu5Var2);
            }
            c3a c3aVar = (c3a) objT;
            n86.a(((i2 >> 6) & 14) | 48, ul8.N(-1102984796, new a81(qgl.b0(c3aVar, z2 ? 1.1f : 1.0f, uu5Var2, 6, 0), z2, ea6Var, j, et5Var, c3aVar), uu5Var2), uu5Var2, z2);
            s1b s1bVar = qr1.a;
            zk4 zk4Var = sl8.a;
            rpe.j(et5Var2, null, !z, null, qr1.b(((pl8) uu5Var2.k(zk4Var)).a.a, ((pl8) uu5Var2.k(zk4Var)).a.b, 0L, 0L, uu5Var2, 12), null, null, null, null, ul8.N(-1411961926, new t6(dw6Var, b2), uu5Var2), uu5Var, ((i2 >> 18) & 14) | 805306368, 490);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(z, z2, j, ea6Var, et5Var, et5Var2, i) { // from class: bu6
                public final /* synthetic */ boolean t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ long v;
                public final /* synthetic */ ea6 w;
                public final /* synthetic */ et5 x;
                public final /* synthetic */ et5 y;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(221185);
                    as4.m(this.q, this.t, this.u, this.v, this.w, this.x, this.y, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void n(final et5 et5Var, final String str, final vu6 vu6Var, uu5 uu5Var, final int i) {
        uu5 uu5Var2;
        f0d f0dVarW;
        ut5 ut5Var;
        Object kdVar;
        int i2;
        vu6 vu6Var2;
        ja3 ja3Var;
        do7 do7Var;
        uu5 uu5Var3;
        et5Var.getClass();
        uu5Var.k0(1091352081);
        int i3 = i | (uu5Var.i(et5Var) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.i(vu6Var) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            uu5Var.d0();
            if ((i & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            oyc oycVar = vu6Var.j;
            int i4 = vu6Var.h;
            final e4a e4aVarB = zsk.B(oycVar, uu5Var);
            e4a e4aVarB2 = zsk.B(vu6Var.m, uu5Var);
            final e4a e4aVarB3 = zsk.B(vu6Var.o, uu5Var);
            Context context = (Context) uu5Var.k(st.b);
            Resources resources = (Resources) uu5Var.k(st.c);
            int i5 = i3 & 14;
            boolean zI = uu5Var.i(vu6Var) | (i5 == 4) | uu5Var.i(context) | uu5Var.i(resources);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zI || objT == jy1Var) {
                i2 = i5;
                vu6Var2 = vu6Var;
                kdVar = new kd(vu6Var2, et5Var, context, resources, (ja3) null);
                uu5Var.t0(kdVar);
            } else {
                vu6Var2 = vu6Var;
                kdVar = objT;
                i2 = i5;
            }
            jn4.h((ut5) kdVar, uu5Var, vu6Var2);
            byte b2 = 3;
            if (((Boolean) e4aVarB2.getValue()).booleanValue()) {
                uu5Var.i0(-431464005);
                pr9 pr9Var = pr9.q;
                sr9 sr9VarW = v76.w(ttf.d(pr9Var, 1.0f), -72057594037927936L, qt.e);
                wa9 wa9VarC = tn1.c(xe8.y, false);
                int iHashCode = Long.hashCode(uu5Var.U);
                scb scbVarM = uu5Var.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarW);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, wa9VarC);
                tl8.P(akd.x, uu5Var, scbVarM);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF0);
                if (str != null) {
                    uu5Var.i0(1883300726);
                    qgl.a(str, null, ttf.d(pr9Var, 1.0f), s73.b, uu5Var, ((i3 >> 3) & 14) | 1573296, 1976);
                    uu5Var.r(false);
                    uu5Var3 = uu5Var;
                } else {
                    uu5Var.i0(1883534404);
                    r4c.a(null, -4294967296L, 0.0f, 0L, 0, 0.0f, uu5Var, 48, 61);
                    uu5Var3 = uu5Var;
                    uu5Var3.r(false);
                }
                uu5Var3.r(true);
                uu5Var3.r(false);
                f0dVarW = uu5Var3.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b3 = 0;
                ut5Var = new ut5(et5Var, str, vu6Var, i, b3) { // from class: zt6
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ et5 t;
                    public final /* synthetic */ String u;
                    public final /* synthetic */ vu6 v;

                    {
                        this.q = b3;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b4 = this.q;
                        woi woiVar = woi.a;
                        vu6 vu6Var3 = this.v;
                        String str2 = this.u;
                        et5 et5Var2 = this.t;
                        uu5 uu5Var4 = (uu5) obj;
                        ((Integer) obj2).getClass();
                        switch (b4) {
                            case 0:
                                as4.n(et5Var2, str2, vu6Var3, uu5Var4, nal.K(1));
                                break;
                            case 1:
                                as4.n(et5Var2, str2, vu6Var3, uu5Var4, nal.K(1));
                                break;
                            default:
                                as4.n(et5Var2, str2, vu6Var3, uu5Var4, nal.K(1));
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                uu5Var2 = uu5Var;
                uu5Var2.i0(-430797071);
                uu5Var2.r(false);
                boolean zIsEmpty = ((List) e4aVarB.getValue()).isEmpty();
                woi woiVar = woi.a;
                ja3 ja3Var2 = null;
                if (zIsEmpty) {
                    uu5Var2.i0(-430763343);
                    boolean z = i2 == 4;
                    Object objT2 = uu5Var2.T();
                    if (z || objT2 == jy1Var) {
                        objT2 = new dk1(et5Var, ja3Var2, b2);
                        uu5Var2.t0(objT2);
                    }
                    jn4.h((ut5) objT2, uu5Var2, woiVar);
                    uu5Var2.r(false);
                    f0dVarW = uu5Var2.w();
                    if (f0dVarW == null) {
                        return;
                    }
                    final byte b4 = 1;
                    ut5Var = new ut5(et5Var, str, vu6Var, i, b4) { // from class: zt6
                        public final /* synthetic */ byte q;
                        public final /* synthetic */ et5 t;
                        public final /* synthetic */ String u;
                        public final /* synthetic */ vu6 v;

                        {
                            this.q = b4;
                        }

                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b5 = this.q;
                            woi woiVar2 = woi.a;
                            vu6 vu6Var3 = this.v;
                            String str2 = this.u;
                            et5 et5Var2 = this.t;
                            uu5 uu5Var4 = (uu5) obj;
                            ((Integer) obj2).getClass();
                            switch (b5) {
                                case 0:
                                    as4.n(et5Var2, str2, vu6Var3, uu5Var4, nal.K(1));
                                    break;
                                case 1:
                                    as4.n(et5Var2, str2, vu6Var3, uu5Var4, nal.K(1));
                                    break;
                                default:
                                    as4.n(et5Var2, str2, vu6Var3, uu5Var4, nal.K(1));
                                    break;
                            }
                            return woiVar2;
                        }
                    };
                } else {
                    uu5Var2.i0(-430578831);
                    uu5Var2.r(false);
                    int iU = zsk.u(i4, 0, bn1.G((List) e4aVarB.getValue()));
                    boolean zG = uu5Var2.g(e4aVarB);
                    Object objT3 = uu5Var2.T();
                    if (zG || objT3 == jy1Var) {
                        objT3 = new ss5(e4aVarB, (byte) 5);
                        uu5Var2.t0(objT3);
                    }
                    final qx3 qx3VarB = w2b.b(iU, (et5) objT3, uu5Var2, 0, 2);
                    Object objT4 = uu5Var2.T();
                    if (objT4 == jy1Var) {
                        objT4 = tl8.B(Boolean.FALSE);
                        uu5Var2.t0(objT4);
                    }
                    final e4a e4aVar = (e4a) objT4;
                    Object objT5 = uu5Var2.T();
                    if (objT5 == jy1Var) {
                        objT5 = jn4.B(uu5Var2);
                        uu5Var2.t0(objT5);
                    }
                    final hc3 hc3Var = (hc3) objT5;
                    do7 do7VarA = fo7.a(zsk.u(i4, 0, bn1.G((List) e4aVarB.getValue())), 2, uu5Var2);
                    final float f2 = (((((Configuration) uu5Var2.k(st.a)).screenWidthDp / 2.0f) + 0.0f) - 24.0f) + 0.0f;
                    Object objT6 = uu5Var2.T();
                    if (objT6 == jy1Var) {
                        objT6 = gzf.a(new ik5(do7VarA, qx3VarB, (byte) 9));
                        uu5Var2.t0(objT6);
                    }
                    final d5g d5gVar = (d5g) objT6;
                    Object objT7 = uu5Var2.T();
                    if (objT7 == jy1Var) {
                        objT7 = tl8.B(Boolean.FALSE);
                        uu5Var2.t0(objT7);
                    }
                    e4a e4aVar2 = (e4a) objT7;
                    boolean zG2 = uu5Var2.g(qx3VarB);
                    Object objT8 = uu5Var2.T();
                    if (zG2 || objT8 == jy1Var) {
                        ja3Var = null;
                        objT8 = new xg3(d5gVar, qx3VarB, e4aVar2, ja3Var, (byte) 25);
                        uu5Var2.t0(objT8);
                    } else {
                        ja3Var = null;
                    }
                    jn4.h((ut5) objT8, uu5Var2, woiVar);
                    boolean zG3 = uu5Var2.g(qx3VarB) | uu5Var2.g(do7VarA);
                    Object objT9 = uu5Var2.T();
                    if (zG3 || objT9 == jy1Var) {
                        do7Var = do7VarA;
                        objT9 = new xg3(qx3VarB, do7Var, e4aVar2, ja3Var, (byte) 26);
                        uu5Var2.t0(objT9);
                    } else {
                        do7Var = do7VarA;
                    }
                    jn4.h((ut5) objT9, uu5Var2, woiVar);
                    Object objT10 = uu5Var2.T();
                    if (objT10 == jy1Var) {
                        objT10 = new b4b(0.0f);
                        uu5Var2.t0(objT10);
                    }
                    final b4b b4bVar = (b4b) objT10;
                    float fY0 = ((w04) uu5Var2.k(x13.e)).y0(50.0f);
                    boolean zD = uu5Var2.d(fY0);
                    Object objT11 = uu5Var2.T();
                    if (zD || objT11 == jy1Var) {
                        objT11 = new ya(b4bVar, fY0, b2);
                        uu5Var2.t0(objT11);
                    }
                    final gt5 gt5Var = (gt5) objT11;
                    Object objT12 = uu5Var2.T();
                    if (objT12 == jy1Var) {
                        objT12 = tb2.g(uu5Var2);
                    }
                    final ea6 ea6Var = (ea6) objT12;
                    final do7 do7Var2 = do7Var;
                    ick.c(n86.d.a(n86.m(ea6Var, uu5Var2)), ul8.N(-1677182639, new ut5() { // from class: gu6
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            yn1 yn1Var;
                            byte b5;
                            uu5 uu5Var4;
                            Object obj3;
                            boolean z2;
                            uu5 uu5Var5;
                            vu6 vu6Var3 = vu6Var;
                            boolean z3 = vu6Var3.k;
                            uu5 uu5Var6 = (uu5) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            if (uu5Var6.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                                pr9 pr9Var2 = pr9.q;
                                sr9 sr9VarW2 = v76.w(ttf.d(pr9Var2, 1.0f), -72057594037927936L, qt.e);
                                wa9 wa9VarC2 = tn1.c(xe8.u, false);
                                int iHashCode2 = Long.hashCode(uu5Var6.U);
                                scb scbVarM2 = uu5Var6.m();
                                sr9 sr9VarF1 = v7h.f0(uu5Var6, sr9VarW2);
                                u03.d.getClass();
                                uu5Var6.m0();
                                boolean z4 = uu5Var6.T;
                                et5 et5Var2 = ci7.l0;
                                if (z4) {
                                    uu5Var6.l(et5Var2);
                                } else {
                                    uu5Var6.w0();
                                }
                                e00 e00Var = akd.y;
                                tl8.P(e00Var, uu5Var6, wa9VarC2);
                                e00 e00Var2 = akd.x;
                                tl8.P(e00Var2, uu5Var6, scbVarM2);
                                Integer numValueOf = Integer.valueOf(iHashCode2);
                                e00 e00Var3 = akd.z;
                                tl8.P(e00Var3, uu5Var6, numValueOf);
                                tl8.K(uu5Var6);
                                e00 e00Var4 = akd.w;
                                tl8.P(e00Var4, uu5Var6, sr9VarF1);
                                sr9 sr9VarD = ttf.d(pr9Var2, 1.0f);
                                ea6 ea6Var2 = ea6Var;
                                sr9 sr9VarL = n86.l(sr9VarD, ea6Var2, 0.0f, uu5Var6);
                                e4a e4aVar3 = e4aVarB;
                                boolean zG4 = uu5Var6.g(e4aVar3);
                                Object objT13 = uu5Var6.T();
                                Object obj4 = a13.a;
                                if (zG4 || objT13 == obj4) {
                                    objT13 = new vj3(e4aVar3, (byte) 15);
                                    uu5Var6.t0(objT13);
                                }
                                String str2 = str;
                                et5 et5Var3 = et5Var;
                                cz2 cz2VarN = ul8.N(-485527765, new rj1(str2, et5Var3, e4aVar3, vu6Var3, b4bVar), uu5Var6);
                                qx3 qx3Var = qx3VarB;
                                e77.d(qx3Var, sr9VarL, null, null, 0, 0.0f, null, null, false, (gt5) objT13, null, null, null, null, cz2VarN, uu5Var6, 0, 196608, 31740);
                                uu5 uu5Var7 = uu5Var6;
                                boolean zBooleanValue = ((Boolean) uu5Var7.k(n86.a)).booleanValue();
                                long jC = zBooleanValue ? 0L : wl2.c(0.5f, -72057594037927936L);
                                gt5 gt5Var2 = gt5Var;
                                as4.a(et5Var3, zBooleanValue, jC, ea6Var2, gt5Var2, uu5Var7, 24582);
                                int size = ((List) e4aVar3.getValue()).size();
                                yn1 yn1Var2 = yn1.a;
                                if (size > 1) {
                                    uu5Var7.i0(503705629);
                                    yn1Var = yn1Var2;
                                    gjg.a(ick.Z(leg.F0(hoe.X(yn1Var2.a(pr9Var2, xe8.w)), 16.0f), gt5Var2), ((pl8) uu5Var7.k(sl8.a)).c.b, jC, 0L, 0.0f, 0.0f, null, ul8.N(1273651477, new kj4(qx3Var, zBooleanValue, e4aVar3), uu5Var7), uu5Var7, 12582912, 120);
                                    uu5 uu5Var8 = uu5Var7;
                                    b5 = 0;
                                    uu5Var8.r(false);
                                    uu5Var4 = uu5Var8;
                                } else {
                                    yn1Var = yn1Var2;
                                    b5 = 0;
                                    uu5Var7.i0(504544055);
                                    uu5Var7.r(false);
                                    uu5Var4 = uu5Var7;
                                }
                                sr9 sr9VarZ = ick.Z(hoe.R(ttf.f(yn1Var.a(pr9Var2, xe8.B), 1.0f)), gt5Var2);
                                bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var4, b5);
                                int iHashCode3 = Long.hashCode(uu5Var4.U);
                                scb scbVarM3 = uu5Var4.m();
                                sr9 sr9VarF2 = v7h.f0(uu5Var4, sr9VarZ);
                                uu5Var4.m0();
                                if (uu5Var4.T) {
                                    uu5Var4.l(et5Var2);
                                } else {
                                    uu5Var4.w0();
                                }
                                tl8.P(e00Var, uu5Var4, bo2VarA);
                                tl8.P(e00Var2, uu5Var4, scbVarM3);
                                tb2.x(iHashCode3, uu5Var4, e00Var3, uu5Var4);
                                tl8.P(e00Var4, uu5Var4, sr9VarF2);
                                if (z3 == 0) {
                                    uu5Var4.i0(-874744583);
                                    List list = (List) e4aVar3.getValue();
                                    int iIntValue2 = ((Number) d5gVar.getValue()).intValue();
                                    hc3 hc3Var2 = hc3Var;
                                    boolean zI2 = uu5Var4.i(hc3Var2);
                                    do7 do7Var3 = do7Var2;
                                    boolean zG5 = zI2 | uu5Var4.g(do7Var3);
                                    Object objT14 = uu5Var4.T();
                                    if (zG5) {
                                        obj3 = obj4;
                                    } else {
                                        obj3 = obj4;
                                        if (objT14 == obj3) {
                                        }
                                        boolean z5 = b5;
                                        as4.p(list, iIntValue2, do7Var3, f2, (gt5) objT14, null, uu5Var4, 0);
                                        uu5Var4.r(z5);
                                        z2 = z5;
                                    }
                                    objT14 = new au6(hc3Var2, do7Var3, b5);
                                    uu5Var4.t0(objT14);
                                    boolean z6 = b5;
                                    as4.p(list, iIntValue2, do7Var3, f2, (gt5) objT14, null, uu5Var4, 0);
                                    uu5Var4.r(z6);
                                    z2 = z6;
                                } else {
                                    boolean z7 = b5;
                                    obj3 = obj4;
                                    uu5Var4.i0(-874294835);
                                    uu5Var4.r(z7);
                                    z2 = z7;
                                }
                                wh9 wh9Var = vu6Var3.f;
                                wh9 wh9Var2 = wh9.z;
                                e4a e4aVar4 = e4aVar;
                                if (wh9Var == wh9Var2 || z3) {
                                    uu5Var4.i0(-873388147);
                                    uu5Var4.r(z2);
                                    uu5Var5 = uu5Var4;
                                } else {
                                    uu5Var4.i0(-874004148);
                                    dw6 dw6Var = vu6Var3.g;
                                    boolean zBooleanValue2 = ((Boolean) e4aVarB3.getValue()).booleanValue();
                                    Object objT15 = uu5Var4.T();
                                    if (objT15 == obj3) {
                                        objT15 = new ss5(e4aVar4, (byte) 3);
                                        uu5Var4.t0(objT15);
                                    }
                                    et5 et5Var4 = (et5) objT15;
                                    boolean zG6 = uu5Var4.g(e4aVar3) | uu5Var4.g(qx3Var) | uu5Var4.i(vu6Var3);
                                    Object objT16 = uu5Var4.T();
                                    if (zG6 || objT16 == obj3) {
                                        objT16 = new u01(qx3Var, vu6Var3, e4aVar3, (byte) 21);
                                        uu5Var4.t0(objT16);
                                    }
                                    uu5 uu5Var9 = uu5Var4;
                                    as4.m(dw6Var, zBooleanValue2, zBooleanValue, jC, ea6Var2, et5Var4, (et5) objT16, uu5Var9, 221184);
                                    uu5 uu5Var10 = uu5Var9;
                                    uu5Var10.r(z2);
                                    uu5Var5 = uu5Var10;
                                }
                                uu5Var5.r(true);
                                if (((Boolean) e4aVar4.getValue()).booleanValue()) {
                                    uu5Var5.i0(506266973);
                                    dw6 dw6Var2 = vu6Var3.g;
                                    Object objT17 = uu5Var5.T();
                                    if (objT17 == obj3) {
                                        objT17 = new ss5(e4aVar4, (byte) 4);
                                        uu5Var5.t0(objT17);
                                    }
                                    et5 et5Var5 = (et5) objT17;
                                    boolean zI3 = uu5Var5.i(vu6Var3);
                                    Object objT18 = uu5Var5.T();
                                    if (zI3 || objT18 == obj3) {
                                        objT18 = new zh1(vu6Var3, e4aVar4, (byte) 28);
                                        uu5Var5.t0(objT18);
                                    }
                                    hz1.n(dw6Var2, et5Var5, (gt5) objT18, uu5Var5, 48);
                                    uu5Var5.r(z2);
                                } else {
                                    uu5Var5.i0(506599479);
                                    uu5Var5.r(z2);
                                }
                                uu5Var5.r(true);
                            } else {
                                uu5Var6.b0();
                            }
                            return woi.a;
                        }
                    }, uu5Var2), uu5Var2, 56);
                }
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var2 = uu5Var;
        uu5Var2.b0();
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final byte b5 = 2;
            ut5Var = new ut5(et5Var, str, vu6Var, i, b5) { // from class: zt6
                public final /* synthetic */ byte q;
                public final /* synthetic */ et5 t;
                public final /* synthetic */ String u;
                public final /* synthetic */ vu6 v;

                {
                    this.q = b5;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b6 = this.q;
                    woi woiVar2 = woi.a;
                    vu6 vu6Var3 = this.v;
                    String str2 = this.u;
                    et5 et5Var2 = this.t;
                    uu5 uu5Var4 = (uu5) obj;
                    ((Integer) obj2).getClass();
                    switch (b6) {
                        case 0:
                            as4.n(et5Var2, str2, vu6Var3, uu5Var4, nal.K(1));
                            break;
                        case 1:
                            as4.n(et5Var2, str2, vu6Var3, uu5Var4, nal.K(1));
                            break;
                        default:
                            as4.n(et5Var2, str2, vu6Var3, uu5Var4, nal.K(1));
                            break;
                    }
                    return woiVar2;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final void o(long j, boolean z, uu5 uu5Var, int i) {
        uu5Var.k0(987980912);
        byte b2 = 2;
        int i2 = (uu5Var.f(j) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            sr9 sr9VarW = v76.w(ttf.p(pr9.q, 12.0f), j, khd.b(3.0f));
            boolean z2 = (i2 & 14) == 4;
            Object objT = uu5Var.T();
            if (z2 || objT == a13.a) {
                objT = new c86(b2, j, z);
                uu5Var.t0(objT);
            }
            tn1.a(0, uu5Var, bv3.r(sr9VarW, (gt5) objT));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gb6(j, z, i, (byte) 0);
        }
    }

    public static final void p(List list, int i, do7 do7Var, float f2, gt5 gt5Var, sr9 sr9Var, uu5 uu5Var, int i2) {
        sr9 sr9Var2;
        uu5Var.k0(-1026547480);
        int i3 = i2 | (uu5Var.g(list) ? 4 : 2) | (uu5Var.e(i) ? 32 : 16) | (uu5Var.g(do7Var) ? 256 : 128) | (uu5Var.d(f2) ? 2048 : 1024) | (uu5Var.i(gt5Var) ? 16384 : 8192) | 196608;
        byte b2 = 1;
        if (uu5Var.Y(i3 & 1, (74899 & i3) != 74898)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(v76.w(ttf.f(pr9Var, 1.0f), wl2.c(0.7f, -72057594037927936L), qt.e), 0.0f, 8.0f, 1);
            ee0 ee0Var = new ee0(4.0f, true, new ds());
            s1b s1bVarL = leg.L(2, f2);
            int i4 = i3 >> 6;
            boolean z = (((i4 & 14) ^ 6) > 4 && uu5Var.g(do7Var)) || (i4 & 6) == 4;
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (z || objT == obj) {
                objT = new fr3(do7Var, b2);
                uu5Var.t0(objT);
            }
            qyf qyfVar = (qyf) objT;
            Object obj2 = (w04) uu5Var.k(x13.e);
            ev3 ev3VarA = r2g.a(uu5Var);
            boolean zG = uu5Var.g(qyfVar) | uu5Var.g(ev3VarA) | uu5Var.g(obj2);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == obj) {
                objT2 = new nyf(qyfVar, ev3VarA, ayc.e0(0.0f, 400.0f, null, 5));
                uu5Var.t0(objT2);
            }
            nyf nyfVar = (nyf) objT2;
            boolean z2 = ((i3 & 14) == 4) | ((i3 & 112) == 32) | ((57344 & i3) == 16384);
            Object objT3 = uu5Var.T();
            if (z2 || objT3 == obj) {
                objT3 = new cu6(list, i, gt5Var, (byte) 0);
                uu5Var.t0(objT3);
            }
            gk7.d(sr9VarH0, do7Var, s1bVarL, ee0Var, null, nyfVar, false, null, null, (gt5) objT3, uu5Var, ((i3 >> 3) & 112) | 24576, 0, 936);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new l12(list, i, do7Var, f2, gt5Var, sr9Var2, i2);
        }
    }

    public static final void q(int i, uu5 uu5Var, String str) {
        uu5Var.k0(1654056373);
        byte b2 = 4;
        int i2 = (uu5Var.g(str) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            View view = (View) uu5Var.k(st.f);
            boolean zI = uu5Var.i(view) | ((i2 & 14) == 4);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new fu6(view, str, b2);
                uu5Var.t0(objT);
            }
            jn4.d(view, str, (gt5) objT, uu5Var);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yk(str, i, (byte) 21);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void r(String str, String str2, String str3, et5 et5Var, gt5 gt5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        e4a e4aVar;
        e4a e4aVar2;
        boolean z;
        float f2;
        boolean z2;
        uu5 uu5Var2 = uu5Var;
        w25 w25Var = rpe.e;
        uu5Var2.k0(408133025);
        int i2 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.g(str2) ? 32 : 16) | (uu5Var2.g(str3) ? 256 : 128) | (uu5Var2.i(et5Var) ? 2048 : 1024);
        byte b2 = 1;
        if (uu5Var2.Y(i2 & 1, (74899 & i2) != 74898)) {
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = jn4.B(uu5Var2);
                uu5Var2.t0(objT);
            }
            hc3 hc3Var = (hc3) objT;
            Object objT2 = uu5Var2.T();
            long j = 0;
            if (objT2 == jy1Var) {
                objT2 = tl8.B(new a57(0L));
                uu5Var2.t0(objT2);
            }
            e4a e4aVar3 = (e4a) objT2;
            Object objT3 = uu5Var2.T();
            if (objT3 == jy1Var) {
                objT3 = tl8.B(new ysf(j));
                uu5Var2.t0(objT3);
            }
            e4a e4aVar4 = (e4a) objT3;
            int i3 = i2 & 14;
            boolean z3 = i3 == 4;
            Object objT4 = uu5Var2.T();
            if (z3 || objT4 == jy1Var) {
                objT4 = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT4);
            }
            e4a e4aVar5 = (e4a) objT4;
            boolean z4 = i3 == 4;
            Object objT5 = uu5Var2.T();
            if (z4 || objT5 == jy1Var) {
                objT5 = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT5);
            }
            e4a e4aVar6 = (e4a) objT5;
            Boolean bool = (Boolean) e4aVar5.getValue();
            bool.getClass();
            boolean zG = uu5Var2.g(e4aVar5) | uu5Var2.g(e4aVar6);
            Object objT6 = uu5Var2.T();
            ja3 ja3Var = null;
            if (zG || objT6 == jy1Var) {
                objT6 = new nq6(b2, ja3Var, e4aVar5, e4aVar6);
                uu5Var2.t0(objT6);
            }
            jn4.h((ut5) objT6, uu5Var2, bool);
            e4a e4aVarN = tl8.N(et5Var, uu5Var2);
            l76 l76Var = (l76) uu5Var2.k(x13.h);
            ev3 ev3VarA = r2g.a(uu5Var2);
            float fY0 = ((w04) uu5Var2.k(x13.e)).y0(400.0f);
            Object objT7 = uu5Var2.T();
            if (objT7 == jy1Var) {
                objT7 = bf3.a(1.0f);
                uu5Var2.t0(objT7);
            }
            yz yzVar = (yz) objT7;
            Object objT8 = uu5Var2.T();
            if (objT8 == jy1Var) {
                objT8 = new yz(new rma(0L), ick.n, (Object) null, 12);
                uu5Var2.t0(objT8);
            }
            yz yzVar2 = (yz) objT8;
            e4a e4aVarN2 = tl8.N(gt5Var, uu5Var2);
            boolean zI = uu5Var2.i(yzVar) | uu5Var2.i(yzVar2) | uu5Var2.g(e4aVarN2);
            Object objT9 = uu5Var2.T();
            if (zI || objT9 == jy1Var) {
                objT9 = new xg3(yzVar, yzVar2, e4aVarN2, null, (byte) 27);
                uu5Var2.t0(objT9);
            }
            woi woiVar = woi.a;
            jn4.h((ut5) objT9, uu5Var2, woiVar);
            Object objT10 = uu5Var2.T();
            if (objT10 == jy1Var) {
                objT10 = new vj3(e4aVar3, (byte) 13);
                uu5Var2.t0(objT10);
            }
            sr9 sr9VarK = d77.k(sr9Var, (gt5) objT10);
            boolean zI2 = uu5Var2.i(hc3Var) | uu5Var2.i(yzVar) | uu5Var2.i(yzVar2);
            Object objT11 = uu5Var2.T();
            if (zI2 || objT11 == jy1Var) {
                e4aVar = e4aVar3;
                objT11 = new nk0(hc3Var, yzVar, yzVar2, e4aVar, e4aVar4, (byte) 1);
                uu5Var2.t0(objT11);
            } else {
                e4aVar = e4aVar3;
            }
            sr9 sr9VarB = rjg.b(sr9VarK, woiVar, (PointerInputEventHandler) objT11);
            boolean zI3 = uu5Var2.i(yzVar) | uu5Var2.i(yzVar2) | uu5Var2.i(hc3Var) | uu5Var2.i(l76Var) | uu5Var2.d(fY0) | uu5Var2.g(e4aVarN) | uu5Var2.i(ev3VarA);
            Object objT12 = uu5Var2.T();
            if (zI3 || objT12 == jy1Var) {
                objT12 = new nu6(yzVar, yzVar2, hc3Var, l76Var, e4aVar, e4aVar4, fY0, ev3VarA, e4aVarN);
                e4aVar2 = e4aVar4;
                uu5Var2.t0(objT12);
            } else {
                e4aVar2 = e4aVar4;
            }
            sr9 sr9VarB2 = rjg.b(sr9VarB, woiVar, (PointerInputEventHandler) objT12);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarB2);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z5 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z5) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
            boolean zI4 = uu5Var2.i(yzVar) | uu5Var2.i(yzVar2);
            Object objT13 = uu5Var2.T();
            if (zI4 || objT13 == jy1Var) {
                z = false;
                objT13 = new fu6((Object) yzVar, (Object) yzVar2, (byte) (0 == true ? 1 : 0));
                uu5Var2.t0(objT13);
            } else {
                z = false;
            }
            sr9 sr9VarZ = ick.Z(sr9VarD, (gt5) objT13);
            wa9 wa9VarC2 = tn1.c(xe8.u, z);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarZ);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC2);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            boolean zBooleanValue = ((Boolean) e4aVar6.getValue()).booleanValue();
            jy1 jy1Var2 = s73.b;
            if (zBooleanValue) {
                f2 = 1.0f;
                uu5Var2.i0(2089186509);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(2088377347);
                byte b3 = 14;
                if (str3 != null) {
                    uu5Var2.i0(2088398613);
                    f2 = 1.0f;
                    qgl.a(str3, null, ttf.d(pr9Var, 1.0f), jy1Var2, uu5Var, ((i2 >> 6) & 14) | 1573296, 1976);
                    jy1Var2 = jy1Var2;
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                } else {
                    f2 = 1.0f;
                    uu5Var2.i0(2088667693);
                    uu5Var2.r(false);
                }
                hv6 hv6Var = new hv6((Context) uu5Var2.k(st.b));
                hv6Var.c = str2;
                hv6Var.b().a(w25Var, Boolean.TRUE);
                kv6 kv6VarA = hv6Var.a();
                sr9 sr9VarD2 = ttf.d(pr9Var, f2);
                Object objT14 = uu5Var2.T();
                if (objT14 == jy1Var) {
                    objT14 = new vj3(e4aVar2, b3);
                    uu5Var2.t0(objT14);
                }
                qgl.b(kv6VarA, null, sr9VarD2, (gt5) objT14, null, jy1Var2, uu5Var2, 12583344, 6, 31608);
                uu5Var2.r(false);
            }
            hv6 hv6Var2 = new hv6((Context) uu5Var2.k(st.b));
            hv6Var2.c = str;
            hv6Var2.b().a(w25Var, Boolean.TRUE);
            kv6 kv6VarA2 = hv6Var2.a();
            sr9 sr9VarD3 = ttf.d(pr9Var, f2);
            boolean zG2 = uu5Var2.g(e4aVar5);
            Object objT15 = uu5Var2.T();
            if (zG2 || objT15 == jy1Var) {
                z2 = true;
                objT15 = new j15(e4aVar2, e4aVar5, 1 == true ? 1 : 0);
                uu5Var2.t0(objT15);
            } else {
                z2 = true;
            }
            qgl.b(kv6VarA2, null, sr9VarD3, (gt5) objT15, null, jy1Var2, uu5Var2, 432, 6, 31608);
            uu5Var2.r(z2);
            uu5Var2.r(z2);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pg0(str, str2, str3, et5Var, gt5Var, sr9Var, i);
        }
    }

    public static final long s(e4a e4aVar, e4a e4aVar2, long j, float f2) {
        long jU = u(e4aVar, e4aVar2, f2);
        int i = (int) (jU >> 32);
        float fT = zsk.t(Float.intBitsToFloat((int) (j >> 32)), -Float.intBitsToFloat(i), Float.intBitsToFloat(i));
        int i2 = (int) (jU & 4294967295L);
        float fT2 = zsk.t(Float.intBitsToFloat((int) (j & 4294967295L)), -Float.intBitsToFloat(i2), Float.intBitsToFloat(i2));
        return (((long) Float.floatToRawIntBits(fT)) << 32) | (((long) Float.floatToRawIntBits(fT2)) & 4294967295L);
    }

    public static final long t(e4a e4aVar) {
        return ((a57) e4aVar.getValue()).a;
    }

    public static final long u(e4a e4aVar, e4a e4aVar2, float f2) {
        long jP = d26.P(t(e4aVar));
        long j = ((ysf) e4aVar2.getValue()).a;
        int i = (int) (jP >> 32);
        int i2 = (int) (j >> 32);
        int i3 = (int) (jP & 4294967295L);
        int i4 = (int) (j & 4294967295L);
        float fMin = Math.min(Float.intBitsToFloat(i) / Float.intBitsToFloat(i2), Float.intBitsToFloat(i3) / Float.intBitsToFloat(i4));
        if (Float.intBitsToFloat(i2) > 0.0f && Float.intBitsToFloat(i4) > 0.0f) {
            jP = (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i2) * fMin)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i4) * fMin)) & 4294967295L);
        }
        float fIntBitsToFloat = ((Float.intBitsToFloat((int) (jP >> 32)) * f2) - Float.intBitsToFloat(i)) / 2.0f;
        if (fIntBitsToFloat < 0.0f) {
            fIntBitsToFloat = 0.0f;
        }
        float fIntBitsToFloat2 = ((Float.intBitsToFloat((int) (jP & 4294967295L)) * f2) - Float.intBitsToFloat(i3)) / 2.0f;
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2 >= 0.0f ? fIntBitsToFloat2 : 0.0f)) & 4294967295L);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0144  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public static final Object v(yz yzVar, float f2, yz yzVar2, ev3 ev3Var, e4a e4aVar, e4a e4aVar2, e4a e4aVar3, long j, boolean z, la3 la3Var) throws Throwable {
        ou6 ou6Var;
        woi woiVar;
        float fIntBitsToFloat;
        rma rmaVar;
        yz yzVar3;
        if (la3Var instanceof ou6) {
            ou6Var = (ou6) la3Var;
            int i = ou6Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ou6Var.x = i - Integer.MIN_VALUE;
            } else {
                ou6Var = new ou6(la3Var);
            }
        } else {
            ou6Var = new ou6(la3Var);
        }
        ou6 ou6Var2 = ou6Var;
        Object objA = ou6Var2.w;
        int i2 = ou6Var2.x;
        woi woiVar2 = woi.a;
        if (i2 == 0) {
            d26.N(objA);
            jc3 jc3Var = jc3.q;
            if (z) {
                if (hz1.x0(((rma) yzVar.d()).a, j, (int) (t(e4aVar) & 4294967295L), f2)) {
                    ((et5) e4aVar2.getValue()).b();
                    return woiVar2;
                }
                rma rmaVar2 = new rma(0L);
                x3g x3gVarE0 = ayc.e0(0.8f, 400.0f, null, 4);
                rma rmaVar3 = new rma(((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L);
                ou6Var2.v = null;
                ou6Var2.x = 1;
                return yz.a(yzVar, rmaVar2, x3gVarE0, rmaVar3, null, ou6Var2, 8) == jc3Var ? jc3Var : woiVar2;
            }
            float fFloatValue = ((Number) yzVar2.d()).floatValue();
            long j2 = ((rma) yzVar.d()).a;
            float fT = zsk.t(fFloatValue, 1.0f, 5.0f);
            woiVar = woiVar2;
            long jS = s(e4aVar, e4aVar3, j2, fT);
            if (fT != fFloatValue || !rma.c(jS, j2)) {
                qu6 qu6Var = new qu6(fT, fFloatValue, yzVar2, yzVar, jS, j, null);
                ou6Var2.v = null;
                ou6Var2.x = 2;
                return bv3.q(ou6Var2, qu6Var) == jc3Var ? jc3Var : woiVar;
            }
            if (fFloatValue <= 1.0f || rma.c(j, 0L)) {
                return woiVar;
            }
            long jU = u(e4aVar, e4aVar3, fFloatValue);
            int i3 = (int) (j2 >> 32);
            int i4 = (int) (jU >> 32);
            float fIntBitsToFloat2 = 0.0f;
            if (Float.intBitsToFloat(i3) >= Float.intBitsToFloat(i4) && Float.intBitsToFloat((int) (j >> 32)) > 0.0f) {
                fIntBitsToFloat = 0.0f;
            } else if (Float.intBitsToFloat(i3) > (-Float.intBitsToFloat(i4)) || Float.intBitsToFloat((int) (j >> 32)) >= 0.0f) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
            } else {
                fIntBitsToFloat = 0.0f;
            }
            int i5 = (int) (j2 & 4294967295L);
            int i6 = (int) (jU & 4294967295L);
            if ((Float.intBitsToFloat(i5) < Float.intBitsToFloat(i6) || Float.intBitsToFloat((int) (j & 4294967295L)) <= 0.0f) && (Float.intBitsToFloat(i5) > (-Float.intBitsToFloat(i6)) || Float.intBitsToFloat((int) (j & 4294967295L)) >= 0.0f)) {
                fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
            }
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
            try {
                yzVar.h(new rma((-9223372034707292160L) ^ jU), new rma(jU));
                rma rmaVar4 = new rma(jFloatToRawIntBits);
                ou6Var2.v = yzVar;
                ou6Var2.x = 3;
                Object objD = yzVar.d();
                zji zjiVar = yzVar.a;
                try {
                    rmaVar = null;
                    try {
                        objA = s4a.a(yzVar.g, new tz(yzVar, rmaVar4, new dv3(ev3Var, zjiVar, objD, (j30) zjiVar.a.j(rmaVar4)), yzVar.d.v, null, null), ou6Var2);
                        if (objA == jc3Var) {
                            return jc3Var;
                        }
                        yzVar3 = yzVar;
                        yzVar3.h(rmaVar, rmaVar);
                        return woiVar;
                    } catch (Throwable th) {
                        th = th;
                        yzVar3 = yzVar;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    rmaVar = null;
                }
            } catch (Throwable th3) {
                th = th3;
                rmaVar = null;
            }
        } else {
            if (i2 == 1 || i2 == 2) {
                d26.N(objA);
                return woiVar2;
            }
            if (i2 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yzVar3 = ou6Var2.v;
            try {
                d26.N(objA);
                rmaVar = null;
                woiVar = woiVar2;
                try {
                    yzVar3.h(rmaVar, rmaVar);
                    return woiVar;
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                rmaVar = null;
            }
        }
        yzVar3.h(rmaVar, rmaVar);
        throw th;
    }

    public static final void w(ph4 ph4Var, xo1 xo1Var, gdg gdgVar, ew ewVar) {
        if (ewVar == null) {
            ph4.U0(ph4Var, xo1Var, 0L, 0L, 0.0f, gdgVar, 0, 110);
            return;
        }
        ai2 ai2VarE0 = ph4Var.E0();
        long jO = ai2VarE0.O();
        ai2VarE0.H().j();
        try {
            ((p26) ai2VarE0.t).g(ewVar, 1);
            ph4.z0(ph4Var, ewVar, xo1Var, 0.0f, gdgVar, 0, 52);
        } finally {
            lra.v(ai2VarE0, jO);
        }
    }

    public static final void x(p86 p86Var, jz5 jz5Var, xo1 xo1Var, ew ewVar) {
        if (xo1Var == null) {
            return;
        }
        if (ewVar == null) {
            ph4.C0(p86Var, xo1Var, jz5Var.b, jz5Var.a, null, 120);
            return;
        }
        ai2 ai2VarE0 = p86Var.E0();
        long jO = ai2VarE0.O();
        ai2VarE0.H().j();
        try {
            ((p26) ai2VarE0.t).g(ewVar, 1);
            ph4.C0(p86Var, xo1Var, jz5Var.b, jz5Var.a, null, 120);
        } finally {
            lra.v(ai2VarE0, jO);
        }
    }

    public static u01 y(ConnectivityManager connectivityManager, NetworkRequest networkRequest, ju0 ju0Var) {
        j07 j07Var = new j07(ju0Var);
        j1d j1dVar = new j1d();
        try {
            df8.e().a(tbk.a, "NetworkRequestConstraintController register callback");
            connectivityManager.registerNetworkCallback(networkRequest, j07Var);
            j1dVar.q = true;
        } catch (SecurityException e2) {
            df8.e().d(tbk.a, "NetworkRequestConstraintController couldn't register callback", e2);
            ju0Var.j(new l63(7));
        } catch (RuntimeException e3) {
            if (!edg.w0(e3.getClass().getName(), "TooManyRequestsException", false)) {
                throw e3;
            }
            df8.e().b(tbk.a, "NetworkRequestConstraintController couldn't register callback", e3);
            ju0Var.j(new l63(7));
        }
        return new u01((Object) j1dVar, (Object) connectivityManager, (Object) j07Var, (byte) 22);
    }

    public static IOException z(File file, IOException iOException) {
        file.getClass();
        if (!file.exists()) {
            return B(file, iOException);
        }
        if (file.isFile()) {
            if (file.canRead()) {
                return file.canWrite() ? B(file, iOException) : B(file, iOException);
            }
            return file.canWrite() ? B(file, iOException) : B(file, iOException);
        }
        if (file.canRead()) {
            return file.canWrite() ? B(file, iOException) : B(file, iOException);
        }
        return file.canWrite() ? B(file, iOException) : B(file, iOException);
    }
}
