package defpackage;

import android.os.Bundle;
import android.os.Trace;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qs7 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ qs7(sla slaVar, Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    /* JADX WARN: Code duplicated, block: B:224:0x012e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0127 A[Catch: all -> 0x013d, LOOP:4: B:50:0x00f6->B:60:0x0127, LOOP_END, TryCatch #3 {all -> 0x013d, blocks: (B:47:0x00e0, B:50:0x00f6, B:52:0x0104, B:54:0x010e, B:56:0x0114, B:57:0x011d, B:60:0x0127, B:61:0x012e), top: B:214:0x00e0 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [int] */
    /* JADX WARN: Type inference failed for: r4v23 */
    @Override // defpackage.et5
    public final Object b() throws IOException {
        k3b k3bVar;
        int iA1;
        k3b k3bVar2;
        char c;
        boolean z;
        boolean z2;
        long j;
        long j2 = -9187201950435737472L;
        char c2 = 7;
        boolean z3 = true;
        boolean z4 = false;
        Object obj = null;
        switch (this.q) {
            case 0:
                return rn3.s(((ss7) this.t).j);
            case 1:
                ui8 ui8Var = (ui8) ((vs7) this.t).a.q;
                if (!ui8Var.t) {
                    if (ui8Var.u) {
                        hpb.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    ui8Var.a();
                    ui8Var.u = true;
                }
                return woi.a;
            case 2:
                hn9 hn9Var = (hn9) this.t;
                List listV = hn9Var.b.v(hn9Var.a);
                if (listV == null) {
                    listV = mp4.q;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listV) {
                    p6b p6bVar = (p6b) obj2;
                    if (edg.w0(p6bVar.b(), ".json", false) && hn9Var.b(p6bVar)) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    arrayList2.add(xcg.h1(((p6b) obj3).b(), ".json"));
                }
                return arrayList2;
            case 3:
                ArrayList arrayList3 = (ArrayList) ((bm2) this.t).v;
                if (!arrayList3.isEmpty()) {
                    Object obj4 = arrayList3.get(0);
                    float fC = ((p3b) obj4).a.C.c();
                    int size2 = arrayList3.size() - 1;
                    if (1 <= size2) {
                        int i2 = 1;
                        while (true) {
                            Object obj5 = arrayList3.get(i2);
                            float fC2 = ((p3b) obj5).a.C.c();
                            if (Float.compare(fC, fC2) < 0) {
                                obj4 = obj5;
                                fC = fC2;
                            }
                            if (i2 != size2) {
                                i2++;
                            }
                        }
                    }
                    obj = obj4;
                }
                p3b p3bVar = (p3b) obj;
                return Float.valueOf(p3bVar != null ? p3bVar.a.C.c() : 0.0f);
            case 4:
                ((h2a) this.t).a();
                return woi.a;
            case 5:
                return ((s8a) this.t).d;
            case 6:
                return ((w8a) this.t).t1();
            case 7:
                return (xyc) ((bzc) this.t).a.e.getValue();
            case 8:
                return woi.a;
            case 9:
                return woi.a;
            case 10:
                return ex1.a((hna) this.t);
            case 11:
                return new eoa((goa) this.t);
            case 12:
                ((gwi) this.t).getClass();
                UUID uuidRandomUUID = UUID.randomUUID();
                uuidRandomUUID.getClass();
                return uuidRandomUUID.toString();
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return Float.valueOf(((lg5) this.t).b() < 1.0f ? 0.3f : 1.0f);
            case 14:
                ((vkc) this.t).o(null);
                return woi.a;
            case 15:
                ((hpc) this.t).b.h.j(null);
                return woi.a;
            case 16:
                c1d c1dVar = (c1d) this.t;
                c1dVar.i = null;
                Trace.beginSection("OnPositionedDispatch");
                try {
                    c1dVar.a();
                    return woi.a;
                } finally {
                    Trace.endSection();
                }
            case 17:
                dbd dbdVar = (dbd) this.t;
                ClassLoader classLoader = dbdVar.u;
                mb5 mb5Var = dbdVar.v;
                Enumeration<URL> resources = classLoader.getResources("");
                resources.getClass();
                ArrayList list = Collections.list(resources);
                list.getClass();
                ArrayList arrayList4 = new ArrayList();
                int size3 = list.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj6 = list.get(i3);
                    i3++;
                    URL url = (URL) obj6;
                    url.getClass();
                    if (e77.i(url.getProtocol(), "file")) {
                        String str = p6b.t;
                        k3bVar2 = new k3b(mb5Var, bg2.o(new File(url.toURI())));
                    } else {
                        k3bVar2 = null;
                    }
                    if (k3bVar2 != null) {
                        arrayList4.add(k3bVar2);
                    }
                }
                Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
                resources2.getClass();
                ArrayList list2 = Collections.list(resources2);
                list2.getClass();
                ArrayList arrayList5 = new ArrayList();
                int size4 = list2.size();
                int i4 = 0;
                while (i4 < size4) {
                    Object obj7 = list2.get(i4);
                    i4++;
                    URL url2 = (URL) obj7;
                    url2.getClass();
                    String string = url2.toString();
                    string.getClass();
                    if (!edg.E0(string, "jar:file:", false) || (iA1 = xcg.a1(string, "!", 0, 6)) == -1) {
                        k3bVar = null;
                    } else {
                        String str2 = p6b.t;
                        k3bVar = new k3b(qsh.A(bg2.o(new File(URI.create(string.substring(4, iA1)))), mb5Var, new ysc((byte) 22)), dbd.x);
                    }
                    if (k3bVar != null) {
                        arrayList5.add(k3bVar);
                    }
                }
                return ql2.f1(arrayList4, arrayList5);
            case 18:
                bkd bkdVar = (bkd) this.t;
                fnd fndVar = bkdVar.q;
                Object obj8 = bkdVar.v;
                if (obj8 != null) {
                    return fndVar.e(bkdVar, obj8);
                }
                ds.i("Value should be initialized");
                return null;
            case 19:
                pq6 pq6Var = ((kkd) this.t).u;
                if (pq6Var == null) {
                    return null;
                }
                Bundle bundleV = jn4.v((k3b[]) Arrays.copyOf(new k3b[0], 0));
                pq6Var.D(bundleV);
                if (bundleV.isEmpty()) {
                    return null;
                }
                return bundleV;
            case 20:
                return bn1.I((wzi) this.t);
            case 21:
                cnd cndVar = (cnd) this.t;
                cndVar.h().a(new a1d(cndVar, (byte) 0));
                return woi.a;
            case 22:
                oqd oqdVar = (oqd) this.t;
                wu wuVar = (wu) bki.p(oqdVar, dwa.a);
                oqdVar.S = wuVar;
                oqdVar.T = wuVar != null ? new vu(wuVar.a, wuVar.b, wuVar.c) : null;
                return woi.a;
            case 23:
                o5e o5eVar = (o5e) this.t;
                qgi qgiVar = o5eVar.w;
                o5eVar.x = qgiVar != null ? ((Number) qgiVar.l.getValue()).longValue() : 0L;
                return woi.a;
            case 24:
                k9e k9eVar = (k9e) this.t;
                return Integer.valueOf(dtk.s(k9eVar, k9eVar.k));
            case 25:
                ((oae) this.t).b.c.n(null, Boolean.TRUE);
                return woi.a;
            case 26:
                long j3 = 128;
                pzf pzfVar = (pzf) this.t;
                while (true) {
                    synchronized (pzfVar.g) {
                        if (pzfVar.c) {
                            c = c2;
                            z = z3;
                        } else {
                            pzfVar.c = z3;
                            try {
                                h4a h4aVar = pzfVar.f;
                                Object[] objArr = h4aVar.q;
                                int i5 = h4aVar.u;
                                for (?? r4 = z4; r4 < i5; r4++) {
                                    try {
                                        ozf ozfVar = (ozf) objArr[r4];
                                        z3a z3aVar = ozfVar.h;
                                        gt5 gt5Var = ozfVar.a;
                                        Object[] objArr2 = z3aVar.b;
                                        long[] jArr = z3aVar.a;
                                        int length = jArr.length - 2;
                                        char c3 = c2;
                                        boolean z5 = z3;
                                        if (length >= 0) {
                                            ?? r14 = z4;
                                            while (true) {
                                                long j4 = jArr[r14];
                                                long[] jArr2 = jArr;
                                                if ((((~j4) << c3) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i6 = 8 - ((~(r14 - length)) >>> 31);
                                                    int i7 = 0;
                                                    while (i7 < i6) {
                                                        if ((j4 & 255) < j3) {
                                                            gt5Var.j(objArr2[(r14 << 3) + i7]);
                                                        }
                                                        j4 >>= 8;
                                                        i7++;
                                                        j3 = 128;
                                                    }
                                                    if (i6 == 8) {
                                                        if (r14 != length) {
                                                            jArr = jArr2;
                                                            j3 = 128;
                                                            r14++;
                                                        }
                                                    }
                                                } else if (r14 != length) {
                                                    jArr = jArr2;
                                                    j3 = 128;
                                                    r14++;
                                                }
                                            }
                                        }
                                        z3aVar.b();
                                        z3 = z5;
                                        c2 = c3;
                                        z4 = false;
                                        j3 = 128;
                                    } catch (Throwable th) {
                                        th = th;
                                        z2 = false;
                                        pzfVar.c = z2;
                                        throw th;
                                    }
                                }
                                c = c2;
                                z = z3;
                                pzfVar.c = z4;
                            } catch (Throwable th2) {
                                th = th2;
                                z2 = z4;
                            }
                        }
                    }
                    if (!pzfVar.c()) {
                        return woi.a;
                    }
                    z3 = z;
                    c2 = c;
                    z4 = false;
                    j3 = 128;
                }
                break;
            case 27:
                pi7 pi7VarA = ((wdg) this.t).a();
                ci7 ci7Var = pi7VarA.q;
                if (pi7VarA.F != ((g4a) ci7Var.p()).q.u) {
                    y3a y3aVar = pi7VarA.x;
                    Object[] objArr3 = y3aVar.c;
                    long[] jArr3 = y3aVar.a;
                    int length2 = jArr3.length - 2;
                    if (length2 >= 0) {
                        int i8 = 0;
                        while (true) {
                            long j5 = jArr3[i8];
                            if ((((~j5) << 7) & j5 & j2) != j2) {
                                int i9 = 8 - ((~(i8 - length2)) >>> 31);
                                int i10 = 0;
                                while (i10 < i9) {
                                    if ((j5 & 255) < 128) {
                                        ((ii7) objArr3[(i8 << 3) + i10]).d = true;
                                    }
                                    j5 >>= 8;
                                    i10++;
                                    j2 = j2;
                                }
                                j = j2;
                                if (i9 == 8) {
                                }
                            } else {
                                j = j2;
                            }
                            if (i8 != length2) {
                                i8++;
                                j2 = j;
                            }
                        }
                    }
                    if (ci7Var.A != null) {
                        if (!ci7Var.Z.e) {
                            ci7.X(ci7Var, false, 7);
                        }
                    } else if (!ci7Var.r()) {
                        ci7.Z(ci7Var, false, 7);
                    }
                }
                return woi.a;
            case 28:
                return ((u54) ((y9e) this.t).t).j() + ".subscriberAttributes";
            default:
                dzg dzgVar = (dzg) this.t;
                dzgVar.W = null;
                leg.v0(dzgVar);
                bf3.L(dzgVar);
                leg.u0(dzgVar);
                return Boolean.TRUE;
        }
    }

    public /* synthetic */ qs7(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }
}
