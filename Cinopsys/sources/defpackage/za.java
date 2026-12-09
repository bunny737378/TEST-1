package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class za implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ float t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ za(float f, Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = f;
        this.u = obj;
        this.v = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0106  */
    /* JADX WARN: Code duplicated, block: B:34:0x0108 A[PHI: r2
      0x0108: PHI (r2v15 float) = (r2v12 float), (r2v19 float) binds: [B:32:0x0104, B:27:0x00ef] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.gt5
    public final Object j(Object obj) throws Throwable {
        float fFloatValue;
        byte b = this.q;
        int i = 0;
        float f = 0.0f;
        woi woiVar = woi.a;
        Object obj2 = this.v;
        float f2 = this.t;
        Object obj3 = this.u;
        switch (b) {
            case 0:
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                long j = ((rma) ((et5) obj3).b()).a;
                xcdVar.w(((xcdVar.K.b() * (Float.intBitsToFloat((int) (j >> 32)) + 0.0f)) + f2) - (Float.intBitsToFloat((int) (xcdVar.I >> 32)) / 2.0f));
                xcdVar.D(((xcdVar.K.b() * (Float.intBitsToFloat((int) (j & 4294967295L)) + 0.0f)) + (xcdVar.K.b() * 106.0f)) - (Float.intBitsToFloat((int) (xcdVar.I & 4294967295L)) / 2.0f));
                ((gt5) obj2).j(xcdVar);
                return woiVar;
            case 1:
                rt6 rt6Var = (rt6) obj3;
                yi1 yi1Var = (yi1) obj2;
                ei7 ei7Var = (ei7) obj;
                ei7Var.a();
                ai2 ai2Var = ei7Var.q.t;
                long jO = ai2Var.O();
                ai2Var.H().j();
                try {
                    p26 p26Var = (p26) ai2Var.t;
                    p26Var.E(f2, 0.0f);
                    p26Var.z(45.0f, 0L);
                    ph4.C(ei7Var, rt6Var, 0L, yi1Var, 46);
                    return woiVar;
                } finally {
                    lra.v(ai2Var, jO);
                }
            case 2:
                jb1 jb1Var = (jb1) obj3;
                d5g d5gVar = (d5g) obj2;
                xcd xcdVar2 = (xcd) obj;
                xcdVar2.getClass();
                xcdVar2.D(xcdVar2.K.b() * (f2 + (jb1Var != null ? jb1Var.e : 0.0f) + 0.0f));
                ib1 ib1Var = (ib1) d5gVar.getValue();
                xcdVar2.c(ib1Var != null ? ib1Var.e : 0.0f);
                return woiVar;
            case 3:
                float f3 = ((jb1) obj2).c;
                xcd xcdVar3 = (xcd) obj;
                xcdVar3.getClass();
                ib1 ib1Var2 = (ib1) ((et5) obj3).b();
                if (ib1Var2 != null) {
                    float f4 = ib1Var2.c;
                    xcdVar3.w(xcdVar3.K.b() * ((ib1Var2.a - (f3 / 2.0f)) + 0.0f));
                    xcdVar3.D(xcdVar3.K.b() * (((f2 + ib1Var2.b) - (f3 / 2.0f)) + 0.0f));
                    xcdVar3.o(f4);
                    xcdVar3.p(f4);
                }
                return woiVar;
            case 4:
                xcd xcdVar4 = (xcd) obj;
                xcdVar4.getClass();
                float f5 = ((jb1) obj3).c / f2;
                xcdVar4.o(f5);
                xcdVar4.p(f5);
                float fT = zsk.t(((Number) ((nb1) obj2).d.b.d()).floatValue() / 0.35f, 0.0f, 1.0f);
                xcdVar4.c(1.0f - ((3.0f - (fT * 2.0f)) * (fT * fT)));
                xcdVar4.g(2);
                return woiVar;
            case 5:
                c5h c5hVar = (c5h) obj3;
                t5h t5hVar = (t5h) obj2;
                List list = (List) obj;
                list.getClass();
                if (!list.isEmpty()) {
                    ArrayList arrayListG1 = ql2.g1(list, "0");
                    ArrayList arrayList = new ArrayList();
                    int size = arrayListG1.size();
                    while (i < size) {
                        Object obj4 = arrayListG1.get(i);
                        i++;
                        if (((String) obj4).length() > 0) {
                            arrayList.add(obj4);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    if (!it.hasNext()) {
                        w46.b();
                        return null;
                    }
                    int i2 = (int) (c5h.a(c5hVar, (String) it.next(), t5hVar, false, 0, 0L, null, null, 2044).c & 4294967295L);
                    while (it.hasNext()) {
                        int i3 = (int) (c5h.a(c5hVar, (String) it.next(), t5hVar, false, 0, 0L, null, null, 2044).c & 4294967295L);
                        if (i2 < i3) {
                            i2 = i3;
                        }
                    }
                    f = i2 + f2;
                }
                return Float.valueOf(f);
            case 6:
                l1d l1dVar = (l1d) obj3;
                dl7 dl7Var = (dl7) obj2;
                a30 a30Var = (a30) obj;
                if (f2 > 0.0f) {
                    fFloatValue = ((Number) a30Var.e.getValue()).floatValue();
                    if (fFloatValue > f2) {
                        f = f2;
                    } else {
                        f = fFloatValue;
                    }
                } else if (f2 < 0.0f) {
                    fFloatValue = ((Number) a30Var.e.getValue()).floatValue();
                    if (fFloatValue < f2) {
                        f = f2;
                    } else {
                        f = fFloatValue;
                    }
                }
                float f6 = f - l1dVar.q;
                if (f6 != dl7Var.a(f6) || f != ((Number) a30Var.e.getValue()).floatValue()) {
                    a30Var.a();
                }
                l1dVar.q += f6;
                return woiVar;
            case 7:
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                mn7.t0(mn7Var, null, new cz2(2050996081, true, new ug2((v58) obj3, (lcc) obj2, f2)), 3);
                return woiVar;
            case 8:
                lib libVar = (lib) obj3;
                kib kibVar = (kib) obj;
                yz yzVar = ((n8h) obj2).K;
                kib.m(kibVar, libVar, yzVar != null ? (int) ((Number) yzVar.d()).floatValue() : (int) f2, 0);
                return woiVar;
            case 9:
                kib kibVar2 = (kib) obj;
                kibVar2.getClass();
                kib.o(kibVar2, (lib) obj3, 0, 0, new ya(f2, obj2, (byte) 5), 4);
                return woiVar;
            default:
                fri friVar = (fri) obj3;
                f5 f5Var = (f5) obj2;
                long jLongValue = ((Long) obj).longValue();
                long j2 = friVar.b;
                if (j2 == Long.MIN_VALUE) {
                    friVar.b = jLongValue;
                    j2 = jLongValue;
                }
                float f7 = friVar.e;
                f30 f30Var = new f30(f7);
                f30 f30Var2 = fri.f;
                long jD = f2 == 0.0f ? friVar.a.d(new f30(f7), f30Var2, friVar.c) : ul8.S((jLongValue - j2) / f2);
                float f8 = ((f30) friVar.a.k(jD, f30Var, f30Var2, friVar.c)).a;
                friVar.c = (f30) friVar.a.h(jD, f30Var, f30Var2, friVar.c);
                friVar.b = jLongValue;
                float f9 = friVar.e - f8;
                friVar.e = f8;
                f5Var.j(Float.valueOf(f9));
                return woiVar;
        }
    }

    public /* synthetic */ za(Object obj, float f, Object obj2, byte b) {
        this.q = b;
        this.u = obj;
        this.t = f;
        this.v = obj2;
    }

    public /* synthetic */ za(Object obj, Object obj2, float f, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = f;
    }
}
