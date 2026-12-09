package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.annotation.Annotation;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class ual {
    public static volatile tra a;
    public static final cz2 b = new cz2(-1759434350, false, new e00(18));
    public static final xw2 c = new xw2((byte) 6);
    public static final xw2 d = new xw2((byte) 22);
    public static final char[] e = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static jw6 f;

    public static long A(int i, int i2, int i3, int i4) {
        int i5 = 262142;
        int iMin = Math.min(i, 262142);
        int iMin2 = i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i2, 262142);
        int i6 = iMin2 == Integer.MAX_VALUE ? iMin : iMin2;
        if (i6 >= 8191) {
            if (i6 < 32767) {
                i5 = 65534;
            } else if (i6 < 65535) {
                i5 = 32766;
            } else {
                if (i6 >= 262143) {
                    h63.l(i6);
                    qp3.j();
                    return 0L;
                }
                i5 = 8190;
            }
        }
        return h63.a(iMin, iMin2, Math.min(i5, i3), i4 != Integer.MAX_VALUE ? Math.min(i5, i4) : Integer.MAX_VALUE);
    }

    public static long B(int i, int i2) {
        if (!((i >= 0) & (i2 >= 0))) {
            l17.a("width(" + i + ") and height(" + i2 + ") must be >= 0");
        }
        return h63.h(i, i, i2, i2);
    }

    public static long C(int i) {
        if (i < 0) {
            l17.a("height(" + i + ") must be >= 0");
        }
        return h63.h(0, Integer.MAX_VALUE, i, i);
    }

    public static long D(int i) {
        if (i < 0) {
            l17.a("width(" + i + ") must be >= 0");
        }
        return h63.h(i, i, 0, Integer.MAX_VALUE);
    }

    public static dw2 E(String str, qp3 qp3Var) {
        cw2 cw2VarB = dw2.b(sq0.class);
        cw2VarB.e = true;
        cw2VarB.a(b14.b(Context.class));
        cw2VarB.f = new ww2(str, qp3Var, (byte) 4);
        return cw2VarB.b();
    }

    public static final bck F(bdk bdkVar) {
        bdkVar.getClass();
        return new bck(bdkVar.a, bdkVar.t);
    }

    public static final Class G(kg2 kg2Var) {
        kg2Var.getClass();
        Class clsB = kg2Var.b();
        clsB.getClass();
        return clsB;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class H(kg2 kg2Var) {
        Class clsB = kg2Var.b();
        if (clsB.isPrimitive()) {
            String name = clsB.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return clsB;
    }

    public static final int I(i9e i9eVar, ha7 ha7Var, String str) {
        i9eVar.getClass();
        ha7Var.getClass();
        str.getClass();
        R(ha7Var, i9eVar);
        int iD = i9eVar.d(str);
        if (iD != -3 || !ha7Var.a.f) {
            return iD;
        }
        ha7Var.getClass();
        i9eVar.getClass();
        n14 n14Var = ha7Var.c;
        tt ttVar = new tt(i9eVar, ha7Var, (byte) 24);
        ConcurrentHashMap concurrentHashMap = n14Var.a;
        Map map = (Map) concurrentHashMap.get(i9eVar);
        xw2 xw2Var = c;
        Object obj = map != null ? map.get(xw2Var) : null;
        Object objB = obj != null ? obj : null;
        if (objB == null) {
            objB = ttVar.b();
            Object concurrentHashMap2 = concurrentHashMap.get(i9eVar);
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap(2);
                concurrentHashMap.put(i9eVar, concurrentHashMap2);
            }
            ((Map) concurrentHashMap2).put(xw2Var, objB);
        }
        Integer num = (Integer) ((Map) objB).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public static final int J(i9e i9eVar, ha7 ha7Var, String str, String str2) {
        i9eVar.getClass();
        ha7Var.getClass();
        str.getClass();
        int I = I(i9eVar, ha7Var, str);
        if (I != -3) {
            return I;
        }
        throw new o9e(i9eVar.a() + " does not contain element with name '" + str + '\'' + str2);
    }

    public static final jw6 K() {
        jw6 jw6Var = f;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.Tune", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(3.0f, 17.0f);
        q6bVar.o(2.0f);
        q6bVar.g(6.0f);
        q6bVar.o(-2.0f);
        tb2.y(q6bVar, 3.0f, 17.0f, 3.0f, 5.0f);
        q6bVar.o(2.0f);
        q6bVar.g(10.0f);
        q6bVar.h(13.0f, 5.0f);
        tb2.y(q6bVar, 3.0f, 5.0f, 13.0f, 21.0f);
        q6bVar.o(-2.0f);
        q6bVar.g(8.0f);
        q6bVar.o(-2.0f);
        q6bVar.g(-8.0f);
        q6bVar.o(-2.0f);
        q6bVar.g(-2.0f);
        q6bVar.o(6.0f);
        q6bVar.g(2.0f);
        q6bVar.c();
        q6bVar.j(7.0f, 9.0f);
        q6bVar.o(2.0f);
        q6bVar.h(3.0f, 11.0f);
        q6bVar.o(2.0f);
        q6bVar.g(4.0f);
        q6bVar.o(2.0f);
        q6bVar.g(2.0f);
        cg5.x(q6bVar, 9.0f, 9.0f, 7.0f, 9.0f);
        q6bVar.j(21.0f, 13.0f);
        q6bVar.o(-2.0f);
        q6bVar.h(11.0f, 11.0f);
        q6bVar.o(2.0f);
        q6bVar.g(10.0f);
        q6bVar.c();
        q6bVar.j(15.0f, 9.0f);
        q6bVar.g(2.0f);
        q6bVar.h(17.0f, 7.0f);
        q6bVar.g(4.0f);
        q6bVar.h(21.0f, 5.0f);
        q6bVar.g(-4.0f);
        tb2.C(q6bVar, 17.0f, 3.0f, -2.0f, 6.0f);
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        f = jw6VarB;
        return jw6VarB;
    }

    public static final boolean L(ha7 ha7Var, i9e i9eVar) {
        i9eVar.getClass();
        ha7Var.getClass();
        if (ha7Var.a.b) {
            return true;
        }
        List annotations = i9eVar.getAnnotations();
        if (annotations != null && annotations.isEmpty()) {
            return false;
        }
        Iterator it = annotations.iterator();
        while (it.hasNext()) {
            if (((Annotation) it.next()) instanceof gb7) {
                return true;
            }
        }
        return false;
    }

    public static final int M(xe0 xe0Var, Object obj, int i) {
        int i2 = xe0Var.u;
        if (i2 == 0) {
            return -1;
        }
        try {
            int iC = qt.c(i2, i, xe0Var.q);
            if (iC < 0 || e77.i(obj, xe0Var.t[iC])) {
                return iC;
            }
            int i3 = iC + 1;
            while (i3 < i2 && xe0Var.q[i3] == i) {
                if (e77.i(obj, xe0Var.t[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = iC - 1; i4 >= 0 && xe0Var.q[i4] == i; i4--) {
                if (e77.i(obj, xe0Var.t[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            ds.f();
            return 0;
        }
    }

    public static final boolean N(float[] fArr) {
        return fArr.length >= 16 && fArr[0] == 1.0f && fArr[1] == 0.0f && fArr[2] == 0.0f && fArr[3] == 0.0f && fArr[4] == 0.0f && fArr[5] == 1.0f && fArr[6] == 0.0f && fArr[7] == 0.0f && fArr[8] == 0.0f && fArr[9] == 0.0f && fArr[10] == 1.0f && fArr[11] == 0.0f && fArr[12] == 0.0f && fArr[13] == 0.0f && fArr[14] == 0.0f && fArr[15] == 1.0f;
    }

    public static final boolean O(int i, int i2, String str) {
        str.getClass();
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && mhk.n(str.charAt(i + 1)) != -1 && mhk.n(str.charAt(i3)) != -1;
    }

    public static final p4g Q(rg5 rg5Var, hc3 hc3Var) {
        return i53.A(hc3Var, null, null, new x40(rg5Var, null, (byte) 5), 3);
    }

    public static final void R(ha7 ha7Var, i9e i9eVar) {
        i9eVar.getClass();
        ha7Var.getClass();
        e77.i(i9eVar.e(), idg.E);
    }

    public static void S(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void T(rr9 rr9Var, et5 et5Var) {
        ela elaVar = rr9Var.y;
        if (elaVar == null) {
            elaVar = new ela((dla) rr9Var);
            rr9Var.y = elaVar;
        }
        v0b snapshotObserver = ((gt) rn3.T(rr9Var)).getSnapshotObserver();
        snapshotObserver.a.d(elaVar, ela.t, et5Var);
    }

    public static String U(int i, int i2, int i3, String str) {
        int i4;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        boolean z = (i3 & 4) == 0;
        str.getClass();
        int iCharCount = i;
        while (iCharCount < i2) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                dp1 dp1Var = new dp1();
                dp1Var.o0(i, iCharCount, str);
                while (iCharCount < i2) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt == 37 && (i4 = iCharCount + 2) < i2) {
                        int iN = mhk.n(str.charAt(iCharCount + 1));
                        int iN2 = mhk.n(str.charAt(i4));
                        if (iN == -1 || iN2 == -1) {
                            dp1Var.q0(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        } else {
                            dp1Var.j0((iN << 4) + iN2);
                            iCharCount = Character.charCount(iCodePointAt) + i4;
                        }
                    } else if (iCodePointAt == 43 && z) {
                        dp1Var.j0(32);
                        iCharCount++;
                    } else {
                        dp1Var.q0(iCodePointAt);
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
                return dp1Var.N();
            }
            iCharCount++;
        }
        return str.substring(i, i2);
    }

    public static final String V(int i, int i2, Object[] objArr, uu5 uu5Var) {
        return ((Resources) uu5Var.k(st.c)).getQuantityString(i, i2, Arrays.copyOf(objArr, objArr.length));
    }

    public static final ak2 W(yj2 yj2Var, e4a e4aVar, b4b b4bVar, uu5 uu5Var) {
        yj2Var.getClass();
        b4bVar.getClass();
        boolean zG = uu5Var.g(yj2Var);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            objT = new ak2(e4aVar, yj2Var, b4bVar);
            uu5Var.t0(objT);
        }
        return (ak2) objT;
    }

    public static final yj2 X(float f2, uu5 uu5Var) {
        final float fY0 = ((w04) uu5Var.k(x13.e)).y0(f2);
        Object[] objArr = new Object[0];
        pq6 pq6Var = new pq6(new e00((byte) 15), new gt5() { // from class: xj2
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                return new yj2(((Float) obj).floatValue(), fY0);
            }
        }, (byte) 29);
        boolean zD = uu5Var.d(fY0);
        Object objT = uu5Var.T();
        if (zD || objT == a13.a) {
            objT = new et5() { // from class: zj2
                @Override // defpackage.et5
                public final Object b() {
                    return new yj2(0.0f, fY0);
                }
            };
            uu5Var.t0(objT);
        }
        return (yj2) bf3.Y(objArr, pq6Var, (et5) objT, uu5Var, 0);
    }

    public static final yy5 Y(yy5 yy5Var, jy5 jy5Var, float f2, mb3 mb3Var) {
        return (yy5Var != null && yy5Var.a.equals(jy5Var) && Float.compare(yy5Var.b, f2) == 0 && yy5Var.c.equals(mb3Var)) ? yy5Var : new yy5(jy5Var, f2, mb3Var);
    }

    public static final j16 Z(p86 p86Var, float f2, long j, i16 i16Var) {
        c96 c96Var = p86Var.t;
        long j2 = c96Var.u0;
        long j3 = c96Var.v0;
        boolean zF1 = c96Var.F1();
        u86 u86VarD = p86Var.d();
        if (!zF1) {
            return j16.c;
        }
        if (u86VarD == null) {
            return j16.d;
        }
        return (i16Var != null && Float.compare(i16Var.a, f2) == 0 && ysf.a(i16Var.b, j2) && rma.c(i16Var.c, j3) && i16Var.d.equals(u86VarD) && ili.a(i16Var.e, j)) ? i16Var.f : new i16(f2, j2, j3, u86VarD, j).f;
    }

    public static ab5 a(p6b p6bVar, mb5 mb5Var, String str, wyc wycVar, int i) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            wycVar = null;
        }
        return new ab5(p6bVar, mb5Var, str, wycVar);
    }

    public static Set a0(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        setSingleton.getClass();
        return setSingleton;
    }

    public static s1g b(wp1 wp1Var, mb5 mb5Var) {
        return new s1g(wp1Var, mb5Var, null);
    }

    public static final String b0(String str) throws NoSuchAlgorithmException {
        str.getClass();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        Charset charset = g52.a;
        byte[] bytes = str.getBytes(charset);
        bytes.getClass();
        byte[] bArrEncode = Base64.encode(messageDigest.digest(bytes), 2);
        bArrEncode.getClass();
        return new String(bArrEncode, charset);
    }

    public static final long c(int i, int i2) {
        if (i < 0 || i2 < 0) {
            k17.a("start and end cannot be negative. [start: " + i + ", end: " + i2 + "]");
        }
        long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
        int i3 = h5h.c;
        return j;
    }

    public static final String c0(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        Charset charset = g52.a;
        byte[] bytes = str.getBytes(charset);
        bytes.getClass();
        byte[] bArrEncode = Base64.encode(messageDigest.digest(bytes), 2);
        bArrEncode.getClass();
        return new String(bArrEncode, charset);
    }

    public static final sr9 d(sr9 sr9Var, float f2, long j, fje fjeVar) {
        return e(sr9Var, f2, new h1g(j), fjeVar);
    }

    public static final String d0(int i, uu5 uu5Var) {
        return ((Resources) uu5Var.k(st.c)).getString(i);
    }

    public static final sr9 e(sr9 sr9Var, float f2, xo1 xo1Var, fje fjeVar) {
        return sr9Var.K(new kl1(f2, xo1Var, fjeVar));
    }

    public static final String e0(int i, Object[] objArr, uu5 uu5Var) {
        return ((Resources) uu5Var.k(st.c)).getString(i, Arrays.copyOf(objArr, objArr.length));
    }

    public static ybe f(ybe ybeVar) {
        ybeVar.getClass();
        zi8 zi8Var = ybeVar.q;
        zi8Var.b();
        return zi8Var.A > 0 ? ybeVar : ybe.t;
    }

    public static final String f0(long j, CharSequence charSequence) {
        return charSequence.subSequence(h5h.g(j), h5h.f(j)).toString();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    public static final m16 g(l16 l16Var, l16 l16Var2, boolean z, k16 k16Var) {
        boolean z2;
        boolean z3;
        boolean z4;
        Object obj = l16Var2.e;
        Object obj2 = l16Var2.d;
        k16Var.getClass();
        Object obj3 = l16Var2.a;
        boolean zI = e77.i(l16Var != null ? l16Var.a : null, obj3);
        boolean z5 = obj3 != null && (z || !zI);
        if (z || !zI) {
            z2 = true;
        } else {
            if (e77.h(l16Var != null ? Float.valueOf(l16Var.b) : null, l16Var2.b)) {
                z2 = false;
            } else {
                z2 = true;
            }
        }
        boolean z6 = l16Var == null || z2 || !l16Var.c.equals(l16Var2.c) || !e77.i(l16Var.f, l16Var2.f);
        if (obj2 == null) {
            z3 = false;
        } else {
            if (!z) {
                if (e77.i(l16Var != null ? l16Var.d : null, obj2)) {
                    z3 = false;
                }
            }
            z3 = true;
        }
        if (obj == null) {
            z4 = false;
        } else {
            if (e77.i(l16Var != null ? l16Var.e : null, obj)) {
                z4 = false;
            } else {
                z4 = true;
            }
        }
        m16 m16Var = m16.f;
        m16 m16Var2 = (z5 || z2 || z6 || z3 || z4) ? new m16(z5, z2, z6, z3, z4) : m16Var;
        boolean z7 = m16Var2.a || !(obj3 == null || k16Var.a);
        boolean z8 = m16Var2.b || z7 || !k16Var.b;
        boolean z9 = m16Var2.c || z8 || !k16Var.c;
        boolean z10 = m16Var2.d || !(obj2 == null || k16Var.d);
        boolean z11 = m16Var2.e || !(obj == null || k16Var.e);
        return (z7 || z8 || z9 || z10 || z11) ? new m16(z7, z8, z9, z10, z11) : m16Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final vq4 g0(vq4 vq4Var, kv6 kv6Var, yra yraVar, pp6 pp6Var, la3 la3Var) {
        cr4 cr4Var;
        vq4 vq4Var2;
        int size;
        kv6 kv6Var2;
        int i;
        yra yraVar2;
        List list;
        Bitmap bitmap;
        if (la3Var instanceof cr4) {
            cr4Var = (cr4) la3Var;
            int i2 = cr4Var.D;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cr4Var.D = i2 - Integer.MIN_VALUE;
            } else {
                cr4Var = new cr4(la3Var);
            }
        } else {
            cr4Var = new cr4(la3Var);
        }
        Object obj = cr4Var.C;
        int i3 = cr4Var.D;
        if (i3 == 0) {
            d26.N(obj);
            List list2 = (List) leg.p0(kv6Var, mv6.a);
            if (list2.isEmpty()) {
                return vq4Var;
            }
            qt6 qt6Var = vq4Var.a;
            if (!(qt6Var instanceof ti1) && !((Boolean) leg.p0(kv6Var, mv6.d)).booleanValue()) {
                return vq4Var;
            }
            Bitmap bitmapU = dr4.u(qt6Var, yraVar, list2);
            pp6Var.getClass();
            vq4Var2 = vq4Var;
            size = list2.size();
            kv6Var2 = kv6Var;
            i = 0;
            yraVar2 = yraVar;
            list = list2;
            bitmap = bitmapU;
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            size = cr4Var.B;
            int i4 = cr4Var.A;
            list = cr4Var.z;
            pp6Var = cr4Var.y;
            yraVar2 = cr4Var.x;
            kv6Var2 = cr4Var.w;
            vq4Var2 = cr4Var.v;
            d26.N(obj);
            bitmap = (Bitmap) obj;
            yb3 yb3Var = cr4Var.t;
            yb3Var.getClass();
            ick.O(yb3Var);
            i = i4 + 1;
        }
        if (i >= size) {
            pp6Var.getClass();
            return new vq4(new ti1(bitmap), vq4Var2.b, vq4Var2.c, vq4Var2.d);
        }
        if (list.get(i) != null) {
            w46.o();
            return null;
        }
        wsf wsfVar = yraVar2.b;
        cr4Var.v = vq4Var2;
        cr4Var.w = kv6Var2;
        cr4Var.x = yraVar2;
        cr4Var.y = pp6Var;
        cr4Var.z = list;
        cr4Var.A = i;
        cr4Var.B = size;
        cr4Var.D = 1;
        throw null;
    }

    public static final void h(gck gckVar, String str) {
        vdk vdkVarB;
        WorkDatabase workDatabase = gckVar.c;
        workDatabase.getClass();
        gdk gdkVarW = workDatabase.w();
        f14 f14VarR = workDatabase.r();
        ArrayList arrayListR = bn1.R(str);
        arrayListR.addAll(yy1.c0(f14VarR, str));
        ArrayList arrayList = new ArrayList();
        int size = arrayListR.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListR.get(i);
            i++;
            dck dckVarD = gdkVarW.d((String) obj);
            if (dckVarD != null ? !dckVarD.a() : false) {
                arrayList.add(obj);
            }
        }
        gdk gdkVarW2 = gckVar.c.w();
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            String str2 = (String) obj2;
            gdkVarW2.getClass();
            str2.getClass();
            ((Number) bki.P(gdkVarW2.a, false, true, new arj(str2, (byte) 6))).intValue();
        }
        ssb ssbVar = gckVar.f;
        ssbVar.getClass();
        synchronized (ssbVar.k) {
            df8.e().a(ssb.l, "Processor cancelling " + str);
            ssbVar.i.add(str);
            vdkVarB = ssbVar.b(str);
        }
        ssb.d(str, vdkVarB, 1);
        Iterator it = gckVar.e.iterator();
        while (it.hasNext()) {
            ((mod) it.next()).d(str);
        }
        gckVar.b.getClass();
    }

    public static void h0(Context context, Executor executor, lvb lvbVar, boolean z) {
        boolean zL;
        boolean z2;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        boolean z3 = false;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long j = dataInputStream.readLong();
                            dataInputStream.close();
                            z2 = j == packageInfo.lastUpdateTime;
                            if (z2) {
                                lvbVar.a(2, null);
                            }
                        } catch (Throwable th) {
                            try {
                                dataInputStream.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    } catch (IOException unused) {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                if (z2) {
                    Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                    bzb.c(context, false);
                    return;
                }
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            p23 p23Var = new p23(assets, executor, lvbVar, name, new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof"));
            if (p23Var.b()) {
                p23 p23VarG = p23Var.g();
                p23VarG.j();
                zL = p23VarG.l();
                if (zL) {
                    S(packageInfo, filesDir);
                }
            } else {
                zL = false;
            }
            if (zL && z) {
                z3 = true;
            }
            bzb.c(context, z3);
        } catch (PackageManager.NameNotFoundException e2) {
            lvbVar.a(7, e2);
            bzb.c(context, false);
        }
    }

    public static String i(int i, int i2, int i3, String str, String str2) {
        int i4 = (i3 & 1) != 0 ? 0 : i;
        int length = (i3 & 2) != 0 ? str.length() : i2;
        boolean z = (i3 & 8) == 0;
        boolean z2 = (i3 & 16) == 0;
        boolean z3 = (i3 & 32) == 0;
        boolean z4 = (i3 & 64) == 0;
        str.getClass();
        int iCharCount = i4;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            int i5 = 32;
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z4) || xcg.L0(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z || (z2 && !O(iCharCount, length, str)))) || (iCodePointAt == 43 && z3)))) {
                dp1 dp1Var = new dp1();
                dp1Var.o0(i4, iCharCount, str);
                dp1 dp1Var2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == i5 && str2 == " !\"#$&'()+,/:;<=>?@[\\]^`{|}~") {
                            dp1Var.p0("+");
                        } else if (iCodePointAt2 == 43 && z3) {
                            dp1Var.p0(z ? "+" : "%2B");
                        } else if (iCodePointAt2 < i5 || iCodePointAt2 == 127 || ((iCodePointAt2 >= 128 && !z4) || xcg.L0(str2, (char) iCodePointAt2) || (iCodePointAt2 == 37 && (!z || (z2 && !O(iCharCount, length, str)))))) {
                            if (dp1Var2 == null) {
                                dp1Var2 = new dp1();
                            }
                            dp1Var2.q0(iCodePointAt2);
                            while (!dp1Var2.t()) {
                                byte b2 = dp1Var2.readByte();
                                dp1Var.j0(37);
                                char[] cArr = e;
                                dp1Var.j0(cArr[((b2 & 255) >> 4) & 15]);
                                dp1Var.j0(cArr[b2 & 15]);
                            }
                        } else {
                            dp1Var.q0(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i5 = 32;
                }
                return dp1Var.N();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i4, length);
    }

    public static tra i0(Context context) {
        tra traVar;
        tra fqbVar;
        tra fqbVar2;
        char c2;
        tra traVar2 = a;
        if (traVar2 != null) {
            return traVar2;
        }
        synchronized (ual.class) {
            traVar = a;
            if (traVar == null) {
                String str = Build.TYPE;
                String str2 = Build.TAGS;
                Boolean bool = val.a;
                if ((str.equals("eng") || str.equals("userdebug")) && (str2.contains("dev-keys") || str2.contains("test-keys"))) {
                    Context contextCreateDeviceProtectedStorageContext = context.isDeviceProtectedStorage() ? context : context.createDeviceProtectedStorageContext();
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        StrictMode.allowThreadDiskWrites();
                        char c3 = 0;
                        try {
                            File file = new File(contextCreateDeviceProtectedStorageContext.getDir("phenotype_hermetic", 0), "overrides.txt");
                            fqbVar = file.exists() ? new fqb(file) : r.q;
                        } catch (RuntimeException e2) {
                            Log.e("HermeticFileOverrides", "no data dir", e2);
                            fqbVar = r.q;
                        }
                        if (fqbVar.b()) {
                            File file2 = (File) fqbVar.a();
                            try {
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2)));
                                try {
                                    rrf rrfVar = new rrf(0);
                                    HashMap map = new HashMap();
                                    while (true) {
                                        String line = bufferedReader.readLine();
                                        if (line == null) {
                                            break;
                                        }
                                        String[] strArrSplit = line.split(" ", 3);
                                        if (strArrSplit.length != 3) {
                                            StringBuilder sb = new StringBuilder(line.length() + 9);
                                            sb.append("Invalid: ");
                                            sb.append(line);
                                            Log.e("HermeticFileOverrides", sb.toString());
                                        } else {
                                            String str3 = new String(strArrSplit[c3]);
                                            String strDecode = Uri.decode(new String(strArrSplit[1]));
                                            String strDecode2 = (String) map.get(strArrSplit[2]);
                                            if (strDecode2 == null) {
                                                String str4 = new String(strArrSplit[2]);
                                                strDecode2 = Uri.decode(str4);
                                                if (strDecode2.length() < 1024 || strDecode2 == str4) {
                                                    map.put(str4, strDecode2);
                                                }
                                            }
                                            rrf rrfVar2 = (rrf) rrfVar.get(str3);
                                            if (rrfVar2 == null) {
                                                c2 = 0;
                                                rrfVar2 = new rrf(0);
                                                rrfVar.put(str3, rrfVar2);
                                            } else {
                                                c2 = 0;
                                            }
                                            rrfVar2.put(strDecode, strDecode2);
                                            c3 = c2;
                                        }
                                    }
                                    String string = file2.toString();
                                    String packageName = contextCreateDeviceProtectedStorageContext.getPackageName();
                                    StringBuilder sb2 = new StringBuilder(string.length() + 28 + String.valueOf(packageName).length());
                                    sb2.append("Parsed ");
                                    sb2.append(string);
                                    sb2.append(" for Android package ");
                                    sb2.append(packageName);
                                    Log.w("HermeticFileOverrides", sb2.toString());
                                    tal talVar = new tal(rrfVar);
                                    bufferedReader.close();
                                    fqbVar2 = new fqb(talVar);
                                } catch (Throwable th) {
                                    try {
                                        bufferedReader.close();
                                        throw th;
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                        throw th;
                                    }
                                }
                            } catch (IOException e3) {
                                throw new RuntimeException(e3);
                            }
                        } else {
                            fqbVar2 = r.q;
                        }
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        traVar = fqbVar2;
                    } catch (Throwable th3) {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        throw th3;
                    }
                } else {
                    traVar = r.q;
                }
                a = traVar;
            }
        }
        return traVar;
    }

    public static void j(String str, boolean z) {
        if (z) {
            return;
        }
        ds.i(str);
    }

    public static void j0(boolean z, String str, Object... objArr) {
        if (!z) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    public static void k(boolean z) {
        if (z) {
            return;
        }
        vbd.q();
    }

    public static void l(Handler handler) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != handler.getLooper()) {
            String name = looperMyLooper != null ? looperMyLooper.getThread().getName() : "null current looper";
            String name2 = handler.getLooper().getThread().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + String.valueOf(name2).length() + 35 + 1);
            tb2.A(sb, "Must be called on ", name2, " thread, but got ", name);
            sb.append(".");
            throw new IllegalStateException(sb.toString());
        }
    }

    public static void m(String str) {
        if (TextUtils.isEmpty(str)) {
            ds.i("Given String is empty or null");
        }
    }

    public static void n(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            ds.i(str2);
        }
    }

    public static void o(String str) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return;
        }
        ds.r(str);
    }

    public static void p(Object obj) {
        if (obj != null) {
            return;
        }
        vbd.s("null reference");
    }

    public static void q(String str, Object obj) {
        if (obj != null) {
            return;
        }
        vbd.s(str);
    }

    public static void r(String str, boolean z) {
        if (z) {
            return;
        }
        ds.r(str);
    }

    public static final long s(int i, long j) {
        int i2 = h5h.c;
        int i3 = (int) (j >> 32);
        int i4 = i3 < 0 ? 0 : i3;
        if (i4 > i) {
            i4 = i;
        }
        int i5 = (int) (4294967295L & j);
        int i6 = i5 >= 0 ? i5 : 0;
        if (i6 <= i) {
            i = i6;
        }
        return (i4 == i3 && i == i5) ? j : c(i4, i);
    }

    public static final Object t(rg5 rg5Var, ja3 ja3Var) {
        Object objA = rg5Var.a(xca.q, ja3Var);
        return objA == jc3.q ? objA : woi.a;
    }

    public static final Object u(rg5 rg5Var, ut5 ut5Var, ja3 ja3Var) {
        int i = di5.a;
        Object objT = t(qgl.l(di5.b(rg5Var, new ci5((Object) ut5Var, (ja3) null, (byte) 0)), 0), ja3Var);
        return objT == jc3.q ? objT : woi.a;
    }

    public static final int v(jjd jjdVar, String str) {
        jjdVar.getClass();
        int columnCount = jjdVar.getColumnCount();
        int i = 0;
        while (true) {
            if (i >= columnCount) {
                i = -1;
                break;
            }
            if (str.equals(jjdVar.getColumnName(i))) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            return i;
        }
        String strP = lra.p("`", str, "`");
        int columnCount2 = jjdVar.getColumnCount();
        int i2 = 0;
        while (true) {
            if (i2 >= columnCount2) {
                i2 = -1;
                break;
            }
            if (strP.equals(jjdVar.getColumnName(i2))) {
                break;
            }
            i2++;
        }
        if (i2 >= 0) {
            return i2;
        }
        if (Build.VERSION.SDK_INT <= 25 && str.length() != 0) {
            int columnCount3 = jjdVar.getColumnCount();
            String strConcat = ".".concat(str);
            String strP2 = lra.p(".", str, "`");
            for (int i3 = 0; i3 < columnCount3; i3++) {
                String columnName = jjdVar.getColumnName(i3);
                if (columnName.length() >= str.length() + 2 && (edg.w0(columnName, strConcat, false) || (columnName.charAt(0) == '`' && edg.w0(columnName, strP2, false)))) {
                    return i3;
                }
            }
        }
        return -1;
    }

    public static dw2 w(String str, String str2) {
        sq0 sq0Var = new sq0(str, str2);
        cw2 cw2VarB = dw2.b(sq0.class);
        cw2VarB.e = true;
        cw2VarB.f = new bw2(sq0Var, (byte) 0);
        return cw2VarB.b();
    }

    public static iji x(String str) {
        Integer numH0;
        Long lJ0;
        str.getClass();
        List listL1 = xcg.l1(str, new char[]{'|'}, 2);
        if (listL1.size() != 3 || (numH0 = edg.H0((String) listL1.get(0))) == null || (lJ0 = edg.J0((String) listL1.get(1))) == null) {
            return null;
        }
        return new iji(listL1.get(2), numH0, lJ0);
    }

    public static final Object y(sg5 sg5Var, rg5 rg5Var, ja3 ja3Var) {
        s06.L(sg5Var);
        Object objA = rg5Var.a(sg5Var, ja3Var);
        return objA == jc3.q ? objA : woi.a;
    }

    public static long z(int i, int i2, int i3, int i4) {
        int i5 = 262142;
        int iMin = Math.min(i3, 262142);
        int iMin2 = i4 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i4, 262142);
        int i6 = iMin2 == Integer.MAX_VALUE ? iMin : iMin2;
        if (i6 >= 8191) {
            if (i6 < 32767) {
                i5 = 65534;
            } else if (i6 < 65535) {
                i5 = 32766;
            } else {
                if (i6 >= 262143) {
                    h63.l(i6);
                    qp3.j();
                    return 0L;
                }
                i5 = 8190;
            }
        }
        return h63.a(Math.min(i5, i), i2 != Integer.MAX_VALUE ? Math.min(i5, i2) : Integer.MAX_VALUE, iMin, iMin2);
    }

    public abstract void P(Object obj, hg hgVar);
}
