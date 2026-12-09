package defpackage;

import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import com.cinopsys.movieshows.R;
import com.google.android.gms.common.api.Status;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class ayc {
    public static final jy1 q = new jy1((byte) 12);
    public static final Object t = new Object();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008c, code lost:
    
        if (r15 == r5) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [vt5] */
    /* JADX WARN: Type inference failed for: r14v0, types: [vt5] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object A(int r13, defpackage.vt5 r14, defpackage.ja3 r15) {
        /*
            boolean r0 = r15 instanceof defpackage.d3b
            if (r0 == 0) goto L13
            r0 = r15
            d3b r0 = (defpackage.d3b) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            d3b r0 = new d3b
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.x
            int r1 = r0.y
            r2 = 2
            r3 = 0
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L3d
            if (r1 == r4) goto L31
            if (r1 != r2) goto L2b
            defpackage.d26.N(r15)     // Catch: defpackage.u1b -> L92
            goto L8f
        L2b:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r13)
            return r3
        L31:
            int r13 = r0.v
            ojg r14 = r0.w
            vt5 r14 = (defpackage.vt5) r14
            defpackage.d26.N(r15)
        L3a:
            r10 = r13
            r11 = r14
            goto L5a
        L3d:
            defpackage.d26.N(r15)
            java.lang.Integer r15 = new java.lang.Integer
            r15.<init>(r4)
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r13)
            r6 = r14
            ojg r6 = (defpackage.ojg) r6
            r0.w = r6
            r0.v = r13
            r0.y = r4
            java.lang.Object r15 = r14.g(r15, r1, r0)
            if (r15 != r5) goto L3a
            goto L8e
        L5a:
            r8 = r15
            pbd r8 = (defpackage.pbd) r8
            boolean r13 = r8.a()
            if (r13 != 0) goto L6d
            x1b r13 = new x1b
            int r14 = r8.a
            java.lang.String r15 = r8.b
            r13.<init>(r14, r15)
            return r13
        L6d:
            b3b r13 = z(r8)
            int r9 = r13.c
            java.lang.Object r13 = r8.d
            java.util.List r13 = (java.util.List) r13
            if (r13 != 0) goto L7b
            mp4 r13 = defpackage.mp4.q
        L7b:
            r7 = r13
            f3b r6 = new f3b     // Catch: defpackage.u1b -> L92
            r12 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12)     // Catch: defpackage.u1b -> L92
            r0.w = r3     // Catch: defpackage.u1b -> L92
            r0.v = r10     // Catch: defpackage.u1b -> L92
            r0.y = r2     // Catch: defpackage.u1b -> L92
            java.lang.Object r15 = defpackage.bv3.q(r0, r6)     // Catch: defpackage.u1b -> L92
            if (r15 != r5) goto L8f
        L8e:
            return r5
        L8f:
            z1b r15 = (defpackage.z1b) r15     // Catch: defpackage.u1b -> L92
            return r15
        L92:
            r0 = move-exception
            r13 = r0
            x1b r14 = new x1b
            int r15 = r13.q
            java.lang.String r13 = r13.t
            r14.<init>(r15, r13)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ayc.A(int, vt5, ja3):java.lang.Object");
    }

    public static final wzi B(View view) {
        view.getClass();
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_view_model_store_owner);
            wzi wziVar = tag instanceof wzi ? (wzi) tag : null;
            if (wziVar != null) {
                return wziVar;
            }
            Object objC = e77.C(view);
            view = objC instanceof View ? (View) objC : null;
        }
        return null;
    }

    public static final long D(uu5 uu5Var) {
        return uu5Var.U;
    }

    public static final Object G(w7e w7eVar, k8e k8eVar) {
        Object objG = w7eVar.q.g(k8eVar);
        if (objG == null) {
            return null;
        }
        return objG;
    }

    public static final boolean H(pbd pbdVar, int i, int i2) {
        Integer numG0;
        pbdVar.getClass();
        String strA = pbdVar.c.a("X-Pagination-Page-Count");
        return i < ((strA == null || (numG0 = edg.G0(10, strA)) == null) ? 1 : numG0.intValue()) || U(pbdVar, i2);
    }

    public static l07 I(vk4 vk4Var, i9d i9dVar, int i) {
        if ((i & 2) != 0) {
            i9dVar = i9d.q;
        }
        return new l07(vk4Var, i9dVar);
    }

    public static ja3 J(ja3 ja3Var) {
        ja3Var.getClass();
        la3 la3Var = ja3Var instanceof la3 ? (la3) ja3Var : null;
        if (la3Var == null || (ja3Var = la3Var.u) != null) {
            return ja3Var;
        }
        ac3 ac3Var = (ac3) la3Var.s().R(xe8.L);
        ja3 nc4Var = ac3Var != null ? new nc4(ac3Var, la3Var) : la3Var;
        la3Var.u = nc4Var;
        return nc4Var;
    }

    public static final void K() {
        throw new IllegalStateException("Invalid applier");
    }

    public static final boolean L(String str) {
        str.getClass();
        return str.equals("POST") || str.equals("PATCH") || str.equals("PUT") || str.equals("DELETE") || str.equals("MOVE");
    }

    public static final boolean M(KeyEvent keyEvent) {
        long jW = gq4.W(keyEvent);
        return cs4.B(jW, 98784247808L) || cs4.B(jW, 283467841536L) || cs4.B(jW, 687194767360L) || cs4.B(jW, 266287972352L);
    }

    public static final boolean N(ghd ghdVar) {
        long j = ghdVar.e;
        return (j >>> 32) == (4294967295L & j) && j == ghdVar.f && j == ghdVar.g && j == ghdVar.h;
    }

    public static String O(br6 br6Var) {
        br6Var.getClass();
        xt1 xt1Var = xt1.v;
        return pp6.m(br6Var.h).c("MD5").e();
    }

    public static final float P(float f, float f2, float f3) {
        return tl8.w(f, f2, f3) + 0.0f;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object Q(z6a z6aVar, la3 la3Var) {
        n7a n7aVar;
        if (la3Var instanceof n7a) {
            n7aVar = (n7a) la3Var;
            int i = n7aVar.w;
            if ((i & Integer.MIN_VALUE) != 0) {
                n7aVar.w = i - Integer.MIN_VALUE;
            } else {
                n7aVar = new n7a(la3Var);
            }
        } else {
            n7aVar = new n7a(la3Var);
        }
        Object objW = n7aVar.v;
        int i2 = n7aVar.w;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(objW);
            oyc oycVar = z6aVar.b;
            p90 p90Var = new p90(2, ja3Var, (byte) 23);
            n7aVar.w = 1;
            objW = bf3.w(oycVar, p90Var, n7aVar);
            jc3 jc3Var = jc3.q;
            if (objW == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objW);
        }
        return ((a7a) objW).a;
    }

    public static final sr9 S(sr9 sr9Var, gt5 gt5Var) {
        return sr9Var.K(new ooa(gt5Var));
    }

    public static final boolean U(pbd pbdVar, int i) {
        Integer numG0;
        int iIntValue;
        pbdVar.getClass();
        String strA = pbdVar.c.a("X-Pagination-Limit");
        return strA != null && (numG0 = edg.G0(10, strA)) != null && (iIntValue = numG0.intValue()) > 0 && i >= iIntValue;
    }

    public static final boolean V(String str) {
        str.getClass();
        return (str.equals("GET") || str.equals("HEAD")) ? false : true;
    }

    public static final v2 W(Object... objArr) {
        List listAsList = Arrays.asList(objArr);
        listAsList.getClass();
        dvf dvfVar = dvf.t;
        dvfVar.getClass();
        return dvfVar.d(listAsList);
    }

    public static final tdb X(k3b... k3bVarArr) {
        vdb vdbVar = vdb.v;
        vdbVar.getClass();
        wdb wdbVar = new wdb(vdbVar);
        jk8.Y(wdbVar, k3bVarArr);
        return wdbVar.build();
    }

    public static final deb Y(deb debVar, Iterable iterable) {
        debVar.getClass();
        iterable.getClass();
        if (iterable instanceof Collection) {
            return debVar.f((Collection) iterable);
        }
        feb febVar = new feb(debVar);
        vl2.x0(febVar, iterable);
        return febVar.d();
    }

    public static final n37 Z(Object obj) {
        return new n37(obj);
    }

    public static int a0(qyc qycVar) throws IOException {
        try {
            dp1 dp1Var = qycVar.t;
            qycVar.a0(1L);
            long j = 0;
            while (true) {
                long j2 = j + 1;
                if (!qycVar.request(j2)) {
                    break;
                }
                byte bM = dp1Var.m(j);
                if (bM < 48 || bM > 57) {
                    if (j != 0) {
                        break;
                    }
                    if (bM != 45) {
                        jn4.y(16);
                        String string = Integer.toString(bM, 16);
                        string.getClass();
                        throw new NumberFormatException("Expected a digit or '-' but was 0x".concat(string));
                    }
                }
                j = j2;
            }
            long jZ = dp1Var.z();
            String strZ = qycVar.z(Long.MAX_VALUE);
            if (jZ >= 0 && jZ <= 2147483647L && strZ.length() <= 0) {
                return (int) jZ;
            }
            throw new IOException("expected an int but was \"" + jZ + strZ + '\"');
        } catch (NumberFormatException e) {
            w46.k(e.getMessage());
            return 0;
        }
    }

    public static final su5 b0(uu5 uu5Var) {
        uu5 uu5Var2;
        uu5Var.e0(206, g13.e);
        if (uu5Var.T) {
            cvf.z(uu5Var.J);
        }
        Object objL = uu5Var.L();
        x2d wcdVar = objL instanceof x2d ? (x2d) objL : null;
        if (wcdVar == null) {
            uu5Var2 = uu5Var;
            wcdVar = new wcd(new ru5(new su5(uu5Var2, uu5Var.U, uu5Var.q, uu5Var.D, uu5Var.h.M)), -1);
            uu5Var2.u0(wcdVar);
        } else {
            uu5Var2 = uu5Var;
        }
        w2d w2dVarA = wcdVar.a();
        w2dVarA.getClass();
        su5 su5Var = ((ru5) w2dVarA).q;
        scb scbVarM = uu5Var2.m();
        long j = uu5Var2.U;
        su5Var.f.setValue(scbVarM);
        su5Var.a = j;
        uu5Var2.r(false);
        return su5Var;
    }

    public static final void c(i01 i01Var, gt5 gt5Var, ea6 ea6Var, sr9 sr9Var, uu5 uu5Var, int i) {
        gt5Var.getClass();
        uu5Var.k0(2078385278);
        int i2 = i | (uu5Var.i(i01Var) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.g(sr9Var) ? 2048 : 1024);
        byte b = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(i01Var);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            if (i01Var != null) {
                e4aVar.setValue(i01Var);
            }
            boolean zI = uu5Var.i(i01Var) | ((i2 & 112) == 32);
            Object objT2 = uu5Var.T();
            ja3 ja3Var = null;
            if (zI || objT2 == jy1Var) {
                objT2 = new vt(b, ja3Var, i01Var, gt5Var);
                uu5Var.t0(objT2);
            }
            jn4.h((ut5) objT2, uu5Var, i01Var);
            boolean z = i01Var != null;
            wr4 wr4VarF = qr4.f(null, 0.0f, 3);
            Object objT3 = uu5Var.T();
            if (objT3 == jy1Var) {
                objT3 = new n3((byte) 17);
                uu5Var.t0(objT3);
            }
            ul8.d(z, sr9Var, wr4VarF.a(qr4.n(e0(0.0f, 400.0f, new r47(4294967297L), 1), (gt5) objT3)), qr4.g(null, 0.0f, 3), null, ul8.N(1513659222, new n20(e4aVar, ea6Var, b), uu5Var), uu5Var, 200064 | ((i2 >> 6) & 112), 16);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new s01(i01Var, gt5Var, ea6Var, sr9Var, i);
        }
    }

    public static final int c0(int i) {
        return (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8) | ((i & 255) << 24);
    }

    public static ryf d0() {
        return new ryf(0);
    }

    public static x3g e0(float f, float f2, Object obj, int i) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        if ((i & 2) != 0) {
            f2 = 1500.0f;
        }
        if ((i & 4) != 0) {
            obj = null;
        }
        return new x3g(f, f2, obj);
    }

    public static final String f0(byte b) {
        char[] cArr = qt.a;
        return new String(new char[]{cArr[(b >> 4) & 15], cArr[b & 15]});
    }

    public static final long g(float f, float f2) {
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
    }

    public static final String g0(int i) {
        if (i == 0) {
            return "0";
        }
        char[] cArr = qt.a;
        int i2 = 0;
        char[] cArr2 = {cArr[(i >> 28) & 15], cArr[(i >> 24) & 15], cArr[(i >> 20) & 15], cArr[(i >> 16) & 15], cArr[(i >> 12) & 15], cArr[(i >> 8) & 15], cArr[(i >> 4) & 15], cArr[i & 15]};
        while (i2 < 8 && cArr2[i2] == '0') {
            i2++;
        }
        return edg.r0(cArr2, i2, 8);
    }

    public static final mx6 h0(Iterable iterable) {
        iterable.getClass();
        mx6 mx6Var = iterable instanceof mx6 ? (mx6) iterable : null;
        return mx6Var == null ? k0(iterable) : mx6Var;
    }

    public static final ghd i(b1d b1dVar, long j, long j2, long j3, long j4) {
        return new ghd(b1dVar.a, b1dVar.b, b1dVar.c, b1dVar.d, j, j2, j3, j4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final tdb i0(LinkedHashMap linkedHashMap) {
        tdb tdbVar = linkedHashMap instanceof tdb ? (tdb) linkedHashMap : null;
        if (tdbVar != null) {
            return tdbVar;
        }
        sdb sdbVar = linkedHashMap instanceof sdb ? (sdb) linkedHashMap : null;
        tdb tdbVarBuild = sdbVar != null ? sdbVar.build() : null;
        if (tdbVarBuild != null) {
            return tdbVarBuild;
        }
        vdb vdbVar = vdb.v;
        vdbVar.getClass();
        return vdbVar.f(linkedHashMap);
    }

    public static final ghd j(float f, float f2, float f3, float f4, long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
        return new ghd(f, f2, f3, f4, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits);
    }

    public static final sx6 j0(Iterable iterable) {
        sx6 sx6Var = iterable instanceof sx6 ? (sx6) iterable : null;
        if (sx6Var != null) {
            return sx6Var;
        }
        feb febVar = iterable instanceof feb ? (feb) iterable : null;
        deb debVarD = febVar != null ? febVar.d() : null;
        return debVarD != null ? debVarD : Y(deb.v, iterable);
    }

    public static final void k(uu5 uu5Var, sr9 sr9Var) {
        sn1 sn1Var = sn1.e;
        int iHashCode = Long.hashCode(uu5Var.U);
        sr9 sr9VarF0 = v7h.f0(uu5Var, sr9Var);
        scb scbVarM = uu5Var.m();
        u03.d.getClass();
        uu5Var.m0();
        if (uu5Var.T) {
            uu5Var.l(ci7.l0);
        } else {
            uu5Var.w0();
        }
        tl8.P(akd.y, uu5Var, sn1Var);
        tl8.P(akd.x, uu5Var, scbVarM);
        tl8.K(uu5Var);
        tl8.P(akd.w, uu5Var, sr9VarF0);
        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
        uu5Var.r(true);
    }

    public static final v2 k0(Iterable iterable) {
        iterable.getClass();
        v2 v2Var = iterable instanceof v2 ? (v2) iterable : null;
        if (v2Var != null) {
            return v2Var;
        }
        rdb rdbVar = iterable instanceof rdb ? (rdb) iterable : null;
        v2 v2VarF = rdbVar != null ? ((leb) rdbVar).f() : null;
        if (v2VarF != null) {
            return v2VarF;
        }
        dvf dvfVar = dvf.t;
        dvfVar.getClass();
        if (iterable instanceof Collection) {
            return dvfVar.d((Collection) iterable);
        }
        leb lebVarF = dvfVar.f();
        vl2.x0(lebVarF, iterable);
        return lebVarF.f();
    }

    public static final boolean l(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
        bArr.getClass();
        bArr2.getClass();
        for (int i4 = 0; i4 < i3; i4++) {
            if (bArr[i4 + i] != bArr2[i4 + i2]) {
                return false;
            }
        }
        return true;
    }

    public static final tdb l0(Map map) {
        map.getClass();
        vdb vdbVar = map instanceof vdb ? (vdb) map : null;
        if (vdbVar != null) {
            return vdbVar;
        }
        wdb wdbVar = map instanceof wdb ? (wdb) map : null;
        tdb tdbVarBuild = wdbVar != null ? wdbVar.build() : null;
        if (tdbVarBuild != null) {
            return tdbVarBuild;
        }
        vdb vdbVar2 = vdb.v;
        vdbVar2.getClass();
        return vdbVar2.f(map);
    }

    public static final boolean m(a6g a6gVar, int i, eeb eebVar) {
        boolean z;
        synchronized (t) {
            int i2 = a6gVar.d;
            if (i2 == i) {
                a6gVar.c = eebVar;
                z = true;
                a6gVar.d = i2 + 1;
            } else {
                z = false;
            }
        }
        return z;
    }

    public static final deb m0(Iterable iterable) {
        iterable.getClass();
        deb debVar = iterable instanceof deb ? (deb) iterable : null;
        if (debVar != null) {
            return debVar;
        }
        feb febVar = iterable instanceof feb ? (feb) iterable : null;
        deb debVarD = febVar != null ? febVar.d() : null;
        return debVarD == null ? Y(deb.v, iterable) : debVarD;
    }

    public static final void n(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            StringBuilder sbU = bjb.u(j, "size=", " offset=");
            sbU.append(j2);
            sbU.append(" byteCount=");
            sbU.append(j3);
            throw new ArrayIndexOutOfBoundsException(sbU.toString());
        }
    }

    public static void n0(Status status, Object obj, jyg jygVar) {
        if (status.d()) {
            jygVar.a.m(obj);
        } else {
            jygVar.a(e9e.n(status));
        }
    }

    public static final void o(long j, dsa dsaVar) {
        if (dsaVar == dsa.q) {
            if (g63.g(j) == Integer.MAX_VALUE) {
                m17.c("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
            }
        } else {
            if (g63.h(j) != Integer.MAX_VALUE) {
                return;
            }
            m17.c("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        }
    }

    public static tji o0(int i, int i2, ml4 ml4Var, int i3) {
        if ((i3 & 1) != 0) {
            i = 300;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            ml4Var = ol4.a;
        }
        return new tji(i, i2, ml4Var);
    }

    public static sr9 p(sr9 sr9Var, c3a c3aVar, tz6 tz6Var, boolean z, String str, hgd hgdVar, et5 et5Var, int i) {
        sr9 sr9VarK;
        if ((i & 4) != 0) {
            z = true;
        }
        boolean z2 = z;
        String str2 = (i & 8) != 0 ? null : str;
        hgd hgdVar2 = (i & 16) != 0 ? null : hgdVar;
        if (tz6Var != null) {
            sr9VarK = new oh2(c3aVar, tz6Var, false, z2, str2, hgdVar2, et5Var);
        } else if (tz6Var == null) {
            sr9VarK = new oh2(c3aVar, null, false, z2, str2, hgdVar2, et5Var);
        } else {
            pr9 pr9Var = pr9.q;
            sr9VarK = c3aVar != null ? pz6.a(pr9Var, c3aVar, tz6Var).K(new oh2(c3aVar, null, false, z2, str2, hgdVar2, et5Var)) : v7h.O(pr9Var, new ph2(tz6Var, z2, str2, hgdVar2, et5Var));
        }
        return sr9Var.K(sr9VarK);
    }

    public static Set p0(pa6 pa6Var) {
        int size = pa6Var.size();
        TreeSet treeSet = null;
        for (int i = 0; i < size; i++) {
            if ("Vary".equalsIgnoreCase(i53.l(pa6Var, i))) {
                String strN = i53.n(pa6Var, i);
                if (treeSet == null) {
                    Comparator comparator = String.CASE_INSENSITIVE_ORDER;
                    comparator.getClass();
                    treeSet = new TreeSet(comparator);
                }
                Iterator it = xcg.l1(strN, new char[]{','}, 6).iterator();
                while (it.hasNext()) {
                    treeSet.add(xcg.y1((String) it.next()).toString());
                }
            }
        }
        return treeSet == null ? tp4.q : treeSet;
    }

    public static sr9 q(sr9 sr9Var, boolean z, String str, hgd hgdVar, et5 et5Var, int i) {
        if ((i & 1) != 0) {
            z = true;
        }
        return sr9Var.K(new oh2(null, null, true, z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : hgdVar, et5Var));
    }

    public static Object q0(ut5 ut5Var, Object obj, ja3 ja3Var) {
        ut5Var.getClass();
        yb3 yb3VarS = ja3Var.s();
        Object i77Var = yb3VarS == ip4.q ? new i77(ja3Var) : new j77(ja3Var, yb3VarS);
        bki.h(2, ut5Var);
        return ut5Var.p(obj, i77Var);
    }

    public static sr9 r(sr9 sr9Var, c3a c3aVar, tz6 tz6Var, boolean z, hgd hgdVar, String str, et5 et5Var, et5 et5Var2, int i) {
        sr9 sr9VarO;
        if ((i & 4) != 0) {
            z = true;
        }
        boolean z2 = z;
        hgd hgdVar2 = (i & 16) != 0 ? null : hgdVar;
        String str2 = (i & 32) != 0 ? null : str;
        et5 et5Var3 = (i & 64) != 0 ? null : et5Var;
        if (tz6Var != null) {
            sr9VarO = new jo2(et5Var2, et5Var3, tz6Var, c3aVar, hgdVar2, null, str2, false, z2);
        } else if (tz6Var == null) {
            sr9VarO = new jo2(et5Var2, et5Var3, null, c3aVar, hgdVar2, null, str2, false, z2);
        } else {
            pr9 pr9Var = pr9.q;
            if (c3aVar != null) {
                sr9VarO = pz6.a(pr9Var, c3aVar, tz6Var).K(new jo2(et5Var2, et5Var3, null, c3aVar, hgdVar2, null, str2, false, z2));
            } else {
                sr9VarO = v7h.O(pr9Var, new qh2(tz6Var, z2, hgdVar2, et5Var2, str2, et5Var3));
            }
        }
        return sr9Var.K(sr9VarO);
    }

    public static int r0(int i) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i) * (-862048943)), 15)) * 461845907);
    }

    public static sr9 s(sr9 sr9Var, boolean z, String str, hgd hgdVar, String str2, et5 et5Var, et5 et5Var2, int i) {
        if ((i & 1) != 0) {
            z = true;
        }
        boolean z2 = z;
        return sr9Var.K(new jo2(et5Var2, et5Var, null, null, (i & 4) != 0 ? null : hgdVar, (i & 2) != 0 ? null : str, (i & 8) != 0 ? null : str2, true, z2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ja3 t(ja3 ja3Var, ja3 ja3Var2, ut5 ut5Var) {
        ut5Var.getClass();
        if (ut5Var instanceof bd1) {
            return ((bd1) ut5Var).v(ja3Var2, ja3Var);
        }
        yb3 yb3VarS = ja3Var2.s();
        return yb3VarS == ip4.q ? new g77(ja3Var2, ja3Var, ut5Var) : new h77(ja3Var2, yb3VarS, ut5Var, ja3Var);
    }

    public static final x3b u(ra6 ra6Var) {
        ra6 ra6Var2 = new ra6((byte) 1);
        for (String str : ((Map) ra6Var.q).keySet()) {
            List listO = ra6Var.o(str);
            if (listO == null) {
                listO = mp4.q;
            }
            String strE = cj2.e(0, 0, 15, str);
            ArrayList arrayList = new ArrayList(rl2.t0(listO, 10));
            Iterator it = listO.iterator();
            while (it.hasNext()) {
                arrayList.add(cj2.e(0, 0, 11, (String) it.next()));
            }
            ra6Var2.f(strE, arrayList);
        }
        return ra6Var2.a0();
    }

    public static void v(ArrayList arrayList) {
        HashMap map = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            dw2 dw2Var = (dw2) obj;
            im3 im3Var = new im3(dw2Var);
            for (plc plcVar : dw2Var.b) {
                boolean z = dw2Var.e;
                jm3 jm3Var = new jm3(plcVar, z);
                if (!map.containsKey(jm3Var)) {
                    map.put(jm3Var, new HashSet());
                }
                Set set = (Set) map.get(jm3Var);
                if (!set.isEmpty() && !z) {
                    ds.h(plcVar, ".", "Multiple components provide ");
                    return;
                }
                set.add(im3Var);
            }
        }
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            for (im3 im3Var2 : (Set) it.next()) {
                for (b14 b14Var : im3Var2.a.c) {
                    if (b14Var.c == 0) {
                        Set<im3> set2 = (Set) map.get(new jm3(b14Var.a, b14Var.b == 2));
                        if (set2 != null) {
                            for (im3 im3Var3 : set2) {
                                im3Var2.b.add(im3Var3);
                                im3Var3.c.add(im3Var2);
                            }
                        }
                    }
                }
            }
        }
        HashSet<im3> hashSet = new HashSet();
        Iterator it2 = map.values().iterator();
        while (it2.hasNext()) {
            hashSet.addAll((Set) it2.next());
        }
        HashSet hashSet2 = new HashSet();
        for (im3 im3Var4 : hashSet) {
            if (im3Var4.c.isEmpty()) {
                hashSet2.add(im3Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            im3 im3Var5 = (im3) hashSet2.iterator().next();
            hashSet2.remove(im3Var5);
            i++;
            for (im3 im3Var6 : im3Var5.b) {
                im3Var6.c.remove(im3Var5);
                if (im3Var6.c.isEmpty()) {
                    hashSet2.add(im3Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (im3 im3Var7 : hashSet) {
            if (!im3Var7.c.isEmpty() && !im3Var7.b.isEmpty()) {
                arrayList2.add(im3Var7.a);
            }
        }
        throw new d14(arrayList2);
    }

    public static final void w(ujc ujcVar) {
        ujcVar.getClass();
        switch (ve8.a[ujcVar.q.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
            case 14:
            case 15:
                qe8 qe8Var = qe8.RC_ERROR;
                tn tnVar = new tn(qe8Var, ujcVar, (byte) 1);
                switch (ye8.a[qe8Var.ordinal()]) {
                    case 1:
                        se8 se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                        }
                        break;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) tnVar.b());
                        break;
                    case 3:
                        se8 se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                        }
                        break;
                    case 4:
                        se8 se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                        }
                        break;
                    case 5:
                        se8 se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                        }
                        break;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) tnVar.b());
                        break;
                    case 7:
                        se8 se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                        }
                        break;
                    case 8:
                        se8 se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                        }
                        break;
                    case 9:
                        se8 se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                        }
                        break;
                    case 10:
                        se8 se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                        }
                        break;
                    case 11:
                        se8 se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                        }
                        break;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) tnVar.b());
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8 se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                        }
                        break;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) tnVar.b());
                        break;
                    default:
                        qp3.c();
                        break;
                }
                break;
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
                qe8 qe8Var2 = qe8.GOOGLE_ERROR;
                we8 we8Var = new we8(qe8Var2, ujcVar, (byte) 0);
                switch (ye8.a[qe8Var2.ordinal()]) {
                    case 1:
                        se8 se8Var11 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var11) <= 0) {
                            Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) we8Var.b());
                        }
                        break;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) we8Var.b());
                        break;
                    case 3:
                        se8 se8Var12 = se8.WARN;
                        if (m23.a.compareTo(se8Var12) <= 0) {
                            Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) we8Var.b());
                        }
                        break;
                    case 4:
                        se8 se8Var13 = se8.INFO;
                        if (m23.a.compareTo(se8Var13) <= 0) {
                            Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) we8Var.b());
                        }
                        break;
                    case 5:
                        se8 se8Var14 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var14) <= 0) {
                            Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) we8Var.b());
                        }
                        break;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) we8Var.b());
                        break;
                    case 7:
                        se8 se8Var15 = se8.INFO;
                        if (m23.a.compareTo(se8Var15) <= 0) {
                            Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) we8Var.b());
                        }
                        break;
                    case 8:
                        se8 se8Var16 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var16) <= 0) {
                            Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) we8Var.b());
                        }
                        break;
                    case 9:
                        se8 se8Var17 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var17) <= 0) {
                            Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) we8Var.b());
                        }
                        break;
                    case 10:
                        se8 se8Var18 = se8.WARN;
                        if (m23.a.compareTo(se8Var18) <= 0) {
                            Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) we8Var.b());
                        }
                        break;
                    case 11:
                        se8 se8Var19 = se8.WARN;
                        if (m23.a.compareTo(se8Var19) <= 0) {
                            Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) we8Var.b());
                        }
                        break;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) we8Var.b());
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8 se8Var20 = se8.WARN;
                        if (m23.a.compareTo(se8Var20) <= 0) {
                            Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) we8Var.b());
                        }
                        break;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) we8Var.b());
                        break;
                    default:
                        qp3.c();
                        break;
                }
                break;
            default:
                qp3.c();
                break;
        }
    }

    public static final Object x(zmb zmbVar, String str, la3 la3Var) {
        Object objD = zmbVar.d(str, new tse(2, null, (byte) 17), la3Var);
        return objD == jc3.q ? objD : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005e  */
    /* JADX WARN: Code duplicated, block: B:18:0x0062  */
    /* JADX WARN: Code duplicated, block: B:20:0x0087 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0088  */
    /* JADX WARN: Code duplicated, block: B:24:0x009e  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0088 -> B:22:0x0095). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object y(java.util.ArrayList r17, int r18, boolean r19, int r20, defpackage.vt5 r21, defpackage.la3 r22) {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ayc.y(java.util.ArrayList, int, boolean, int, vt5, la3):java.lang.Object");
    }

    public static final b3b z(pbd pbdVar) {
        Integer numG0;
        Integer numG1;
        Integer numG2;
        Integer numG3;
        ubd ubdVar = pbdVar.c;
        String strA = ubdVar.a("X-Pagination-Page");
        int iIntValue = 1;
        int iIntValue2 = (strA == null || (numG3 = edg.G0(10, strA)) == null) ? 1 : numG3.intValue();
        String strA2 = ubdVar.a("X-Pagination-Limit");
        int iIntValue3 = (strA2 == null || (numG2 = edg.G0(10, strA2)) == null) ? 30 : numG2.intValue();
        String strA3 = ubdVar.a("X-Pagination-Page-Count");
        if (strA3 != null && (numG1 = edg.G0(10, strA3)) != null) {
            iIntValue = numG1.intValue();
        }
        String strA4 = ubdVar.a("X-Pagination-Item-Count");
        return new b3b(iIntValue2, iIntValue3, iIntValue, (strA4 == null || (numG0 = edg.G0(10, strA4)) == null) ? 0 : numG0.intValue());
    }

    public final Object C(int i) {
        t67 t67VarC = E().c(i);
        return t67VarC.c.a().j(Integer.valueOf(i - t67VarC.a));
    }

    public abstract px6 E();

    public final Object F(int i) {
        Object objJ;
        t67 t67VarC = E().c(i);
        int i2 = i - t67VarC.a;
        gt5 key = t67VarC.c.getKey();
        return (key == null || (objJ = key.j(Integer.valueOf(i2))) == null) ? new hx3(i) : objJ;
    }

    public abstract View R(int i);

    public abstract boolean T();
}
