package defpackage;

import android.R;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class i53 {
    public static final int[] a = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};
    public static final int[] b = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};
    public static final int[] c = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};
    public static final int[] d = {R.attr.name, R.attr.pathData};
    public static final fgc e = new fgc(new np2(13));
    public static final pq6 f = new pq6(new hl7(14), new n3(9), 29);
    public static final Object g = new Object();
    public static boolean h;
    public static int i;
    public static String[] j;

    public static p4g A(hc3 hc3Var, yb3 yb3Var, lc3 lc3Var, ut5 ut5Var, int i2) {
        if ((i2 & 1) != 0) {
            yb3Var = ip4.q;
        }
        if ((i2 & 2) != 0) {
            lc3Var = lc3.q;
        }
        return z(hc3Var, yb3Var, lc3Var, ut5Var);
    }

    public static final sr9 B(sr9 sr9Var, im7 im7Var) {
        return sr9Var.K(new fd4(im7Var));
    }

    public static String C(String str, Object... objArr) {
        int iIndexOf;
        String string;
        int i2 = 0;
        for (int i3 = 0; i3 < objArr.length; i3++) {
            Object obj = objArr[i3];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e2) {
                    String str2 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for ".concat(str2), (Throwable) e2);
                    StringBuilder sbU = lra.u("<", str2, " threw ");
                    sbU.append(e2.getClass().getName());
                    sbU.append(">");
                    string = sbU.toString();
                }
            }
            objArr[i3] = string;
        }
        StringBuilder sb = new StringBuilder(str.length() + (objArr.length << 4));
        int i4 = 0;
        while (i2 < objArr.length && (iIndexOf = str.indexOf("%s", i4)) != -1) {
            sb.append((CharSequence) str, i4, iIndexOf);
            sb.append(objArr[i2]);
            i4 = iIndexOf + 2;
            i2++;
        }
        sb.append((CharSequence) str, i4, str.length());
        if (i2 < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i2]);
            for (int i5 = i2 + 1; i5 < objArr.length; i5++) {
                sb.append(", ");
                sb.append(objArr[i5]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static yb3 D(wb3 wb3Var, xb3 xb3Var) {
        xb3Var.getClass();
        return e77.i(wb3Var.getKey(), xb3Var) ? ip4.q : wb3Var;
    }

    public static List E(cvf cvfVar, int i2, cvf cvfVar2, boolean z, boolean z2, boolean z3) {
        List list;
        boolean z4;
        int iU = cvfVar.u(i2);
        int i3 = i2 + iU;
        int iG = cvfVar.g(i2);
        int iG2 = cvfVar.g(i3);
        int i4 = iG2 - iG;
        boolean z5 = i2 >= 0 && (cvfVar.b[(cvfVar.r(i2) * 5) + 1] & 201326592) != 0;
        cvfVar2.w(iU);
        cvfVar2.x(i4, cvfVar2.t);
        if (cvfVar.g < i3) {
            cvfVar.B(i3);
        }
        if (cvfVar.k < iG2) {
            cvfVar.C(iG2, i3);
        }
        int[] iArr = cvfVar2.b;
        int i5 = cvfVar2.t;
        int i6 = i5 * 5;
        ze0.y0(i6, i2 * 5, i3 * 5, cvfVar.b, iArr);
        Object[] objArr = cvfVar2.c;
        int i7 = cvfVar2.i;
        System.arraycopy(cvfVar.c, iG, objArr, i7, i4);
        int i8 = cvfVar2.v;
        iArr[i6 + 2] = i8;
        int i9 = i5 - i2;
        int i10 = i5 + iU;
        int iH = i7 - cvfVar2.h(iArr, i5);
        int i11 = cvfVar2.m;
        int i12 = cvfVar2.l;
        int length = objArr.length;
        boolean z6 = z5;
        int i13 = i11;
        int i14 = i5;
        while (i14 < i10) {
            if (i14 != i5) {
                int i15 = (i14 * 5) + 2;
                iArr[i15] = iArr[i15] + i9;
            }
            int[] iArr2 = iArr;
            int i16 = i5;
            iArr2[(i14 * 5) + 4] = cvf.j(cvfVar2.h(iArr, i14) + iH, i13 < i14 ? 0 : cvfVar2.k, i12, length);
            if (i14 == i13) {
                i13++;
            }
            i14++;
            i5 = i16;
            iArr = iArr2;
        }
        int[] iArr3 = iArr;
        cvfVar2.m = i13;
        int iB = bvf.b(cvfVar.d, i2, cvfVar.p());
        int iB2 = bvf.b(cvfVar.d, i3, cvfVar.p());
        if (iB < iB2) {
            ArrayList arrayList = cvfVar.d;
            ArrayList arrayList2 = new ArrayList(iB2 - iB);
            for (int i17 = iB; i17 < iB2; i17++) {
                nu5 nu5Var = (nu5) arrayList.get(i17);
                nu5Var.a += i9;
                arrayList2.add(nu5Var);
            }
            cvfVar2.d.addAll(bvf.b(cvfVar2.d, cvfVar2.t, cvfVar2.p()), arrayList2);
            arrayList.subList(iB, iB2).clear();
            list = arrayList2;
        } else {
            list = mp4.q;
        }
        if (!list.isEmpty()) {
            HashMap map = cvfVar.e;
            HashMap map2 = cvfVar2.e;
            if (map != null && map2 != null) {
                int size = list.size();
                for (int i18 = 0; i18 < size; i18++) {
                }
            }
        }
        int i19 = cvfVar2.v;
        cvfVar2.Q(i8);
        int iG3 = cvfVar.G(cvfVar.b, i2);
        if (!z3) {
            z4 = false;
        } else if (z) {
            boolean z7 = iG3 >= 0;
            if (z7) {
                cvfVar.R();
                cvfVar.a(iG3 - cvfVar.t);
                cvfVar.R();
            }
            cvfVar.a(i2 - cvfVar.t);
            boolean zJ = cvfVar.J();
            if (z7) {
                cvfVar.O();
                cvfVar.k();
                cvfVar.O();
                cvfVar.k();
            }
            z4 = zJ;
        } else {
            boolean zK = cvfVar.K(i2, iU);
            cvfVar.L(iG, i4, i2 - 1);
            z4 = zK;
        }
        if (z4) {
            g13.a("Unexpectedly removed anchors");
        }
        int i20 = cvfVar2.o;
        int i21 = iArr3[i6 + 1];
        cvfVar2.o = i20 + ((1073741824 & i21) != 0 ? 1 : i21 & 67108863);
        if (z2) {
            cvfVar2.t = i10;
            cvfVar2.i = i7 + i4;
        }
        if (z6) {
            cvfVar2.W(i8);
        }
        return list;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0063  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a4  */
    public static List F(j33 j33Var, String str, String str2) {
        i4d i4dVar;
        String strD;
        q4d q4dVar;
        wa7 wa7Var = (j33Var == null || (q4dVar = (q4d) j33Var.get(str)) == null) ? null : (wa7) q4dVar.c.get("sources");
        ja7 ja7Var = wa7Var instanceof ja7 ? (ja7) wa7Var : null;
        if (ja7Var == null) {
            return mp4.q;
        }
        ArrayList arrayList = new ArrayList();
        for (wa7 wa7Var2 : ja7Var.q) {
            pb7 pb7Var = wa7Var2 instanceof pb7 ? (pb7) wa7Var2 : null;
            if (pb7Var != null) {
                List list = wx3.i;
                Object obj = pb7Var.get(str2);
                zb7 zb7Var = obj instanceof zb7 ? (zb7) obj : null;
                if (zb7Var == null) {
                    strD = null;
                } else {
                    if (!zb7Var.f()) {
                        zb7Var = null;
                    }
                    if (zb7Var != null) {
                        strD = zb7Var.d();
                    } else {
                        strD = null;
                    }
                }
                if (strD != null) {
                    Object obj2 = pb7Var.get("priority");
                    zb7 zb7Var2 = obj2 instanceof zb7 ? (zb7) obj2 : null;
                    Integer numF = zb7Var2 != null ? xa7.f(zb7Var2) : null;
                    if (numF != null) {
                        int iIntValue = numF.intValue();
                        Object obj3 = pb7Var.get("weight");
                        zb7 zb7Var3 = obj3 instanceof zb7 ? (zb7) obj3 : null;
                        Integer numF2 = zb7Var3 != null ? xa7.f(zb7Var3) : null;
                        if (numF2 != null) {
                            i4dVar = new i4d(iIntValue, numF2.intValue(), strD);
                        } else {
                            i4dVar = null;
                        }
                    } else {
                        i4dVar = null;
                    }
                } else {
                    i4dVar = null;
                }
            } else {
                i4dVar = null;
            }
            if (i4dVar != null) {
                arrayList.add(i4dVar);
            }
        }
        return arrayList;
    }

    public static yb3 G(wb3 wb3Var, yb3 yb3Var) {
        yb3Var.getClass();
        return yb3Var == ip4.q ? wb3Var : (yb3) yb3Var.B(new uz2((byte) 29), wb3Var);
    }

    public static final long H(dh7 dh7Var) {
        dh7 dh7VarP = dh7Var.P();
        if (dh7VarP != null) {
            return dh7VarP.S(dh7Var, 0L);
        }
        return 0L;
    }

    public static ppb I(String str, vgl vglVar, gt5 gt5Var, int i2) {
        if ((i2 & 2) != 0) {
            vglVar = null;
        }
        if ((i2 & 4) != 0) {
            gt5Var = new x5a((byte) 23);
        }
        ay3 ay3Var = xc4.a;
        gx3 gx3Var = gx3.u;
        ufg ufgVarQ = jn4.q();
        gx3Var.getClass();
        return new ppb(str, vglVar, gt5Var, bv3.a(G(gx3Var, ufgVarQ)));
    }

    public static final xqe J(int i2, int i3, gt5 gt5Var, uu5 uu5Var) {
        boolean z = (i3 & 1) == 0;
        if ((i3 & 2) != 0) {
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new mn6((byte) 26);
                uu5Var.t0(objT);
            }
            gt5Var = (gt5) objT;
        }
        yqe yqeVar = yqe.t;
        yqe yqeVar2 = yqe.q;
        return uqe.b(z ? ze0.f1(new yqe[]{yqeVar2, yqeVar}) : ze0.f1(new yqe[]{yqeVar2, yqe.u, yqeVar}), gt5Var, uu5Var, 196992, 24);
    }

    public static final n6a K(lod lodVar, uu5 uu5Var) {
        iod iodVar = new iod(lodVar.c);
        ArrayList arrayList = lodVar.d;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList2.add(new iod((fsf) arrayList.get(i2)));
        }
        Object objT = uu5Var.T();
        Object obj = a13.a;
        if (objT == obj) {
            objT = new n6a(iodVar, arrayList2);
            uu5Var.t0(objT);
        }
        n6a n6aVar = (n6a) objT;
        boolean zI = uu5Var.i(iodVar) | uu5Var.i(arrayList2) | uu5Var.i(mp4.q);
        Object objT2 = uu5Var.T();
        if (zI || objT2 == obj) {
            objT2 = new ma0((Object) n6aVar, (Object) iodVar, (Object) arrayList2, (byte) 9);
            uu5Var.t0(objT2);
        }
        jn4.p((et5) objT2, uu5Var);
        return n6aVar;
    }

    public static final ekd L(uu5 uu5Var) {
        Object[] objArr = new Object[0];
        Object objT = uu5Var.T();
        if (objT == a13.a) {
            objT = new vid((byte) 23);
            uu5Var.t0(objT);
        }
        ekd ekdVar = (ekd) bf3.Y(objArr, ekd.w, (et5) objT, uu5Var, 384);
        ekdVar.u = (hkd) uu5Var.k(jkd.a);
        return ekdVar;
    }

    public static final axi M(jw6 jw6Var, uu5 uu5Var) {
        w04 w04Var = (w04) uu5Var.k(x13.e);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(jw6Var.j)) << 32) | (((long) Float.floatToRawIntBits(w04Var.b())) & 4294967295L);
        uu5Var.i0(-1202926088);
        p56 p56Var = (p56) uu5Var.k(x13.u);
        uu5Var.r(false);
        boolean zF = uu5Var.f(jFloatToRawIntBits);
        Object objT = uu5Var.T();
        Object obj = a13.a;
        if (zF || objT == obj) {
            objT = p56Var != null ? new bxi(jw6Var, w04Var, p56Var) : null;
            uu5Var.t0(objT);
        }
        bxi bxiVar = (bxi) objT;
        boolean zF2 = uu5Var.f(jFloatToRawIntBits);
        Object objT2 = uu5Var.T();
        if (zF2 || objT2 == obj) {
            a66 a66Var = new a66();
            p(a66Var, jw6Var.f);
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(w04Var.y0(jw6Var.b))) << 32) | (((long) Float.floatToRawIntBits(w04Var.y0(jw6Var.c))) & 4294967295L);
            float fIntBitsToFloat = jw6Var.d;
            float fIntBitsToFloat2 = jw6Var.e;
            if (Float.isNaN(fIntBitsToFloat)) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32));
            }
            if (Float.isNaN(fIntBitsToFloat2)) {
                fIntBitsToFloat2 = Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L));
            }
            long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
            axi axiVar = new axi(a66Var, bxiVar);
            String str = jw6Var.a;
            long j2 = jw6Var.g;
            yi1 yi1Var = j2 != 16 ? new yi1(jw6Var.h, j2) : null;
            boolean z = jw6Var.i;
            axiVar.x.setValue(new ysf(jFloatToRawIntBits2));
            axiVar.y.setValue(Boolean.valueOf(z));
            vwi vwiVar = axiVar.z;
            vwiVar.k.setValue(yi1Var);
            vwiVar.m.setValue(new ysf(jFloatToRawIntBits3));
            vwiVar.d = str;
            uu5Var.t0(axiVar);
            objT2 = axiVar;
        }
        return (axi) objT2;
    }

    public static List N(j33 j33Var, j4d j4dVar) {
        j4dVar.getClass();
        int i2 = ux3.a[j4dVar.ordinal()];
        if (i2 == 1) {
            List listF = F(j33Var, "api", "url");
            return listF.isEmpty() ? wx3.i : listF;
        }
        if (i2 == 2) {
            return F(j33Var, "blob", "url_format");
        }
        qp3.c();
        return null;
    }

    public static final uh5 O(rg5 rg5Var, int i2) {
        if (i2 > 0) {
            return new uh5(rg5Var, i2);
        }
        ds.g(tb2.k(i2, "Requested element count ", " should be positive"));
        return null;
    }

    public static final List P(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? Collections.unmodifiableList(new ArrayList(list)) : Collections.singletonList(ql2.K0(list));
        }
        return mp4.q;
    }

    public static final Map Q(Map map) {
        int size = map.size();
        if (size == 0) {
            return np4.q;
        }
        if (size != 1) {
            return Collections.unmodifiableMap(new LinkedHashMap(map));
        }
        Map.Entry entry = (Map.Entry) ql2.J0(map.entrySet());
        return Collections.singletonMap(entry.getKey(), entry.getValue());
    }

    public static String R(int i2) {
        if (i2 == 0) {
            return "Clamp";
        }
        if (i2 == 1) {
            return "Repeated";
        }
        if (i2 == 2) {
            return "Mirror";
        }
        return i2 == 3 ? "Decal" : "Unknown";
    }

    public static String S(long j2) {
        return lra.o("InlineDensity(density=", Float.intBitsToFloat((int) (j2 >> 32)), ", fontScale=", Float.intBitsToFloat((int) (j2 & 4294967295L)), ")");
    }

    public static final Object T(yb3 yb3Var, ut5 ut5Var, ja3 ja3Var) {
        Unsafe unsafe;
        long j2;
        yb3 yb3VarS = ja3Var.s();
        yb3 yb3VarO = !((Boolean) yb3Var.B(new e00((byte) 23), Boolean.FALSE)).booleanValue() ? yb3VarS.O(yb3Var) : bf3.z(yb3VarS, yb3Var, false);
        ick.O(yb3VarO);
        if (yb3VarO == yb3VarS) {
            bpd bpdVar = new bpd(ja3Var, yb3VarO);
            return jn4.f0(bpdVar, true, bpdVar, ut5Var);
        }
        xe8 xe8Var = xe8.L;
        if (e77.i(yb3VarO.R(xe8Var), yb3VarS.R(xe8Var))) {
            ioi ioiVar = new ioi(ja3Var, yb3VarO);
            yb3 yb3Var2 = ioiVar.v;
            Object objC = w7h.c(yb3Var2, null);
            try {
                return jn4.f0(ioiVar, true, ioiVar, ut5Var);
            } finally {
                w7h.a(yb3Var2, objC);
            }
        }
        pc4 pc4Var = new pc4(ja3Var, yb3VarO);
        try {
            oc4.a(ayc.J(ayc.t(pc4Var, pc4Var, ut5Var)), woi.a);
            do {
                unsafe = gf0.a;
                j2 = pc4.x;
                int intVolatile = unsafe.getIntVolatile(pc4Var, j2);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        ds.r("Already suspended");
                        return null;
                    }
                    Object objA = ea7.a(pc4Var.a0());
                    if (objA instanceof vv2) {
                        throw ((vv2) objA).a;
                    }
                    return objA;
                }
            } while (!unsafe.compareAndSwapInt(pc4Var, j2, 0, 1));
            return jc3.q;
        } catch (Throwable th) {
            qt.r(pc4Var, th);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0126  */
    /* JADX WARN: Code duplicated, block: B:103:0x0129  */
    /* JADX WARN: Code duplicated, block: B:110:0x0145  */
    /* JADX WARN: Code duplicated, block: B:113:0x014f  */
    /* JADX WARN: Code duplicated, block: B:130:0x019d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x019f  */
    /* JADX WARN: Code duplicated, block: B:134:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:137:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:140:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:141:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:144:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:147:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:150:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:152:0x020d  */
    /* JADX WARN: Code duplicated, block: B:155:0x0225  */
    /* JADX WARN: Code duplicated, block: B:161:0x0243  */
    /* JADX WARN: Code duplicated, block: B:163:0x0249 A[PHI: r41
      0x0249: PHI (r41v3 float) = (r41v0 float), (r41v4 float) binds: [B:162:0x0247, B:160:0x0240] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:164:0x024c  */
    /* JADX WARN: Code duplicated, block: B:167:0x025a  */
    /* JADX WARN: Code duplicated, block: B:168:0x025d  */
    /* JADX WARN: Code duplicated, block: B:171:0x0267 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:173:0x026e  */
    /* JADX WARN: Code duplicated, block: B:176:0x0283  */
    /* JADX WARN: Code duplicated, block: B:179:0x028c  */
    /* JADX WARN: Code duplicated, block: B:181:0x0292 A[PHI: r19
      0x0292: PHI (r19v10 int) = (r19v8 int), (r19v12 int) binds: [B:180:0x0290, B:178:0x0289] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:182:0x0295  */
    /* JADX WARN: Code duplicated, block: B:185:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:186:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:189:0x02ac A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:190:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:193:0x030f  */
    /* JADX WARN: Code duplicated, block: B:195:0x031b  */
    /* JADX WARN: Code duplicated, block: B:197:0x0321  */
    /* JADX WARN: Code duplicated, block: B:202:0x032d  */
    /* JADX WARN: Code duplicated, block: B:204:0x0331  */
    /* JADX WARN: Code duplicated, block: B:206:0x0346  */
    /* JADX WARN: Code duplicated, block: B:208:0x0362  */
    /* JADX WARN: Code duplicated, block: B:211:0x037a  */
    /* JADX WARN: Code duplicated, block: B:213:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:33:0x005a  */
    /* JADX WARN: Code duplicated, block: B:35:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:49:0x0087  */
    /* JADX WARN: Code duplicated, block: B:51:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:78:0x00df  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:90:0x0100  */
    /* JADX WARN: Code duplicated, block: B:91:0x0105  */
    /* JADX WARN: Code duplicated, block: B:93:0x010b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0113  */
    /* JADX WARN: Code duplicated, block: B:96:0x0116  */
    public static final void a(final et5 et5Var, sr9 sr9Var, xqe xqeVar, float f2, boolean z, fje fjeVar, long j2, long j3, long j4, cz2 cz2Var, ut5 ut5Var, fq9 fq9Var, final cz2 cz2Var2, uu5 uu5Var, final int i2, final int i3, final int i4) {
        int i5;
        sr9 sr9Var2;
        int i6;
        final fje fjeVarB;
        long jE;
        int i7;
        int i8;
        int i9;
        cz2 cz2Var3;
        int i10;
        int i11;
        ut5 dp7Var;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z2;
        boolean z3;
        final float f3;
        final boolean z4;
        final long j5;
        final sr9 sr9Var3;
        final fje fjeVar2;
        final cz2 cz2Var4;
        final ut5 ut5Var2;
        final long j6;
        final long j7;
        final fq9 fq9Var2;
        f0d f0dVarW;
        int i17;
        long jB;
        long jC;
        int i18;
        float f4;
        long j8;
        fq9 fq9Var3;
        boolean z5;
        boolean z6;
        final cz2 cz2Var5;
        final long j9;
        final ut5 ut5Var3;
        final long j10;
        Object objT;
        jy1 jy1Var;
        hc3 hc3Var;
        int i19;
        float f5;
        boolean z7;
        int i20;
        boolean z8;
        boolean z9;
        Object objT2;
        int i21;
        boolean z10;
        boolean z11;
        boolean z12;
        Object objT3;
        int i22;
        Object objT4;
        int i23;
        int i24;
        int i25;
        int i26;
        final xqe xqeVar2 = xqeVar;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1904798512);
        if ((i2 & 6) == 0) {
            i5 = (uu5Var2.i(et5Var) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        int i27 = i4 & 2;
        if (i27 == 0) {
            if ((i2 & 48) == 0) {
                sr9Var2 = sr9Var;
                i5 |= uu5Var2.g(sr9Var2) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                if (uu5Var2.g(xqeVar2)) {
                    i26 = 256;
                } else {
                    i26 = 128;
                }
                i5 |= i26;
            }
            if ((i2 & 3072) == 0) {
                i5 |= 1024;
            }
            i6 = i5 | 24576;
            if ((196608 & i2) == 0) {
                if ((i4 & 32) == 0) {
                    fjeVarB = fjeVar;
                    int i28 = uu5Var2.g(fjeVarB) ? 131072 : 65536;
                    i6 |= i28;
                } else {
                    fjeVarB = fjeVar;
                }
                i6 |= i28;
            } else {
                fjeVarB = fjeVar;
            }
            if ((i2 & 1572864) == 0) {
                jE = j2;
                if ((i4 & 64) == 0 || !uu5Var2.f(jE)) {
                    i25 = 524288;
                } else {
                    i25 = 1048576;
                }
                i6 |= i25;
            } else {
                jE = j2;
            }
            if ((i2 & 12582912) != 0) {
                if ((i4 & 128) == 0 || !uu5Var2.f(j3)) {
                    i24 = 4194304;
                } else {
                    i24 = 8388608;
                }
                i6 |= i24;
            }
            i7 = i6 | 100663296;
            if ((i2 & 805306368) == 0) {
                i7 = i6 | 369098752;
            }
            i8 = i7;
            i9 = i4 & 1024;
            if (i9 != 0) {
                i10 = i3 | 6;
                cz2Var3 = cz2Var;
            } else {
                cz2Var3 = cz2Var;
                if ((i3 & 6) == 0) {
                    if (uu5Var2.i(cz2Var3)) {
                        i11 = 4;
                    } else {
                        i11 = 2;
                    }
                    i10 = i3 | i11;
                } else {
                    i10 = i3;
                }
            }
            if ((i3 & 48) == 0) {
                if ((i4 & 2048) == 0) {
                    dp7Var = ut5Var;
                    int i29 = uu5Var2.i(dp7Var) ? 32 : 16;
                    i10 |= i29;
                } else {
                    dp7Var = ut5Var;
                }
                i10 |= i29;
            } else {
                dp7Var = ut5Var;
            }
            i12 = i10;
            i13 = i4 & 4096;
            if (i13 != 0) {
                i14 = i12 | 384;
            } else {
                i14 = i12;
                if ((i3 & 384) == 0) {
                    if (uu5Var2.g(fq9Var)) {
                        i15 = 256;
                    } else {
                        i15 = 128;
                    }
                    i14 |= i15;
                }
            }
            if ((i3 & 3072) == 0) {
                if (uu5Var2.i(cz2Var2)) {
                    i23 = 2048;
                } else {
                    i23 = 1024;
                }
                i14 |= i23;
            }
            i16 = i14;
            z2 = true;
            if ((i8 & 306783379) == 306783378 || (i16 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var2.Y(i8 & 1, z3)) {
                uu5Var2.d0();
                if ((i2 & 1) != 0 || uu5Var2.D()) {
                    if (i27 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    i17 = i8 & (-7169);
                    if ((i4 & 32) != 0) {
                        fjeVarB = kje.b(3, uu5Var2);
                        i17 = i8 & (-465921);
                    }
                    if ((i4 & 64) != 0) {
                        jE = dn2.e(39, uu5Var2);
                        i17 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        jB = dn2.b(jE, uu5Var2);
                        i17 &= -29360129;
                    } else {
                        jB = j3;
                    }
                    jC = wl2.c(0.32f, dn2.e(29, uu5Var2));
                    i18 = i17 & (-1879048193);
                    if (i9 != 0) {
                        cz2Var3 = wpa.z;
                    }
                    if ((i4 & 2048) != 0) {
                        i16 &= -113;
                        dp7Var = new dp7((byte) 15);
                    }
                    f4 = 640.0f;
                    if (i13 != 0) {
                        j8 = jC;
                        fq9Var3 = new fq9();
                    } else {
                        j8 = jC;
                        fq9Var3 = fq9Var;
                    }
                    z5 = true;
                    z6 = false;
                    long j11 = jE;
                    cz2Var5 = cz2Var3;
                    j9 = j11;
                    ut5Var3 = dp7Var;
                    j10 = jB;
                } else {
                    uu5Var2.b0();
                    int i30 = i8 & (-7169);
                    if ((i4 & 32) != 0) {
                        i30 = i8 & (-465921);
                    }
                    if ((i4 & 64) != 0) {
                        i30 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        i30 &= -29360129;
                    }
                    int i31 = i30 & (-1879048193);
                    if ((i4 & 2048) != 0) {
                        i16 &= -113;
                    }
                    f4 = f2;
                    z5 = z;
                    fq9Var3 = fq9Var;
                    i16 = i16;
                    i18 = i31;
                    sr9Var2 = sr9Var2;
                    fjeVarB = fjeVarB;
                    z6 = false;
                    j8 = j4;
                    long j12 = jE;
                    cz2Var5 = cz2Var3;
                    j9 = j12;
                    ut5Var3 = dp7Var;
                    j10 = j3;
                }
                uu5Var2.s();
                final long j13 = j8;
                objT = uu5Var2.T();
                jy1Var = a13.a;
                if (objT == jy1Var) {
                    objT = jn4.B(uu5Var2);
                    uu5Var2.t0(objT);
                }
                hc3Var = (hc3) objT;
                final sr9 sr9Var4 = sr9Var2;
                i19 = (i18 & 896) ^ 384;
                int i32 = i16;
                if (i19 > 256 || !uu5Var2.g(xqeVar2)) {
                    f5 = f4;
                    if ((i18 & 384) != 256) {
                        z7 = z6;
                    }
                    boolean zI = z7 | uu5Var2.i(hc3Var);
                    i20 = i18 & 14;
                    if (i20 == 4) {
                        z8 = true;
                    } else {
                        z8 = z6;
                    }
                    z9 = zI | z8;
                    objT2 = uu5Var2.T();
                    if (z9 || objT2 == jy1Var) {
                        objT2 = new hm1(xqeVar2, hc3Var, et5Var, (byte) 4);
                        uu5Var2.t0(objT2);
                    }
                    final et5 et5Var2 = (et5) objT2;
                    if (i19 > 256 || !uu5Var2.g(xqeVar2)) {
                        i21 = i19;
                        if ((i18 & 384) != 256) {
                            z10 = z6;
                        }
                        boolean zI2 = z10 | uu5Var2.i(hc3Var);
                        if (i20 == 4) {
                            z11 = true;
                        } else {
                            z11 = z6;
                        }
                        z12 = zI2 | z11;
                        objT3 = uu5Var2.T();
                        if (z12 || objT3 == jy1Var) {
                            objT3 = new hm1(xqeVar2, hc3Var, et5Var, (byte) 5);
                            uu5Var2.t0(objT3);
                        }
                        final float f6 = f5;
                        int i33 = i18;
                        i22 = i21;
                        final fq9 fq9Var4 = fq9Var3;
                        final boolean z13 = z5;
                        ut5 ut5Var4 = new ut5() { // from class: eq9
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                uu5 uu5Var3 = (uu5) obj;
                                int iIntValue = ((Integer) obj2).intValue();
                                if (uu5Var3.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    sr9 sr9VarD = ttf.d(pr9.q, 1.0f);
                                    Object objT5 = uu5Var3.T();
                                    jy1 jy1Var2 = a13.a;
                                    if (objT5 == jy1Var2) {
                                        objT5 = new md9((byte) 14);
                                        uu5Var3.t0(objT5);
                                    }
                                    sr9 sr9VarB = a8e.b(sr9VarD, false, (gt5) objT5);
                                    wa9 wa9VarC = tn1.c(xe8.u, false);
                                    int iHashCode = Long.hashCode(uu5Var3.U);
                                    scb scbVarM = uu5Var3.m();
                                    sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarB);
                                    u03.d.getClass();
                                    uu5Var3.m0();
                                    if (uu5Var3.T) {
                                        uu5Var3.l(ci7.l0);
                                    } else {
                                        uu5Var3.w0();
                                    }
                                    tl8.P(akd.y, uu5Var3, wa9VarC);
                                    tl8.P(akd.x, uu5Var3, scbVarM);
                                    tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode));
                                    tl8.K(uu5Var3);
                                    tl8.P(akd.w, uu5Var3, sr9VarF0);
                                    xqe xqeVar3 = xqeVar2;
                                    boolean zG = uu5Var3.g(xqeVar3);
                                    Object objT6 = uu5Var3.T();
                                    if (zG || objT6 == jy1Var2) {
                                        objT6 = new zqe(xqeVar3);
                                        uu5Var3.t0(objT6);
                                    }
                                    zqe zqeVar = (zqe) objT6;
                                    Object objT7 = uu5Var3.T();
                                    if (objT7 == jy1Var2) {
                                        objT7 = gzf.a(new vx1(xqeVar3, (byte) 2));
                                        uu5Var3.t0(objT7);
                                    }
                                    zz zzVarB = b00.b(((Boolean) ((d5g) objT7).getValue()).booleanValue() ? 1.0f : 0.0f, jn4.i0(3, uu5Var3), "ScrimAlphaAnimation", null, uu5Var3, 3072, 20);
                                    String strA = bv3.A(com.cinopsys.movieshows.R.string.close_sheet, uu5Var3);
                                    fq9Var4.getClass();
                                    boolean zG2 = uu5Var3.g(zzVarB);
                                    Object objT8 = uu5Var3.T();
                                    if (zG2 || objT8 == jy1Var2) {
                                        objT8 = new e6(zzVarB, (byte) 6);
                                        uu5Var3.t0(objT8);
                                    }
                                    aab.L(strA, null, et5Var2, (et5) objT8, j13, uu5Var3, 0);
                                    rpe.h(h8e.t(yn1.a.a(sr9Var4, xe8.v), zqeVar), xqeVar3, et5Var, f6, z13, true, cz2Var5, ut5Var3, fjeVarB, j9, j10, 0.0f, cz2Var2, uu5Var3, 0);
                                    uu5Var3.r(true);
                                } else {
                                    uu5Var3.b0();
                                }
                                return woi.a;
                            }
                        };
                        xqeVar2 = xqeVar2;
                        uh7.t((et5) objT3, j10, fq9Var3, ul8.N(-1328793519, ut5Var4, uu5Var), uu5Var, ((i33 >> 18) & 112) | 3072 | (i32 & 896));
                        uu5Var2 = uu5Var;
                        if (xqeVar2.e.c().c(yqe.t)) {
                            uu5Var2.i0(748189566);
                            if ((i22 > 256 || !uu5Var2.g(xqeVar2)) && (i33 & 384) != 256) {
                            }
                            objT4 = uu5Var2.T();
                            if (z2 || objT4 == jy1Var) {
                                objT4 = new sa0(xqeVar2, null, (byte) 14);
                                uu5Var2.t0(objT4);
                            }
                            jn4.h((ut5) objT4, uu5Var2, xqeVar2);
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(748547058);
                            uu5Var2.r(false);
                        }
                        sr9Var3 = sr9Var4;
                        fjeVar2 = fjeVarB;
                        long j14 = j10;
                        fq9Var2 = fq9Var3;
                        f3 = f6;
                        z4 = z13;
                        j5 = j9;
                        cz2Var4 = cz2Var5;
                        ut5Var2 = ut5Var3;
                        j6 = j14;
                        j7 = j13;
                    } else {
                        i21 = i19;
                    }
                    z10 = true;
                    boolean zI3 = z10 | uu5Var2.i(hc3Var);
                    if (i20 == 4) {
                        z11 = true;
                    } else {
                        z11 = z6;
                    }
                    z12 = zI3 | z11;
                    objT3 = uu5Var2.T();
                    if (z12) {
                        objT3 = new hm1(xqeVar2, hc3Var, et5Var, (byte) 5);
                        uu5Var2.t0(objT3);
                    } else {
                        objT3 = new hm1(xqeVar2, hc3Var, et5Var, (byte) 5);
                        uu5Var2.t0(objT3);
                    }
                    final float f7 = f5;
                    int i34 = i18;
                    i22 = i21;
                    final fq9 fq9Var5 = fq9Var3;
                    final boolean z14 = z5;
                    ut5 ut5Var5 = new ut5() { // from class: eq9
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            uu5 uu5Var3 = (uu5) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            if (uu5Var3.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                                sr9 sr9VarD = ttf.d(pr9.q, 1.0f);
                                Object objT5 = uu5Var3.T();
                                jy1 jy1Var2 = a13.a;
                                if (objT5 == jy1Var2) {
                                    objT5 = new md9((byte) 14);
                                    uu5Var3.t0(objT5);
                                }
                                sr9 sr9VarB = a8e.b(sr9VarD, false, (gt5) objT5);
                                wa9 wa9VarC = tn1.c(xe8.u, false);
                                int iHashCode = Long.hashCode(uu5Var3.U);
                                scb scbVarM = uu5Var3.m();
                                sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarB);
                                u03.d.getClass();
                                uu5Var3.m0();
                                if (uu5Var3.T) {
                                    uu5Var3.l(ci7.l0);
                                } else {
                                    uu5Var3.w0();
                                }
                                tl8.P(akd.y, uu5Var3, wa9VarC);
                                tl8.P(akd.x, uu5Var3, scbVarM);
                                tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode));
                                tl8.K(uu5Var3);
                                tl8.P(akd.w, uu5Var3, sr9VarF0);
                                xqe xqeVar3 = xqeVar2;
                                boolean zG = uu5Var3.g(xqeVar3);
                                Object objT6 = uu5Var3.T();
                                if (zG || objT6 == jy1Var2) {
                                    objT6 = new zqe(xqeVar3);
                                    uu5Var3.t0(objT6);
                                }
                                zqe zqeVar = (zqe) objT6;
                                Object objT7 = uu5Var3.T();
                                if (objT7 == jy1Var2) {
                                    objT7 = gzf.a(new vx1(xqeVar3, (byte) 2));
                                    uu5Var3.t0(objT7);
                                }
                                zz zzVarB = b00.b(((Boolean) ((d5g) objT7).getValue()).booleanValue() ? 1.0f : 0.0f, jn4.i0(3, uu5Var3), "ScrimAlphaAnimation", null, uu5Var3, 3072, 20);
                                String strA = bv3.A(com.cinopsys.movieshows.R.string.close_sheet, uu5Var3);
                                fq9Var5.getClass();
                                boolean zG2 = uu5Var3.g(zzVarB);
                                Object objT8 = uu5Var3.T();
                                if (zG2 || objT8 == jy1Var2) {
                                    objT8 = new e6(zzVarB, (byte) 6);
                                    uu5Var3.t0(objT8);
                                }
                                aab.L(strA, null, et5Var2, (et5) objT8, j13, uu5Var3, 0);
                                rpe.h(h8e.t(yn1.a.a(sr9Var4, xe8.v), zqeVar), xqeVar3, et5Var, f7, z14, true, cz2Var5, ut5Var3, fjeVarB, j9, j10, 0.0f, cz2Var2, uu5Var3, 0);
                                uu5Var3.r(true);
                            } else {
                                uu5Var3.b0();
                            }
                            return woi.a;
                        }
                    };
                    xqeVar2 = xqeVar2;
                    uh7.t((et5) objT3, j10, fq9Var3, ul8.N(-1328793519, ut5Var5, uu5Var), uu5Var, ((i34 >> 18) & 112) | 3072 | (i32 & 896));
                    uu5Var2 = uu5Var;
                    if (xqeVar2.e.c().c(yqe.t)) {
                        uu5Var2.i0(748189566);
                        z2 = i22 > 256 ? false : false;
                        objT4 = uu5Var2.T();
                        if (z2) {
                            objT4 = new sa0(xqeVar2, null, (byte) 14);
                            uu5Var2.t0(objT4);
                        } else {
                            objT4 = new sa0(xqeVar2, null, (byte) 14);
                            uu5Var2.t0(objT4);
                        }
                        jn4.h((ut5) objT4, uu5Var2, xqeVar2);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(748547058);
                        uu5Var2.r(false);
                    }
                    sr9Var3 = sr9Var4;
                    fjeVar2 = fjeVarB;
                    long j15 = j10;
                    fq9Var2 = fq9Var3;
                    f3 = f7;
                    z4 = z14;
                    j5 = j9;
                    cz2Var4 = cz2Var5;
                    ut5Var2 = ut5Var3;
                    j6 = j15;
                    j7 = j13;
                } else {
                    f5 = f4;
                }
                z7 = true;
                boolean zI4 = z7 | uu5Var2.i(hc3Var);
                i20 = i18 & 14;
                if (i20 == 4) {
                    z8 = true;
                } else {
                    z8 = z6;
                }
                z9 = zI4 | z8;
                objT2 = uu5Var2.T();
                if (z9) {
                    objT2 = new hm1(xqeVar2, hc3Var, et5Var, (byte) 4);
                    uu5Var2.t0(objT2);
                } else {
                    objT2 = new hm1(xqeVar2, hc3Var, et5Var, (byte) 4);
                    uu5Var2.t0(objT2);
                }
                final et5 et5Var3 = (et5) objT2;
                if (i19 > 256) {
                    i21 = i19;
                    if ((i18 & 384) != 256) {
                        z10 = true;
                    } else {
                        z10 = z6;
                    }
                } else {
                    i21 = i19;
                    if ((i18 & 384) != 256) {
                        z10 = true;
                    } else {
                        z10 = z6;
                    }
                }
                boolean zI5 = z10 | uu5Var2.i(hc3Var);
                if (i20 == 4) {
                    z11 = true;
                } else {
                    z11 = z6;
                }
                z12 = zI5 | z11;
                objT3 = uu5Var2.T();
                if (z12) {
                    objT3 = new hm1(xqeVar2, hc3Var, et5Var, (byte) 5);
                    uu5Var2.t0(objT3);
                } else {
                    objT3 = new hm1(xqeVar2, hc3Var, et5Var, (byte) 5);
                    uu5Var2.t0(objT3);
                }
                final float f8 = f5;
                int i35 = i18;
                i22 = i21;
                final fq9 fq9Var6 = fq9Var3;
                final boolean z15 = z5;
                ut5 ut5Var6 = new ut5() { // from class: eq9
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        uu5 uu5Var3 = (uu5) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (uu5Var3.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                            sr9 sr9VarD = ttf.d(pr9.q, 1.0f);
                            Object objT5 = uu5Var3.T();
                            jy1 jy1Var2 = a13.a;
                            if (objT5 == jy1Var2) {
                                objT5 = new md9((byte) 14);
                                uu5Var3.t0(objT5);
                            }
                            sr9 sr9VarB = a8e.b(sr9VarD, false, (gt5) objT5);
                            wa9 wa9VarC = tn1.c(xe8.u, false);
                            int iHashCode = Long.hashCode(uu5Var3.U);
                            scb scbVarM = uu5Var3.m();
                            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarB);
                            u03.d.getClass();
                            uu5Var3.m0();
                            if (uu5Var3.T) {
                                uu5Var3.l(ci7.l0);
                            } else {
                                uu5Var3.w0();
                            }
                            tl8.P(akd.y, uu5Var3, wa9VarC);
                            tl8.P(akd.x, uu5Var3, scbVarM);
                            tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode));
                            tl8.K(uu5Var3);
                            tl8.P(akd.w, uu5Var3, sr9VarF0);
                            xqe xqeVar3 = xqeVar2;
                            boolean zG = uu5Var3.g(xqeVar3);
                            Object objT6 = uu5Var3.T();
                            if (zG || objT6 == jy1Var2) {
                                objT6 = new zqe(xqeVar3);
                                uu5Var3.t0(objT6);
                            }
                            zqe zqeVar = (zqe) objT6;
                            Object objT7 = uu5Var3.T();
                            if (objT7 == jy1Var2) {
                                objT7 = gzf.a(new vx1(xqeVar3, (byte) 2));
                                uu5Var3.t0(objT7);
                            }
                            zz zzVarB = b00.b(((Boolean) ((d5g) objT7).getValue()).booleanValue() ? 1.0f : 0.0f, jn4.i0(3, uu5Var3), "ScrimAlphaAnimation", null, uu5Var3, 3072, 20);
                            String strA = bv3.A(com.cinopsys.movieshows.R.string.close_sheet, uu5Var3);
                            fq9Var6.getClass();
                            boolean zG2 = uu5Var3.g(zzVarB);
                            Object objT8 = uu5Var3.T();
                            if (zG2 || objT8 == jy1Var2) {
                                objT8 = new e6(zzVarB, (byte) 6);
                                uu5Var3.t0(objT8);
                            }
                            aab.L(strA, null, et5Var3, (et5) objT8, j13, uu5Var3, 0);
                            rpe.h(h8e.t(yn1.a.a(sr9Var4, xe8.v), zqeVar), xqeVar3, et5Var, f8, z15, true, cz2Var5, ut5Var3, fjeVarB, j9, j10, 0.0f, cz2Var2, uu5Var3, 0);
                            uu5Var3.r(true);
                        } else {
                            uu5Var3.b0();
                        }
                        return woi.a;
                    }
                };
                xqeVar2 = xqeVar2;
                uh7.t((et5) objT3, j10, fq9Var3, ul8.N(-1328793519, ut5Var6, uu5Var), uu5Var, ((i35 >> 18) & 112) | 3072 | (i32 & 896));
                uu5Var2 = uu5Var;
                if (xqeVar2.e.c().c(yqe.t)) {
                    uu5Var2.i0(748189566);
                    if (i22 > 256) {
                    }
                    objT4 = uu5Var2.T();
                    if (z2) {
                        objT4 = new sa0(xqeVar2, null, (byte) 14);
                        uu5Var2.t0(objT4);
                    } else {
                        objT4 = new sa0(xqeVar2, null, (byte) 14);
                        uu5Var2.t0(objT4);
                    }
                    jn4.h((ut5) objT4, uu5Var2, xqeVar2);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(748547058);
                    uu5Var2.r(false);
                }
                sr9Var3 = sr9Var4;
                fjeVar2 = fjeVarB;
                long j16 = j10;
                fq9Var2 = fq9Var3;
                f3 = f8;
                z4 = z15;
                j5 = j9;
                cz2Var4 = cz2Var5;
                ut5Var2 = ut5Var3;
                j6 = j16;
                j7 = j13;
            } else {
                uu5Var2.b0();
                f3 = f2;
                z4 = z;
                j5 = jE;
                sr9Var3 = sr9Var2;
                fjeVar2 = fjeVarB;
                cz2Var4 = cz2Var3;
                ut5Var2 = dp7Var;
                j6 = j3;
                j7 = j4;
                fq9Var2 = fq9Var;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: dq9
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(i2 | 1);
                        int iK2 = nal.K(i3);
                        i53.a(et5Var, sr9Var3, xqeVar2, f3, z4, fjeVar2, j5, j6, j7, cz2Var4, ut5Var2, fq9Var2, cz2Var2, (uu5) obj, iK, iK2, i4);
                        return woi.a;
                    }
                };
            }
        }
        i5 |= 48;
        sr9Var2 = sr9Var;
        if ((i2 & 384) == 0) {
            if (uu5Var2.g(xqeVar2)) {
                i26 = 256;
            } else {
                i26 = 128;
            }
            i5 |= i26;
        }
        if ((i2 & 3072) == 0) {
            i5 |= 1024;
        }
        i6 = i5 | 24576;
        if ((196608 & i2) == 0) {
            if ((i4 & 32) == 0) {
                fjeVarB = fjeVar;
                if (uu5Var2.g(fjeVarB)) {
                }
                i6 |= i28;
            } else {
                fjeVarB = fjeVar;
            }
            i6 |= i28;
        } else {
            fjeVarB = fjeVar;
        }
        if ((i2 & 1572864) == 0) {
            jE = j2;
            if ((i4 & 64) == 0) {
                i25 = 524288;
            } else {
                i25 = 524288;
            }
            i6 |= i25;
        } else {
            jE = j2;
        }
        if ((i2 & 12582912) != 0) {
            if ((i4 & 128) == 0) {
                i24 = 4194304;
            } else {
                i24 = 4194304;
            }
            i6 |= i24;
        }
        i7 = i6 | 100663296;
        if ((i2 & 805306368) == 0) {
            i7 = i6 | 369098752;
        }
        i8 = i7;
        i9 = i4 & 1024;
        if (i9 != 0) {
            i10 = i3 | 6;
            cz2Var3 = cz2Var;
        } else {
            cz2Var3 = cz2Var;
            if ((i3 & 6) == 0) {
                if (uu5Var2.i(cz2Var3)) {
                    i11 = 4;
                } else {
                    i11 = 2;
                }
                i10 = i3 | i11;
            } else {
                i10 = i3;
            }
        }
        if ((i3 & 48) == 0) {
            if ((i4 & 2048) == 0) {
                dp7Var = ut5Var;
                if (uu5Var2.i(dp7Var)) {
                }
                i10 |= i29;
            } else {
                dp7Var = ut5Var;
            }
            i10 |= i29;
        } else {
            dp7Var = ut5Var;
        }
        i12 = i10;
        i13 = i4 & 4096;
        if (i13 != 0) {
            i14 = i12 | 384;
        } else {
            i14 = i12;
            if ((i3 & 384) == 0) {
                if (uu5Var2.g(fq9Var)) {
                    i15 = 256;
                } else {
                    i15 = 128;
                }
                i14 |= i15;
            }
        }
        if ((i3 & 3072) == 0) {
            if (uu5Var2.i(cz2Var2)) {
                i23 = 2048;
            } else {
                i23 = 1024;
            }
            i14 |= i23;
        }
        i16 = i14;
        z2 = true;
        if ((i8 & 306783379) == 306783378) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (uu5Var2.Y(i8 & 1, z3)) {
            uu5Var2.d0();
            if ((i2 & 1) != 0) {
                if (i27 != 0) {
                    sr9Var2 = pr9.q;
                }
                i17 = i8 & (-7169);
                if ((i4 & 32) != 0) {
                    fjeVarB = kje.b(3, uu5Var2);
                    i17 = i8 & (-465921);
                }
                if ((i4 & 64) != 0) {
                    jE = dn2.e(39, uu5Var2);
                    i17 &= -3670017;
                }
                if ((i4 & 128) != 0) {
                    jB = dn2.b(jE, uu5Var2);
                    i17 &= -29360129;
                } else {
                    jB = j3;
                }
                jC = wl2.c(0.32f, dn2.e(29, uu5Var2));
                i18 = i17 & (-1879048193);
                if (i9 != 0) {
                    cz2Var3 = wpa.z;
                }
                if ((i4 & 2048) != 0) {
                    i16 &= -113;
                    dp7Var = new dp7((byte) 15);
                }
                f4 = 640.0f;
                if (i13 != 0) {
                    j8 = jC;
                    fq9Var3 = new fq9();
                } else {
                    j8 = jC;
                    fq9Var3 = fq9Var;
                }
                z5 = true;
                z6 = false;
                long j17 = jE;
                cz2Var5 = cz2Var3;
                j9 = j17;
                ut5Var3 = dp7Var;
                j10 = jB;
            } else {
                if (i27 != 0) {
                    sr9Var2 = pr9.q;
                }
                i17 = i8 & (-7169);
                if ((i4 & 32) != 0) {
                    fjeVarB = kje.b(3, uu5Var2);
                    i17 = i8 & (-465921);
                }
                if ((i4 & 64) != 0) {
                    jE = dn2.e(39, uu5Var2);
                    i17 &= -3670017;
                }
                if ((i4 & 128) != 0) {
                    jB = dn2.b(jE, uu5Var2);
                    i17 &= -29360129;
                } else {
                    jB = j3;
                }
                jC = wl2.c(0.32f, dn2.e(29, uu5Var2));
                i18 = i17 & (-1879048193);
                if (i9 != 0) {
                    cz2Var3 = wpa.z;
                }
                if ((i4 & 2048) != 0) {
                    i16 &= -113;
                    dp7Var = new dp7((byte) 15);
                }
                f4 = 640.0f;
                if (i13 != 0) {
                    j8 = jC;
                    fq9Var3 = new fq9();
                } else {
                    j8 = jC;
                    fq9Var3 = fq9Var;
                }
                z5 = true;
                z6 = false;
                long j18 = jE;
                cz2Var5 = cz2Var3;
                j9 = j18;
                ut5Var3 = dp7Var;
                j10 = jB;
            }
            uu5Var2.s();
            final long j19 = j8;
            objT = uu5Var2.T();
            jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = jn4.B(uu5Var2);
                uu5Var2.t0(objT);
            }
            hc3Var = (hc3) objT;
            final sr9 sr9Var5 = sr9Var2;
            i19 = (i18 & 896) ^ 384;
            int i36 = i16;
            if (i19 > 256) {
                f5 = f4;
                if ((i18 & 384) != 256) {
                    z7 = true;
                } else {
                    z7 = z6;
                }
            } else {
                f5 = f4;
                if ((i18 & 384) != 256) {
                    z7 = true;
                } else {
                    z7 = z6;
                }
            }
            boolean zI6 = z7 | uu5Var2.i(hc3Var);
            i20 = i18 & 14;
            if (i20 == 4) {
                z8 = true;
            } else {
                z8 = z6;
            }
            z9 = zI6 | z8;
            objT2 = uu5Var2.T();
            if (z9) {
                objT2 = new hm1(xqeVar2, hc3Var, et5Var, (byte) 4);
                uu5Var2.t0(objT2);
            } else {
                objT2 = new hm1(xqeVar2, hc3Var, et5Var, (byte) 4);
                uu5Var2.t0(objT2);
            }
            final et5 et5Var4 = (et5) objT2;
            if (i19 > 256) {
                i21 = i19;
                if ((i18 & 384) != 256) {
                    z10 = true;
                } else {
                    z10 = z6;
                }
            } else {
                i21 = i19;
                if ((i18 & 384) != 256) {
                    z10 = true;
                } else {
                    z10 = z6;
                }
            }
            boolean zI7 = z10 | uu5Var2.i(hc3Var);
            if (i20 == 4) {
                z11 = true;
            } else {
                z11 = z6;
            }
            z12 = zI7 | z11;
            objT3 = uu5Var2.T();
            if (z12) {
                objT3 = new hm1(xqeVar2, hc3Var, et5Var, (byte) 5);
                uu5Var2.t0(objT3);
            } else {
                objT3 = new hm1(xqeVar2, hc3Var, et5Var, (byte) 5);
                uu5Var2.t0(objT3);
            }
            final float f9 = f5;
            int i37 = i18;
            i22 = i21;
            final fq9 fq9Var7 = fq9Var3;
            final boolean z16 = z5;
            ut5 ut5Var7 = new ut5() { // from class: eq9
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    uu5 uu5Var3 = (uu5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (uu5Var3.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                        sr9 sr9VarD = ttf.d(pr9.q, 1.0f);
                        Object objT5 = uu5Var3.T();
                        jy1 jy1Var2 = a13.a;
                        if (objT5 == jy1Var2) {
                            objT5 = new md9((byte) 14);
                            uu5Var3.t0(objT5);
                        }
                        sr9 sr9VarB = a8e.b(sr9VarD, false, (gt5) objT5);
                        wa9 wa9VarC = tn1.c(xe8.u, false);
                        int iHashCode = Long.hashCode(uu5Var3.U);
                        scb scbVarM = uu5Var3.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarB);
                        u03.d.getClass();
                        uu5Var3.m0();
                        if (uu5Var3.T) {
                            uu5Var3.l(ci7.l0);
                        } else {
                            uu5Var3.w0();
                        }
                        tl8.P(akd.y, uu5Var3, wa9VarC);
                        tl8.P(akd.x, uu5Var3, scbVarM);
                        tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode));
                        tl8.K(uu5Var3);
                        tl8.P(akd.w, uu5Var3, sr9VarF0);
                        xqe xqeVar3 = xqeVar2;
                        boolean zG = uu5Var3.g(xqeVar3);
                        Object objT6 = uu5Var3.T();
                        if (zG || objT6 == jy1Var2) {
                            objT6 = new zqe(xqeVar3);
                            uu5Var3.t0(objT6);
                        }
                        zqe zqeVar = (zqe) objT6;
                        Object objT7 = uu5Var3.T();
                        if (objT7 == jy1Var2) {
                            objT7 = gzf.a(new vx1(xqeVar3, (byte) 2));
                            uu5Var3.t0(objT7);
                        }
                        zz zzVarB = b00.b(((Boolean) ((d5g) objT7).getValue()).booleanValue() ? 1.0f : 0.0f, jn4.i0(3, uu5Var3), "ScrimAlphaAnimation", null, uu5Var3, 3072, 20);
                        String strA = bv3.A(com.cinopsys.movieshows.R.string.close_sheet, uu5Var3);
                        fq9Var7.getClass();
                        boolean zG2 = uu5Var3.g(zzVarB);
                        Object objT8 = uu5Var3.T();
                        if (zG2 || objT8 == jy1Var2) {
                            objT8 = new e6(zzVarB, (byte) 6);
                            uu5Var3.t0(objT8);
                        }
                        aab.L(strA, null, et5Var4, (et5) objT8, j19, uu5Var3, 0);
                        rpe.h(h8e.t(yn1.a.a(sr9Var5, xe8.v), zqeVar), xqeVar3, et5Var, f9, z16, true, cz2Var5, ut5Var3, fjeVarB, j9, j10, 0.0f, cz2Var2, uu5Var3, 0);
                        uu5Var3.r(true);
                    } else {
                        uu5Var3.b0();
                    }
                    return woi.a;
                }
            };
            xqeVar2 = xqeVar2;
            uh7.t((et5) objT3, j10, fq9Var3, ul8.N(-1328793519, ut5Var7, uu5Var), uu5Var, ((i37 >> 18) & 112) | 3072 | (i36 & 896));
            uu5Var2 = uu5Var;
            if (xqeVar2.e.c().c(yqe.t)) {
                uu5Var2.i0(748189566);
                if (i22 > 256) {
                }
                objT4 = uu5Var2.T();
                if (z2) {
                    objT4 = new sa0(xqeVar2, null, (byte) 14);
                    uu5Var2.t0(objT4);
                } else {
                    objT4 = new sa0(xqeVar2, null, (byte) 14);
                    uu5Var2.t0(objT4);
                }
                jn4.h((ut5) objT4, uu5Var2, xqeVar2);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(748547058);
                uu5Var2.r(false);
            }
            sr9Var3 = sr9Var5;
            fjeVar2 = fjeVarB;
            long j110 = j10;
            fq9Var2 = fq9Var3;
            f3 = f9;
            z4 = z16;
            j5 = j9;
            cz2Var4 = cz2Var5;
            ut5Var2 = ut5Var3;
            j6 = j110;
            j7 = j19;
        } else {
            uu5Var2.b0();
            f3 = f2;
            z4 = z;
            j5 = jE;
            sr9Var3 = sr9Var2;
            fjeVar2 = fjeVarB;
            cz2Var4 = cz2Var3;
            ut5Var2 = dp7Var;
            j6 = j3;
            j7 = j4;
            fq9Var2 = fq9Var;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: dq9
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i2 | 1);
                    int iK2 = nal.K(i3);
                    i53.a(et5Var, sr9Var3, xqeVar2, f3, z4, fjeVar2, j5, j6, j7, cz2Var4, ut5Var2, fq9Var2, cz2Var2, (uu5) obj, iK, iK2, i4);
                    return woi.a;
                }
            };
        }
    }

    public static final void b(b5 b5Var, d8e d8eVar) {
        w7e w7eVar = d8eVar.d;
        y3a y3aVar = w7eVar.q;
        Object objG = w7eVar.q.g(i8e.A);
        if (objG == null) {
            objG = null;
        }
        hgd hgdVar = (hgd) objG;
        if (bf3.u(d8eVar)) {
            if (hgdVar == null || hgdVar.a != 8) {
                Object objG2 = y3aVar.g(u7e.y);
                if (objG2 == null) {
                    objG2 = null;
                }
                k4 k4Var = (k4) objG2;
                if (k4Var != null) {
                    b5Var.a(new v4(null, R.id.accessibilityActionPageUp, k4Var.a, null));
                }
                Object objG3 = y3aVar.g(u7e.A);
                if (objG3 == null) {
                    objG3 = null;
                }
                k4 k4Var2 = (k4) objG3;
                if (k4Var2 != null) {
                    b5Var.a(new v4(null, R.id.accessibilityActionPageDown, k4Var2.a, null));
                }
                Object objG4 = y3aVar.g(u7e.z);
                if (objG4 == null) {
                    objG4 = null;
                }
                k4 k4Var3 = (k4) objG4;
                if (k4Var3 != null) {
                    b5Var.a(new v4(null, R.id.accessibilityActionPageLeft, k4Var3.a, null));
                }
                Object objG5 = y3aVar.g(u7e.B);
                if (objG5 == null) {
                    objG5 = null;
                }
                k4 k4Var4 = (k4) objG5;
                if (k4Var4 != null) {
                    b5Var.a(new v4(null, R.id.accessibilityActionPageRight, k4Var4.a, null));
                }
            }
        }
    }

    public static az3 c(hc3 hc3Var, yb3 yb3Var, ut5 ut5Var, int i2) {
        if ((i2 & 1) != 0) {
            yb3Var = ip4.q;
        }
        az3 az3Var = new az3(bf3.R(hc3Var, yb3Var), true);
        az3Var.u0(lc3.q, az3Var, ut5Var);
        return az3Var;
    }

    public static final b1d d(dh7 dh7Var) {
        dh7 dh7VarP = dh7Var.P();
        return dh7VarP != null ? dh7VarP.W(dh7Var, true) : new b1d(0.0f, 0.0f, (int) (dh7Var.a() >> 32), (int) (dh7Var.a() & 4294967295L));
    }

    public static final b1d e(dh7 dh7Var, boolean z) {
        dh7 dh7VarT = t(dh7Var);
        float fA = (int) (dh7VarT.a() >> 32);
        float fA2 = (int) (dh7VarT.a() & 4294967295L);
        b1d b1dVarW = dh7VarT.W(dh7Var, z);
        float f2 = b1dVarW.a;
        if (z) {
            if (f2 < 0.0f) {
                f2 = 0.0f;
            }
            if (f2 > fA) {
                f2 = fA;
            }
        }
        float f3 = b1dVarW.b;
        if (z) {
            if (f3 < 0.0f) {
                f3 = 0.0f;
            }
            if (f3 > fA2) {
                f3 = fA2;
            }
        }
        float f4 = b1dVarW.c;
        if (z) {
            if (f4 < 0.0f) {
                f4 = 0.0f;
            }
            if (f4 <= fA) {
                fA = f4;
            }
            f4 = fA;
        }
        float f5 = b1dVarW.d;
        if (z) {
            float f6 = f5 >= 0.0f ? f5 : 0.0f;
            if (f6 <= fA2) {
                fA2 = f6;
            }
            f5 = fA2;
        }
        if (f2 == f4 || f3 == f5) {
            return b1d.e;
        }
        long jE = dh7VarT.e((((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L));
        long jE2 = dh7VarT.e((((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L));
        long jE3 = dh7VarT.e((((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L));
        long jE4 = dh7VarT.e((((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jE >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jE2 >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jE4 >> 32));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jE3 >> 32));
        float fMin = Math.min(fIntBitsToFloat, Math.min(fIntBitsToFloat2, Math.min(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fMax = Math.max(fIntBitsToFloat, Math.max(fIntBitsToFloat2, Math.max(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (jE & 4294967295L));
        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (jE2 & 4294967295L));
        float fIntBitsToFloat7 = Float.intBitsToFloat((int) (jE4 & 4294967295L));
        float fIntBitsToFloat8 = Float.intBitsToFloat((int) (jE3 & 4294967295L));
        return new b1d(fMin, Math.min(fIntBitsToFloat5, Math.min(fIntBitsToFloat6, Math.min(fIntBitsToFloat7, fIntBitsToFloat8))), fMax, Math.max(fIntBitsToFloat5, Math.max(fIntBitsToFloat6, Math.max(fIntBitsToFloat7, fIntBitsToFloat8))));
    }

    public static int f(String str) {
        int length = str.length();
        int lowerCase = 0;
        for (int i2 = 0; i2 < length; i2++) {
            lowerCase = (lowerCase * 31) + Character.toLowerCase(str.charAt(i2));
        }
        return lowerCase;
    }

    public static final void g(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            ds.l(bjb.i(i2, i3, "index: ", ", size: "));
        }
    }

    public static final void h(int i2, int i3) {
        if (i2 < 0 || i2 > i3) {
            ds.l(bjb.i(i2, i3, "index: ", ", size: "));
        }
    }

    public static final void i(int i2, int i3, int i4) {
        if (i2 < 0 || i3 > i4) {
            vbd.j(i4, cg5.s(i2, i3, "fromIndex: ", ", toIndex: ", ", size: "));
        } else {
            if (i2 <= i3) {
                return;
            }
            ds.i(bjb.i(i2, i3, "fromIndex: ", " > toIndex: "));
        }
    }

    public static final void j(na6 na6Var, String str, String str2) {
        na6Var.getClass();
        str2.getClass();
        ArrayList arrayList = na6Var.a;
        arrayList.add(str);
        arrayList.add(xcg.y1(str2).toString());
    }

    public static final pa6 k(na6 na6Var) {
        na6Var.getClass();
        return new pa6((String[]) na6Var.a.toArray(new String[0]));
    }

    public static final String l(pa6 pa6Var, int i2) {
        pa6Var.getClass();
        String str = (String) ze0.R0(i2 << 1, pa6Var.q);
        if (str != null) {
            return str;
        }
        throw new IndexOutOfBoundsException("name[" + i2 + ']');
    }

    public static final na6 m(pa6 pa6Var) {
        pa6Var.getClass();
        na6 na6Var = new na6();
        String[] strArr = pa6Var.q;
        strArr.getClass();
        List listAsList = Arrays.asList(strArr);
        listAsList.getClass();
        na6Var.a.addAll(listAsList);
        return na6Var;
    }

    public static final String n(pa6 pa6Var, int i2) {
        pa6Var.getClass();
        String str = (String) ze0.R0((i2 << 1) + 1, pa6Var.q);
        if (str != null) {
            return str;
        }
        throw new IndexOutOfBoundsException("value[" + i2 + ']');
    }

    public static long o(float f2, float f3) {
        return (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void p(a66 a66Var, ywi ywiVar) {
        ArrayList arrayList = ywiVar.B;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            zwi zwiVar = (zwi) arrayList.get(i2);
            if (zwiVar instanceof cxi) {
                r6b r6bVar = new r6b();
                cxi cxiVar = (cxi) zwiVar;
                r6bVar.d = cxiVar.t;
                r6bVar.n = true;
                r6bVar.c();
                r6bVar.s.n(cxiVar.u ? 1 : 0);
                r6bVar.c();
                r6bVar.c();
                r6bVar.b = cxiVar.v;
                r6bVar.c();
                r6bVar.c = cxiVar.w;
                r6bVar.c();
                r6bVar.g = cxiVar.x;
                r6bVar.c();
                r6bVar.e = cxiVar.y;
                r6bVar.c();
                r6bVar.f = cxiVar.z;
                r6bVar.o = true;
                r6bVar.c();
                r6bVar.h = cxiVar.A;
                r6bVar.o = true;
                r6bVar.c();
                r6bVar.i = cxiVar.B;
                r6bVar.o = true;
                r6bVar.c();
                r6bVar.j = cxiVar.C;
                r6bVar.o = true;
                r6bVar.c();
                r6bVar.k = cxiVar.D;
                r6bVar.p = true;
                r6bVar.c();
                r6bVar.l = cxiVar.E;
                r6bVar.p = true;
                r6bVar.c();
                r6bVar.m = cxiVar.F;
                r6bVar.p = true;
                r6bVar.c();
                a66Var.e(i2, r6bVar);
            } else if (zwiVar instanceof ywi) {
                a66 a66Var2 = new a66();
                ywi ywiVar2 = (ywi) zwiVar;
                a66Var2.k = ywiVar2.q;
                a66Var2.c();
                a66Var2.l = ywiVar2.t;
                a66Var2.s = true;
                a66Var2.c();
                a66Var2.o = ywiVar2.w;
                a66Var2.s = true;
                a66Var2.c();
                a66Var2.p = ywiVar2.x;
                a66Var2.s = true;
                a66Var2.c();
                a66Var2.q = ywiVar2.y;
                a66Var2.s = true;
                a66Var2.c();
                a66Var2.r = ywiVar2.z;
                a66Var2.s = true;
                a66Var2.c();
                a66Var2.m = ywiVar2.u;
                a66Var2.s = true;
                a66Var2.c();
                a66Var2.n = ywiVar2.v;
                a66Var2.s = true;
                a66Var2.c();
                a66Var2.f = ywiVar2.A;
                a66Var2.g = true;
                a66Var2.c();
                p(a66Var2, ywiVar2);
                a66Var.e(i2, a66Var2);
            }
        }
    }

    public static List q(List list) {
        list.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            i4d i4dVar = (i4d) it.next();
            String str = i4dVar.a;
            int i2 = i4dVar.c;
            int i3 = i4dVar.b;
            i4d i4dVar2 = (i4d) linkedHashMap.get(str);
            if (i4dVar2 == null) {
                linkedHashMap.put(str, i4dVar);
            } else {
                int i4 = i4dVar2.c;
                int i5 = i4dVar2.b;
                if (i3 != i5 || i2 != i4) {
                    se8 se8Var = se8.WARN;
                    if (m23.a.compareTo(se8Var) <= 0) {
                        Log.w(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "Found remote config sources sharing the same URL with conflicting priority/weight (" + str + "). Keeping the highest-priority one (lowest priority number), tie-broken by weight.");
                    }
                }
                if (i3 < i5 || (i3 == i5 && i2 > i4)) {
                    linkedHashMap.put(str, i4dVar);
                }
            }
        }
        Collection collectionValues = linkedHashMap.values();
        collectionValues.getClass();
        return ql2.y1(collectionValues);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void r(sg5 sg5Var, Object obj, Object obj2, la3 la3Var) {
        sh5 sh5Var;
        if (la3Var instanceof sh5) {
            sh5Var = (sh5) la3Var;
            int i2 = sh5Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sh5Var.x = i2 - Integer.MIN_VALUE;
            } else {
                sh5Var = new sh5(la3Var);
            }
        } else {
            sh5Var = new sh5(la3Var);
        }
        Object obj3 = sh5Var.w;
        int i3 = sh5Var.x;
        if (i3 == 0) {
            d26.N(obj3);
            sh5Var.v = obj2;
            sh5Var.x = 1;
            if (sg5Var.m(obj, sh5Var) == jc3.q) {
                return;
            }
        } else if (i3 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return;
        } else {
            obj2 = sh5Var.v;
            d26.N(obj3);
        }
        throw new k(obj2);
    }

    public static final ws4 s(Enum[] enumArr) {
        enumArr.getClass();
        return new ws4(enumArr);
    }

    public static final dh7 t(dh7 dh7Var) {
        dh7 dh7Var2;
        dh7 dh7VarP = dh7Var.P();
        while (true) {
            dh7 dh7Var3 = dh7VarP;
            dh7Var2 = dh7Var;
            dh7Var = dh7Var3;
            if (dh7Var == null) {
                break;
            }
            dh7VarP = dh7Var.P();
        }
        gca gcaVar = dh7Var2 instanceof gca ? (gca) dh7Var2 : null;
        if (gcaVar == null) {
            return dh7Var2;
        }
        gca gcaVar2 = gcaVar;
        while (true) {
            gcaVar2 = gcaVar2.Q;
            if (gcaVar2 == null) {
                return gcaVar;
            }
            gcaVar = gcaVar2;
        }
    }

    public static wb3 u(wb3 wb3Var, xb3 xb3Var) {
        xb3Var.getClass();
        if (e77.i(wb3Var.getKey(), xb3Var)) {
            return wb3Var;
        }
        return null;
    }

    public static i76 v(SSLSession sSLSession) throws IOException {
        List listJ;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            ds.r("cipherSuite == null");
            return null;
        }
        if (cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") || cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
            w46.k("cipherSuite == ".concat(cipherSuite));
            return null;
        }
        cg2 cg2VarK = cg2.b.k(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            ds.r("tlsVersion == null");
            return null;
        }
        if ("NONE".equals(protocol)) {
            w46.k("tlsVersion == NONE");
            return null;
        }
        ceh.t.getClass();
        ceh cehVarC = uug.c(protocol);
        try {
            listJ = ohk.j(sSLSession.getPeerCertificates());
        } catch (SSLPeerUnverifiedException unused) {
            listJ = mp4.q;
        }
        return new i76(cehVarC, cg2VarK, ohk.j(sSLSession.getLocalCertificates()), new h76(listJ, (byte) 0));
    }

    public static final void w(String str) {
        str.getClass();
        if (str.length() <= 0) {
            ds.i("name is empty");
            return;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if ('!' > cCharAt || cCharAt >= 127) {
                StringBuilder sb = new StringBuilder("Unexpected char 0x");
                jn4.y(16);
                String string = Integer.toString(cCharAt, 16);
                string.getClass();
                if (string.length() < 2) {
                    string = "0".concat(string);
                }
                cg5.w(i2, string, " at ", " in header name: ", sb);
                sb.append(str);
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }

    public static final void x(String str, String str2) {
        str.getClass();
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                StringBuilder sb = new StringBuilder("Unexpected char 0x");
                jn4.y(16);
                String string = Integer.toString(cCharAt, 16);
                string.getClass();
                if (string.length() < 2) {
                    string = "0".concat(string);
                }
                cg5.w(i2, string, " at ", " in ", sb);
                sb.append(str2);
                sb.append(" value");
                sb.append(mhk.m(str2) ? "" : ": ".concat(str));
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }

    public static int y(AtomicInteger atomicInteger) {
        atomicInteger.getClass();
        return atomicInteger.addAndGet(1);
    }

    public static final p4g z(hc3 hc3Var, yb3 yb3Var, lc3 lc3Var, ut5 ut5Var) {
        yb3 yb3VarR = bf3.R(hc3Var, yb3Var);
        lc3Var.getClass();
        p4g gp7Var = lc3Var == lc3.t ? new gp7(yb3VarR, ut5Var) : new p4g(yb3VarR, true);
        gp7Var.u0(lc3Var, gp7Var, ut5Var);
        return gp7Var;
    }
}
