package defpackage;

import android.content.Context;
import androidx.glance.session.SessionWorker;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class sbe extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sbe(boolean z, et5 et5Var, Context context, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.x = z;
        this.y = et5Var;
        this.z = context;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Throwable {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((sbe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                ((sbe) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 2:
                return ((sbe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 3:
                return ((sbe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((sbe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                return ((sbe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 6:
                return ((sbe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 7:
                return ((sbe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 8:
                return ((sbe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 9:
                return ((sbe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 10:
                return ((sbe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 11:
                return ((sbe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 12:
                return ((sbe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((sbe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 14:
                return ((sbe) v((ja3) obj2, (cze) obj)).x(woiVar);
            case 15:
                return ((sbe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 16:
                return ((sbe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 17:
                return ((sbe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 18:
                return ((sbe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 19:
                return ((sbe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 20:
                return ((sbe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 21:
                return ((sbe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 22:
                ((sbe) v((ja3) obj2, (lw) obj)).x(woiVar);
                return jc3.q;
            case 23:
                return ((sbe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 24:
                return ((sbe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 25:
                return ((sbe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 26:
                return ((sbe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 27:
                return ((sbe) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 28:
                return ((sbe) v((ja3) obj2, obj)).x(woiVar);
            default:
                return ((sbe) v((ja3) obj2, (List) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.z;
        switch (b) {
            case 0:
                return new sbe((byte) 0, ja3Var, this.y, obj2);
            case 1:
                return new sbe(this.x, (et5) this.y, (Context) obj2, ja3Var);
            case 2:
                return new sbe((byte) 2, ja3Var, this.y, obj2);
            case 3:
                return new sbe((byte) 3, ja3Var, this.y, obj2);
            case 4:
                return new sbe((byte) 4, ja3Var, this.y, obj2);
            case 5:
                sbe sbeVar = new sbe((tme) obj2, ja3Var, (byte) 5);
                sbeVar.y = obj;
                return sbeVar;
            case 6:
                return new sbe((byte) 6, ja3Var, this.y, obj2);
            case 7:
                return new sbe((byte) 7, ja3Var, this.y, obj2);
            case 8:
                return new sbe((byte) 8, ja3Var, this.y, obj2);
            case 9:
                return new sbe((byte) 9, ja3Var, this.y, obj2);
            case 10:
                return new sbe((byte) 10, ja3Var, this.y, obj2);
            case 11:
                return new sbe((byte) 11, ja3Var, this.y, obj2);
            case 12:
                return new sbe((byte) 12, ja3Var, this.y, obj2);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new sbe((byte) 13, ja3Var, this.y, obj2);
            case 14:
                sbe sbeVar2 = new sbe((kgf) obj2, ja3Var, (byte) 14);
                sbeVar2.y = obj;
                return sbeVar2;
            case 15:
                return new sbe((byte) 15, ja3Var, this.y, obj2);
            case 16:
                return new sbe((byte) 16, ja3Var, this.y, obj2);
            case 17:
                return new sbe((byte) 17, ja3Var, this.y, obj2);
            case 18:
                return new sbe((byte) 18, ja3Var, this.y, obj2);
            case 19:
                return new sbe((byte) 19, ja3Var, this.y, obj2);
            case 20:
                return new sbe((byte) 20, ja3Var, this.y, obj2);
            case 21:
                return new sbe((byte) 21, ja3Var, this.y, obj2);
            case 22:
                sbe sbeVar3 = new sbe((h1h) obj2, ja3Var, (byte) 22);
                sbeVar3.y = obj;
                return sbeVar3;
            case 23:
                sbe sbeVar4 = new sbe((j2h) obj2, ja3Var, (byte) 23);
                sbeVar4.y = obj;
                return sbeVar4;
            case 24:
                return new sbe((byte) 24, ja3Var, this.y, obj2);
            case 25:
                return new sbe((byte) 25, ja3Var, this.y, obj2);
            case 26:
                return new sbe((byte) 26, ja3Var, this.y, obj2);
            case 27:
                return new sbe((byte) 27, ja3Var, this.y, obj2);
            case 28:
                sbe sbeVar5 = new sbe((sg5) obj2, ja3Var, (byte) 28);
                sbeVar5.y = obj;
                return sbeVar5;
            default:
                sbe sbeVar6 = new sbe((v2j) obj2, ja3Var, (byte) 29);
                sbeVar6.y = obj;
                return sbeVar6;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v6, types: [mx6] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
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
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        Object objT;
        Object acdVar;
        Object value;
        ome omeVar;
        ?? arrayList;
        String str;
        Object value2;
        Object objM;
        Object objB;
        Object value3;
        ome omeVar2;
        mx6 mx6VarH0;
        List list;
        Object objQ;
        Object value4;
        ome omeVar3;
        Object objP;
        Object value5;
        Object objB2;
        Object value6;
        byte b = this.w;
        byte b2 = 10;
        mp4 mp4Var = mp4.q;
        boolean z = false;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        Object obj2 = this.z;
        byte b3 = 1;
        ?? r9 = 0;
        switch (b) {
            case 0:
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
                wae waeVar = ((SessionWorker) this.y).h;
                rbe rbeVar = new rbe((rc0) obj2, r9 == true ? 1 : 0, b3);
                this.x = true;
                cbe cbeVar = (cbe) waeVar;
                cbeVar.getClass();
                return cbe.a(cbeVar, rbeVar, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                Context context = (Context) obj2;
                d26.N(obj);
                if (this.x) {
                    ((et5) this.y).b();
                    try {
                        ez1.P(context, "market://details?id=" + context.getPackageName());
                    } catch (Exception unused) {
                        ez1.P(context, "https://play.google.com/store/apps/details?id=" + context.getPackageName());
                    }
                    break;
                }
                return woiVar;
            case 2:
                kie kieVar = (kie) this.y;
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        objT = obj;
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                mi4 mi4Var = kieVar.L;
                this.x = true;
                objT = ((c46) mi4Var).t(this);
                if (objT == jc3Var) {
                    return jc3Var;
                }
                li4 li4Var = (li4) objT;
                if (li4Var instanceof ki4) {
                    ((tof) obj2).j(((ki4) li4Var).a);
                    return woiVar;
                }
                if (e77.i(li4Var, ji4.a)) {
                    kieVar.i(true);
                    return woiVar;
                }
                if (e77.i(li4Var, ii4.a)) {
                    kieVar.i(false);
                    return woiVar;
                }
                qp3.c();
                return null;
            case 3:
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
                pe8 pe8Var = ((kie) this.y).q;
                this.x = true;
                Object objA = ((y90) pe8Var.q).a((String) obj2, this);
                if (objA != jc3Var) {
                    objA = woiVar;
                }
                return objA == jc3Var ? jc3Var : woiVar;
            case 4:
                wv0 wv0Var = (wv0) obj2;
                kie kieVar2 = (kie) this.y;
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
                String strC = ((xv0) jk8.R(wv0Var, kieVar2.r)).c();
                gbb gbbVar = kieVar2.c;
                gbbVar.getClass();
                wv0Var.getClass();
                gbbVar.b.g(wv0Var, woiVar);
                rp1 rp1Var = kieVar2.l0;
                this.x = true;
                return rp1Var.b(this, strC) == jc3Var ? jc3Var : woiVar;
            case 5:
                tme tmeVar = (tme) obj2;
                n5g n5gVar = tmeVar.i;
                boolean z6 = this.x;
                try {
                    if (!z6) {
                        d26.N(obj);
                        do {
                            value2 = n5gVar.getValue();
                        } while (!n5gVar.i(value2, ome.b((ome) value2, true, null, 0, null, null, null, null, null, null, null, false, false, false, null, false, false, false, false, false, false, null, null, null, null, null, null, null, false, false, false, null, null, false, null, false, false, null, null, null, null, null, null, false, null, false, -3, 16383)));
                        cme cmeVar = tmeVar.c;
                        kz1 kz1Var = ((ome) n5gVar.getValue()).I;
                        this.y = null;
                        this.x = true;
                        objM = cmeVar.m(kz1Var, this);
                        if (objM == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z6) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objM = obj;
                    }
                    acdVar = (rub) objM;
                    break;
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                Throwable thA = dcd.a(acdVar);
                if (thA != null) {
                    if (thA instanceof CancellationException) {
                        throw thA;
                    }
                    ef8 ef8Var = tmeVar.k;
                    ef8Var.getClass();
                    leg.g0(ef8Var.a, "Profile figures failed", thA);
                }
                if (acdVar instanceof acd) {
                    acdVar = null;
                }
                rub rubVar = (rub) acdVar;
                tmeVar.n = rubVar;
                do {
                    value = n5gVar.getValue();
                    omeVar = (ome) value;
                    if (rubVar != null) {
                        List list2 = rubVar.p;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj3 : list2) {
                            nlc nlcVar = (nlc) obj3;
                            if (nlcVar.b && !nlcVar.d && (str = nlcVar.c) != null && !xcg.X0(str)) {
                                arrayList2.add(obj3);
                            }
                        }
                        arrayList = new ArrayList(rl2.t0(arrayList2, 10));
                        int size = arrayList2.size();
                        int i = 0;
                        while (i < size) {
                            Object obj4 = arrayList2.get(i);
                            i++;
                            arrayList.add(((nlc) obj4).a);
                        }
                    } else {
                        arrayList = 0;
                    }
                    if (arrayList == 0) {
                        arrayList = mp4Var;
                    }
                } while (!n5gVar.i(value, ome.b(omeVar, false, null, 0, null, null, null, null, null, null, null, false, false, false, null, false, false, false, false, false, false, null, null, null, null, null, null, null, false, false, false, null, null, false, null, false, false, ayc.h0(arrayList), ((k0) omeVar.L).isEmpty() ? ayc.m0(ql2.G0(arrayList, 1)) : omeVar.M, null, null, null, null, false, null, false, -3, 16287)));
                tmeVar.i();
                return woiVar;
            case 6:
                j31 j31Var = (j31) obj2;
                tme tmeVar2 = (tme) this.y;
                n5g n5gVar2 = tmeVar2.i;
                boolean z7 = this.x;
                if (!z7) {
                    d26.N(obj);
                    cme cmeVar2 = tmeVar2.c;
                    int i2 = j31Var.a;
                    boolean z8 = j31Var.b;
                    kb0 kb0Var = ((ome) n5gVar2.getValue()).g;
                    this.x = true;
                    objB = cmeVar2.b(i2, z8, kb0Var, this);
                    if (objB == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z7) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objB = obj;
                }
                if0 if0Var = (if0) objB;
                do {
                    value3 = n5gVar2.getValue();
                    omeVar2 = (ome) value3;
                    List list3 = if0Var != null ? if0Var.b : null;
                    if (list3 == null) {
                        list3 = mp4Var;
                    }
                    mx6VarH0 = ayc.h0(list3);
                    list = if0Var != null ? if0Var.a : null;
                    if (list == null) {
                        list = mp4Var;
                    }
                } while (!n5gVar2.i(value3, ome.b(omeVar2, false, null, 0, null, null, null, null, null, null, null, false, false, false, null, false, false, false, false, false, false, null, null, null, null, null, null, null, false, false, false, null, null, false, null, false, false, null, null, null, null, new a21(j31Var, mx6VarH0, ayc.h0(list), if0Var == null, 8), null, false, null, false, -1, 15871)));
                return woiVar;
            case 7:
                boolean z9 = this.x;
                if (!z9) {
                    d26.N(obj);
                    tme tmeVar3 = (tme) this.y;
                    this.x = true;
                    return tmeVar3.d.a(tmeVar3.l, (mje) obj2, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z9) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 8:
                tme tmeVar4 = (tme) this.y;
                n5g n5gVar3 = tmeVar4.i;
                boolean z10 = this.x;
                if (!z10) {
                    d26.N(obj);
                    cme cmeVar3 = tmeVar4.c;
                    kb0 kb0Var2 = ((ome) n5gVar3.getValue()).h;
                    this.x = true;
                    cmeVar3.getClass();
                    objQ = bv3.q(this, new ji(cmeVar3, (String) obj2, kb0Var2, (ja3) null));
                    if (objQ == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z10) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objQ = obj;
                }
                List list4 = (List) objQ;
                do {
                    value4 = n5gVar3.getValue();
                    omeVar3 = (ome) value4;
                } while (!n5gVar3.i(value4, ome.b(omeVar3, false, null, 0, null, null, null, null, null, null, null, false, false, false, null, false, false, false, false, false, false, null, null, null, null, null, null, null, false, false, false, null, null, false, null, false, false, null, null, null, w21.a(omeVar3.O, null, ayc.h0(list4 == null ? mp4Var : list4), null, false, list4 == null, 5), null, null, false, null, false, -1, 16127)));
                return woiVar;
            case 9:
                boolean z11 = this.x;
                if (!z11) {
                    d26.N(obj);
                    this.x = true;
                    return ((tme) this.y).d.b((i4) obj2, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z11) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 10:
                boolean z12 = this.x;
                if (z12) {
                    if (z12) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                tme tmeVar5 = (tme) this.y;
                gle gleVar = tmeVar5.d;
                kb0 kb0Var3 = (kb0) obj2;
                kb0 kb0Var4 = kb0Var3 != ((ome) tmeVar5.i.getValue()).h ? kb0Var3 : null;
                this.x = true;
                return gleVar.c(kb0Var4, this) == jc3Var ? jc3Var : woiVar;
            case 11:
                qx3 qx3Var = (qx3) this.y;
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
                int iH = ((c4b) qx3Var.e.u).h();
                int i3 = ((ome) obj2).d;
                if (iH == i3) {
                    return woiVar;
                }
                this.x = true;
                return qx3Var.f(i3, ayc.e0(0.0f, 0.0f, null, 7), this) == jc3Var ? jc3Var : woiVar;
            case 12:
                boolean z14 = this.x;
                if (!z14) {
                    d26.N(obj);
                    this.x = true;
                    return yz.a(((loe) this.y).f, new rma(0L), (x3g) obj2, null, null, this, 12) == jc3Var ? jc3Var : woiVar;
                }
                if (z14) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                boolean z15 = this.x;
                if (!z15) {
                    d26.N(obj);
                    this.x = true;
                    return ((bze) this.y).s((String) obj2, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z15) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 14:
                cze czeVar = (cze) this.y;
                boolean z16 = this.x;
                if (!z16) {
                    d26.N(obj);
                    if (czeVar.c == null) {
                        ate ateVar = ((kgf) obj2).d;
                        String str2 = czeVar.b;
                        this.y = null;
                        this.x = true;
                        objP = ateVar.p(str2, this);
                        if (objP == jc3Var) {
                            return jc3Var;
                        }
                    }
                    return Boolean.valueOf(z);
                }
                if (!z16) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                objP = obj;
                if (objP != null) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 15:
                boolean z17 = this.x;
                if (z17) {
                    if (z17) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                rg5 rg5Var = ((rpf) this.y).p;
                m7 m7Var = new m7((gw0) obj2, (byte) 14);
                this.x = true;
                return rg5Var.a(m7Var, this) == jc3Var ? jc3Var : woiVar;
            case 16:
                boolean z18 = this.x;
                if (!z18) {
                    d26.N(obj);
                    this.x = true;
                    return ((c3a) this.y).b((ug4) obj2, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z18) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 17:
                boolean z19 = this.x;
                if (!z19) {
                    d26.N(obj);
                    hwf hwfVar = (hwf) this.y;
                    qxf qxfVar = hwfVar.c;
                    String str3 = hwfVar.b.a;
                    this.x = true;
                    if (qxfVar.b(str3, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z19) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                ((c4c) obj2).b();
                return woiVar;
            case 18:
                ArrayList arrayList3 = (ArrayList) this.y;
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
                if (arrayList3.isEmpty()) {
                    return woiVar;
                }
                int size2 = arrayList3.size() - 1;
                this.x = true;
                return do7.k((do7) obj2, size2, this) == jc3Var ? jc3Var : woiVar;
            case 19:
                boolean z21 = this.x;
                if (z21) {
                    if (z21) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                zs1 zs1Var = (zs1) this.y;
                OutputStream outputStreamD0 = ((vp1) obj2).d0();
                this.x = true;
                Object objJ = sqh.j(zs1Var, outputStreamD0, Long.MAX_VALUE, this);
                return objJ == jc3Var ? jc3Var : objJ;
            case 20:
                dcg dcgVar = (dcg) this.y;
                n5g n5gVar4 = dcgVar.d;
                boolean z22 = this.x;
                if (!z22) {
                    d26.N(obj);
                    do {
                        value5 = n5gVar4.getValue();
                    } while (!n5gVar4.i(value5, ccg.a((ccg) value5, null, null, null, null, null, null, true, false, false, null, 831)));
                    this.x = true;
                    objB2 = dcgVar.b.b((String) obj2, this);
                    if (objB2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z22) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objB2 = obj;
                }
                boolean zBooleanValue = ((Boolean) objB2).booleanValue();
                do {
                    value6 = n5gVar4.getValue();
                } while (!n5gVar4.i(value6, ccg.a((ccg) value6, null, null, null, null, null, null, false, !zBooleanValue, false, null, 831)));
                return woiVar;
            case 21:
                e4a e4aVar = (e4a) obj2;
                boolean z23 = this.x;
                if (!z23) {
                    d26.N(obj);
                    if (((wv0) this.y) == null) {
                        return woiVar;
                    }
                    ArrayList arrayList4 = qkg.a;
                    e4aVar.setValue(Boolean.TRUE);
                    this.x = true;
                    if (bf3.p(1600L, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z23) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                ArrayList arrayList5 = qkg.a;
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 22:
                h1h h1hVar = (h1h) obj2;
                lw lwVar = (lw) this.y;
                boolean z24 = this.x;
                if (z24) {
                    if (z24) {
                        throw lra.f(obj);
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                egi egiVar = h1hVar.I;
                w4h w4hVar = h1hVar.J;
                ww6 ww6VarB = h1hVar.M.b(h1hVar.N);
                tpd tpdVar = new tpd(1, h1hVar, h1h.class, "onImeActionPerformed", "onImeActionPerformed-KlQnJC8(I)Z", 8);
                b1h b1hVar = new b1h(h1hVar, (byte) 12);
                c4a c4aVar = h1hVar.P;
                fzi fziVar = (fzi) bki.p(h1hVar, x13.p);
                c1h c1hVar = new c1h(h1hVar, (byte) 7);
                this.y = null;
                this.x = true;
                dbg.j0(lwVar, egiVar, w4hVar, ww6VarB, tpdVar, b1hVar, c4aVar, fziVar, c1hVar, this);
                return jc3Var;
            case 23:
                j2h j2hVar = (j2h) obj2;
                hc3 hc3Var = (hc3) this.y;
                boolean z25 = this.x;
                if (z25) {
                    if (z25) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ba0 ba0VarW = e77.W(new qie(j2hVar, (byte) 8));
                eld eldVar = new eld(j2hVar, hc3Var, b2);
                this.y = null;
                this.x = true;
                return ba0VarW.a(eldVar, this) == jc3Var ? jc3Var : woiVar;
            case 24:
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
                rch rchVar = ((bch) this.y).a;
                ech echVar = (ech) obj2;
                echVar.getClass();
                String strP = bjb.p("visits_", echVar.name());
                this.x = true;
                return rchVar.b(strP, this) == jc3Var ? jc3Var : woiVar;
            case 25:
                boolean z27 = this.x;
                if (z27) {
                    if (z27) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                rch rchVar2 = ((bch) this.y).a;
                String strName = ((g85) obj2).name();
                this.x = true;
                return rchVar2.e(strName, this) == jc3Var ? jc3Var : woiVar;
            case 26:
                do7 do7Var = (do7) obj2;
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
                if (((ybh) this.y) == null || ((c4b) do7Var.d.b).h() > 1 || ((c4b) do7Var.d.c).h() != 0) {
                    return woiVar;
                }
                this.x = true;
                return do7Var.f(0, 0, this) == jc3Var ? jc3Var : woiVar;
            case 27:
                ml7 ml7Var = (ml7) obj2;
                boolean z29 = this.x;
                if (z29) {
                    if (z29) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                if (((ybh) this.y) == null || ((c4b) ml7Var.c.b).h() > 1 || ((c4b) ml7Var.c.c).h() != 0) {
                    return woiVar;
                }
                this.x = true;
                return ml7.f(ml7Var, this) == jc3Var ? jc3Var : woiVar;
            case 28:
                Object obj5 = this.y;
                boolean z30 = this.x;
                if (!z30) {
                    d26.N(obj);
                    this.y = null;
                    this.x = true;
                    return ((sg5) obj2).m(obj5, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z30) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                List list5 = (List) this.y;
                boolean z31 = this.x;
                if (z31) {
                    if (z31) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w1j w1jVar = ((v2j) obj2).c;
                this.y = null;
                this.x = true;
                Object objL = w1jVar.l(list5, this);
                return objL == jc3Var ? jc3Var : objL;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sbe(Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sbe(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
    }
}
