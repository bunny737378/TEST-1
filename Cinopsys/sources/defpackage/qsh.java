package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.style.TtsSpan;
import com.cinopsys.movieshows.R;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class qsh {
    public static jw6 a;
    public static jw6 b;

    /* JADX WARN: Code duplicated, block: B:94:0x01a3 A[Catch: all -> 0x01e7, TRY_LEAVE, TryCatch #2 {all -> 0x01e7, blocks: (B:3:0x000d, B:5:0x001b, B:6:0x0023, B:16:0x007a, B:18:0x0084, B:65:0x0148, B:62:0x0142, B:66:0x0149, B:94:0x01a3, B:97:0x01b0, B:92:0x019e, B:101:0x01b8, B:103:0x01c2, B:104:0x01c9, B:106:0x01cb, B:107:0x01ce, B:109:0x01d1, B:110:0x01e6, B:59:0x013d, B:7:0x002c, B:9:0x0035, B:15:0x005b, B:99:0x01b2, B:100:0x01b7, B:19:0x008d, B:21:0x0096, B:24:0x00a7, B:49:0x012b, B:46:0x0125, B:51:0x012e, B:52:0x0133, B:89:0x0199), top: B:124:0x000d, inners: #0, #4, #11, #12 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01b0 A[Catch: all -> 0x01e7, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x01e7, blocks: (B:3:0x000d, B:5:0x001b, B:6:0x0023, B:16:0x007a, B:18:0x0084, B:65:0x0148, B:62:0x0142, B:66:0x0149, B:94:0x01a3, B:97:0x01b0, B:92:0x019e, B:101:0x01b8, B:103:0x01c2, B:104:0x01c9, B:106:0x01cb, B:107:0x01ce, B:109:0x01d1, B:110:0x01e6, B:59:0x013d, B:7:0x002c, B:9:0x0035, B:15:0x005b, B:99:0x01b2, B:100:0x01b7, B:19:0x008d, B:21:0x0096, B:24:0x00a7, B:49:0x012b, B:46:0x0125, B:51:0x012e, B:52:0x0133, B:89:0x0199), top: B:124:0x000d, inners: #0, #4, #11, #12 }] */
    public static final ghk A(p6b p6bVar, mb5 mb5Var, gt5 gt5Var) {
        qyc qycVar;
        Throwable th;
        Throwable th2;
        Throwable th3;
        mb5Var.getClass();
        uc7 uc7VarZ = mb5Var.z(p6bVar);
        try {
            long size = uc7VarZ.size();
            long j = size - 22;
            long j2 = 0;
            if (j < 0) {
                throw new IOException("not a zip: size=" + uc7VarZ.size());
            }
            long jMax = Math.max(size - 65558, 0L);
            do {
                qyc qycVar2 = new qyc(uc7VarZ.c(j));
                try {
                    if (qycVar2.m() == 101010256) {
                        int iV = qycVar2.v() & 65535;
                        int iV2 = qycVar2.v() & 65535;
                        long jV = qycVar2.v() & 65535;
                        if (jV != (qycVar2.v() & 65535) || iV != 0 || iV2 != 0) {
                            throw new IOException("unsupported zip: spanned");
                        }
                        qycVar2.B(4L);
                        long jM = ((long) qycVar2.m()) & 4294967295L;
                        int iV3 = qycVar2.v() & 65535;
                        zs4 zs4Var = new zs4(iV3, jV, jM);
                        qycVar2.w(iV3);
                        qycVar2.close();
                        long j3 = j - 20;
                        if (j3 > 0) {
                            qyc qycVar3 = new qyc(uc7VarZ.c(j3));
                            try {
                                if (qycVar3.m() == 117853008) {
                                    int iM = qycVar3.m();
                                    long jP = qycVar3.p();
                                    if (qycVar3.m() != 1 || iM != 0) {
                                        throw new IOException("unsupported zip: spanned");
                                    }
                                    qyc qycVar4 = new qyc(uc7VarZ.c(jP));
                                    try {
                                        int iM2 = qycVar4.m();
                                        if (iM2 != 101075792) {
                                            throw new IOException("bad zip: expected " + l(101075792) + " but was " + l(iM2));
                                        }
                                        qycVar4.B(12L);
                                        int iM3 = qycVar4.m();
                                        int iM4 = qycVar4.m();
                                        long jP2 = qycVar4.p();
                                        if (jP2 != qycVar4.p() || iM3 != 0 || iM4 != 0) {
                                            throw new IOException("unsupported zip: spanned");
                                        }
                                        qycVar4.B(8L);
                                        zs4 zs4Var2 = new zs4(iV3, jP2, qycVar4.p());
                                        try {
                                            qycVar4.close();
                                            th3 = null;
                                        } catch (Throwable th4) {
                                            th3 = th4;
                                        }
                                        zs4Var = zs4Var2;
                                        if (th3 != null) {
                                            throw th3;
                                        }
                                    } catch (Throwable th5) {
                                        try {
                                            qycVar4.close();
                                        } catch (Throwable th6) {
                                            gq4.G(th5, th6);
                                        }
                                        th3 = th5;
                                    }
                                }
                                try {
                                    qycVar3.close();
                                    th2 = null;
                                } catch (Throwable th7) {
                                    th2 = th7;
                                }
                            } catch (Throwable th8) {
                                try {
                                    qycVar3.close();
                                } catch (Throwable th9) {
                                    gq4.G(th8, th9);
                                }
                                th2 = th8;
                            }
                            if (th2 != null) {
                                throw th2;
                            }
                        }
                        ArrayList arrayList = new ArrayList();
                        qyc qycVar5 = new qyc(uc7VarZ.c(zs4Var.b));
                        try {
                            long j4 = zs4Var.a;
                            while (j2 < j4) {
                                fhk fhkVarB = B(qycVar5);
                                qycVar = qycVar5;
                                try {
                                    if (fhkVarB.h >= zs4Var.b) {
                                        throw new IOException("bad zip: local file header offset >= central directory offset");
                                    }
                                    if (((Boolean) gt5Var.j(fhkVarB)).booleanValue()) {
                                        arrayList.add(fhkVarB);
                                    }
                                    j2++;
                                    qycVar5 = qycVar;
                                } catch (Throwable th10) {
                                    th = th10;
                                    th = th;
                                    try {
                                        qycVar.close();
                                    } catch (Throwable th11) {
                                        gq4.G(th, th11);
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    ghk ghkVar = new ghk(p6bVar, mb5Var, h(arrayList));
                                    try {
                                        uc7VarZ.close();
                                    } catch (Throwable unused) {
                                    }
                                    return ghkVar;
                                }
                            }
                            try {
                                qycVar5.close();
                                th = null;
                            } catch (Throwable th12) {
                                th = th12;
                            }
                        } catch (Throwable th13) {
                            th = th13;
                            qycVar = qycVar5;
                        }
                        if (th == null) {
                            throw th;
                        }
                        ghk ghkVar2 = new ghk(p6bVar, mb5Var, h(arrayList));
                        uc7VarZ.close();
                        return ghkVar2;
                    }
                    qycVar2.close();
                    j--;
                } catch (Throwable th14) {
                    qycVar2.close();
                    throw th14;
                }
            } while (j >= jMax);
            throw new IOException("not a zip: end of central directory signature not found");
        } catch (Throwable th15) {
            if (uc7VarZ == null) {
                throw th15;
            }
            try {
                uc7VarZ.close();
                throw th15;
            } catch (Throwable th16) {
                gq4.G(th15, th16);
                throw th15;
            }
        }
    }

    public static final fhk B(qyc qycVar) throws IOException {
        int iM = qycVar.m();
        if (iM != 33639248) {
            throw new IOException("bad zip: expected " + l(33639248) + " but was " + l(iM));
        }
        qycVar.B(4L);
        short sV = qycVar.v();
        int i = sV & 65535;
        if ((sV & 1) != 0) {
            w46.k("unsupported zip: general purpose bit flag=".concat(l(i)));
            return null;
        }
        int iV = qycVar.v() & 65535;
        int iV2 = qycVar.v() & 65535;
        int iV3 = qycVar.v() & 65535;
        long jM = ((long) qycVar.m()) & 4294967295L;
        n1d n1dVar = new n1d();
        n1dVar.q = ((long) qycVar.m()) & 4294967295L;
        n1d n1dVar2 = new n1d();
        n1dVar2.q = ((long) qycVar.m()) & 4294967295L;
        int iV4 = qycVar.v() & 65535;
        int iV5 = qycVar.v() & 65535;
        int iV6 = qycVar.v() & 65535;
        qycVar.B(8L);
        n1d n1dVar3 = new n1d();
        n1dVar3.q = ((long) qycVar.m()) & 4294967295L;
        String strW = qycVar.w(iV4);
        if (xcg.L0(strW, (char) 0)) {
            w46.k("bad zip: filename contains 0x00");
            return null;
        }
        long j = n1dVar2.q == 4294967295L ? 8L : 0L;
        if (n1dVar.q == 4294967295L) {
            j += 8;
        }
        if (n1dVar3.q == 4294967295L) {
            j += 8;
        }
        long j2 = j;
        o1d o1dVar = new o1d();
        o1d o1dVar2 = new o1d();
        o1d o1dVar3 = new o1d();
        j1d j1dVar = new j1d();
        C(qycVar, iV5, new ur3(j1dVar, j2, n1dVar2, qycVar, n1dVar, n1dVar3, o1dVar, o1dVar2, o1dVar3));
        if (j2 > 0 && !j1dVar.q) {
            w46.k("bad zip: zip64 extra required but absent");
            return null;
        }
        String strW2 = qycVar.w(iV6);
        String str = p6b.t;
        return new fhk(bg2.m("/").e(strW), edg.w0(strW, "/", false), strW2, jM, n1dVar.q, n1dVar2.q, iV, n1dVar3.q, iV3, iV2, (Long) o1dVar.q, (Long) o1dVar2.q, (Long) o1dVar3.q, 57344);
    }

    public static final void C(qyc qycVar, int i, ut5 ut5Var) throws IOException {
        dp1 dp1Var = qycVar.t;
        long j = i;
        while (j != 0) {
            if (j < 4) {
                w46.k("bad zip: truncated header in extra field");
                return;
            }
            int iV = qycVar.v() & 65535;
            long jV = ((long) qycVar.v()) & 65535;
            long j2 = j - 4;
            if (j2 < jV) {
                w46.k("bad zip: truncated value in extra field");
                return;
            }
            qycVar.a0(jV);
            long j3 = dp1Var.t;
            ut5Var.p(Integer.valueOf(iV), Long.valueOf(jV));
            long j4 = (dp1Var.t + jV) - j3;
            if (j4 < 0) {
                w46.k(bjb.C(iV, "unsupported zip: too many bytes processed for "));
                return;
            } else {
                if (j4 > 0) {
                    dp1Var.R(j4);
                }
                j = j2 - jV;
            }
        }
    }

    public static final fhk D(qyc qycVar, fhk fhkVar) throws IOException {
        int iM = qycVar.m();
        if (iM != 67324752) {
            throw new IOException("bad zip: expected " + l(67324752) + " but was " + l(iM));
        }
        qycVar.B(2L);
        short sV = qycVar.v();
        int i = sV & 65535;
        if ((sV & 1) != 0) {
            w46.k("unsupported zip: general purpose bit flag=".concat(l(i)));
            return null;
        }
        qycVar.B(18L);
        long jV = ((long) qycVar.v()) & 65535;
        int iV = qycVar.v() & 65535;
        qycVar.B(jV);
        if (fhkVar == null) {
            qycVar.B(iV);
            return null;
        }
        o1d o1dVar = new o1d();
        o1d o1dVar2 = new o1d();
        o1d o1dVar3 = new o1d();
        C(qycVar, iV, new hhk(qycVar, o1dVar, o1dVar2, o1dVar3));
        return new fhk(fhkVar.a, fhkVar.b, fhkVar.c, fhkVar.d, fhkVar.e, fhkVar.f, fhkVar.g, fhkVar.h, fhkVar.i, fhkVar.j, fhkVar.k, fhkVar.l, fhkVar.m, (Integer) o1dVar.q, (Integer) o1dVar2.q, (Integer) o1dVar3.q);
    }

    public static final osh E(uu5 uu5Var) {
        byte b2 = 0;
        Object[] objArr = new Object[0];
        Object objT = uu5Var.T();
        if (objT == a13.a) {
            objT = new psh(b2);
            uu5Var.t0(objT);
        }
        return (osh) bf3.Y(objArr, osh.b, (et5) objT, uu5Var, 384);
    }

    public static final String F(int i, String str) {
        int iT0;
        if (str.length() >= i + 12) {
            int i2 = 0;
            if (xcg.L0("+-", str.charAt(0)) && (iT0 = xcg.T0(str, '-', 1, 4)) >= 12) {
                while (true) {
                    int i3 = i2 + 1;
                    if (str.charAt(i3) != '0') {
                        break;
                    }
                    i2 = i3;
                }
                if (iT0 - i2 < 12) {
                    return xcg.g1(1, iT0 - 10, str).toString();
                }
            }
        }
        return str;
    }

    public static final String G(String str) {
        str.getClass();
        return F(6, str);
    }

    public static final String H(String str) {
        str.getClass();
        return F(12, str);
    }

    public static Type I(List list, TypeVariable typeVariable) {
        Type typeI;
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            Class cls = (Class) genericDeclaration;
            int size = list.size();
            ParameterizedType parameterizedTypeN = null;
            while (parameterizedTypeN == null) {
                size--;
                if (size >= 0) {
                    parameterizedTypeN = n((Type) list.get(size), cls);
                }
            }
            TypeVariable[] typeParameters = cls.getTypeParameters();
            int i = 0;
            while (i < typeParameters.length && !typeParameters[i].equals(typeVariable)) {
                i++;
            }
            Type type = parameterizedTypeN.getActualTypeArguments()[i];
            return (!(type instanceof TypeVariable) || (typeI = I(list, (TypeVariable) type)) == null) ? type : typeI;
        }
        return null;
    }

    public static Object J(Collection collection, Class cls) {
        if (!cls.isPrimitive()) {
            return collection.toArray((Object[]) Array.newInstance((Class<?>) cls, collection.size()));
        }
        Object objNewInstance = Array.newInstance((Class<?>) cls, collection.size());
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            Array.set(objNewInstance, i, it.next());
            i++;
        }
        return objNewInstance;
    }

    public static final rti K(yth ythVar, String str) {
        String str2;
        Integer num;
        Integer num2;
        ythVar.getClass();
        str.getClass();
        long j = ythVar.a;
        long j2 = ythVar.e;
        String str3 = ythVar.b;
        boolean z = ythVar.c;
        boolean z2 = ythVar.d;
        Integer num3 = ythVar.j;
        int i = ythVar.i;
        int i2 = ythVar.h;
        String str4 = ythVar.k;
        String str5 = ythVar.g;
        if (str5 == null) {
            str5 = str;
        }
        euh euhVar = ythVar.n;
        if (euhVar != null) {
            String str6 = euhVar.a;
            Integer num4 = euhVar.b;
            num2 = euhVar.c;
            str2 = str6;
            num = num4;
        } else {
            str2 = null;
            num = null;
            num2 = null;
        }
        return new rti(j, j2, str3, z, z2, num3, i, i2, str4, str, str5, "", 0L, null, null, null, null, null, null, null, null, null, null, null, str2, num, num2, 16769024);
    }

    public static final rti L(uti utiVar) {
        String str;
        rei reiVar;
        Integer num;
        Integer num2;
        utiVar.getClass();
        yth ythVar = utiVar.g;
        String str2 = null;
        if (ythVar != null && (str = ythVar.f) != null) {
            rti rtiVarK = K(ythVar, str);
            ixh ixhVar = utiVar.e;
            b9i b9iVar = utiVar.d;
            l1i l1iVar = utiVar.b;
            nzh nzhVar = utiVar.f;
            hai haiVar = utiVar.c;
            if (l1iVar != null) {
                yyh yyhVar = l1iVar.c;
                long j = yyhVar.a;
                String str3 = l1iVar.a;
                Integer num3 = l1iVar.b;
                Integer num4 = yyhVar.d;
                bzh bzhVar = l1iVar.u;
                return rti.a(rtiVarK, "movie", j, str3, num3, num4, null, null, null, null, null, null, null, bzhVar != null ? bzhVar.b() : null, 125765631);
            }
            if (ixhVar != null) {
                if (haiVar != null && (num2 = ixhVar.d.a) != null) {
                    long jIntValue = num2.intValue();
                    String str4 = haiVar.a;
                    Integer num5 = haiVar.b;
                    yyh yyhVar2 = haiVar.c;
                    Integer num6 = yyhVar2.d;
                    Long lValueOf = Long.valueOf(yyhVar2.a);
                    String str5 = haiVar.a;
                    Integer numValueOf = Integer.valueOf(ixhVar.a);
                    Integer numValueOf2 = Integer.valueOf(ixhVar.b);
                    String str6 = ixhVar.c;
                    bzh bzhVar2 = haiVar.u;
                    return rti.a(rtiVarK, "episode", jIntValue, str4, num5, num6, lValueOf, str5, numValueOf, numValueOf2, str6, null, null, bzhVar2 != null ? bzhVar2.b() : null, 123734015);
                }
            } else if (b9iVar != null) {
                if (haiVar != null && (num = b9iVar.b.a) != null) {
                    long jIntValue2 = num.intValue();
                    String str7 = haiVar.a;
                    Integer num7 = haiVar.b;
                    yyh yyhVar3 = haiVar.c;
                    Integer num8 = yyhVar3.d;
                    Long lValueOf2 = Long.valueOf(yyhVar3.a);
                    String str8 = haiVar.a;
                    Integer numValueOf3 = Integer.valueOf(b9iVar.a);
                    bzh bzhVar3 = haiVar.u;
                    return rti.a(rtiVarK, "season", jIntValue2, str7, num7, num8, lValueOf2, str8, numValueOf3, null, null, null, null, bzhVar3 != null ? bzhVar3.b() : null, 125306879);
                }
            } else {
                if (nzhVar != null) {
                    xzh xzhVar = nzhVar.o;
                    long j2 = xzhVar.a;
                    String str9 = nzhVar.a;
                    String str10 = xzhVar.b;
                    oei oeiVar = nzhVar.p;
                    if (oeiVar != null && (reiVar = oeiVar.h) != null) {
                        str2 = reiVar.a;
                    }
                    return rti.a(rtiVarK, "list", j2, str9, null, null, null, null, null, null, null, str10, str2, null, 127911935);
                }
                if (haiVar != null) {
                    yyh yyhVar4 = haiVar.c;
                    long j3 = yyhVar4.a;
                    String str11 = haiVar.a;
                    Integer num9 = haiVar.b;
                    Integer num10 = yyhVar4.d;
                    bzh bzhVar4 = haiVar.u;
                    return rti.a(rtiVarK, "show", j3, str11, num9, num10, null, null, null, null, null, null, null, bzhVar4 != null ? bzhVar4.b() : null, 125765631);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0008, code lost:
    
        if ((r2 instanceof defpackage.e74) != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.gj7 M(defpackage.u74 r2) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto Lb
            boolean r2 = r2 instanceof defpackage.e74
            if (r2 == 0) goto L18
            goto L26
        Lb:
            java.util.Map r0 = defpackage.rj7.a
            boolean r0 = r2 instanceof defpackage.d74
            if (r0 == 0) goto L14
            gj7 r2 = defpackage.gj7.t
            return r2
        L14:
            boolean r0 = r2 instanceof defpackage.o74
            if (r0 == 0) goto L1b
        L18:
            gj7 r2 = defpackage.gj7.u
            return r2
        L1b:
            boolean r0 = r2 instanceof defpackage.f74
            if (r0 == 0) goto L22
            gj7 r2 = defpackage.gj7.v
            return r2
        L22:
            boolean r2 = r2 instanceof defpackage.e74
            if (r2 == 0) goto L29
        L26:
            gj7 r2 = defpackage.gj7.w
            return r2
        L29:
            java.lang.String r2 = "After resolution, no other type should be present"
            defpackage.ds.r(r2)
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qsh.M(u74):gj7");
    }

    public static final pj7 N(int i) {
        if (i == 0) {
            return pj7.t;
        }
        if (i == 1) {
            return pj7.u;
        }
        if (i == 2) {
            return pj7.v;
        }
        vbd.n("unknown vertical alignment ", sm.b(i));
        return null;
    }

    public static final hj7 O(int i) {
        if (i == 0) {
            return hj7.t;
        }
        if (i == 1) {
            return hj7.u;
        }
        if (i == 2) {
            return hj7.v;
        }
        vbd.n("unknown horizontal alignment ", qm.b(i));
        return null;
    }

    public static final TtsSpan P(wxi wxiVar) {
        if (wxiVar instanceof wxi) {
            return new TtsSpan.VerbatimBuilder(wxiVar.b).build();
        }
        qp3.c();
        return null;
    }

    public static int Q(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i != 3) {
            return i != 4 ? 0 : 5;
        }
        return 4;
    }

    public static int R(wuk wukVar) {
        Iterator it = wukVar.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    public static Bundle S(nyk nykVar, m4l m4lVar) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("REQUEST_METADATA", nykVar.b());
        bundle.putByteArray("REQUEST_PARAMS", m4lVar.b());
        return bundle;
    }

    public static /* synthetic */ boolean T(byte b2) {
        return b2 >= 0;
    }

    public static boolean U(cyk cykVar) {
        cfl cflVar = dfl.a;
        cflVar.getClass();
        cykVar.getClass();
        String str = (String) cflVar.a.computeIfAbsent("tiktok_systrace", bfl.a);
        if (str.isEmpty()) {
            return false;
        }
        return str.equals("true");
    }

    public static nyk V(Context context, String str) {
        String strValueOf;
        myk mykVarQ = nyk.q();
        mykVarQ.b();
        nyk.u((nyk) mykVarQ.t);
        mykVarQ.b();
        nyk.v((nyk) mykVarQ.t);
        String packageName = context.getPackageName();
        mykVarQ.b();
        nyk.s((nyk) mykVarQ.t, packageName);
        mykVarQ.b();
        nyk.t((nyk) mykVarQ.t, str);
        try {
            strValueOf = String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException unused) {
            nuk.h("DelegationApiParamsBuilder", "No version code is found!");
            strValueOf = null;
        }
        if (strValueOf != null) {
            mykVarQ.b();
            nyk.r((nyk) mykVarQ.t, strValueOf);
        }
        return (nyk) mykVarQ.a();
    }

    public static void W(byte b2, byte b3, char[] cArr, int i) throws vok {
        if (b2 < -62 || Z(b3)) {
            vbd.v("Protocol message had invalid UTF-8.");
        } else {
            cArr[i] = (char) (((b2 & 31) << 6) | (b3 & 63));
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:11:0x0015  */
    /* JADX WARN: Code duplicated, block: B:12:0x0016 A[PHI: r2
      0x0016: PHI (r2v3 byte) = (r2v2 byte), (r2v9 byte) binds: [B:9:0x0011, B:11:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x001c  */
    public static void X(byte b2, byte b3, byte b4, char[] cArr, int i) throws vok {
        if (!Z(b3)) {
            if (b2 != -32) {
                if (b2 != -19) {
                    if (!Z(b4)) {
                        cArr[i] = (char) (((b2 & 15) << 12) | ((b3 & 63) << 6) | (b4 & 63));
                        return;
                    }
                } else if (b3 < -96) {
                    b2 = -19;
                    if (!Z(b4)) {
                        cArr[i] = (char) (((b2 & 15) << 12) | ((b3 & 63) << 6) | (b4 & 63));
                        return;
                    }
                }
            } else if (b3 >= -96) {
                b2 = -32;
                if (b2 != -19) {
                    if (!Z(b4)) {
                        cArr[i] = (char) (((b2 & 15) << 12) | ((b3 & 63) << 6) | (b4 & 63));
                        return;
                    }
                } else if (b3 < -96) {
                    b2 = -19;
                    if (!Z(b4)) {
                        cArr[i] = (char) (((b2 & 15) << 12) | ((b3 & 63) << 6) | (b4 & 63));
                        return;
                    }
                }
            }
        }
        vbd.v("Protocol message had invalid UTF-8.");
    }

    public static void Y(byte b2, byte b3, byte b4, byte b5, char[] cArr, int i) throws vok {
        if (!Z(b3)) {
            if ((((b3 + 112) + (b2 << 28)) >> 30) == 0 && !Z(b4) && !Z(b5)) {
                int i2 = ((b2 & 7) << 18) | ((b3 & 63) << 12) | ((b4 & 63) << 6) | (b5 & 63);
                cArr[i] = (char) ((i2 >>> 10) + 55232);
                cArr[i + 1] = (char) ((i2 & 1023) + 56320);
                return;
            }
        }
        vbd.v("Protocol message had invalid UTF-8.");
    }

    public static boolean Z(byte b2) {
        return b2 > -65;
    }

    public static final long a(float f, float f2) {
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
    }

    public static final void b(snh snhVar, et5 et5Var, uu5 uu5Var, int i) {
        boolean z;
        uu5Var.k0(-1300490130);
        int i2 = i | (uu5Var.i(snhVar) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16);
        byte b2 = 18;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tb2.g(uu5Var);
            }
            ea6 ea6Var = (ea6) objT;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarT = ttf.t(pr9Var, 220.0f);
            boolean zA = snhVar.a();
            String str = snhVar.c;
            boolean z2 = zA && !xcg.X0(str);
            boolean z3 = (i2 & 112) == 32;
            Object objT2 = uu5Var.T();
            if (z3 || objT2 == jy1Var) {
                objT2 = new c4c(et5Var, b2);
                uu5Var.t0(objT2);
            }
            sr9 sr9VarQ = ayc.q(sr9VarT, z2, null, null, (et5) objT2, 14);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarQ);
            u03.d.getClass();
            uu5Var.m0();
            boolean z4 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z4) {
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
            sr9 sr9VarW = v76.w(b3.h(8.0f, 8.0f, 8.0f, 8.0f, d26.f(1.7777778f, ttf.f(pr9Var, 1.0f), false)), wl2.c(0.5f, ((pl8) uu5Var.k(sl8.a)).a.r), qt.e);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarW);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            String strP = snhVar.a() ? lra.p("https://img.youtube.com/vi/", str, "/hqdefault.jpg") : null;
            if (strP == null) {
                uu5Var.i0(676611621);
                uu5Var.r(false);
                z = false;
            } else {
                uu5Var.i0(676611622);
                hv6 hv6Var = new hv6((Context) uu5Var.k(st.b));
                hv6Var.c = strP;
                qgl.a(hv6Var.a(), ual.d0(R.string.cd_video_thumbnail, uu5Var), d26.B(ttf.d(pr9Var, 1.0f), ea6Var, 0.0f, 6), s73.a, uu5Var, 1573248, 1976);
                z = false;
                uu5Var.r(false);
            }
            boolean z5 = z;
            gjg.a(ttf.p(yn1.a.a(pr9Var, xe8.y), 48.0f), khd.a, wl2.c(0.55f, -72057594037927936L), -4294967296L, 0.0f, 0.0f, null, wpa.x0, uu5Var, 12586368, 112);
            String str2 = snhVar.b;
            if (str2 == null || xcg.X0(str2)) {
                str2 = null;
            }
            if (str2 == null) {
                uu5Var.i0(677721328);
            } else {
                uu5Var.i0(677721329);
                tk1.a(str2, ea6Var, uu5Var, 390);
            }
            uu5Var.r(z5);
            uu5Var.r(true);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d9h(snhVar, et5Var, i, (byte) 8);
        }
    }

    public static final void c(int i, uu5 uu5Var) {
        uu5Var.k0(1766271655);
        if (uu5Var.Y(i & 1, i != 0)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarT = ttf.t(pr9Var, 220.0f);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarT);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, bo2VarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            tn1.a(0, uu5Var, v76.w(b3.h(8.0f, 8.0f, 8.0f, 8.0f, d26.f(1.7777778f, ttf.f(pr9Var, 1.0f), false)), wl2.c(0.5f, ((pl8) uu5Var.k(sl8.a)).a.r), qt.e));
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new r8g(i, (byte) 22);
        }
    }

    public static final void d(final v2 v2Var, final boolean z, final gt5 gt5Var, sr9 sr9Var, uu5 uu5Var, final int i) {
        uu5 uu5Var2;
        final sr9 sr9Var2;
        v2Var.getClass();
        gt5Var.getClass();
        uu5Var.k0(-31071803);
        int i2 = (uu5Var.i(v2Var) ? 4 : 2) | i | (uu5Var.h(z) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128) | 3072;
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            final pr9 pr9Var = pr9.q;
            if (!z && v2Var.isEmpty()) {
                f0d f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    final byte b2 = 0;
                    f0dVarW.d = new ut5(v2Var, z, gt5Var, pr9Var, i, b2) { // from class: qyi
                        public final /* synthetic */ byte q;
                        public final /* synthetic */ v2 t;
                        public final /* synthetic */ boolean u;
                        public final /* synthetic */ gt5 v;
                        public final /* synthetic */ sr9 w;

                        {
                            this.q = b2;
                        }

                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b3 = this.q;
                            woi woiVar = woi.a;
                            switch (b3) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(1);
                                    qsh.d(this.t, this.u, this.v, this.w, (uu5) obj, iK);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iK2 = nal.K(1);
                                    qsh.d(this.t, this.u, this.v, this.w, (uu5) obj, iK2);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    return;
                }
                return;
            }
            uu5Var2 = uu5Var;
            jz1.e("videos", ual.d0(R.string.videos, uu5Var), pr9Var, Integer.valueOf(v2Var.b()), null, ul8.N(-47192734, new t31(z, (Object) v2Var, (Object) gt5Var, (byte) 8), uu5Var), uu5Var2, 196998, 16);
            sr9Var2 = pr9Var;
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW2 = uu5Var2.w();
        if (f0dVarW2 != null) {
            final byte b3 = 1;
            f0dVarW2.d = new ut5(v2Var, z, gt5Var, sr9Var2, i, b3) { // from class: qyi
                public final /* synthetic */ byte q;
                public final /* synthetic */ v2 t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ gt5 v;
                public final /* synthetic */ sr9 w;

                {
                    this.q = b3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    switch (b4) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(1);
                            qsh.d(this.t, this.u, this.v, this.w, (uu5) obj, iK);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(1);
                            qsh.d(this.t, this.u, this.v, this.w, (uu5) obj, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
        }
    }

    public static final sk5 e(rxh rxhVar) {
        return new sk5(rxhVar.a, rxhVar.b, c2i.D(rxhVar.c));
    }

    public static final y3a f(y3a y3aVar) {
        if (y3aVar.i()) {
            y3a y3aVar2 = cod.b;
            y3aVar2.getClass();
            return y3aVar2;
        }
        y3a y3aVar3 = new y3a(y3aVar.e);
        y3aVar3.j(y3aVar);
        return y3aVar3;
    }

    public static final List g(List list, m9c m9cVar, i1g i1gVar, boolean z) {
        Comparator qc5Var;
        list.getClass();
        m9cVar.getClass();
        i1gVar.getClass();
        byte b2 = 4;
        switch (m9cVar.ordinal()) {
            case 0:
                qc5Var = new qc5(b2, z);
                break;
            case 1:
                qc5Var = new y8f((byte) 29);
                break;
            case 2:
                qc5Var = new i7j((byte) 0);
                break;
            case 3:
                qc5Var = new i7j((byte) 1);
                break;
            case 4:
                qc5Var = new i7j((byte) 2);
                break;
            case 5:
            case 6:
                return list;
            case 7:
                qc5Var = new i7j((byte) 3);
                break;
            case 8:
                qc5Var = new i7j(b2);
                break;
            case 9:
                List listB1 = ql2.B1(list);
                Collections.shuffle(listB1);
                return listB1;
            default:
                qp3.c();
                return null;
        }
        if (i1gVar != i1g.q) {
            return ql2.n1(list, qc5Var);
        }
        Comparator comparatorReversed = qc5Var.reversed();
        comparatorReversed.getClass();
        return ql2.n1(list, comparatorReversed);
    }

    public static final LinkedHashMap h(ArrayList arrayList) {
        String str = p6b.t;
        p6b p6bVarM = bg2.m("/");
        k3b[] k3bVarArr = {new k3b(p6bVarM, new fhk(p6bVarM, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(kk8.Q(1));
        jk8.Y(linkedHashMap, k3bVarArr);
        for (fhk fhkVar : ql2.n1(arrayList, new i7j((byte) 12))) {
            if (((fhk) linkedHashMap.put(fhkVar.a, fhkVar)) == null) {
                while (true) {
                    p6b p6bVar = fhkVar.a;
                    p6b p6bVarC = p6bVar.c();
                    if (p6bVarC == null) {
                        break;
                    }
                    fhk fhkVar2 = (fhk) linkedHashMap.get(p6bVarC);
                    if (fhkVar2 != null) {
                        fhkVar2.q.add(p6bVar);
                        break;
                    }
                    fhk fhkVar3 = new fhk(p6bVarC, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532);
                    linkedHashMap.put(p6bVarC, fhkVar3);
                    fhkVar3.q.add(p6bVar);
                    fhkVar = fhkVar3;
                }
            }
        }
        return linkedHashMap;
    }

    public static final nj7 i(on4 on4Var) {
        oj7 oj7Var;
        fj7 fj7Var;
        mj7 mj7VarO = nj7.o();
        if (on4Var instanceof pn4) {
            oj7Var = oj7.v;
        } else if (on4Var instanceof xn4) {
            oj7Var = q7b.V(((xn4) on4Var).d) ? oj7.E : oj7.t;
        } else if (on4Var instanceof rn4) {
            oj7Var = q7b.V(((rn4) on4Var).d) ? oj7.F : oj7.u;
        } else if (on4Var instanceof ao4) {
            oj7Var = oj7.w;
        } else if (on4Var instanceof vn4) {
            oj7Var = oj7.y;
        } else if (on4Var instanceof un4) {
            oj7Var = oj7.x;
        } else if (on4Var instanceof zn4) {
            oj7Var = oj7.z;
        } else if (on4Var instanceof tn4) {
            oj7Var = oj7.B;
        } else if (on4Var instanceof wn4) {
            oj7Var = oj7.C;
        } else if (on4Var instanceof qn4) {
            oj7Var = oj7.D;
        } else if (on4Var instanceof c5d) {
            oj7Var = oj7.A;
        } else {
            if (!(on4Var instanceof yn4)) {
                fn2.f("Unknown element type ", on4Var.getClass().getCanonicalName());
                return null;
            }
            oj7Var = oj7.G;
        }
        mj7VarO.d();
        ((nj7) mj7VarO.t).x(oj7Var);
        u8k u8kVar = (u8k) on4Var.b().a(av6.P, null);
        u74 u74Var = o74.a;
        gj7 gj7VarM = M(u8kVar != null ? u8kVar.a : u74Var);
        mj7VarO.d();
        ((nj7) mj7VarO.t).z(gj7VarM);
        nb6 nb6Var = (nb6) on4Var.b().a(av6.Q, null);
        if (nb6Var != null) {
            u74Var = nb6Var.a;
        }
        gj7 gj7VarM2 = M(u74Var);
        mj7VarO.d();
        ((nj7) mj7VarO.t).t(gj7VarM2);
        int i = 0;
        boolean z = on4Var.b().a(av6.N, null) != null;
        mj7VarO.d();
        ((nj7) mj7VarO.t).p(z);
        if (on4Var.b().a(av6.O, null) != null) {
            mj7VarO.d();
            ((nj7) mj7VarO.t).v();
        }
        if (on4Var instanceof tn4) {
            tn4 tn4Var = (tn4) on4Var;
            int i2 = tn4Var.e;
            if (i2 == 1) {
                fj7Var = fj7.t;
            } else if (i2 == 0) {
                fj7Var = fj7.u;
            } else {
                if (i2 != 2) {
                    vbd.n("Unknown content scale ", t73.a(tn4Var.e));
                    return null;
                }
                fj7Var = fj7.v;
            }
            mj7VarO.d();
            ((nj7) mj7VarO.t).w(fj7Var);
            boolean z2 = !lt4.J(tn4Var);
            mj7VarO.d();
            ((nj7) mj7VarO.t).s(z2);
            boolean z3 = tn4Var.c != null;
            mj7VarO.d();
            ((nj7) mj7VarO.t).r(z3);
            boolean z4 = tn4Var.d != null;
            mj7VarO.d();
            ((nj7) mj7VarO.t).q(z4);
        } else if (on4Var instanceof rn4) {
            hj7 hj7VarO = O(((rn4) on4Var).f);
            mj7VarO.d();
            ((nj7) mj7VarO.t).u(hj7VarO);
        } else if (on4Var instanceof xn4) {
            pj7 pj7VarN = N(((xn4) on4Var).f);
            mj7VarO.d();
            ((nj7) mj7VarO.t).y(pj7VarN);
        } else if (on4Var instanceof pn4) {
            pn4 pn4Var = (pn4) on4Var;
            hj7 hj7VarO2 = O(pn4Var.e.a);
            mj7VarO.d();
            ((nj7) mj7VarO.t).u(hj7VarO2);
            pj7 pj7VarN2 = N(pn4Var.e.b);
            mj7VarO.d();
            ((nj7) mj7VarO.t).y(pj7VarN2);
        } else if (on4Var instanceof un4) {
            hj7 hj7VarO3 = O(((un4) on4Var).e);
            mj7VarO.d();
            ((nj7) mj7VarO.t).u(hj7VarO3);
        }
        if ((on4Var instanceof bo4) && !(on4Var instanceof un4)) {
            ArrayList arrayList = ((bo4) on4Var).c;
            ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                arrayList2.add(i((on4) obj));
            }
            mj7VarO.d();
            ((nj7) mj7VarO.t).m(arrayList2);
        }
        return (nj7) mj7VarO.b();
    }

    public static Type j(Type type, Class cls, int i) {
        Type typeI;
        ParameterizedType parameterizedTypeN = n(type, cls);
        if (parameterizedTypeN == null) {
            return null;
        }
        Type type2 = parameterizedTypeN.getActualTypeArguments()[i];
        return (!(type2 instanceof TypeVariable) || (typeI = I(Arrays.asList(type), (TypeVariable) type2)) == null) ? type2 : typeI;
    }

    public static Type k(Type type) {
        return type instanceof GenericArrayType ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
    }

    public static final String l(int i) {
        jn4.y(16);
        String string = Integer.toString(i, 16);
        string.getClass();
        return "0x".concat(string);
    }

    public static Class m(List list, Type type) {
        if (type instanceof TypeVariable) {
            type = I(list, (TypeVariable) type);
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) m(list, k(type)), 0).getClass();
        }
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return (Class) ((ParameterizedType) type).getRawType();
        }
        qgl.r(type == null, "wildcard type is not supported: %s", type);
        return Object.class;
    }

    public static ParameterizedType n(Type type, Class cls) {
        Class cls2;
        if (!(type instanceof Class) && !(type instanceof ParameterizedType)) {
            return null;
        }
        while (type != null && type != Object.class) {
            if (type instanceof Class) {
                cls2 = (Class) type;
            } else {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                Class cls3 = (Class) parameterizedType.getRawType();
                if (cls3 == cls) {
                    return parameterizedType;
                }
                if (cls.isInterface()) {
                    Type[] genericInterfaces = cls3.getGenericInterfaces();
                    int length = genericInterfaces.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            Type type2 = genericInterfaces[i];
                            if (cls.isAssignableFrom(type2 instanceof Class ? (Class) type2 : (Class) ((ParameterizedType) type2).getRawType())) {
                                type = type2;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                cls2 = cls3;
            }
            type = cls2.getGenericSuperclass();
        }
        return null;
    }

    public static final jw6 o() {
        jw6 jw6Var = b;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.VisibilityOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(12.0f, 7.0f);
        q6bVarI.e(2.76f, 0.0f, 5.0f, 2.24f, 5.0f, 5.0f);
        q6bVarI.e(0.0f, 0.65f, -0.13f, 1.26f, -0.36f, 1.83f);
        q6bVarI.i(2.92f, 2.92f);
        q6bVarI.e(1.51f, -1.26f, 2.7f, -2.89f, 3.43f, -4.75f);
        q6bVarI.e(-1.73f, -4.39f, -6.0f, -7.5f, -11.0f, -7.5f);
        q6bVarI.e(-1.4f, 0.0f, -2.74f, 0.25f, -3.98f, 0.7f);
        q6bVarI.i(2.16f, 2.16f);
        q6bVarI.d(10.74f, 7.13f, 11.35f, 7.0f, 12.0f, 7.0f);
        q6bVarI.c();
        q6bVarI.j(2.0f, 4.27f);
        q6bVarI.i(2.28f, 2.28f);
        q6bVarI.i(0.46f, 0.46f);
        q6bVarI.d(3.08f, 8.3f, 1.78f, 10.02f, 1.0f, 12.0f);
        q6bVarI.e(1.73f, 4.39f, 6.0f, 7.5f, 11.0f, 7.5f);
        q6bVarI.e(1.55f, 0.0f, 3.03f, -0.3f, 4.38f, -0.84f);
        q6bVarI.i(0.42f, 0.42f);
        q6bVarI.h(19.73f, 22.0f);
        q6bVarI.h(21.0f, 20.73f);
        cg5.x(q6bVarI, 3.27f, 3.0f, 2.0f, 4.27f);
        q6bVarI.j(7.53f, 9.8f);
        q6bVarI.i(1.55f, 1.55f);
        q6bVarI.e(-0.05f, 0.21f, -0.08f, 0.43f, -0.08f, 0.65f);
        q6bVarI.e(0.0f, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
        q6bVarI.e(0.22f, 0.0f, 0.44f, -0.03f, 0.65f, -0.08f);
        q6bVarI.i(1.55f, 1.55f);
        q6bVarI.e(-0.67f, 0.33f, -1.41f, 0.53f, -2.2f, 0.53f);
        q6bVarI.e(-2.76f, 0.0f, -5.0f, -2.24f, -5.0f, -5.0f);
        q6bVarI.e(0.0f, -0.79f, 0.2f, -1.53f, 0.53f, -2.2f);
        q6bVarI.c();
        q6bVarI.j(11.84f, 9.02f);
        q6bVarI.i(3.15f, 3.15f);
        q6bVarI.i(0.02f, -0.16f);
        q6bVarI.e(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        q6bVarI.i(-0.17f, 0.01f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        b = jw6VarB;
        return jw6VarB;
    }

    public static final int p(u80 u80Var, int i) {
        int iK;
        int iK2;
        if (u80Var.g(u80Var.k(i))) {
            u80Var.c(i);
            iK = i;
            while (iK != -1 && (u80Var.j(iK) || !u80Var.g(iK))) {
                iK = u80Var.k(iK);
            }
        } else {
            u80Var.c(i);
            if (u80Var.f(i)) {
                u80Var.c(i);
                if (!((BreakIterator) u80Var.e).isBoundary(i) || u80Var.p(i) || u80Var.i(i)) {
                    iK2 = u80Var.k(i);
                    iK = iK2;
                } else {
                    iK = i;
                }
            } else if (u80Var.i(i)) {
                iK2 = u80Var.k(i);
                iK = iK2;
            } else {
                iK = -1;
            }
        }
        return iK == -1 ? i : iK;
    }

    public static final int q(u80 u80Var, int i) {
        int iN;
        int iN2;
        if (u80Var.j(u80Var.n(i))) {
            u80Var.c(i);
            iN = i;
            while (iN != -1 && (!u80Var.j(iN) || u80Var.g(iN))) {
                iN = u80Var.n(iN);
            }
        } else {
            u80Var.c(i);
            if (u80Var.i(i)) {
                u80Var.c(i);
                if (!((BreakIterator) u80Var.e).isBoundary(i) || u80Var.p(i) || u80Var.f(i)) {
                    iN2 = u80Var.n(i);
                    iN = iN2;
                } else {
                    iN = i;
                }
            } else if (u80Var.f(i)) {
                iN2 = u80Var.n(i);
                iN = iN2;
            } else {
                iN = -1;
            }
        }
        return iN == -1 ? i : iN;
    }

    public static IllegalArgumentException r(ReflectiveOperationException reflectiveOperationException, Class cls) {
        StringBuilder sb = new StringBuilder("unable to create new instance of class ");
        sb.append(cls.getName());
        ArrayList arrayList = new ArrayList();
        if (cls.isArray()) {
            arrayList.add("because it is an array");
        } else if (cls.isPrimitive()) {
            arrayList.add("because it is primitive");
        } else if (cls == Void.class) {
            arrayList.add("because it is void");
        } else {
            if (Modifier.isInterface(cls.getModifiers())) {
                arrayList.add("because it is an interface");
            } else if (Modifier.isAbstract(cls.getModifiers())) {
                arrayList.add("because it is abstract");
            }
            if (cls.getEnclosingClass() != null && !Modifier.isStatic(cls.getModifiers())) {
                arrayList.add("because it is not static");
            }
            if (Modifier.isPublic(cls.getModifiers())) {
                try {
                    cls.getConstructor(null);
                } catch (NoSuchMethodException unused) {
                    arrayList.add("because it has no accessible default constructor");
                }
            } else {
                arrayList.add("possibly because it is not public");
            }
        }
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str = (String) obj;
            if (z) {
                sb.append(" and");
            } else {
                z = true;
            }
            sb.append(" ");
            sb.append(str);
        }
        return new IllegalArgumentException(sb.toString(), reflectiveOperationException);
    }

    public static boolean s(Type type) {
        if (type instanceof GenericArrayType) {
            return true;
        }
        return (type instanceof Class) && ((Class) type).isArray();
    }

    public static final boolean t(char c) {
        return '0' <= c && c < ':';
    }

    public static boolean u(Class cls, Class cls2) {
        return cls.isAssignableFrom(cls2) || cls2.isAssignableFrom(cls);
    }

    public static Iterable v(Object obj) {
        if (obj instanceof Iterable) {
            return (Iterable) obj;
        }
        Class<?> cls = obj.getClass();
        qgl.r(cls.isArray(), "not an array or Iterable: %s", cls);
        return !cls.getComponentType().isPrimitive() ? Arrays.asList((Object[]) obj) : new uki(obj);
    }

    public static final String w(int i) {
        return bjb.C(i, "appWidgetLayout-");
    }

    public static final String x(kmj kmjVar) {
        fij fijVar;
        kmjVar.getClass();
        if (kmjVar.t()) {
            whj whjVar = kmjVar.n;
            if (e77.i((whjVar == null || (fijVar = whjVar.a) == null) ? null : fijVar.a, "external")) {
                return "external";
            }
        }
        return kmjVar.t() ? "dynamic" : "static";
    }

    public static Object y(Class cls) {
        if (cls.getName().equals("java.lang.Object")) {
            return new Object();
        }
        try {
            return cls.newInstance();
        } catch (IllegalAccessException e) {
            throw r(e, cls);
        } catch (InstantiationException e2) {
            throw r(e2, cls);
        }
    }

    public static vqi z(int i, int i2) {
        boolean z = i >= 230;
        int iU = zsk.u((i - 12) / 80, 2, 4);
        float f = ((i - 20) - ((iU - 1) << 3)) / iU;
        float f2 = ((i2 - 20) - (z ? 26 : 0)) + 8;
        float f3 = 1.5f * f;
        int iU2 = zsk.u((int) (f2 / ((f3 + 24.0f) + 8.0f)), 1, 3);
        return new vqi(iU, iU2, f, zsk.t(((f2 / iU2) - 24.0f) - 8.0f, f3, 1.75f * f), z);
    }
}
