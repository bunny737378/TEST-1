package defpackage;

import com.cinopsys.movieshows.data.worker.SyncWorker;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class uo3 implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ uo3(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
    
        if (r0.c(r1) == r4) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.wv0 r6, defpackage.ja3 r7) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.t
            ce5 r0 = (defpackage.ce5) r0
            boolean r1 = r7 instanceof defpackage.yd5
            if (r1 == 0) goto L17
            r1 = r7
            yd5 r1 = (defpackage.yd5) r1
            int r2 = r1.x
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.x = r2
            goto L1c
        L17:
            yd5 r1 = new yd5
            r1.<init>(r5, r7)
        L1c:
            java.lang.Object r5 = r1.v
            int r7 = r1.x
            r2 = 2
            r3 = 1
            jc3 r4 = defpackage.jc3.q
            if (r7 == 0) goto L39
            if (r7 == r3) goto L35
            if (r7 != r2) goto L2e
            defpackage.d26.N(r5)
            goto L61
        L2e:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r5)
            r5 = 0
            return r5
        L35:
            defpackage.d26.N(r5)
            goto L58
        L39:
            defpackage.d26.N(r5)
            com.google.firebase.analytics.FirebaseAnalytics r5 = r0.b
            java.lang.String r6 = r6.name()
            java.util.Locale r7 = java.util.Locale.ROOT
            java.lang.String r6 = r6.toLowerCase(r7)
            r6.getClass()
            java.lang.String r7 = "active_backend"
            r5.a(r7, r6)
            r1.x = r3
            java.lang.Object r5 = r0.d(r1)
            if (r5 == r4) goto L60
        L58:
            r1.x = r2
            java.lang.Object r5 = r0.c(r1)
            if (r5 != r4) goto L61
        L60:
            return r4
        L61:
            woi r5 = defpackage.woi.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uo3.a(wv0, ja3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object b(ja3 ja3Var) {
        to3 to3Var;
        mp3 mp3Var = (mp3) this.t;
        if (ja3Var instanceof to3) {
            to3Var = (to3) ja3Var;
            int i = to3Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                to3Var.x = i - Integer.MIN_VALUE;
            } else {
                to3Var = new to3(this, ja3Var);
            }
        } else {
            to3Var = new to3(this, ja3Var);
        }
        Object obj = to3Var.v;
        int i2 = to3Var.x;
        woi woiVar = woi.a;
        if (i2 != 0) {
            if (i2 == 1) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        if (!(mp3Var.h.o() instanceof gd5)) {
            to3Var.x = 1;
            Object objG = mp3Var.g(true, to3Var);
            jc3 jc3Var = jc3.q;
            if (objG == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(ctg ctgVar, ja3 ja3Var) throws Throwable {
        yug yugVar;
        if (ja3Var instanceof yug) {
            yugVar = (yug) ja3Var;
            int i = yugVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                yugVar.x = i - Integer.MIN_VALUE;
            } else {
                yugVar = new yug(this, ja3Var);
            }
        } else {
            yugVar = new yug(this, ja3Var);
        }
        Object obj = yugVar.v;
        int i2 = yugVar.x;
        try {
            if (i2 == 0) {
                d26.N(obj);
                SyncWorker syncWorker = (SyncWorker) this.t;
                ef8 ef8Var = SyncWorker.i;
                kp5 kp5VarG = syncWorker.g(ctgVar);
                yugVar.x = 1;
                Object objF = syncWorker.f(kp5VarG, yugVar);
                jc3 jc3Var = jc3.q;
                if (objF == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            ef8 ef8Var2 = SyncWorker.i;
            leg.X0(ef8Var2.a, null, bjb.p("Foreground notification update rejected; leaving the last one: ", e2.getMessage()), false);
        }
        return woi.a;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        sh9 sh9VarU;
        byte b = this.q;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var2 = null;
        woi woiVar = woi.a;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                return b(ja3Var);
            case 1:
                return a((wv0) obj, ja3Var);
            case 2:
                ((usb) obj2).setValue(obj);
                return woiVar;
            case 3:
                if (((ds7) obj).compareTo(ds7.u) <= 0) {
                    x96 x96Var = (x96) obj2;
                    x96Var.w1(x96Var.G);
                }
                return woiVar;
            case 4:
                tj6 tj6Var = (tj6) obj;
                if (tj6Var != null && (sh9VarU = sj6.u(tj6Var)) != null) {
                    ((gt5) obj2).j(sh9VarU);
                }
                return woiVar;
            case 5:
                z37 z37Var = (z37) obj2;
                int i = ((u37) obj).b;
                z37Var.getClass();
                ay3 ay3Var = xc4.a;
                Object objT = i53.T(gx3.u, new fl0(z37Var, i, ja3Var2, (byte) 5), ja3Var);
                if (objT != jc3Var) {
                    objT = woiVar;
                }
                return objT == jc3Var ? objT : woiVar;
            case 6:
                ((Number) obj).intValue();
                ((et5) ((e4a) obj2).getValue()).b();
                return woiVar;
            case 7:
                ze zeVar = (ze) obj;
                qi8 qi8Var = (qi8) obj2;
                p4g p4gVar = qi8Var.l;
                if (p4gVar != null) {
                    p4gVar.l(null);
                }
                qi8Var.l = null;
                if (zeVar != null) {
                    if (ze.c(zeVar)) {
                        i53.A(e9e.r(qi8Var), null, null, new oi8(zeVar, qi8Var, null), 3);
                    } else {
                        long j = zeVar.h;
                        gu3 gu3Var = gu3.a;
                        long jA = j - gu3.A();
                        if (jA > 0) {
                            qi8Var.l = i53.A(e9e.r(qi8Var), null, null, new tu2(jA, qi8Var, zeVar, (ja3) null), 3);
                        }
                    }
                }
                return woiVar;
            case 8:
                ((at9) obj2).u.i(((Number) obj).floatValue());
                return woiVar;
            case 9:
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : (List) obj) {
                    uc2 uc2Var = (uc2) obj3;
                    if (!(uc2Var instanceof ll0) && (!(uc2Var instanceof i12) || ((i12) uc2Var).b != null)) {
                        arrayList.add(obj3);
                    }
                }
                ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    uc2 ondVar = (uc2) obj4;
                    if (ondVar instanceof ond) {
                        ondVar = new ond(((ond) ondVar).a, (dwg) null);
                    }
                    arrayList2.add(ondVar);
                }
                if (!arrayList2.isEmpty()) {
                    try {
                        tmd tmdVar = ((m7a) obj2).d;
                        hb7 hb7Var = m7a.h;
                        hb7Var.getClass();
                        tmdVar.a(hb7Var.c(new le0(uc2.Companion.serializer()), arrayList2));
                    } catch (Exception e) {
                        vc7 vc7Var = ef8.b;
                        leg.X0("NavigatorViewModel", null, "Failed to persist back stack: " + e.getMessage(), false);
                    }
                    break;
                }
                return woiVar;
            case 10:
                ((kck) ((bja) obj2).a).c();
                return woiVar;
            case 11:
                hae haeVar = (hae) obj;
                vpe vpeVar = (vpe) obj2;
                haeVar.getClass();
                vpeVar.h = haeVar;
                if (vpeVar.j) {
                    vpeVar.j = false;
                    vpeVar.b();
                }
                Object objE = vpeVar.e(haeVar.a.a, tpe.q, ja3Var);
                return objE == jc3Var ? objE : woiVar;
            case 12:
                return c((ctg) obj, ja3Var);
            default:
                x7k x7kVar = (x7k) obj2;
                ef8 ef8Var = x7kVar.e;
                r1d.a(((ash) obj).getClass()).d();
                ef8 ef8Var2 = t8k.a;
                t8k.b(x7kVar.a);
                i53.A(x7kVar.b, null, null, new v2h(x7kVar, ja3Var2, (byte) 8), 3);
                return woiVar;
        }
    }
}
