package defpackage;

import com.cinopsys.movieshows.MainActivity;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class it7 extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public boolean x;
    public Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ it7(Object obj, Object obj2, Object obj3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
    }

    private final Object z(Object obj) {
        Object value;
        Object objO;
        Object value2;
        Object value3;
        qza qzaVar = (qza) this.y;
        n5g n5gVar = qzaVar.L;
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, pxa.a((pxa) value, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, true, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -1, Integer.MAX_VALUE, 33554431)));
            w1 w1VarB = qzaVar.n.b();
            yth ythVarK = sqh.K((qti) this.z);
            String str = (String) this.A;
            boolean z2 = ((pxa) n5gVar.getValue()).i0;
            this.x = true;
            objO = ((xq2) w1VarB.t).O(ythVarK, str, z2, this);
            jc3 jc3Var = jc3.q;
            if (objO == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
            objO = obj;
        }
        oq2 oq2Var = (oq2) objO;
        if (oq2Var instanceof nq2) {
            do {
                value3 = n5gVar.getValue();
            } while (!n5gVar.i(value3, pxa.a((pxa) value3, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, "", false, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -1, 268435455, 33554431)));
        } else {
            if (!(oq2Var instanceof mq2)) {
                qp3.c();
                return null;
            }
            do {
                value2 = n5gVar.getValue();
            } while (!n5gVar.i(value2, pxa.a((pxa) value2, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, null, false, ((mq2) oq2Var).a, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -1, Integer.MAX_VALUE, 33554427)));
        }
        return woi.a;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((it7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 1:
                return ((it7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 2:
                return ((it7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 3:
                return ((it7) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((it7) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                return ((it7) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 6:
                return ((it7) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 7:
                return ((it7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 8:
                return ((it7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 9:
                return ((it7) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 10:
                return ((it7) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 11:
                return ((it7) v((ja3) obj2, (List) obj)).x(woiVar);
            case 12:
                return ((it7) v((ja3) obj2, (tn9) obj)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((it7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 14:
                return ((it7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 15:
                return ((it7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 16:
                return ((it7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 17:
                return ((it7) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 18:
                return ((it7) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 19:
                return ((it7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 20:
                return ((it7) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 21:
                return ((it7) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 22:
                return ((it7) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 23:
                return ((it7) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 24:
                return ((it7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 25:
                return ((it7) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 26:
                return ((it7) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 27:
                return ((it7) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 28:
                return ((it7) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((it7) v((ja3) obj2, (sxa) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.A;
        switch (b) {
            case 0:
                it7 it7Var = new it7((byte) 0, ja3Var, (jt7) this.z, (lt7) obj2);
                it7Var.y = obj;
                return it7Var;
            case 1:
                it7 it7Var2 = new it7((byte) 1, ja3Var, (jt7) this.z, (List) obj2);
                it7Var2.y = obj;
                return it7Var2;
            case 2:
                it7 it7Var3 = new it7((byte) 2, ja3Var, (jt7) this.z, (ArrayList) obj2);
                it7Var3.y = obj;
                return it7Var3;
            case 3:
                return new it7((d18) this.y, (qx3) this.z, (e4a) obj2, ja3Var, (byte) 3);
            case 4:
                return new it7((qx3) this.y, (z68) this.z, (e4a) obj2, ja3Var, (byte) 4);
            case 5:
                return new it7((d28) this.y, (String) this.z, (z68) obj2, ja3Var, (byte) 5);
            case 6:
                return new it7((d28) this.y, (String) this.z, (mx6) obj2, ja3Var, (byte) 6);
            case 7:
                it7 it7Var4 = new it7((byte) 7, ja3Var, (ob8) this.z, (pb8) obj2);
                it7Var4.y = obj;
                return it7Var4;
            case 8:
                it7 it7Var5 = new it7((byte) 8, ja3Var, (ob8) this.z, (List) obj2);
                it7Var5.y = obj;
                return it7Var5;
            case 9:
                return new it7((byte) 9, ja3Var, (e4a) this.z, (MainActivity) obj2);
            case 10:
                it7 it7Var6 = new it7((byte) 10, ja3Var, (hp8) this.z, (n29) obj2);
                it7Var6.y = obj;
                return it7Var6;
            case 11:
                it7 it7Var7 = new it7((byte) 11, ja3Var, (e29) this.z, (dlc) obj2);
                it7Var7.y = obj;
                return it7Var7;
            case 12:
                it7 it7Var8 = new it7((byte) 12, ja3Var, (ip9) this.z, (String) obj2);
                it7Var8.y = obj;
                return it7Var8;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                it7 it7Var9 = new it7((byte) 13, ja3Var, (lq9) this.z, (mj1) obj2);
                it7Var9.y = obj;
                return it7Var9;
            case 14:
                it7 it7Var10 = new it7((byte) 14, ja3Var, (lq9) this.z, (zb6) obj2);
                it7Var10.y = obj;
                return it7Var10;
            case 15:
                it7 it7Var11 = new it7((byte) 15, ja3Var, (mv9) this.z, (List) obj2);
                it7Var11.y = obj;
                return it7Var11;
            case 16:
                it7 it7Var12 = new it7((byte) 16, ja3Var, (mv9) this.z, (n0a) obj2);
                it7Var12.y = obj;
                return it7Var12;
            case 17:
                it7 it7Var13 = new it7((byte) 17, ja3Var, (l0a) this.z, (nv9) obj2);
                it7Var13.y = obj;
                return it7Var13;
            case 18:
                it7 it7Var14 = new it7((byte) 18, ja3Var, (w73) this.z, (l0a) obj2);
                it7Var14.y = obj;
                return it7Var14;
            case 19:
                it7 it7Var15 = new it7((byte) 19, ja3Var, (t0a) this.z, (ArrayList) obj2);
                it7Var15.y = obj;
                return it7Var15;
            case 20:
                return new it7((cyf) this.y, (String) this.z, (f5a) obj2, ja3Var, (byte) 20);
            case 21:
                return new it7((ll8) this.y, (gt5) this.z, (e4a) obj2, ja3Var, (byte) 21);
            case 22:
                return new it7((l8a) this.y, (String) this.z, (ll8) obj2, ja3Var, (byte) 22);
            case 23:
                it7 it7Var16 = new it7((rp1) obj2, ja3Var);
                it7Var16.y = obj;
                return it7Var16;
            case 24:
                it7 it7Var17 = new it7((byte) 24, ja3Var, (aea) this.z, (List) obj2);
                it7Var17.y = obj;
                return it7Var17;
            case 25:
                it7 it7Var18 = new it7((byte) 25, ja3Var, (aea) this.z, (cea) obj2);
                it7Var18.y = obj;
                return it7Var18;
            case 26:
                return new it7((ArrayList) this.y, (qx3) this.z, (e4a) obj2, ja3Var, (byte) 26);
            case 27:
                return new it7((qza) this.y, (wxa) this.z, (Set) obj2, ja3Var, (byte) 27);
            case 28:
                return new it7((qza) this.y, (qti) this.z, (String) obj2, ja3Var, (byte) 28);
            default:
                it7 it7Var19 = new it7((byte) 29, ja3Var, (qza) this.z, (rxa) obj2);
                it7Var19.y = obj;
                return it7Var19;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v116 */
    /* JADX WARN: Type inference failed for: r1v117 */
    /* JADX WARN: Type inference failed for: r1v89, types: [u97] */
    /* JADX WARN: Type inference failed for: r1v91, types: [u97] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objF;
        Object value;
        d18 d18Var;
        Object value2;
        d18 d18Var2;
        Object value3;
        Object objP;
        Object value4;
        Object objW;
        MainActivity mainActivity;
        Object acdVar;
        Object objW2;
        Object objK;
        Object acdVar2;
        Object objJ;
        Object value5;
        Object objS;
        Object value6;
        c8a c8aVar;
        ll8 ll8VarA;
        Object objT;
        Object objW3;
        byte b = this.w;
        ?? r1 = 2;
        char c = 2;
        char c2 = 2;
        byte b2 = 0;
        byte b3 = 3;
        woi woiVar = woi.a;
        Object obj2 = this.A;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.y;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                ((jt7) this.z).b.V(bjdVar, (lt7) obj2);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 1:
                bjd bjdVar2 = (bjd) this.y;
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                ((jt7) this.z).b.U(bjdVar2, (List) obj2);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 2:
                bjd bjdVar3 = (bjd) this.y;
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                ((jt7) this.z).d.U(bjdVar3, (ArrayList) obj2);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 3:
                qx3 qx3Var = (qx3) this.z;
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                zk4 zk4Var = a18.a;
                int iIndexOf = ((mx6) ((e4a) obj2).getValue()).indexOf(((d18) this.y).o);
                if (iIndexOf < 0 || iIndexOf == ((c4b) qx3Var.e.u).h() || qx3Var.l.a()) {
                    return woiVar;
                }
                this.x = true;
                return u2b.u(qx3Var, iIndexOf, this) == jc3Var ? jc3Var : woiVar;
            case 4:
                boolean z5 = this.x;
                if (z5) {
                    if (z5) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                qx3 qx3Var2 = (qx3) this.y;
                zk4 zk4Var2 = a18.a;
                int iIndexOf2 = ((mx6) ((e4a) obj2).getValue()).indexOf((z68) this.z);
                this.x = true;
                return qx3Var2.f(iIndexOf2, ayc.e0(0.0f, 0.0f, null, 7), this) == jc3Var ? jc3Var : woiVar;
            case 5:
                z68 z68Var = (z68) obj2;
                d28 d28Var = (d28) this.y;
                n5g n5gVar = d28Var.s;
                boolean z6 = this.x;
                if (!z6) {
                    d26.N(obj);
                    d18 d18Var3 = (d18) n5gVar.getValue();
                    g38 g38Var = d28Var.c;
                    String str = (String) this.z;
                    String strB = d28.B(z68Var);
                    String strZ = d28.z(d18Var3.r);
                    String strA = d28.A(d18Var3.s);
                    this.x = true;
                    objF = g38Var.f(str, 1, strB, strZ, strA, this);
                    if (objF == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z6) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objF = ((dcd) obj).q;
                }
                if (dcd.a(objF) != null) {
                    do {
                        value = n5gVar.getValue();
                        d18Var = (d18) value;
                    } while (!n5gVar.i(value, d18.a(d18Var, null, null, null, null, null, null, null, d18Var.h.l(z68Var), d18Var.i.d(z68Var), 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -385, -1, 7)));
                    return woiVar;
                }
                m48 m48Var = (m48) objF;
                LinkedHashMap linkedHashMap = d28Var.v;
                List list = m48Var.a;
                b3b b3bVar = m48Var.b;
                linkedHashMap.put(z68Var, new g18(b3bVar.a, list, b3bVar.b()));
                do {
                    value2 = n5gVar.getValue();
                    d18Var2 = (d18) value2;
                } while (!n5gVar.i(value2, d18.a(d18Var2, null, null, null, null, null, null, null, d18Var2.h.l(z68Var), null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -129, -1, 7)));
                d28Var.n(z68Var);
                return woiVar;
            case 6:
                d28 d28Var2 = (d28) this.y;
                n5g n5gVar2 = d28Var2.s;
                boolean z7 = this.x;
                if (!z7) {
                    d26.N(obj);
                    do {
                        value3 = n5gVar2.getValue();
                    } while (!n5gVar2.i(value3, d18.a((d18) value3, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, true, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -1073741825, -1, 7)));
                    this.x = true;
                    objP = d28Var2.c.p(this, (String) this.z, (mx6) obj2);
                    if (objP == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z7) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objP = ((dcd) obj).q;
                }
                d28Var2.D = null;
                do {
                    value4 = n5gVar2.getValue();
                } while (!n5gVar2.i(value4, d18.a((d18) value4, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -1610612737, -1, 7)));
                if (!(objP instanceof acd)) {
                    return woiVar;
                }
                d28Var2.I();
                return woiVar;
            case 7:
                bjd bjdVar4 = (bjd) this.y;
                boolean z8 = this.x;
                if (!z8) {
                    d26.N(obj);
                    this.y = null;
                    this.x = true;
                    objW = ((ob8) this.z).b.W(bjdVar4, (pb8) obj2, this);
                    if (objW == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z8) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objW = obj;
                }
                return new Long(((Number) objW).longValue());
            case 8:
                bjd bjdVar5 = (bjd) this.y;
                boolean z9 = this.x;
                if (z9) {
                    if (z9) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                ((ob8) this.z).b.U(bjdVar5, (List) obj2);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 9:
                boolean z10 = this.x;
                if (!z10) {
                    d26.N(obj);
                    e4a e4aVar = (e4a) this.z;
                    int i = MainActivity.M0;
                    fji fjiVar = (fji) e4aVar.getValue();
                    if (fjiVar == null) {
                        return woiVar;
                    }
                    MainActivity mainActivity2 = (MainActivity) obj2;
                    mpi mpiVar = mainActivity2.d0;
                    if (mpiVar == null) {
                        e77.X("unlockStrip");
                        throw null;
                    }
                    un unVar = new un(1, mpiVar, mpi.class, "awaitVerdict", "awaitVerdict(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 26);
                    nq6 nq6Var = new nq6(mainActivity2, ja3Var, (byte) 10);
                    mgg mggVar = mainActivity2.j0;
                    if (mggVar == null) {
                        e77.X("supportPromptManager");
                        throw null;
                    }
                    eb1 eb1Var = new eb1(2, mggVar, mgg.class, "maybeTriggerSupportPrompt", "maybeTriggerSupportPrompt(Lcom/cinopsys/movieshows/feature/inappreview/TriggerEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 8);
                    ut7 ut7Var = new ut7(0, mainActivity2, MainActivity.class, "markHardPrompt", "markHardPrompt()V", 0, (byte) 2);
                    this.y = mainActivity2;
                    this.x = true;
                    if (vbb.J0(fjiVar, unVar, nq6Var, eb1Var, ut7Var, this) == jc3Var) {
                        return jc3Var;
                    }
                    mainActivity = mainActivity2;
                } else {
                    if (!z10) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mainActivity = (MainActivity) this.y;
                    d26.N(obj);
                }
                ey6 ey6Var = mainActivity.a0;
                if (ey6Var != null) {
                    ey6Var.e.j(null);
                    return woiVar;
                }
                e77.X("inAppReviewManager");
                throw null;
            case 10:
                boolean z11 = this.x;
                try {
                    if (!z11) {
                        d26.N(obj);
                        n29 n29Var = (n29) obj2;
                        m29 m29Var = ((hp8) this.z).a;
                        this.y = null;
                        this.x = true;
                        if (m29Var.c(n29Var, this) == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z11) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    acdVar = woiVar;
                    break;
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                Throwable thA = dcd.a(acdVar);
                if (thA == null) {
                    return woiVar;
                }
                leg.g0("MdblistDailyBudget", "Quota persist failed", thA);
                return woiVar;
            case 11:
                List list2 = (List) this.y;
                boolean z12 = this.x;
                if (!z12) {
                    d26.N(obj);
                    this.y = null;
                    this.x = true;
                    return ((e29) this.z).n.l((dlc) obj2, list2, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z12) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 12:
                tn9 tn9Var = (tn9) this.y;
                boolean z13 = this.x;
                if (z13) {
                    if (z13) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                hn9 hn9Var = ((ip9) this.z).d;
                this.y = null;
                this.x = true;
                Object objG = hn9Var.g(new zi9(hn9Var, (String) obj2, tn9Var, c), this);
                if (objG != jc3Var) {
                    objG = woiVar;
                }
                return objG == jc3Var ? jc3Var : woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                bjd bjdVar6 = (bjd) this.y;
                boolean z14 = this.x;
                if (z14) {
                    if (z14) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                ((lq9) this.z).b.V(bjdVar6, (mj1) obj2);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 14:
                bjd bjdVar7 = (bjd) this.y;
                boolean z15 = this.x;
                if (z15) {
                    if (z15) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                ((lq9) this.z).c.V(bjdVar7, (zb6) obj2);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 15:
                bjd bjdVar8 = (bjd) this.y;
                boolean z16 = this.x;
                if (z16) {
                    if (z16) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                ((mv9) this.z).d.U(bjdVar8, (List) obj2);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 16:
                bjd bjdVar9 = (bjd) this.y;
                boolean z17 = this.x;
                if (!z17) {
                    d26.N(obj);
                    this.y = null;
                    this.x = true;
                    objW2 = ((mv9) this.z).b.W(bjdVar9, (n0a) obj2, this);
                    if (objW2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z17) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objW2 = obj;
                }
                return new Long(((Number) objW2).longValue());
            case 17:
                nv9 nv9Var = (nv9) obj2;
                l0a l0aVar = (l0a) this.z;
                hc3 hc3Var = (hc3) this.y;
                boolean z18 = this.x;
                if (!z18) {
                    d26.N(obj);
                    this.y = hc3Var;
                    this.x = true;
                    objK = l0aVar.K(this);
                    if (objK == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z18) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objK = obj;
                }
                boolean zBooleanValue = ((Boolean) objK).booleanValue();
                i53.A(hc3Var, null, null, new uz9(l0aVar, nv9Var, ja3Var, b3), 3);
                byte b4 = 4;
                i53.A(hc3Var, null, null, new uz9(l0aVar, nv9Var, ja3Var, b4), 3);
                i53.A(hc3Var, null, null, new wz9(l0aVar, zBooleanValue, ja3Var, b2), 3);
                i53.A(hc3Var, null, null, new qz9(l0aVar, ja3Var, b3), 3);
                i53.A(hc3Var, null, null, new uz9(l0aVar, nv9Var, ja3Var, (byte) 5), 3);
                i53.A(hc3Var, null, null, new qz9(l0aVar, ja3Var, b4), 3);
                return woiVar;
            case 18:
                boolean z19 = this.x;
                try {
                    if (!z19) {
                        d26.N(obj);
                        w73 w73Var = (w73) this.z;
                        String str2 = ((l0a) obj2).z;
                        wh9 wh9Var = wh9.t;
                        this.y = null;
                        this.x = true;
                        objJ = w73Var.J(str2, wh9Var, this);
                        if (objJ == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z19) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objJ = obj;
                    }
                    acdVar2 = (List) objJ;
                    break;
                } catch (Throwable th2) {
                    acdVar2 = new acd(th2);
                }
                return new dcd(acdVar2);
            case 19:
                bjd bjdVar10 = (bjd) this.y;
                boolean z20 = this.x;
                if (z20) {
                    if (z20) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                ((t0a) this.z).b.U(bjdVar10, (ArrayList) obj2);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 20:
                boolean z21 = this.x;
                if (!z21) {
                    d26.N(obj);
                    cyf cyfVar = (cyf) this.y;
                    String str3 = (String) this.z;
                    this.x = true;
                    if (cyf.b(cyfVar, str3, null, null, this, 14) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z21) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                n5g n5gVar3 = ((f5a) obj2).e;
                do {
                    value5 = n5gVar3.getValue();
                } while (!n5gVar3.i(value5, c5a.a((c5a) value5, null, null, null, null, false, null, null, null, false, null, false, false, null, false, null, 32767)));
                return woiVar;
            case 21:
                e4a e4aVar2 = (e4a) obj2;
                boolean z22 = this.x;
                if (!z22) {
                    d26.N(obj);
                    if (e77.i((String) e4aVar2.getValue(), ((ll8) this.y).b)) {
                        return woiVar;
                    }
                    this.x = true;
                    if (bf3.p(400L, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z22) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                ((gt5) this.z).j((String) e4aVar2.getValue());
                return woiVar;
            case 22:
                ll8 ll8Var = (ll8) obj2;
                l8a l8aVar = (l8a) this.y;
                boolean z23 = this.x;
                if (!z23) {
                    d26.N(obj);
                    String str4 = (String) this.z;
                    boolean z24 = ll8Var.a.c;
                    this.x = true;
                    objS = l8aVar.s(this, str4, z24, true);
                    if (objS == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z23) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objS = obj;
                }
                List list3 = (List) objS;
                n5g n5gVar4 = l8aVar.h;
                do {
                    value6 = n5gVar4.getValue();
                    c8aVar = (c8a) value6;
                    ll8 ll8Var2 = c8aVar.d;
                    if (ll8Var2 != null) {
                        List list4 = list3 == null ? mp4.q : list3;
                        yk0 yk0Var = ll8Var.a;
                        ll8VarA = ll8.a(ll8Var2, null, ayc.h0(r7a.a(list4, yk0Var.d, yk0Var.e)), false, list3 == null, 3);
                    } else {
                        ll8VarA = null;
                    }
                } while (!n5gVar4.i(value6, c8a.a(c8aVar, null, null, null, ll8VarA, null, null, 0, 0, 247)));
                return woiVar;
            case 23:
                hc3 hc3Var2 = (hc3) this.y;
                boolean z25 = this.x;
                try {
                    if (!z25) {
                        d26.N(obj);
                        p4g p4gVarA = i53.A(hc3Var2, null, null, new ab4((int) c2, ja3Var, (byte) 7), 3);
                        this.y = null;
                        this.z = p4gVarA;
                        this.x = true;
                        objT = ((rp1) obj2).t(this);
                        r1 = p4gVarA;
                        if (objT == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z25) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        p4g p4gVar = (p4g) this.z;
                        d26.N(obj);
                        objT = obj;
                        r1 = p4gVar;
                    }
                    r1.l(null);
                    return objT;
                } catch (Throwable th3) {
                    r1.l(null);
                    throw th3;
                }
            case 24:
                bjd bjdVar11 = (bjd) this.y;
                boolean z26 = this.x;
                if (z26) {
                    if (z26) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                ((aea) this.z).e.F(bjdVar11, (List) obj2);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 25:
                bjd bjdVar12 = (bjd) this.y;
                boolean z27 = this.x;
                if (!z27) {
                    d26.N(obj);
                    this.y = null;
                    this.x = true;
                    objW3 = ((aea) this.z).b.W(bjdVar12, (cea) obj2, this);
                    if (objW3 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z27) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objW3 = obj;
                }
                return new Long(((Number) objW3).longValue());
            case 26:
                e4a e4aVar3 = (e4a) obj2;
                boolean z28 = this.x;
                if (z28) {
                    if (z28) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                List list5 = yfa.a;
                if (((Boolean) e4aVar3.getValue()).booleanValue()) {
                    e4aVar3.setValue(Boolean.FALSE);
                    return woiVar;
                }
                do7 do7Var = (do7) ((ArrayList) this.y).get(((c4b) ((qx3) this.z).e.u).h());
                this.x = true;
                pq6 pq6Var = do7.w;
                return do7Var.f(0, 0, this) == jc3Var ? jc3Var : woiVar;
            case 27:
                boolean z29 = this.x;
                if (!z29) {
                    d26.N(obj);
                    this.x = true;
                    return ((qza) this.y).g((wxa) this.z, (Set) obj2, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z29) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 28:
                return z(obj);
            default:
                sxa sxaVar = (sxa) this.y;
                boolean z30 = this.x;
                if (!z30) {
                    d26.N(obj);
                    this.y = null;
                    this.x = true;
                    return ((qza) this.z).i((rxa) obj2, sxaVar, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z30) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public it7(rp1 rp1Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 23;
        this.A = rp1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ it7(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.A = obj2;
    }
}
