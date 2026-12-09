package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
import com.amazon.device.iap.model.Receipt;
import com.amazon.device.iap.model.UserData;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p9 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ p9(v2 v2Var, t8g t8gVar, et5 et5Var, l8g l8gVar, a6a a6aVar) {
        this.q = (byte) 13;
        this.t = v2Var;
        this.v = t8gVar;
        this.u = et5Var;
        this.w = l8gVar;
        this.x = a6aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v7, types: [hn] */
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
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        byte b2 = 13;
        byte b3 = 12;
        byte b4 = 15;
        byte b5 = 23;
        ja3 ja3Var = null;
        byte b6 = 3;
        byte b7 = 2;
        woi woiVar = woi.a;
        Object obj2 = this.u;
        Object obj3 = this.x;
        Object obj4 = this.w;
        Object obj5 = this.v;
        Object obj6 = this.t;
        switch (b) {
            case 0:
                ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                pa.e(ph4Var, (pq0) obj6, (rt6) ((e4a) obj5).getValue(), (rt6) ((e4a) obj4).getValue(), (o81) ((e4a) obj3).getValue(), ((Number) ((et5) obj2).b()).floatValue(), null);
                return woiVar;
            case 1:
                e4a e4aVar = (e4a) obj5;
                ph4 ph4Var2 = (ph4) obj;
                ph4Var2.getClass();
                pa.e(ph4Var2, (pq0) obj6, (rt6) e4aVar.getValue(), (rt6) ((e4a) obj4).getValue(), null, ((Number) ((et5) obj2).b()).floatValue(), (pq0) obj3);
                return woiVar;
            case 2:
                final vn vnVar = (vn) obj6;
                Activity activity = (Activity) obj5;
                String str = (String) obj4;
                final zn znVar = (zn) obj3;
                final hqb hqbVar = (hqb) obj2;
                ujc ujcVar = (ujc) obj;
                if (ujcVar == null) {
                    vnVar.C.e(vnVar.y, activity, str, znVar, new ut5() { // from class: hn
                        @Override // defpackage.ut5
                        public final Object p(Object obj7, Object obj8) {
                            Receipt receipt = (Receipt) obj7;
                            UserData userData = (UserData) obj8;
                            receipt.getClass();
                            userData.getClass();
                            vnVar.A(receipt, userData, znVar, hqbVar);
                            return woi.a;
                        }
                    }, new j0((Object) vnVar, (byte) 5));
                } else {
                    p26 p26VarK = vnVar.k();
                    if (p26VarK != null) {
                        p26VarK.t(ujcVar);
                    }
                }
                return woiVar;
            case 3:
                fq7 fq7Var = (fq7) obj;
                pp7 pp7Var = ((mv) obj5).a;
                fq7Var.h = (c4h) obj6;
                fq7Var.i = (ww6) obj4;
                fq7Var.c = (dng) obj3;
                fq7Var.d = (ya3) obj2;
                fq7Var.e = pp7Var != null ? pp7Var.H : null;
                fq7Var.f = pp7Var != null ? pp7Var.I : null;
                fq7Var.g = pp7Var != null ? (fzi) bki.p(pp7Var, x13.p) : null;
                return woiVar;
            case 4:
                e4a e4aVar2 = (e4a) obj4;
                e4a e4aVar3 = (e4a) obj3;
                rma rmaVar = (rma) obj;
                Map map = ok0.a;
                tk0 tk0Var = (tk0) ((e4a) obj5).getValue();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (rmaVar.a >> 32));
                long j = rmaVar.a;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (((ysf) e4aVar2.getValue()).a >> 32));
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (((ysf) e4aVar2.getValue()).a & 4294967295L));
                float fB = ((vjg) ((omb) obj6)).b() * ok0.e;
                tdb tdbVar = ((uj0) obj2).c;
                tk0Var.getClass();
                tdbVar.getClass();
                float fA = ((fIntBitsToFloat - (fIntBitsToFloat3 / 2.0f)) / tk0Var.a(fIntBitsToFloat3, fIntBitsToFloat4)) + tk0Var.b;
                float fA2 = ((fIntBitsToFloat2 - (fIntBitsToFloat4 / 2.0f)) / tk0Var.a(fIntBitsToFloat3, fIntBitsToFloat4)) + tk0Var.c;
                float fA3 = fB / tk0Var.a(fIntBitsToFloat3, fIntBitsToFloat4);
                String strC = sk0.c(fA, fA2, fA3, new yj0(tdbVar, (byte) 2));
                if (strC == null) {
                    cvg cvgVar = qk0.a;
                    strC = qk0.a(fA, fA2, Math.min(fA3, 2.0f));
                    if (strC == null) {
                        strC = qk0.a(fA, fA2, fA3);
                    }
                }
                if (strC == null || edg.E0(strC, "_", false)) {
                    strC = null;
                }
                e4aVar3.setValue(strC != null ? new vhb(strC, j) : null);
                return woiVar;
            case 5:
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                List list = (List) ((d5g) obj6).getValue();
                mn7Var.u0(list.size(), new g6(new v52((byte) 25), list, (byte) 18), new h6(list, (byte) 15), new cz2(802480018, true, new bh0(list, obj5, obj4, obj3, obj2, (byte) 1)));
                return woiVar;
            case 6:
                e4a e4aVar4 = (e4a) obj5;
                int iIntValue = ((Integer) obj).intValue();
                e4aVar4.setValue(Boolean.valueOf(!((Boolean) e4aVar4.getValue()).booleanValue()));
                i53.A((hc3) obj6, null, null, new ps3(obj4, iIntValue, obj3, obj2, (ja3) null, (byte) 0), 3);
                return woiVar;
            case 7:
                return hx4.a((hx4) obj, null, 0, ayc.l0((Map) obj5), ayc.l0((Map) obj6), ayc.l0((Map) obj4), ayc.l0((Map) obj3), ayc.l0((Map) obj2), 30783);
            case 8:
                mx6 mx6Var = (mx6) obj6;
                mn7 mn7Var2 = (mn7) obj;
                mn7Var2.getClass();
                mn7Var2.u0(((k0) mx6Var).size(), new gl5(new fw4(b5), mx6Var, (byte) 0), new nv1(mx6Var, (byte) 13), new cz2(802480018, true, new bh0((List) mx6Var, obj5, obj4, obj3, obj2, (byte) 4)));
                return woiVar;
            case 9:
                i53.A((hc3) obj6, null, null, new ju6((yz) obj3, (rma) obj, (yz) obj2, (e4a) obj5, (e4a) obj4, null), 3);
                return woiVar;
            case 10:
                ahk ahkVar = (ahk) obj6;
                ((kd4) obj).getClass();
                y17 y17Var = new y17((Activity) obj3, (FrameLayout) obj2, (e4a) obj5, (e4a) obj4);
                ahkVar.getClass();
                ahkVar.q.add(y17Var);
                return new db1(ahkVar, y17Var, b7);
            case 11:
                ArrayList arrayList = (ArrayList) obj6;
                m1d m1dVar = (m1d) obj5;
                List list2 = (List) obj4;
                u65 u65Var = (u65) obj3;
                xk7 xk7Var = (xk7) obj2;
                bqb bqbVar = (bqb) obj;
                vdg vdgVar = bqbVar.e;
                int iC = vdgVar != null ? vdgVar.c() : 0;
                int iE = 0;
                for (int i = 0; i < iC; i++) {
                    iE += (int) (xk7Var.t == dsa.q ? bqbVar.e(i) & 4294967295L : bqbVar.e(i) >> 32);
                }
                if (arrayList != null) {
                    arrayList.add(Integer.valueOf(iE));
                }
                if (m1dVar.q != list2.size()) {
                    m1dVar.q++;
                } else if (u65Var != null && arrayList != null) {
                    gt5 gt5Var = u65Var.t;
                    int size = arrayList.size();
                    int iL0 = Integer.MIN_VALUE;
                    for (int i2 = 0; i2 < size; i2++) {
                        iL0 = pv2.l0(new int[0], ((Number) arrayList.get(i2)).intValue());
                    }
                    if (iL0 != Integer.MIN_VALUE) {
                        gt5Var.j(Integer.valueOf(iL0));
                    }
                }
                return woiVar;
            case 12:
                String str2 = (String) obj3;
                l8a l8aVar = (l8a) obj2;
                e4a e4aVar5 = (e4a) obj5;
                e4a e4aVar6 = (e4a) obj4;
                mn7 mn7Var3 = (mn7) obj;
                mn7Var3.getClass();
                for (zk0 zk0Var : (mx6) obj6) {
                    mn7.t0(mn7Var3, "h:" + zk0Var.a, new cz2(850767422, true, new vh((Object) zk0Var, (Object) str2, (Object) l8aVar, e4aVar5, (byte) 22)), 2);
                    mx6 mx6Var2 = zk0Var.b;
                    l8a l8aVar2 = l8aVar;
                    e4a e4aVar7 = e4aVar5;
                    l8aVar = l8aVar2;
                    e4aVar5 = e4aVar7;
                    mn7Var3.u0(((k0) mx6Var2).b(), new gl5(new c7a(b7), mx6Var2, b5), new nv1(mx6Var2, (byte) 15), new cz2(802480018, true, new ov1((List) mx6Var2, (Object) l8aVar2, (Object) e4aVar7, (Object) e4aVar6, (byte) 13)));
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                v2 v2Var = (v2) obj6;
                nk7 nk7Var = (nk7) obj;
                nk7Var.getClass();
                nk7Var.t0(v2Var.b(), new gl5(new wva(b3), v2Var, (byte) 29), null, new zb(v2Var, (byte) 6), new cz2(-1117249557, true, new bh0((List) v2Var, obj5, obj2, obj4, obj3, (byte) 5)));
                return woiVar;
            case 14:
                ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) obj6;
                mob mobVar = (mob) obj;
                mobVar.getClass();
                concurrentLinkedQueue.add(new bcd(mobVar.a));
                ((aca) obj5).getClass();
                aca.a((ArrayList) obj4, concurrentLinkedQueue, (gt5) obj3, (gt5) obj2);
                return woiVar;
            case 15:
                List list3 = (List) obj6;
                mn7 mn7Var4 = (mn7) obj;
                mn7Var4.getClass();
                mn7Var4.u0(list3.size(), new uib(new nwb(b7), list3, (byte) 5), new w7a(list3, (byte) 11), new cz2(802480018, true, new bh0(list3, obj5, obj4, obj3, obj2, (byte) 6)));
                return woiVar;
            case 16:
                List list4 = (List) obj6;
                mn7 mn7Var5 = (mn7) obj;
                mn7Var5.getClass();
                mn7Var5.u0(list4.size(), new uib(new nwb(b3), list4, (byte) 9), new w7a(list4, (byte) 17), new cz2(802480018, true, new bh0(list4, obj5, obj4, obj3, obj2, (byte) 7)));
                return woiVar;
            case 17:
                qx3 qx3Var = (qx3) obj6;
                hc3 hc3Var = (hc3) obj5;
                s4c s4cVar = (s4c) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                int iIntValue2 = ((Integer) obj).intValue();
                if (((c4b) qx3Var.e.u).h() == iIntValue2) {
                    i53.A(hc3Var, null, null, new bm1(s4cVar, arrayList2, iIntValue2, arrayList3, null, (byte) 4), 3);
                } else {
                    i53.A(hc3Var, null, null, new mj6(qx3Var, iIntValue2, ja3Var, b6), 3);
                }
                return woiVar;
            case 18:
                String str3 = (String) obj4;
                sab sabVar = (sab) obj3;
                l8e l8eVar = (l8e) obj;
                l8eVar.getClass();
                j8e.j(l8eVar, ((String) obj6) + str3 + sabVar.b + str3 + ((String) obj2));
                j8e.s(l8eVar, ((rab) ((e4a) obj5).getValue()) == sabVar.a);
                return woiVar;
            case 19:
                z0g z0gVar = (z0g) obj6;
                mn7 mn7Var6 = (mn7) obj;
                mn7Var6.getClass();
                mx6 mx6Var3 = z0gVar.c;
                mn7Var6.u0(((k0) mx6Var3).b(), new pyd(new n6f((byte) 24), mx6Var3, b3), new jne(mx6Var3, (byte) 3), new cz2(802480018, true, new bh0((List) mx6Var3, obj5, obj4, obj3, obj2, (byte) 10)));
                if (z0gVar.b) {
                    mn7.t0(mn7Var6, null, ihk.W, 3);
                }
                return woiVar;
            case 20:
                ArrayList arrayList4 = (ArrayList) obj6;
                t8g t8gVar = (t8g) obj5;
                ea8 ea8Var = (ea8) obj3;
                mn7 mn7Var7 = (mn7) obj;
                mn7Var7.getClass();
                mn7.t0(mn7Var7, "legend", new cz2(446750894, true, new dne(t8gVar, (zd9) obj4, ea8Var, b6)), 2);
                List listY1 = ql2.y1(zsk.W(bn1.E(arrayList4)));
                mn7Var7.u0(listY1.size(), new pyd(new nu(arrayList4, b4), listY1, b2), new jne(listY1, (byte) 4), new cz2(802480018, true, new bh0(listY1, (Object) arrayList4, obj2, (Object) t8gVar, (Object) ea8Var, (byte) 11)));
                return woiVar;
            case 21:
                mx6 mx6Var4 = (mx6) obj6;
                mn7 mn7Var8 = (mn7) obj;
                mn7Var8.getClass();
                mn7Var8.u0(((k0) mx6Var4).b(), new pyd(new k0g(b5), mx6Var4, (byte) 16), new jne(mx6Var4, (byte) 7), new cz2(802480018, true, new bh0((List) mx6Var4, obj5, obj4, obj3, obj2, (byte) 12)));
                return woiVar;
            default:
                ana anaVar = (ana) obj5;
                c4h c4hVar = (c4h) obj4;
                eq7 eq7Var = (eq7) obj3;
                h1g h1gVar = (h1g) obj2;
                ei7 ei7Var = (ei7) obj;
                ei7Var.a();
                float fH = ((bi3) obj6).c.h();
                if (fH != 0.0f) {
                    long j2 = c4hVar.b;
                    int i3 = h5h.c;
                    int iG = anaVar.g((int) (j2 >> 32));
                    v4h v4hVarE = eq7Var.e();
                    b1d b1dVarC = v4hVarE != null ? v4hVarE.a.c(iG) : new b1d(0.0f, 0.0f, 0.0f, 0.0f);
                    float fFloor = (float) Math.floor(ei7Var.y0(2.0f));
                    if (fFloor < 1.0f) {
                        fFloor = 1.0f;
                    }
                    float f = fFloor / 2.0f;
                    float f2 = b1dVarC.a + f;
                    float fIntBitsToFloat5 = Float.intBitsToFloat((int) (ei7Var.q.i() >> 32)) - f;
                    if (f2 > fIntBitsToFloat5) {
                        f2 = fIntBitsToFloat5;
                    }
                    if (f2 >= f) {
                        f = f2;
                    }
                    float fFloor2 = ((int) fFloor) % 2 == 1 ? ((float) Math.floor(f)) + 0.5f : (float) Math.rint(f);
                    ei7Var.d(h1gVar, (((long) Float.floatToRawIntBits(fFloor2)) << 32) | (((long) Float.floatToRawIntBits(b1dVarC.b)) & 4294967295L), (((long) Float.floatToRawIntBits(fFloor2)) << 32) | (((long) Float.floatToRawIntBits(b1dVarC.d)) & 4294967295L), fFloor, fH);
                }
                return woiVar;
        }
    }

    public /* synthetic */ p9(pq0 pq0Var, et5 et5Var, pq0 pq0Var2, e4a e4aVar, e4a e4aVar2) {
        this.q = (byte) 1;
        this.t = pq0Var;
        this.u = et5Var;
        this.x = pq0Var2;
        this.v = e4aVar;
        this.w = e4aVar2;
    }

    public /* synthetic */ p9(omb ombVar, uj0 uj0Var, e4a e4aVar, e4a e4aVar2, e4a e4aVar3) {
        this.q = (byte) 4;
        this.t = ombVar;
        this.u = uj0Var;
        this.v = e4aVar;
        this.w = e4aVar2;
        this.x = e4aVar3;
    }

    public /* synthetic */ p9(Object obj, Object obj2, Object obj3, e4a e4aVar, e4a e4aVar2, byte b) {
        this.q = b;
        this.t = obj;
        this.x = obj2;
        this.u = obj3;
        this.v = e4aVar;
        this.w = e4aVar2;
    }

    public /* synthetic */ p9(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.q = b;
        this.t = obj;
        this.v = obj2;
        this.w = obj3;
        this.x = obj4;
        this.u = obj5;
    }

    public /* synthetic */ p9(String str, String str2, sab sabVar, String str3, e4a e4aVar) {
        this.q = (byte) 18;
        this.t = str;
        this.w = str2;
        this.x = sabVar;
        this.u = str3;
        this.v = e4aVar;
    }

    public /* synthetic */ p9(ArrayList arrayList, m1d m1dVar, List list, u65 u65Var, int i, xk7 xk7Var) {
        this.q = (byte) 11;
        this.t = arrayList;
        this.v = m1dVar;
        this.w = list;
        this.x = u65Var;
        this.u = xk7Var;
    }
}
