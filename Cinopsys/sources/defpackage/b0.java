package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b0 extends fu5 implements gt5 {
    public final /* synthetic */ byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b0(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.z = b;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        Object[] objArr;
        w86 w86Var;
        boolean z;
        byte b = this.z;
        byte b2 = 7;
        byte b3 = 0;
        ja3 ja3Var = null;
        woi woiVar = woi.a;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                i0 i0Var = (i0) obj2;
                f3a f3aVar = i0Var.W;
                if (zBooleanValue) {
                    i0Var.D1();
                } else {
                    if (i0Var.I != null) {
                        Object[] objArr2 = f3aVar.c;
                        long[] jArr = f3aVar.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i = 0;
                            while (true) {
                                long j = jArr[i];
                                if ((((~j) << b2) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i2 = 8;
                                    int i3 = 8 - ((~(i - length)) >>> 31);
                                    int i4 = 0;
                                    while (i4 < i3) {
                                        if ((j & 255) < 128) {
                                            i53.A(i0Var.h1(), null, null, new g0(i0Var, (oqb) objArr2[(i << 3) + i4], ja3Var, b3), 3);
                                        }
                                        j >>= i2;
                                        i4++;
                                        i2 = i2;
                                        objArr2 = objArr2;
                                    }
                                    objArr = objArr2;
                                    if (i3 == i2) {
                                    }
                                } else {
                                    objArr = objArr2;
                                }
                                if (i != length) {
                                    i++;
                                    objArr2 = objArr;
                                    b2 = 7;
                                }
                            }
                        }
                        oqb oqbVar = i0Var.Y;
                        if (oqbVar != null) {
                            i53.A(i0Var.h1(), null, null, new g0(i0Var, oqbVar, ja3Var, (byte) 1), 3);
                        }
                    }
                    f3aVar.a();
                    i0Var.Y = null;
                    i0Var.E1();
                }
                return woiVar;
            case 1:
                uc2 uc2Var = (uc2) obj;
                uc2Var.getClass();
                ((m7a) obj2).f(uc2Var);
                return woiVar;
            case 2:
                i01 i01Var = (i01) obj;
                i01Var.getClass();
                qi8 qi8Var = (qi8) obj2;
                qi8Var.getClass();
                k01 k01Var = qi8Var.f;
                k01Var.getClass();
                k01Var.a.i(i01Var, null);
                return woiVar;
            case 3:
                String str = (String) obj;
                str.getClass();
                ((iab) obj2).getClass();
                ga7 ga7Var = jab.c;
                ga7Var.getClass();
                return (jab) ga7Var.b(jab.Companion.serializer(), str);
            case 4:
                int iIntValue = ((Number) obj).intValue();
                h16 h16Var = (h16) obj2;
                h16Var.y(iIntValue);
                if (!h16Var.M && (w86Var = h16Var.u) != null) {
                    if ((2097152 & iIntValue) != 0) {
                        h16Var.H(w86Var);
                    }
                    if ((118489889 & iIntValue) != 0) {
                        w86Var.a.J1();
                    }
                    if ((iIntValue & 133169151) != 0) {
                        w86Var.b();
                    }
                }
                return woiVar;
            case 5:
                qy5 qy5Var = (qy5) obj;
                qy5Var.getClass();
                h16 h16Var2 = (h16) obj2;
                w86 w86Var2 = h16Var2.u;
                if (w86Var2 != null && h16Var2.s && qy5Var == h16Var2.w) {
                    boolean zD = h16Var2.D(w86Var2);
                    if (h16Var2.p.m * h16Var2.l != 0.0f || qy5Var.e.c() || qy5Var.f.c() || qy5Var.g.c() || qy5Var.h.c() || qy5Var.i.c()) {
                        z = zD;
                    } else {
                        h16Var2.u0.j(h16Var2.w());
                        h16Var2.t();
                        z = true;
                    }
                    if (z) {
                        w86Var2.b();
                    }
                }
                return woiVar;
            case 6:
                gji gjiVar = (gji) obj;
                gjiVar.getClass();
                c96 c96Var = (c96) obj2;
                e96 e96Var = c96Var.H0;
                if (e96Var != null) {
                    e96Var.n(gjiVar);
                }
                Iterator it = ql2.y1(c96Var.M).iterator();
                if (!it.hasNext()) {
                    return woiVar;
                }
                lra.z(it.next());
                throw null;
            case 7:
                Set set = (Set) obj;
                set.getClass();
                y87 y87Var = (y87) obj2;
                ReentrantLock reentrantLock = y87Var.d;
                reentrantLock.lock();
                try {
                    List listY1 = ql2.y1(y87Var.c.values());
                    reentrantLock.unlock();
                    Iterator it2 = listY1.iterator();
                    while (it2.hasNext()) {
                        ((fla) it2.next()).a(set);
                    }
                    return woiVar;
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            case 8:
                uq6 uq6Var = (uq6) obj;
                ina inaVar = ((lna) obj2).w;
                hna hnaVar = inaVar.b;
                if (hnaVar == null) {
                    hnaVar = (hna) lna.B.getValue();
                }
                gna gnaVarA = hnaVar.a();
                if (inaVar.b == null) {
                    gnaVarA.a = new rc4();
                }
                inaVar.a.j(gnaVarA);
                if (uq6Var != null) {
                    Long l = uq6Var.b;
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    if (l != null) {
                        gnaVarA.a(xq6.c(l.longValue()), timeUnit);
                    }
                    Long l2 = uq6Var.c;
                    if (l2 != null) {
                        long jLongValue = l2.longValue();
                        long jC = xq6.c(jLongValue);
                        timeUnit.getClass();
                        gnaVarA.y = ohk.b(jC, timeUnit);
                        gnaVarA.z = ohk.b(xq6.c(jLongValue), timeUnit);
                    }
                }
                return new hna(gnaVarA);
            case 9:
                zoh zohVar = (zoh) obj;
                zohVar.getClass();
                bm0 bm0Var = (bm0) obj2;
                bm0Var.getClass();
                if (zohVar instanceof xoh) {
                    bm0Var.a.j(new qi(bm0Var, zohVar));
                } else {
                    if (!(zohVar instanceof yoh)) {
                        qp3.c();
                        return null;
                    }
                    bm0Var.c.get();
                }
                return woiVar;
            case 10:
                et5 et5Var = (et5) obj;
                et5Var.getClass();
                ((vkc) obj2).c(et5Var);
                return woiVar;
            case 11:
                String str2 = (String) obj;
                str2.getClass();
                iph iphVar = (iph) obj2;
                iphVar.getClass();
                return iphVar.a("RC-access-".concat(str2));
            case 12:
                et5 et5Var2 = (et5) obj;
                r9d r9dVar = (r9d) obj2;
                j1d j1dVar = new j1d();
                r9dVar.u.d(et5Var2, r9dVar.v, new f6a(j1dVar, et5Var2, b2));
                if (j1dVar.q) {
                    r9dVar.c();
                }
                return woiVar;
            default:
                String str3 = (String) obj;
                str3.getClass();
                ((a4e) obj2).getClass();
                return Boolean.valueOf(edg.E0(str3, "WETRAKR_UNPARK_EPOCH:", false));
        }
    }
}
