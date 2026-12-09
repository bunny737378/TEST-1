package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class nw1 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nw1(ja3 ja3Var, String str, List list) {
        super(2, ja3Var);
        this.w = (byte) 0;
        this.z = list;
        this.y = str;
    }

    private final Object z(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0(this.y);
        try {
            Iterator it = this.z.iterator();
            int i = 1;
            while (it.hasNext()) {
                jjdVarF0.e(i, ((Number) it.next()).intValue());
                i++;
            }
            int iP = dtk.p(jjdVarF0, "id");
            int iP2 = dtk.p(jjdVarF0, "backend_id");
            int iP3 = dtk.p(jjdVarF0, "tmdb_id");
            int iP4 = dtk.p(jjdVarF0, "imdb_id");
            int iP5 = dtk.p(jjdVarF0, "slug");
            int iP6 = dtk.p(jjdVarF0, "name");
            int iP7 = dtk.p(jjdVarF0, "headshot_url");
            int iP8 = dtk.p(jjdVarF0, "known_for");
            int iP9 = dtk.p(jjdVarF0, "birthday");
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                arrayList.add(new jgb(jjdVarF0.getLong(iP), jjdVarF0.isNull(iP2) ? null : jjdVarF0.L(iP2), jjdVarF0.isNull(iP3) ? null : new Integer((int) jjdVarF0.getLong(iP3)), jjdVarF0.isNull(iP4) ? null : jjdVarF0.L(iP4), jjdVarF0.isNull(iP5) ? null : jjdVarF0.L(iP5), jjdVarF0.L(iP6), jjdVarF0.isNull(iP7) ? null : jjdVarF0.L(iP7), jjdVarF0.isNull(iP8) ? null : jjdVarF0.L(iP8), jjdVarF0.isNull(iP9) ? null : jjdVarF0.L(iP9)));
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((nw1) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 1:
                ((nw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 2:
                ((nw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 3:
                ((nw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 4:
                ((nw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 5:
                ((nw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 6:
                return ((nw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 7:
                ((nw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 8:
                return ((nw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 9:
                ((nw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 10:
                ((nw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 11:
                ((nw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 12:
                return ((nw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((nw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 14:
                ((nw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 15:
                return ((nw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 16:
                return ((nw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 17:
                ((nw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 18:
                ((nw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 19:
                ((nw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 20:
                ((nw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 21:
                ((nw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 22:
                ((nw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 23:
                ((nw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 24:
                ((nw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 25:
                ((nw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 26:
                ((nw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 27:
                return ((nw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 28:
                return ((nw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
            default:
                ((nw1) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        List list = this.z;
        String str = this.y;
        switch (b) {
            case 0:
                nw1 nw1Var = new nw1(ja3Var, str, list);
                nw1Var.x = obj;
                return nw1Var;
            case 1:
                nw1 nw1Var2 = new nw1(str, list, ja3Var, (byte) 1);
                nw1Var2.x = obj;
                return nw1Var2;
            case 2:
                nw1 nw1Var3 = new nw1(str, list, ja3Var, (byte) 2);
                nw1Var3.x = obj;
                return nw1Var3;
            case 3:
                nw1 nw1Var4 = new nw1(str, list, ja3Var, (byte) 3);
                nw1Var4.x = obj;
                return nw1Var4;
            case 4:
                nw1 nw1Var5 = new nw1(str, list, ja3Var, (byte) 4);
                nw1Var5.x = obj;
                return nw1Var5;
            case 5:
                nw1 nw1Var6 = new nw1(str, list, ja3Var, (byte) 5);
                nw1Var6.x = obj;
                return nw1Var6;
            case 6:
                nw1 nw1Var7 = new nw1(str, list, ja3Var, (byte) 6);
                nw1Var7.x = obj;
                return nw1Var7;
            case 7:
                nw1 nw1Var8 = new nw1(str, list, ja3Var, (byte) 7);
                nw1Var8.x = obj;
                return nw1Var8;
            case 8:
                nw1 nw1Var9 = new nw1(str, list, ja3Var, (byte) 8);
                nw1Var9.x = obj;
                return nw1Var9;
            case 9:
                nw1 nw1Var10 = new nw1(str, list, ja3Var, (byte) 9);
                nw1Var10.x = obj;
                return nw1Var10;
            case 10:
                nw1 nw1Var11 = new nw1(str, list, ja3Var, (byte) 10);
                nw1Var11.x = obj;
                return nw1Var11;
            case 11:
                nw1 nw1Var12 = new nw1(str, list, ja3Var, (byte) 11);
                nw1Var12.x = obj;
                return nw1Var12;
            case 12:
                nw1 nw1Var13 = new nw1(str, list, ja3Var, (byte) 12);
                nw1Var13.x = obj;
                return nw1Var13;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                nw1 nw1Var14 = new nw1(str, list, ja3Var, (byte) 13);
                nw1Var14.x = obj;
                return nw1Var14;
            case 14:
                nw1 nw1Var15 = new nw1(str, list, ja3Var, (byte) 14);
                nw1Var15.x = obj;
                return nw1Var15;
            case 15:
                nw1 nw1Var16 = new nw1(str, list, ja3Var, (byte) 15);
                nw1Var16.x = obj;
                return nw1Var16;
            case 16:
                nw1 nw1Var17 = new nw1(str, list, ja3Var, (byte) 16);
                nw1Var17.x = obj;
                return nw1Var17;
            case 17:
                nw1 nw1Var18 = new nw1(str, list, ja3Var, (byte) 17);
                nw1Var18.x = obj;
                return nw1Var18;
            case 18:
                nw1 nw1Var19 = new nw1(str, list, ja3Var, (byte) 18);
                nw1Var19.x = obj;
                return nw1Var19;
            case 19:
                nw1 nw1Var20 = new nw1(str, list, ja3Var, (byte) 19);
                nw1Var20.x = obj;
                return nw1Var20;
            case 20:
                nw1 nw1Var21 = new nw1(str, list, ja3Var, (byte) 20);
                nw1Var21.x = obj;
                return nw1Var21;
            case 21:
                nw1 nw1Var22 = new nw1(str, list, ja3Var, (byte) 21);
                nw1Var22.x = obj;
                return nw1Var22;
            case 22:
                nw1 nw1Var23 = new nw1(str, list, ja3Var, (byte) 22);
                nw1Var23.x = obj;
                return nw1Var23;
            case 23:
                nw1 nw1Var24 = new nw1(str, list, ja3Var, (byte) 23);
                nw1Var24.x = obj;
                return nw1Var24;
            case 24:
                nw1 nw1Var25 = new nw1(str, list, ja3Var, (byte) 24);
                nw1Var25.x = obj;
                return nw1Var25;
            case 25:
                nw1 nw1Var26 = new nw1(str, list, ja3Var, (byte) 25);
                nw1Var26.x = obj;
                return nw1Var26;
            case 26:
                nw1 nw1Var27 = new nw1(str, list, ja3Var, (byte) 26);
                nw1Var27.x = obj;
                return nw1Var27;
            case 27:
                nw1 nw1Var28 = new nw1(str, list, ja3Var, (byte) 27);
                nw1Var28.x = obj;
                return nw1Var28;
            case 28:
                nw1 nw1Var29 = new nw1(str, list, ja3Var, (byte) 28);
                nw1Var29.x = obj;
                return nw1Var29;
            default:
                nw1 nw1Var30 = new nw1(str, list, ja3Var, (byte) 29);
                nw1Var30.x = obj;
                return nw1Var30;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        List list = this.z;
        int i = 1;
        String str = this.y;
        switch (b) {
            case 0:
                t3a t3aVar = (t3a) this.x;
                d26.N(obj);
                t3aVar.e(tw1.j, ql2.R0(this.z, ",", null, null, null, 62));
                t3aVar.e(tw1.n, str);
                return woiVar;
            case 1:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0(str);
                try {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        jjdVarF0.A(i, (String) it.next());
                        i++;
                    }
                    jjdVarF0.Z();
                    return woiVar;
                } finally {
                    jjdVarF0.close();
                }
            case 2:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0(str);
                try {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        jjdVarF1.A(i, (String) it2.next());
                        i++;
                    }
                    jjdVarF1.Z();
                    return woiVar;
                } finally {
                    jjdVarF1.close();
                }
            case 3:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0(str);
                try {
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        jjdVarF2.A(i, (String) it3.next());
                        i++;
                    }
                    jjdVarF2.Z();
                    return woiVar;
                } finally {
                    jjdVarF2.close();
                }
            case 4:
                bjd bjdVar4 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF3 = bjdVar4.f0(str);
                try {
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        jjdVarF3.A(i, (String) it4.next());
                        i++;
                    }
                    jjdVarF3.Z();
                    return woiVar;
                } finally {
                    jjdVarF3.close();
                }
            case 5:
                bjd bjdVar5 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF4 = bjdVar5.f0(str);
                try {
                    Iterator it5 = list.iterator();
                    while (it5.hasNext()) {
                        jjdVarF4.e(i, ((Number) it5.next()).longValue());
                        i++;
                    }
                    jjdVarF4.Z();
                    return woiVar;
                } finally {
                    jjdVarF4.close();
                }
            case 6:
                bjd bjdVar6 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF5 = bjdVar6.f0(str);
                try {
                    Iterator it6 = list.iterator();
                    int i2 = 1;
                    while (it6.hasNext()) {
                        jjdVarF5.A(i2, (String) it6.next());
                        i2++;
                    }
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF5.Z()) {
                        arrayList.add(new n3j((int) jjdVarF5.getLong(1), (int) jjdVarF5.getLong(2), (int) jjdVarF5.getLong(3), jjdVarF5.L(0), jjdVarF5.isNull(4) ? null : jjdVarF5.L(4)));
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF5.close();
                }
            case 7:
                bjd bjdVar7 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF6 = bjdVar7.f0(str);
                try {
                    Iterator it7 = list.iterator();
                    while (it7.hasNext()) {
                        jjdVarF6.e(i, ((Number) it7.next()).longValue());
                        i++;
                    }
                    jjdVarF6.Z();
                    return woiVar;
                } finally {
                    jjdVarF6.close();
                }
            case 8:
                bjd bjdVar8 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF7 = bjdVar8.f0(str);
                try {
                    Iterator it8 = list.iterator();
                    int i3 = 1;
                    while (it8.hasNext()) {
                        jjdVarF7.A(i3, (String) it8.next());
                        i3++;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF7.Z()) {
                        arrayList2.add(new m3j(jjdVarF7.L(0), (int) jjdVarF7.getLong(1), (int) jjdVarF7.getLong(2), jjdVarF7.isNull(3) ? null : jjdVarF7.L(3)));
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF7.close();
                }
            case 9:
                bjd bjdVar9 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF8 = bjdVar9.f0(str);
                try {
                    Iterator it9 = list.iterator();
                    while (it9.hasNext()) {
                        jjdVarF8.A(i, (String) it9.next());
                        i++;
                    }
                    jjdVarF8.Z();
                    return woiVar;
                } finally {
                    jjdVarF8.close();
                }
            case 10:
                bjd bjdVar10 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF9 = bjdVar10.f0(str);
                try {
                    Iterator it10 = list.iterator();
                    while (it10.hasNext()) {
                        jjdVarF9.A(i, (String) it10.next());
                        i++;
                    }
                    jjdVarF9.Z();
                    return woiVar;
                } finally {
                    jjdVarF9.close();
                }
            case 11:
                bjd bjdVar11 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF10 = bjdVar11.f0(str);
                try {
                    Iterator it11 = list.iterator();
                    while (it11.hasNext()) {
                        jjdVarF10.A(i, (String) it11.next());
                        i++;
                    }
                    jjdVarF10.Z();
                    return woiVar;
                } finally {
                    jjdVarF10.close();
                }
            case 12:
                bjd bjdVar12 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF11 = bjdVar12.f0(str);
                try {
                    Iterator it12 = list.iterator();
                    while (it12.hasNext()) {
                        jjdVarF11.A(i, (String) it12.next());
                        i++;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF11.Z()) {
                        arrayList3.add(jjdVarF11.L(0));
                        break;
                    }
                    return arrayList3;
                } finally {
                    jjdVarF11.close();
                }
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                bjd bjdVar13 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF12 = bjdVar13.f0(str);
                try {
                    Iterator it13 = list.iterator();
                    while (it13.hasNext()) {
                        jjdVarF12.A(i, (String) it13.next());
                        i++;
                    }
                    jjdVarF12.Z();
                    return woiVar;
                } finally {
                    jjdVarF12.close();
                }
            case 14:
                bjd bjdVar14 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF13 = bjdVar14.f0(str);
                try {
                    Iterator it14 = list.iterator();
                    while (it14.hasNext()) {
                        jjdVarF13.A(i, (String) it14.next());
                        i++;
                    }
                    jjdVarF13.Z();
                    return woiVar;
                } finally {
                    jjdVarF13.close();
                }
            case 15:
                bjd bjdVar15 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF14 = bjdVar15.f0(str);
                try {
                    Iterator it15 = list.iterator();
                    int i4 = 1;
                    while (it15.hasNext()) {
                        jjdVarF14.A(i4, (String) it15.next());
                        i4++;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    while (jjdVarF14.Z()) {
                        arrayList4.add(new du9(jjdVarF14.isNull(1) ? null : new Integer((int) jjdVarF14.getLong(1)), jjdVarF14.L(0)));
                        break;
                    }
                    return arrayList4;
                } finally {
                    jjdVarF14.close();
                }
            case 16:
                bjd bjdVar16 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF15 = bjdVar16.f0(str);
                try {
                    Iterator it16 = list.iterator();
                    int i5 = 1;
                    while (it16.hasNext()) {
                        jjdVarF15.e(i5, ((Number) it16.next()).intValue());
                        i5++;
                    }
                    ArrayList arrayList5 = new ArrayList();
                    while (jjdVarF15.Z()) {
                        arrayList5.add(new du9(jjdVarF15.isNull(1) ? null : new Integer((int) jjdVarF15.getLong(1)), jjdVarF15.L(0)));
                        break;
                    }
                    return arrayList5;
                } finally {
                    jjdVarF15.close();
                }
            case 17:
                bjd bjdVar17 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF16 = bjdVar17.f0(str);
                try {
                    Iterator it17 = list.iterator();
                    while (it17.hasNext()) {
                        jjdVarF16.A(i, (String) it17.next());
                        i++;
                    }
                    jjdVarF16.Z();
                    return woiVar;
                } finally {
                    jjdVarF16.close();
                }
            case 18:
                bjd bjdVar18 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF17 = bjdVar18.f0(str);
                try {
                    Iterator it18 = list.iterator();
                    while (it18.hasNext()) {
                        jjdVarF17.A(i, (String) it18.next());
                        i++;
                    }
                    jjdVarF17.Z();
                    return woiVar;
                } finally {
                    jjdVarF17.close();
                }
            case 19:
                bjd bjdVar19 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF18 = bjdVar19.f0(str);
                try {
                    Iterator it19 = list.iterator();
                    while (it19.hasNext()) {
                        jjdVarF18.A(i, (String) it19.next());
                        i++;
                    }
                    jjdVarF18.Z();
                    return woiVar;
                } finally {
                    jjdVarF18.close();
                }
            case 20:
                bjd bjdVar20 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF19 = bjdVar20.f0(str);
                try {
                    Iterator it20 = list.iterator();
                    while (it20.hasNext()) {
                        jjdVarF19.A(i, (String) it20.next());
                        i++;
                    }
                    jjdVarF19.Z();
                    return woiVar;
                } finally {
                    jjdVarF19.close();
                }
            case 21:
                bjd bjdVar21 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF20 = bjdVar21.f0(str);
                try {
                    Iterator it21 = list.iterator();
                    while (it21.hasNext()) {
                        jjdVarF20.A(i, (String) it21.next());
                        i++;
                    }
                    jjdVarF20.Z();
                    return woiVar;
                } finally {
                    jjdVarF20.close();
                }
            case 22:
                bjd bjdVar22 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF21 = bjdVar22.f0(str);
                try {
                    Iterator it22 = list.iterator();
                    while (it22.hasNext()) {
                        jjdVarF21.A(i, (String) it22.next());
                        i++;
                    }
                    jjdVarF21.Z();
                    return woiVar;
                } finally {
                    jjdVarF21.close();
                }
            case 23:
                bjd bjdVar23 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF22 = bjdVar23.f0(str);
                try {
                    Iterator it23 = list.iterator();
                    while (it23.hasNext()) {
                        jjdVarF22.A(i, (String) it23.next());
                        i++;
                    }
                    jjdVarF22.Z();
                    return woiVar;
                } finally {
                    jjdVarF22.close();
                }
            case 24:
                bjd bjdVar24 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF23 = bjdVar24.f0(str);
                try {
                    Iterator it24 = list.iterator();
                    while (it24.hasNext()) {
                        jjdVarF23.A(i, (String) it24.next());
                        i++;
                    }
                    jjdVarF23.Z();
                    return woiVar;
                } finally {
                    jjdVarF23.close();
                }
            case 25:
                bjd bjdVar25 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF24 = bjdVar25.f0(str);
                try {
                    Iterator it25 = list.iterator();
                    while (it25.hasNext()) {
                        jjdVarF24.e(i, ((Number) it25.next()).longValue());
                        i++;
                    }
                    jjdVarF24.Z();
                    return woiVar;
                } finally {
                    jjdVarF24.close();
                }
            case 26:
                bjd bjdVar26 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF25 = bjdVar26.f0(str);
                try {
                    Iterator it26 = list.iterator();
                    while (it26.hasNext()) {
                        jjdVarF25.e(i, ((Number) it26.next()).longValue());
                        i++;
                    }
                    jjdVarF25.Z();
                    return woiVar;
                } finally {
                    jjdVarF25.close();
                }
            case 27:
                bjd bjdVar27 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF26 = bjdVar27.f0(str);
                try {
                    Iterator it27 = list.iterator();
                    while (it27.hasNext()) {
                        jjdVarF26.e(i, ((Number) it27.next()).intValue());
                        i++;
                    }
                    int iP = dtk.p(jjdVarF26, "id");
                    int iP2 = dtk.p(jjdVarF26, "backend_id");
                    int iP3 = dtk.p(jjdVarF26, "tmdb_id");
                    int iP4 = dtk.p(jjdVarF26, "imdb_id");
                    int iP5 = dtk.p(jjdVarF26, "slug");
                    int iP6 = dtk.p(jjdVarF26, "name");
                    int iP7 = dtk.p(jjdVarF26, "headshot_url");
                    int iP8 = dtk.p(jjdVarF26, "known_for");
                    int iP9 = dtk.p(jjdVarF26, "birthday");
                    ArrayList arrayList6 = new ArrayList();
                    while (jjdVarF26.Z()) {
                        arrayList6.add(new jgb(jjdVarF26.getLong(iP), jjdVarF26.isNull(iP2) ? null : jjdVarF26.L(iP2), jjdVarF26.isNull(iP3) ? null : new Integer((int) jjdVarF26.getLong(iP3)), jjdVarF26.isNull(iP4) ? null : jjdVarF26.L(iP4), jjdVarF26.isNull(iP5) ? null : jjdVarF26.L(iP5), jjdVarF26.L(iP6), jjdVarF26.isNull(iP7) ? null : jjdVarF26.L(iP7), jjdVarF26.isNull(iP8) ? null : jjdVarF26.L(iP8), jjdVarF26.isNull(iP9) ? null : jjdVarF26.L(iP9)));
                        break;
                    }
                    return arrayList6;
                } finally {
                    jjdVarF26.close();
                }
            case 28:
                return z(obj);
            default:
                bjd bjdVar28 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF27 = bjdVar28.f0(str);
                try {
                    Iterator it28 = list.iterator();
                    while (it28.hasNext()) {
                        jjdVarF27.e(i, ((Number) it28.next()).intValue());
                        i++;
                    }
                    jjdVarF27.Z();
                    return woiVar;
                } finally {
                    jjdVarF27.close();
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nw1(String str, List list, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = list;
    }
}
