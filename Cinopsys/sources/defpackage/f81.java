package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f81 {
    public static final cz2 A;
    public static final cz2 B;
    public static final cz2 C;
    public static final cz2 E;
    public static final cz2 F;
    public static final cz2 G;
    public static final cz2 I;
    public static final cz2 J;
    public static final cz2 M;
    public static final cz2 N;
    public static final cz2 Q;
    public static final cz2 R;
    public static final cz2 S;
    public static final cz2 T;
    public static final cz2 W;
    public static final cz2 X;
    public static final cz2 Y;
    public static final cz2 a0;
    public static final cz2 b0;
    public static final cz2 l;
    public static final cz2 n;
    public static final cz2 o;
    public static final cz2 p;
    public static final cz2 q;
    public static final cz2 s;
    public static final cz2 t;
    public static final cz2 u;
    public static final cz2 v;
    public static final cz2 w;
    public static final cz2 x;
    public static final cz2 y;
    public static final cz2 z;
    public static final og1 a = new og1(-1.0f);
    public static final og1 b = new og1(1.0f);
    public static final ng1 c = new ng1(-1.0f);
    public static final ng1 d = new ng1(1.0f);
    public static final pe8 e = new pe8("Auth.GOOGLE_SIGN_IN_API", new rhk((byte) 3), new pp6(24));
    public static final float[][] f = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    public static final float[][] g = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    public static final float[] h = {95.047f, 100.0f, 108.883f};
    public static final double[][] i = {new double[]{0.41233895d, 0.35762064d, 0.18051042d}, new double[]{0.2126d, 0.7152d, 0.0722d}, new double[]{0.01932141d, 0.11916382d, 0.95034478d}};
    public static final double[][] j = {new double[]{3.2413774792388685d, -1.5376652402851851d, -0.49885366846268053d}, new double[]{-0.9691452513005321d, 1.8758853451067872d, 0.04156585616912061d}, new double[]{0.05562093689691305d, -0.20395524564742123d, 1.0571799111220335d}};
    public static final cz2 k = new cz2(-1131826196, false, new oo2(5));
    public static final cz2 m = new cz2(-1649280767, false, new oo2(16));
    public static final cz2 r = new cz2(740340224, false, new ez2(20));
    public static final cz2 D = new cz2(1460445655, false, new lz2(4));
    public static final cz2 H = new cz2(-32361643, false, new mz2(28));
    public static final cz2 K = new cz2(-1349147744, false, new pz2(6));
    public static final cz2 L = new cz2(-655134693, false, new oz2(29));
    public static final cz2 O = new cz2(-937089660, false, new pz2(12));
    public static final cz2 P = new cz2(1174045151, false, new pz2(13));
    public static final cz2 U = new cz2(-85530001, false, new rz2(23));
    public static final cz2 V = new cz2(1299003087, false, new vz2(26));
    public static final cz2 Z = new cz2(-494500929, false, new zz2(10));
    public static final byte[] c0 = {112, 114, 111, 0};
    public static final byte[] d0 = {112, 114, 109, 0};

    static {
        byte b2 = 3;
        byte b3 = 0;
        byte b4 = 11;
        l = new cz2(366846243, false, new ez2(b4));
        byte b5 = 17;
        n = new cz2(-1956939108, false, new ez2(b5));
        byte b6 = 18;
        o = new cz2(-70385152, false, new ez2(b6));
        byte b7 = 19;
        p = new cz2(1445774228, false, new ez2(b7));
        q = new cz2(-2034065518, false, new oo2(b5));
        s = new cz2(-939108100, false, new gz2(b3));
        byte b8 = 1;
        t = new cz2(-1942121729, false, new gz2(b8));
        byte b9 = 2;
        u = new cz2(-81619021, false, new gz2(b9));
        v = new cz2(-1905042186, false, new gz2(b2));
        w = new cz2(1989510929, false, new fz2(b2));
        x = new cz2(724594964, false, new gz2(b4));
        byte b10 = 8;
        y = new cz2(1133096443, false, new fz2(b10));
        byte b11 = 9;
        z = new cz2(-1778766997, false, new fz2(b11));
        A = new cz2(-2021228367, false, new kz2(b3));
        B = new cz2(1932719927, false, new lz2(b9));
        C = new cz2(344537510, false, new lz2(b2));
        E = new cz2(-1345922209, false, new mz2(b8));
        F = new cz2(-820893594, false, new mz2(b11));
        G = new cz2(1919969558, false, new lz2(b7));
        byte b12 = 7;
        I = new cz2(-832711986, false, new oz2(b12));
        J = new cz2(-1990893627, false, new oz2(b10));
        M = new cz2(445754537, false, new pz2(b12));
        N = new cz2(2040818848, false, new pz2(b10));
        Q = new cz2(-540406465, false, new rz2(b9));
        R = new cz2(-365231120, false, new rz2(b10));
        S = new cz2(1418898781, false, new rz2(b11));
        T = new cz2(1168526552, false, new rz2(b5));
        W = new cz2(-1793741583, false, new kz2(b4));
        X = new cz2(1966203471, false, new zz2(b10));
        Y = new cz2(1711366490, false, new zz2(b11));
        a0 = new cz2(-1043728760, false, new zz2(b5));
        b0 = new cz2(1203318362, false, new zz2(b6));
    }

    public static void A(ByteArrayOutputStream byteArrayOutputStream, a64 a64Var) throws IOException {
        int i2 = 0;
        for (Map.Entry entry : a64Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                jz1.e0(byteArrayOutputStream, iIntValue - i2);
                jz1.e0(byteArrayOutputStream, 0);
                i2 = iIntValue;
            }
        }
    }

    public static int a(double d2) {
        double d3 = (d2 + 16.0d) / 116.0d;
        double d4 = d2 > 8.0d ? d3 * d3 * d3 : d2 / 903.2962962962963d;
        double d5 = d3 * d3 * d3;
        if (d5 <= 0.008856451679035631d) {
            d5 = d2 / 903.2962962962963d;
        }
        double d6 = d5;
        float[] fArr = h;
        double d7 = d6 * ((double) fArr[0]);
        double d8 = d4 * ((double) fArr[1]);
        double d9 = d5 * ((double) fArr[2]);
        double[][] dArr = j;
        double[] dArr2 = dArr[0];
        double d10 = (dArr2[2] * d9) + (dArr2[1] * d8) + (dArr2[0] * d7);
        double[] dArr3 = dArr[1];
        double d11 = (dArr3[2] * d9) + (dArr3[1] * d8) + (dArr3[0] * d7);
        double[] dArr4 = dArr[2];
        return ((d(d10) & 255) << 16) | (-16777216) | ((d(d11) & 255) << 8) | (d((dArr4[2] * d9) + (dArr4[1] * d8) + (dArr4[0] * d7)) & 255);
    }

    public static final z71 b(qb1 qb1Var, List list, uj0 uj0Var) {
        nba kbaVar;
        v2 v2VarK0;
        Long l2;
        qh3 qh3Var;
        qb1Var.getClass();
        Integer num = qb1Var.d;
        int i2 = qb1Var.b;
        list.getClass();
        s6 s6Var = qb1Var.a;
        List list2 = s6Var.q;
        boolean z2 = list2.size() == 1;
        z8h z8hVar = qb1Var.c;
        if (z8hVar == z8h.u) {
            return new z71(qb1Var, a35.v, null, dvf.t, null);
        }
        boolean z3 = z8hVar == z8h.q;
        if (z2 && z3) {
            pq7 pq7Var = (pq7) ql2.M0(list);
            return new z71(qb1Var, a35.u, new lba(pq7Var != null ? pq7Var.a : null), dvf.t, null);
        }
        Integer numValueOf = num != null ? Integer.valueOf(v(s6Var, num.intValue())) : null;
        if (i2 >= list2.size()) {
            kbaVar = new mba(list2.size());
        } else {
            int iIntValue = ((Number) list2.get(i2)).intValue();
            w81 w81VarA = x71.a(s6Var, i2 + 1);
            kbaVar = new kba(w81VarA, numValueOf, v(s6Var, iIntValue), num != null ? Float.valueOf(zsk.t(num.intValue() / iIntValue, 0.0f, 1.0f)) : null, z3 ? x71.a(s6Var, i2) : w81VarA);
        }
        if (z2) {
            v2VarK0 = dvf.t;
        } else {
            ArrayList arrayList = new ArrayList(rl2.t0(list2, 10));
            int i3 = 0;
            for (Object obj : list2) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    bn1.b0();
                    throw null;
                }
                int iIntValue2 = ((Number) obj).intValue();
                boolean z4 = i3 < i2;
                pq7 pq7Var2 = z4 ? (pq7) ql2.N0(i3, list) : null;
                w81 w81VarA2 = x71.a(s6Var, i4);
                int iV = v(s6Var, iIntValue2);
                if (pq7Var2 != null) {
                    Long l3 = pq7Var2.a;
                    qh3Var = pq7Var2.b;
                    l2 = l3;
                } else {
                    l2 = null;
                    qh3Var = null;
                }
                arrayList.add(new qq7(w81VarA2, iV, z4, l2, qh3Var));
                i3 = i4;
            }
            v2VarK0 = ayc.k0(arrayList);
        }
        return new z71(qb1Var, z3 ? a35.q : a35.t, kbaVar, v2VarK0, uj0Var);
    }

    public static byte[] c(a64[] a64VarArr, byte[] bArr) throws IOException {
        int i2 = 0;
        int length = 0;
        for (a64 a64Var : a64VarArr) {
            length += ((((a64Var.g << 1) + 7) & (-8)) / 8) + h(a64Var.a, a64Var.b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + (a64Var.e << 1) + a64Var.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, d77.w0)) {
            int length2 = a64VarArr.length;
            while (i2 < length2) {
                a64 a64Var2 = a64VarArr[i2];
                y(byteArrayOutputStream, a64Var2, h(a64Var2.a, a64Var2.b, bArr));
                x(byteArrayOutputStream, a64Var2);
                i2++;
            }
        } else {
            for (a64 a64Var3 : a64VarArr) {
                y(byteArrayOutputStream, a64Var3, h(a64Var3.a, a64Var3.b, bArr));
            }
            int length3 = a64VarArr.length;
            while (i2 < length3) {
                x(byteArrayOutputStream, a64VarArr[i2]);
                i2++;
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    public static int d(double d2) {
        double d3 = d2 / 100.0d;
        int iRound = (int) Math.round((d3 <= 0.0031308d ? d3 * 12.92d : (Math.pow(d3, 0.4166666666666667d) * 1.055d) - 0.055d) * 255.0d);
        if (iRound < 0) {
            return 0;
        }
        if (iRound > 255) {
            return 255;
        }
        return iRound;
    }

    public static final sr9 e(sr9 sr9Var, jr jrVar, dsa dsaVar, ut5 ut5Var) {
        return sr9Var.K(new xg4(jrVar, ut5Var, dsaVar));
    }

    public static final String f(long j2) {
        gu3 gu3Var = gu3.a;
        return gu3.h(gu3.t(j2), gu3.b("yMMMMd", "MMMM d, yyyy"));
    }

    public static final sr9 g(sr9 sr9Var, gt5 gt5Var) {
        return sr9Var.K(new wj5(new yj5(gt5Var)));
    }

    public static String h(String str, String str2, byte[] bArr) {
        byte[] bArr2 = d77.x0;
        byte[] bArr3 = d77.y0;
        Object obj = (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            if (":".equals(obj)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(obj)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(obj)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                return tb2.q(new StringBuilder(str), (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    public static final long i(w81 w81Var) {
        w81Var.getClass();
        switch (w81Var.ordinal()) {
            case 0:
                return 4291398238L;
            case 1:
                return 4290364365L;
            case 2:
                return 4293047627L;
            case 3:
                return 4285515727L;
            case 4:
                return 4283199456L;
            case 5:
                return 4293219178L;
            case 6:
                return 4282235780L;
            case 7:
                return 4291012351L;
            case 8:
                return 4287533721L;
            default:
                qp3.c();
                return 0L;
        }
    }

    public static final Object j(sa9 sa9Var) {
        Object objO = sa9Var.O();
        jh7 jh7Var = objO instanceof jh7 ? (jh7) objO : null;
        if (jh7Var != null) {
            return jh7Var.G;
        }
        return null;
    }

    public static sr9 k(sr9 sr9Var, c3a c3aVar) {
        return sr9Var.K(new ll6(c3aVar));
    }

    public static int l(float f2) {
        if (f2 < 1.0f) {
            return -16777216;
        }
        if (f2 > 99.0f) {
            return -1;
        }
        float f3 = (f2 + 16.0f) / 116.0f;
        float f4 = f2 > 8.0f ? f3 * f3 * f3 : f2 / 903.2963f;
        float f5 = f3 * f3 * f3;
        if (f5 <= 0.008856452f) {
            f5 = ((f3 * 116.0f) - 16.0f) / 903.2963f;
        }
        float f6 = f5;
        float[] fArr = h;
        return ln2.b(f6 * fArr[0], f4 * fArr[1], f5 * fArr[2]);
    }

    public static final sr9 m(sr9 sr9Var, Object obj) {
        return sr9Var.K(new ih7(obj));
    }

    public static float n(int i2) {
        float f2 = i2 / 255.0f;
        return (f2 <= 0.04045f ? f2 / 12.92f : (float) Math.pow((f2 + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    public static final sr9 o(sr9 sr9Var, gt5 gt5Var) {
        return sr9Var.K(new soa(gt5Var));
    }

    public static int[] p(ByteArrayInputStream byteArrayInputStream, int i2) {
        int[] iArr = new int[i2];
        int iO = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            iO += (int) jz1.O(byteArrayInputStream, 2);
            iArr[i3] = iO;
        }
        return iArr;
    }

    public static a64[] q(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, a64[] a64VarArr) throws IOException {
        byte[] bArr3 = d77.z0;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, d77.A0)) {
                ds.r("Unsupported meta version");
                return null;
            }
            int iO = (int) jz1.O(fileInputStream, 2);
            byte[] bArrN = jz1.N(fileInputStream, (int) jz1.O(fileInputStream, 4), (int) jz1.O(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                ds.r("Content found after the end of file");
                return null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrN);
            try {
                a64[] a64VarArrS = s(byteArrayInputStream, bArr2, iO, a64VarArr);
                byteArrayInputStream.close();
                return a64VarArrS;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(d77.u0, bArr2)) {
            ds.r("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        }
        if (!Arrays.equals(bArr, bArr3)) {
            ds.r("Unsupported meta version");
            return null;
        }
        int iO2 = (int) jz1.O(fileInputStream, 1);
        byte[] bArrN2 = jz1.N(fileInputStream, (int) jz1.O(fileInputStream, 4), (int) jz1.O(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            ds.r("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrN2);
        try {
            a64[] a64VarArrR = r(byteArrayInputStream2, iO2, a64VarArr);
            byteArrayInputStream2.close();
            return a64VarArrR;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static a64[] r(ByteArrayInputStream byteArrayInputStream, int i2, a64[] a64VarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new a64[0];
        }
        if (i2 != a64VarArr.length) {
            ds.r("Mismatched number of dex files found in metadata");
            return null;
        }
        String[] strArr = new String[i2];
        int[] iArr = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int iO = (int) jz1.O(byteArrayInputStream, 2);
            iArr[i3] = (int) jz1.O(byteArrayInputStream, 2);
            strArr[i3] = new String(jz1.M(byteArrayInputStream, iO), StandardCharsets.UTF_8);
        }
        for (int i4 = 0; i4 < i2; i4++) {
            a64 a64Var = a64VarArr[i4];
            if (!a64Var.b.equals(strArr[i4])) {
                ds.r("Order of dexfiles in metadata did not match baseline");
                return null;
            }
            int i5 = iArr[i4];
            a64Var.e = i5;
            a64Var.h = p(byteArrayInputStream, i5);
        }
        return a64VarArr;
    }

    public static a64[] s(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i2, a64[] a64VarArr) throws IOException {
        a64 a64Var;
        if (byteArrayInputStream.available() == 0) {
            return new a64[0];
        }
        if (i2 != a64VarArr.length) {
            ds.r("Mismatched number of dex files found in metadata");
            return null;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            jz1.O(byteArrayInputStream, 2);
            String str = new String(jz1.M(byteArrayInputStream, (int) jz1.O(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jO = jz1.O(byteArrayInputStream, 4);
            int iO = (int) jz1.O(byteArrayInputStream, 2);
            if (a64VarArr.length <= 0) {
                a64Var = null;
                break;
            }
            int iIndexOf = str.indexOf("!");
            if (iIndexOf < 0) {
                iIndexOf = str.indexOf(":");
            }
            String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
            int i4 = 0;
            while (true) {
                if (i4 >= a64VarArr.length) {
                    a64Var = null;
                    break;
                }
                if (a64VarArr[i4].b.equals(strSubstring)) {
                    a64Var = a64VarArr[i4];
                    break;
                }
                i4++;
            }
            if (a64Var == null) {
                ds.r("Missing profile key: ".concat(str));
                return null;
            }
            a64Var.d = jO;
            int[] iArrP = p(byteArrayInputStream, iO);
            if (Arrays.equals(bArr, d77.y0)) {
                a64Var.e = iO;
                a64Var.h = iArrP;
            }
        }
        return a64VarArr;
    }

    public static a64[] t(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, d77.v0)) {
            ds.r("Unsupported version");
            return null;
        }
        int iO = (int) jz1.O(fileInputStream, 1);
        byte[] bArrN = jz1.N(fileInputStream, (int) jz1.O(fileInputStream, 4), (int) jz1.O(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            ds.r("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrN);
        try {
            a64[] a64VarArrU = u(byteArrayInputStream, str, iO);
            byteArrayInputStream.close();
            return a64VarArrU;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static a64[] u(ByteArrayInputStream byteArrayInputStream, String str, int i2) throws IOException {
        int i3 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new a64[0];
        }
        a64[] a64VarArr = new a64[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            int iO = (int) jz1.O(byteArrayInputStream, 2);
            int iO2 = (int) jz1.O(byteArrayInputStream, 2);
            a64VarArr[i4] = new a64(str, new String(jz1.M(byteArrayInputStream, iO), StandardCharsets.UTF_8), jz1.O(byteArrayInputStream, 4), iO2, (int) jz1.O(byteArrayInputStream, 4), (int) jz1.O(byteArrayInputStream, 4), new int[iO2], new TreeMap());
        }
        int i5 = 0;
        while (i5 < i2) {
            a64 a64Var = a64VarArr[i5];
            int iAvailable = byteArrayInputStream.available();
            int i6 = a64Var.f;
            int i7 = a64Var.g;
            TreeMap treeMap = a64Var.i;
            int i8 = iAvailable - i6;
            int iO3 = i3;
            while (byteArrayInputStream.available() > i8) {
                iO3 += (int) jz1.O(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(iO3), 1);
                int iO4 = (int) jz1.O(byteArrayInputStream, 2);
                while (iO4 > 0) {
                    jz1.O(byteArrayInputStream, 2);
                    int iO5 = (int) jz1.O(byteArrayInputStream, 1);
                    if (iO5 != 6 && iO5 != 7) {
                        while (iO5 > 0) {
                            jz1.O(byteArrayInputStream, 1);
                            int i9 = i3;
                            int i10 = i5;
                            for (int iO6 = (int) jz1.O(byteArrayInputStream, 1); iO6 > 0; iO6--) {
                                jz1.O(byteArrayInputStream, 2);
                            }
                            iO5--;
                            i3 = i9;
                            i5 = i10;
                        }
                    }
                    iO4--;
                    i3 = i3;
                    i5 = i5;
                }
            }
            int i11 = i3;
            int i12 = i5;
            if (byteArrayInputStream.available() != i8) {
                ds.r("Read too much data during profile line parse");
                return null;
            }
            a64Var.h = p(byteArrayInputStream, a64Var.e);
            BitSet bitSetValueOf = BitSet.valueOf(jz1.M(byteArrayInputStream, (((i7 << 1) + 7) & (-8)) / 8));
            for (int i13 = i11; i13 < i7; i13++) {
                int i14 = bitSetValueOf.get(i13) ? 2 : i11;
                if (bitSetValueOf.get(i13 + i7)) {
                    i14 |= 4;
                }
                if (i14 != 0) {
                    Integer numValueOf = (Integer) treeMap.get(Integer.valueOf(i13));
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i11);
                    }
                    treeMap.put(Integer.valueOf(i13), Integer.valueOf(numValueOf.intValue() | i14));
                }
            }
            i5 = i12 + 1;
            i3 = i11;
        }
        return a64VarArr;
    }

    public static final int v(s6 s6Var, int i2) {
        s6Var.getClass();
        return s6Var == s6.M ? i2 / 1440 : i2;
    }

    public static boolean w(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, a64[] a64VarArr) throws IOException {
        int i2;
        int length;
        byte[] bArr2 = d77.y0;
        byte[] bArr3 = d77.x0;
        byte[] bArr4 = d77.u0;
        int i3 = 0;
        if (Arrays.equals(bArr, bArr4)) {
            ArrayList arrayList = new ArrayList(3);
            ArrayList arrayList2 = new ArrayList(3);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                jz1.e0(byteArrayOutputStream2, a64VarArr.length);
                int i4 = 2;
                for (a64 a64Var : a64VarArr) {
                    jz1.d0(byteArrayOutputStream2, a64Var.c, 4);
                    jz1.d0(byteArrayOutputStream2, a64Var.d, 4);
                    jz1.d0(byteArrayOutputStream2, a64Var.g, 4);
                    String strH = h(a64Var.a, a64Var.b, bArr4);
                    Charset charset = StandardCharsets.UTF_8;
                    int length2 = strH.getBytes(charset).length;
                    jz1.e0(byteArrayOutputStream2, length2);
                    i4 = i4 + 14 + length2;
                    byteArrayOutputStream2.write(strH.getBytes(charset));
                }
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                if (i4 != byteArray.length) {
                    throw new IllegalStateException("Expected size " + i4 + ", does not match actual size " + byteArray.length);
                }
                vfk vfkVar = new vfk(1, byteArray, false);
                byteArrayOutputStream2.close();
                arrayList.add(vfkVar);
                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                int i5 = 0;
                int i6 = 0;
                while (i5 < a64VarArr.length) {
                    try {
                        a64 a64Var2 = a64VarArr[i5];
                        jz1.e0(byteArrayOutputStream3, i5);
                        jz1.e0(byteArrayOutputStream3, a64Var2.e);
                        i6 = i6 + 4 + (a64Var2.e << 1);
                        int[] iArr = a64Var2.h;
                        int length3 = iArr.length;
                        int i7 = i3;
                        while (i3 < length3) {
                            int i8 = iArr[i3];
                            jz1.e0(byteArrayOutputStream3, i8 - i7);
                            i3++;
                            i7 = i8;
                        }
                        i5++;
                        i3 = 0;
                    } catch (Throwable th) {
                        try {
                            byteArrayOutputStream3.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                }
                int i9 = 2;
                byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
                if (i6 != byteArray2.length) {
                    throw new IllegalStateException("Expected size " + i6 + ", does not match actual size " + byteArray2.length);
                }
                vfk vfkVar2 = new vfk(3, byteArray2, true);
                byteArrayOutputStream3.close();
                arrayList.add(vfkVar2);
                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                int i10 = 0;
                int i11 = 0;
                while (i10 < a64VarArr.length) {
                    try {
                        a64 a64Var3 = a64VarArr[i10];
                        Iterator it = a64Var3.i.entrySet().iterator();
                        int iIntValue = 0;
                        while (it.hasNext()) {
                            iIntValue |= ((Integer) ((Map.Entry) it.next()).getValue()).intValue();
                        }
                        ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                        try {
                            z(byteArrayOutputStream5, iIntValue, a64Var3);
                            byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                            byteArrayOutputStream5.close();
                            ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                            try {
                                A(byteArrayOutputStream6, a64Var3);
                                byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                                byteArrayOutputStream6.close();
                                jz1.e0(byteArrayOutputStream4, i10);
                                int length4 = byteArray3.length + 2 + byteArray4.length;
                                int i12 = i11 + 6;
                                int i13 = i10;
                                jz1.d0(byteArrayOutputStream4, length4, 4);
                                jz1.e0(byteArrayOutputStream4, iIntValue);
                                byteArrayOutputStream4.write(byteArray3);
                                byteArrayOutputStream4.write(byteArray4);
                                i11 = i12 + length4;
                                i10 = i13 + 1;
                            } catch (Throwable th3) {
                                try {
                                    byteArrayOutputStream6.close();
                                    throw th3;
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th5) {
                            try {
                                byteArrayOutputStream5.close();
                                throw th5;
                            } catch (Throwable th6) {
                                th5.addSuppressed(th6);
                                throw th5;
                            }
                        }
                    } catch (Throwable th7) {
                        try {
                            byteArrayOutputStream4.close();
                            throw th7;
                        } catch (Throwable th8) {
                            th7.addSuppressed(th8);
                            throw th7;
                        }
                    }
                }
                byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
                if (i11 != byteArray5.length) {
                    throw new IllegalStateException("Expected size " + i11 + ", does not match actual size " + byteArray5.length);
                }
                vfk vfkVar3 = new vfk(4, byteArray5, true);
                byteArrayOutputStream4.close();
                arrayList.add(vfkVar3);
                long size = 12 + ((long) (arrayList.size() << 4));
                jz1.d0(byteArrayOutputStream, arrayList.size(), 4);
                int i14 = 0;
                while (i14 < arrayList.size()) {
                    vfk vfkVar4 = (vfk) arrayList.get(i14);
                    int i15 = vfkVar4.a;
                    byte[] bArr5 = vfkVar4.b;
                    if (i15 == 1) {
                        i2 = 0;
                    } else if (i15 == i9) {
                        i2 = 1;
                    } else if (i15 == 3) {
                        i2 = 2;
                    } else if (i15 == 4) {
                        i2 = 3;
                    } else {
                        if (i15 != 5) {
                            throw null;
                        }
                        i2 = 4;
                    }
                    jz1.d0(byteArrayOutputStream, i2, 4);
                    jz1.d0(byteArrayOutputStream, size, 4);
                    if (vfkVar4.c) {
                        long length5 = bArr5.length;
                        byte[] bArrS = jz1.s(bArr5);
                        arrayList2.add(bArrS);
                        jz1.d0(byteArrayOutputStream, bArrS.length, 4);
                        jz1.d0(byteArrayOutputStream, length5, 4);
                        length = bArrS.length;
                    } else {
                        arrayList2.add(bArr5);
                        jz1.d0(byteArrayOutputStream, bArr5.length, 4);
                        jz1.d0(byteArrayOutputStream, 0L, 4);
                        length = bArr5.length;
                    }
                    size += (long) length;
                    i14++;
                    i9 = 2;
                }
                for (int i16 = 0; i16 < arrayList2.size(); i16++) {
                    byteArrayOutputStream.write((byte[]) arrayList2.get(i16));
                }
            } catch (Throwable th9) {
                try {
                    byteArrayOutputStream2.close();
                    throw th9;
                } catch (Throwable th10) {
                    th9.addSuppressed(th10);
                    throw th9;
                }
            }
        } else {
            byte[] bArr6 = d77.v0;
            if (Arrays.equals(bArr, bArr6)) {
                byte[] bArrC = c(a64VarArr, bArr6);
                jz1.d0(byteArrayOutputStream, a64VarArr.length, 1);
                jz1.d0(byteArrayOutputStream, bArrC.length, 4);
                byte[] bArrS2 = jz1.s(bArrC);
                jz1.d0(byteArrayOutputStream, bArrS2.length, 4);
                byteArrayOutputStream.write(bArrS2);
                return true;
            }
            if (Arrays.equals(bArr, bArr3)) {
                jz1.d0(byteArrayOutputStream, a64VarArr.length, 1);
                for (a64 a64Var4 : a64VarArr) {
                    int size2 = a64Var4.i.size() << 2;
                    String strH2 = h(a64Var4.a, a64Var4.b, bArr3);
                    Charset charset2 = StandardCharsets.UTF_8;
                    jz1.e0(byteArrayOutputStream, strH2.getBytes(charset2).length);
                    jz1.e0(byteArrayOutputStream, a64Var4.h.length);
                    jz1.d0(byteArrayOutputStream, size2, 4);
                    jz1.d0(byteArrayOutputStream, a64Var4.c, 4);
                    byteArrayOutputStream.write(strH2.getBytes(charset2));
                    Iterator it2 = a64Var4.i.keySet().iterator();
                    while (it2.hasNext()) {
                        jz1.e0(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                        jz1.e0(byteArrayOutputStream, 0);
                    }
                    for (int i17 : a64Var4.h) {
                        jz1.e0(byteArrayOutputStream, i17);
                    }
                }
            } else {
                byte[] bArr7 = d77.w0;
                if (Arrays.equals(bArr, bArr7)) {
                    byte[] bArrC2 = c(a64VarArr, bArr7);
                    jz1.d0(byteArrayOutputStream, a64VarArr.length, 1);
                    jz1.d0(byteArrayOutputStream, bArrC2.length, 4);
                    byte[] bArrS3 = jz1.s(bArrC2);
                    jz1.d0(byteArrayOutputStream, bArrS3.length, 4);
                    byteArrayOutputStream.write(bArrS3);
                    return true;
                }
                if (!Arrays.equals(bArr, bArr2)) {
                    return false;
                }
                jz1.e0(byteArrayOutputStream, a64VarArr.length);
                for (a64 a64Var5 : a64VarArr) {
                    String str = a64Var5.a;
                    TreeMap treeMap = a64Var5.i;
                    String strH3 = h(str, a64Var5.b, bArr2);
                    Charset charset3 = StandardCharsets.UTF_8;
                    jz1.e0(byteArrayOutputStream, strH3.getBytes(charset3).length);
                    jz1.e0(byteArrayOutputStream, treeMap.size());
                    jz1.e0(byteArrayOutputStream, a64Var5.h.length);
                    jz1.d0(byteArrayOutputStream, a64Var5.c, 4);
                    byteArrayOutputStream.write(strH3.getBytes(charset3));
                    Iterator it3 = treeMap.keySet().iterator();
                    while (it3.hasNext()) {
                        jz1.e0(byteArrayOutputStream, ((Integer) it3.next()).intValue());
                    }
                    for (int i18 : a64Var5.h) {
                        jz1.e0(byteArrayOutputStream, i18);
                    }
                }
            }
        }
        return true;
    }

    public static void x(ByteArrayOutputStream byteArrayOutputStream, a64 a64Var) throws IOException {
        A(byteArrayOutputStream, a64Var);
        int i2 = a64Var.g;
        int[] iArr = a64Var.h;
        int length = iArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            int i5 = iArr[i3];
            jz1.e0(byteArrayOutputStream, i5 - i4);
            i3++;
            i4 = i5;
        }
        byte[] bArr = new byte[(((i2 << 1) + 7) & (-8)) / 8];
        for (Map.Entry entry : a64Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i6 = iIntValue / 8;
                bArr[i6] = (byte) (bArr[i6] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i7 = iIntValue + i2;
                int i8 = i7 / 8;
                bArr[i8] = (byte) (bArr[i8] | (1 << (i7 % 8)));
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void y(ByteArrayOutputStream byteArrayOutputStream, a64 a64Var, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        jz1.e0(byteArrayOutputStream, str.getBytes(charset).length);
        jz1.e0(byteArrayOutputStream, a64Var.e);
        jz1.d0(byteArrayOutputStream, a64Var.f, 4);
        jz1.d0(byteArrayOutputStream, a64Var.c, 4);
        jz1.d0(byteArrayOutputStream, a64Var.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void z(ByteArrayOutputStream byteArrayOutputStream, int i2, a64 a64Var) throws IOException {
        int i3 = a64Var.g;
        byte[] bArr = new byte[(((Integer.bitCount(i2 & (-2)) * i3) + 7) & (-8)) / 8];
        for (Map.Entry entry : a64Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i4 = 0;
            for (int i5 = 1; i5 <= 4; i5 <<= 1) {
                if (i5 != 1 && (i5 & i2) != 0) {
                    if ((i5 & iIntValue2) == i5) {
                        int i6 = (i4 * i3) + iIntValue;
                        int i7 = i6 / 8;
                        bArr[i7] = (byte) (bArr[i7] | (1 << (i6 % 8)));
                    }
                    i4++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }
}
