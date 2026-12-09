package defpackage;

import android.content.Context;
import android.content.res.Resources;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class y7a extends ojg implements ut5 {
    public Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte w;
    public boolean x;
    public Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y7a(wt5 wt5Var, ea8 ea8Var, ea8 ea8Var2, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 25;
        this.y = wt5Var;
        this.z = ea8Var;
        this.B = ea8Var2;
        this.A = str;
    }

    private final Object A(Object obj) {
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            o7h o7hVar = (o7h) this.y;
            long j = ((rma) this.z).a;
            ghe gheVar = new ghe(this.A, this.B, (byte) 0);
            this.x = true;
            Object objA = o7hVar.a(j, gheVar, this);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    private final Object B(Object obj) {
        dz1 dz1Var = (dz1) this.y;
        boolean z = this.x;
        ja3 ja3Var = null;
        if (!z) {
            d26.N(obj);
            if (dz1Var.d.size() != 0) {
                cyf cyfVar = (cyf) this.B;
                String str = (String) this.A;
                String str2 = (String) this.z;
                this.x = true;
                obj = cyf.b(cyfVar, str, str2, xxf.t, this, 4);
                jc3 jc3Var = jc3.q;
                if (obj == jc3Var) {
                    return jc3Var;
                }
            }
            return woi.a;
        }
        if (!z) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        if (((hyf) obj) == hyf.t) {
            mzf mzfVar = dz1Var.d;
            List listY1 = ql2.y1(mzfVar.u);
            mzfVar.clear();
            Iterator it = listY1.iterator();
            while (it.hasNext()) {
                i53.A(dz1Var.b, null, null, new a0((byte) 15, ja3Var, (Object) dz1Var, it.next()), 3);
            }
        }
        return woi.a;
    }

    private final Object C(Object obj) {
        Object acdVar;
        Object value;
        Object value2;
        y7a y7aVar = this;
        bze bzeVar = (bze) y7aVar.z;
        n5g n5gVar = bzeVar.W;
        boolean z = y7aVar.x;
        woi woiVar = woi.a;
        try {
            if (!z) {
                d26.N(obj);
                while (true) {
                    Object value3 = n5gVar.getValue();
                    if (n5gVar.i(value3, nxe.a((nxe) value3, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, true, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1048577, -1, 67108863))) {
                        break;
                    }
                    y7aVar = this;
                }
                nx4 nx4Var = (nx4) y7aVar.B;
                String str = (String) y7aVar.A;
                kfa kfaVar = bzeVar.o;
                String str2 = bzeVar.F;
                int i = nx4Var.e;
                int i2 = nx4Var.a;
                y7aVar.y = null;
                y7aVar.x = true;
                List list = kfa.r;
                Object objX = kfaVar.x(i, i2, y7aVar, str2, str, true);
                jc3 jc3Var = jc3.q;
                if (objX == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (!z) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
            acdVar = woiVar;
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        if (!(acdVar instanceof acd)) {
            do {
                value2 = n5gVar.getValue();
            } while (!n5gVar.i(value2, nxe.a((nxe) value2, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1572865, -1, 67108863)));
        }
        if (dcd.a(acdVar) != null) {
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1048577, -1, 67108863)));
        }
        return woiVar;
    }

    private final Object E(Object obj) {
        n5g n5gVar;
        Object acdVar;
        Object value;
        Object value2;
        y7a y7aVar = this;
        bze bzeVar = (bze) y7aVar.z;
        n5g n5gVar2 = bzeVar.W;
        boolean z = y7aVar.x;
        woi woiVar = woi.a;
        if (!z) {
            d26.N(obj);
            while (true) {
                Object value3 = n5gVar2.getValue();
                if (n5gVar2.i(value3, nxe.a((nxe) value3, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, true, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -1, 67108861))) {
                    break;
                }
                y7aVar = this;
            }
            String str = (String) y7aVar.A;
            cte cteVar = (cte) y7aVar.B;
            try {
                kfa kfaVar = bzeVar.o;
                String str2 = bzeVar.F;
                String strW0 = bzeVar.w0(cteVar);
                Integer num = cteVar.c;
                try {
                    Integer numW = h7e.W(cteVar);
                    String strP = h7e.P(cteVar);
                    Integer numX = h7e.X(cteVar);
                    try {
                        String strS = h7e.S(cteVar);
                        Integer num2 = cteVar.j;
                        Double d = cteVar.h;
                        ea8 ea8Var = cteVar.k;
                        String string = ea8Var != null ? ea8Var.toString() : null;
                        boolean z2 = cteVar.q;
                        Integer num3 = cteVar.u;
                        String str3 = cteVar.l;
                        String str4 = cteVar.e;
                        y7aVar.y = null;
                        y7aVar.x = true;
                        n5gVar = n5gVar2;
                        try {
                            Object objC = kfaVar.C(str2, str, strW0, (32768 & 8) != 0 ? null : num, (32768 & 16) != 0 ? null : numW, (32768 & 32) != 0 ? null : strP, (32768 & 64) != 0 ? null : numX, (32768 & 128) != 0 ? null : strS, (32768 & 256) != 0 ? null : num2, (32768 & 512) != 0 ? null : d, (32768 & 1024) != 0 ? null : string, (32768 & 2048) != 0 ? false : z2, (32768 & 4096) != 0 ? null : num3, (32768 & 8192) != 0 ? null : str3, (32768 & 16384) != 0 ? null : str4, (32768 & 32768) != 0, y7aVar);
                            jc3 jc3Var = jc3.q;
                            if (objC == jc3Var) {
                                return jc3Var;
                            }
                            acdVar = woiVar;
                        } catch (Throwable th) {
                            th = th;
                            acdVar = new acd(th);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        n5gVar = n5gVar2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    n5gVar = n5gVar2;
                }
            } catch (Throwable th4) {
                th = th4;
                n5gVar = n5gVar2;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            try {
                d26.N(obj);
                n5gVar = n5gVar2;
                acdVar = woiVar;
            } catch (Throwable th5) {
                th = th5;
                n5gVar = n5gVar2;
                acdVar = new acd(th);
            }
        }
        if (!(acdVar instanceof acd)) {
            do {
                value2 = n5gVar.getValue();
            } while (!n5gVar.i(value2, nxe.a((nxe) value2, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -1, 67108860)));
        }
        if (dcd.a(acdVar) != null) {
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -1, 67108861)));
        }
        return woiVar;
    }

    private final Object F(Object obj) {
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            z25 z25Var = (z25) this.y;
            List list = (List) this.z;
            sx8 sx8Var = new sx8((vt5) this.A, (ol9) this.B, z25Var, null, (byte) 1);
            this.x = true;
            z25Var.getClass();
            Object objA = z25.a(list, sx8Var, this);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    private final Object G(Object obj) {
        e4a e4aVar = (e4a) this.B;
        gce gceVar = (gce) this.y;
        boolean z = this.x;
        woi woiVar = woi.a;
        if (!z) {
            d26.N(obj);
            if (gceVar == null) {
                return woiVar;
            }
            if (ege.g.contains(gceVar)) {
                e4a e4aVar2 = (e4a) this.A;
                wv0 wv0Var = (wv0) this.z;
                ArrayList arrayList = qkg.a;
                e4aVar2.setValue(wv0Var);
                return woiVar;
            }
            ArrayList arrayList2 = qkg.a;
            e4aVar.setValue(gceVar);
            this.x = true;
            Object objP = bf3.p(1600L, this);
            jc3 jc3Var = jc3.q;
            if (objP == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        ArrayList arrayList3 = qkg.a;
        e4aVar.setValue(null);
        return woiVar;
    }

    private final Object H(Object obj) {
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            t32 t32Var = ((kie) this.y).o0;
            xq xqVar = new xq((cyf) this.B, (String) this.A, (String) this.z, (byte) 8);
            this.x = true;
            Object objA = t32Var.a(xqVar, this);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    private final Object I(Object obj) {
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            cyf cyfVar = (cyf) this.B;
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.y;
            wv0 wv0Var = (wv0) this.z;
            if (wv0Var == null) {
                wv0Var = (wv0) this.A;
            }
            String str = (String) jk8.R(wv0Var, linkedHashMap);
            this.x = true;
            Object objB = cyf.b(cyfVar, str, null, null, this, 14);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    private final Object J(Object obj) {
        boolean z = this.x;
        woi woiVar = woi.a;
        if (z) {
            if (z) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        h1h h1hVar = (h1h) this.y;
        c3a c3aVar = h1hVar.O;
        s3h s3hVar = (s3h) this.z;
        omb ombVar = (omb) this.A;
        ghe gheVar = (ghe) this.B;
        b1h b1hVar = new b1h(h1hVar, (byte) 11);
        this.x = true;
        s3hVar.getClass();
        t3h t3hVar = new t3h(c3aVar, s3hVar, null);
        dng dngVar = new dng(gheVar, s3hVar, b1hVar, (byte) 6);
        ah4 ah4Var = ayg.a;
        Object objQ = bv3.q(this, new ha(ombVar, t3hVar, dngVar, new mqb(ombVar), null, (byte) 23));
        jc3 jc3Var = jc3.q;
        if (objQ != jc3Var) {
            objQ = woiVar;
        }
        if (objQ != jc3Var) {
            objQ = woiVar;
        }
        if (objQ != jc3Var) {
            objQ = woiVar;
        }
        if (objQ != jc3Var) {
            objQ = woiVar;
        }
        return objQ == jc3Var ? jc3Var : woiVar;
    }

    private final Object K(Object obj) {
        Object objQ;
        jc3 jc3Var;
        rbh rbhVar = (rbh) this.y;
        boolean z = this.x;
        if (z && !z) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        do {
            Object obj2 = rbhVar.t.get();
            obj2.getClass();
            long jLongValue = ((Number) obj2).longValue();
            ((vbd) this.z).getClass();
            if (jLongValue <= System.currentTimeMillis()) {
                bv3.j((hc3) this.A, new mbh("Timed out of executing block.", ((rzd) this.B).hashCode()));
                return woi.a;
            }
            long jA = rbhVar.a();
            this.x = true;
            objQ = bf3.q(jA, this);
            jc3Var = jc3.q;
        } while (objQ != jc3Var);
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004b  */
    /* JADX WARN: Code duplicated, block: B:13:0x0060 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0061  */
    /* JADX WARN: Code duplicated, block: B:17:0x009a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0061 -> B:15:0x0062). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object L(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y7a.L(java.lang.Object):java.lang.Object");
    }

    private final Object M(Object obj) throws Exception {
        Throwable th;
        jjd jjdVar;
        bjd bjdVar = (bjd) this.z;
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            jjd jjdVarF0 = bjdVar.f0("DELETE FROM watch_history WHERE provenance IN ('LOCAL','UNBOUND','RESTORED') AND media_type = 'movie' AND media_backend_id = ? AND watched_at = ?");
            try {
                jjdVarF0.A(1, (String) this.A);
                jjdVarF0.A(2, (String) this.B);
                jjdVarF0.Z();
                this.z = null;
                this.y = jjdVarF0;
                this.x = true;
                Integer numQ = e9e.q(bjdVar);
                jc3 jc3Var = jc3.q;
                if (numQ == jc3Var) {
                    return jc3Var;
                }
                obj = numQ;
                jjdVar = jjdVarF0;
            } catch (Throwable th2) {
                th = th2;
                jjdVar = jjdVarF0;
                jjdVar.close();
                throw th;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jjdVar = (jjd) this.y;
            try {
                d26.N(obj);
            } catch (Throwable th3) {
                th = th3;
                jjdVar.close();
                throw th;
            }
        }
        return lra.l(jjdVar, ((Number) obj).intValue());
    }

    private final Object N(Object obj) {
        boolean z = this.x;
        if (z) {
            if (z) {
                d26.N(obj);
                return obj;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        wt5 wt5Var = (wt5) this.y;
        String string = ((ea8) this.z).toString();
        String string2 = ((ea8) this.B).toString();
        String str = (String) this.A;
        this.x = true;
        Object objN = wt5Var.n(string, string2, str, this);
        jc3 jc3Var = jc3.q;
        return objN == jc3Var ? jc3Var : objN;
    }

    private final Object O(Object obj) {
        String str = (String) this.y;
        boolean z = this.x;
        String str2 = null;
        if (z) {
            if (z) {
                d26.N(obj);
                return obj;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        n2k n2kVar = ((xqj) this.z).a;
        String str3 = (String) this.A;
        String str4 = (String) this.B;
        this.y = null;
        this.x = true;
        n2kVar.getClass();
        bm2 bm2Var = n2kVar.a;
        Object objE = bm2Var.e(qo6.b, "sync/tracking/" + str3 + "/" + str4, new rdi(str, str2, (byte) 8), new m2k(bm2Var, (byte) 0), this);
        jc3 jc3Var = jc3.q;
        return objE == jc3Var ? jc3Var : objE;
    }

    private final Object P(Object obj) {
        boolean z = this.x;
        ja3 ja3Var = null;
        if (!z) {
            d26.N(obj);
            List list = (List) this.z;
            ttg ttgVar = new ttg((byte) 14, ja3Var, this.A, this.B);
            this.x = true;
            Object objA = z25.a(list, ttgVar, this);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    private final Object z(Object obj) {
        Throwable th = (Throwable) this.A;
        boolean z = this.x;
        woi woiVar = woi.a;
        if (!z) {
            d26.N(obj);
            rc0 rc0Var = (rc0) this.y;
            Context context = (Context) this.z;
            this.x = true;
            rc0Var.c.set(true);
            rc0Var.a(context, th);
            jc3 jc3Var = jc3.q;
            if (woiVar == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        bv3.j((rbh) this.B, v76.b("Error in composition effect coroutine", th));
        return woiVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((y7a) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((y7a) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                return ((y7a) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 3:
                return ((y7a) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((y7a) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                return ((y7a) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 6:
                return ((y7a) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 7:
                return ((y7a) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 8:
                return ((y7a) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 9:
                return ((y7a) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 10:
                return ((y7a) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 11:
                return ((y7a) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 12:
                return ((y7a) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((y7a) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 14:
                return ((y7a) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 15:
                return ((y7a) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 16:
                return ((y7a) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 17:
                return ((y7a) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 18:
                return ((y7a) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 19:
                return ((y7a) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 20:
                return ((y7a) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 21:
                return ((y7a) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 22:
                return ((y7a) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 23:
                return ((y7a) v((ja3) obj2, (krd) obj)).x(woiVar);
            case 24:
                return ((y7a) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 25:
                return ((y7a) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 26:
                return ((y7a) v((ja3) obj2, (String) obj)).x(woiVar);
            case 27:
                return ((y7a) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((y7a) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.B;
        switch (b) {
            case 0:
                return new y7a(this.y, this.z, this.A, obj2, ja3Var, (byte) 0);
            case 1:
                return new y7a(this.y, this.z, this.A, obj2, ja3Var, (byte) 1);
            case 2:
                return new y7a(this.y, this.z, this.A, obj2, ja3Var, (byte) 2);
            case 3:
                return new y7a(this.y, this.z, this.A, obj2, ja3Var, (byte) 3);
            case 4:
                return new y7a(this.y, this.z, this.A, obj2, ja3Var, (byte) 4);
            case 5:
                return new y7a(this.y, this.z, this.A, obj2, ja3Var, (byte) 5);
            case 6:
                return new y7a(this.y, this.z, this.A, obj2, ja3Var, (byte) 6);
            case 7:
                return new y7a(this.y, this.z, this.A, obj2, ja3Var, (byte) 7);
            case 8:
                return new y7a(this.y, this.z, this.A, obj2, ja3Var, (byte) 8);
            case 9:
                return new y7a(this.y, this.z, this.A, obj2, ja3Var, (byte) 9);
            case 10:
                return new y7a((z3e) obj2, ja3Var);
            case 11:
                return new y7a((byte) 11, ja3Var, (z3e) this.A, (p2e) obj2);
            case 12:
                return new y7a(this.y, this.z, this.A, obj2, ja3Var, (byte) 12);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new y7a(this.y, this.z, this.A, obj2, ja3Var, (byte) 13);
            case 14:
                return new y7a(this.y, (cyf) obj2, (String) this.A, (String) this.z, ja3Var, (byte) 14);
            case 15:
                y7a y7aVar = new y7a(this.z, obj2, (String) this.A, ja3Var, (byte) 15);
                y7aVar.y = obj;
                return y7aVar;
            case 16:
                y7a y7aVar2 = new y7a(this.z, (String) this.A, obj2, ja3Var, (byte) 16);
                y7aVar2.y = obj;
                return y7aVar2;
            case 17:
                return new y7a(this.y, this.z, this.A, obj2, ja3Var, (byte) 17);
            case 18:
                return new y7a(this.y, this.z, this.A, obj2, ja3Var, (byte) 18);
            case 19:
                return new y7a(this.y, (cyf) obj2, (String) this.A, (String) this.z, ja3Var, (byte) 19);
            case 20:
                return new y7a((cyf) obj2, (LinkedHashMap) this.y, (wv0) this.z, (wv0) this.A, ja3Var);
            case 21:
                return new y7a(this.y, this.z, this.A, obj2, ja3Var, (byte) 21);
            case 22:
                return new y7a(this.y, this.z, this.A, obj2, ja3Var, (byte) 22);
            case 23:
                y7a y7aVar3 = new y7a((byte) 23, ja3Var, (msh) this.A, (o1d) obj2);
                y7aVar3.z = obj;
                return y7aVar3;
            case 24:
                y7a y7aVar4 = new y7a((byte) 24, ja3Var, (String) this.A, (String) obj2);
                y7aVar4.z = obj;
                return y7aVar4;
            case 25:
                return new y7a((wt5) this.y, (ea8) this.z, (ea8) obj2, (String) this.A, ja3Var);
            case 26:
                y7a y7aVar5 = new y7a(this.z, (String) this.A, obj2, ja3Var, (byte) 26);
                y7aVar5.y = obj;
                return y7aVar5;
            case 27:
                return new y7a(this.y, this.z, this.A, obj2, ja3Var, (byte) 27);
            default:
                y7a y7aVar6 = new y7a(this.z, obj2, (String) this.A, ja3Var, (byte) 28);
                y7aVar6.y = obj;
                return y7aVar6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:189:0x06b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:190:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:191:0x07c0  */
    /* JADX WARN: Code duplicated, block: B:192:0x08ca  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        deb debVar;
        Object objM0;
        deb debVarM0;
        deb debVar2;
        Object value;
        lcc lccVar;
        int iOrdinal;
        lcc lccVarB;
        Object objM;
        Object objM2;
        Object value2;
        String str;
        Object objQ;
        z3e z3eVar;
        n5g n5gVar;
        Object value3;
        Object value4;
        Object value5;
        Iterator it;
        z3e z3eVar2;
        Object value6;
        byte b = this.w;
        int i = 0;
        woi woiVar = woi.a;
        Object obj2 = this.B;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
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
                t32 t32Var = ((l8a) this.y).j;
                xq xqVar = new xq((Resources) this.z, (String) this.A, (cyf) obj2, (byte) 5);
                this.x = true;
                return t32Var.a(xqVar, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    this.x = true;
                    return ((ega) this.y).c.b((ArrayList) this.z, (ArrayList) this.A, (ArrayList) obj2, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z2) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    this.x = true;
                    return ((qza) this.y).t.b((ArrayList) this.z, (ArrayList) this.A, (ArrayList) obj2, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                qx3 qx3Var = (qx3) this.y;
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
                my0 my0Var = new my0(e77.W(new z34(qx3Var, (byte) 11)), qx3Var, (byte) 19);
                y32 y32Var = new y32(qx3Var, (e4a) this.z, (e4a) this.A, (e4a) obj2, (byte) 6);
                this.x = true;
                return my0Var.a(y32Var, this) == jc3Var ? jc3Var : woiVar;
            case 4:
                th9 th9Var = (th9) this.y;
                yec yecVar = (yec) this.z;
                n5g n5gVar2 = yecVar.R;
                boolean z5 = this.x;
                if (!z5) {
                    d26.N(obj);
                    int iOrdinal2 = th9Var.ordinal();
                    if (iOrdinal2 != 0) {
                        debVar = iOrdinal2 != 2 ? ((lcc) n5gVar2.getValue()).L0.g : ((lcc) n5gVar2.getValue()).O0.g;
                    } else {
                        debVar = ((lcc) n5gVar2.getValue()).K0.g;
                    }
                    deb debVar3 = debVar;
                    if (debVar3.isEmpty()) {
                        debVarM0 = deb.v;
                    } else {
                        y2j y2jVar = yecVar.B;
                        String str2 = (String) this.A;
                        String str3 = (String) obj2;
                        this.x = true;
                        y2jVar.getClass();
                        StringBuilder sb = new StringBuilder();
                        sb.append("\n        SELECT DISTINCT tmdb_id FROM watch_providers\n        WHERE provider_id IN (");
                        int size = debVar3.size();
                        qgl.h(size, sb);
                        sb.append(") AND country_code = ");
                        sb.append("?");
                        sb.append("\n");
                        tb2.A(sb, "        AND media_type = ", "?", " AND provider_type = 'flatrate'", "\n");
                        sb.append("        ");
                        objM0 = leg.M0(this, new nc6(sb.toString(), debVar3, size, str2, str3, null, (byte) 3), y2jVar.a, true, false);
                        if (objM0 == jc3Var) {
                            return jc3Var;
                        }
                    }
                    debVar2 = debVarM0;
                    do {
                        value = n5gVar2.getValue();
                        lccVar = (lcc) value;
                        iOrdinal = th9Var.ordinal();
                        if (iOrdinal != 0) {
                            deb debVar4 = debVar2;
                            lccVarB = lcc.b(lccVar, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, debVar4, null, null, -1, -1, -1, -1, 6);
                            debVar2 = debVar4;
                        } else if (iOrdinal != 2) {
                            lccVarB = lcc.b(lccVar, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, debVar2, null, null, null, -1, -1, -1, Integer.MAX_VALUE, 7);
                        } else {
                            deb debVar5 = debVar2;
                            lccVarB = lcc.b(lccVar, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, debVar5, null, -1, -1, -1, -1, 5);
                            debVar2 = debVar5;
                        }
                    } while (!n5gVar2.i(value, lccVarB));
                    return woiVar;
                }
                if (!z5) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                objM0 = obj;
                debVarM0 = ayc.m0((Iterable) objM0);
                debVar2 = debVarM0;
                do {
                    value = n5gVar2.getValue();
                    lccVar = (lcc) value;
                    iOrdinal = th9Var.ordinal();
                    if (iOrdinal != 0) {
                        deb debVar6 = debVar2;
                        lccVarB = lcc.b(lccVar, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, debVar6, null, null, -1, -1, -1, -1, 6);
                        debVar2 = debVar6;
                    } else if (iOrdinal != 2) {
                        lccVarB = lcc.b(lccVar, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, debVar2, null, null, null, -1, -1, -1, Integer.MAX_VALUE, 7);
                    } else {
                        deb debVar7 = debVar2;
                        lccVarB = lcc.b(lccVar, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, debVar7, null, -1, -1, -1, -1, 5);
                        debVar2 = debVar7;
                    }
                } while (!n5gVar2.i(value, lccVarB));
                return woiVar;
            case 5:
                snc sncVar = (snc) this.y;
                e4a e4aVar = (e4a) obj2;
                boolean z6 = this.x;
                if (!z6) {
                    d26.N(obj);
                    if (sncVar.j != null) {
                        zk4 zk4Var = roc.a;
                        e4aVar.setValue(sncVar);
                        return woiVar;
                    }
                    qnc qncVar = (qnc) this.z;
                    String strValueOf = String.valueOf(((l1i) this.A).c.a);
                    this.x = true;
                    objM = qncVar.m(this, strValueOf, true);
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
                String str4 = (String) objM;
                if (str4 == null) {
                    return woiVar;
                }
                snc sncVarA = snc.a(sncVar, null, null, null, null, null, str4, null, null, null, null, 0, 0, false, null, null, null, null, 0, null, null, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, null, null, false, false, false, null, false, false, false, false, false, 0, 0, -513, -1, 63);
                zk4 zk4Var2 = roc.a;
                e4aVar.setValue(sncVarA);
                return woiVar;
            case 6:
                snc sncVar2 = (snc) this.y;
                e4a e4aVar2 = (e4a) obj2;
                boolean z7 = this.x;
                if (!z7) {
                    d26.N(obj);
                    if (sncVar2.j != null) {
                        zk4 zk4Var3 = roc.a;
                        e4aVar2.setValue(sncVar2);
                        return woiVar;
                    }
                    qnc qncVar2 = (qnc) this.z;
                    String strValueOf2 = String.valueOf(((hai) this.A).c.a);
                    this.x = true;
                    objM2 = qncVar2.m(this, strValueOf2, false);
                    if (objM2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z7) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objM2 = obj;
                }
                String str5 = (String) objM2;
                if (str5 == null) {
                    return woiVar;
                }
                snc sncVarA2 = snc.a(sncVar2, null, null, null, null, null, str5, null, null, null, null, 0, 0, false, null, null, null, null, 0, null, null, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, null, null, false, false, false, null, false, false, false, false, false, 0, 0, -513, -1, 63);
                zk4 zk4Var4 = roc.a;
                e4aVar2.setValue(sncVarA2);
                return woiVar;
            case 7:
                boolean z8 = this.x;
                if (!z8) {
                    d26.N(obj);
                    this.x = true;
                    Object objN = xtd.n((w73) this.z, ((ogk) this.A).a, (itd) obj2, this);
                    return objN == jc3Var ? jc3Var : objN;
                }
                if (z8) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 8:
                boolean z9 = this.x;
                if (!z9) {
                    d26.N(obj);
                    this.x = true;
                    Object objN2 = xtd.n((w73) this.z, (String) this.A, (itd) obj2, this);
                    return objN2 == jc3Var ? jc3Var : objN2;
                }
                if (z9) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 9:
                boolean z10 = this.x;
                if (z10) {
                    if (z10) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                qx3 qx3Var2 = (qx3) this.y;
                int iIndexOf = ((List) this.z).indexOf(((pe6) this.A).b(((pe6) obj2).c()));
                this.x = true;
                return qx3Var2.f(iIndexOf, ayc.e0(0.0f, 0.0f, null, 7), this) == jc3Var ? jc3Var : woiVar;
            case 10:
                z3e z3eVar3 = (z3e) obj2;
                boolean z11 = this.x;
                try {
                    if (!z11) {
                        d26.N(obj);
                        n5g n5gVar3 = z3eVar3.J;
                        do {
                            value2 = n5gVar3.getValue();
                        } while (!n5gVar3.i(value2, p2e.a((p2e) value2, true, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -2, 16381)));
                        str = "watched";
                        try {
                            ii iiVar = new ii((Object) z3eVar3, ja3Var, (byte) 24);
                            this.y = z3eVar3;
                            this.A = "watched";
                            this.z = z3eVar3;
                            this.x = true;
                            objQ = bv3.q(this, iiVar);
                            if (objQ == jc3Var) {
                                return jc3Var;
                            }
                            z3eVar = z3eVar3;
                        } catch (Exception e) {
                            e = e;
                            leg.g0(z3eVar3.t.a, cg5.n("Failed to load ", str, " for ", z3eVar3.v), e);
                            n5gVar = z3eVar3.J;
                            do {
                                value3 = n5gVar.getValue();
                            } while (!n5gVar.i(value3, p2e.a((p2e) value3, false, false, gk7.L(e), null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -12, 16383)));
                            return woiVar;
                        }
                    } else {
                        if (!z11) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z3eVar3 = (z3e) this.z;
                        str = (String) this.A;
                        z3eVar = (z3e) this.y;
                        try {
                            d26.N(obj);
                            objQ = obj;
                        } catch (Exception e2) {
                            e = e2;
                            z3eVar3 = z3eVar;
                            leg.g0(z3eVar3.t.a, cg5.n("Failed to load ", str, " for ", z3eVar3.v), e);
                            n5gVar = z3eVar3.J;
                            do {
                                value3 = n5gVar.getValue();
                            } while (!n5gVar.i(value3, p2e.a((p2e) value3, false, false, gk7.L(e), null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -12, 16383)));
                            return woiVar;
                        }
                    }
                    k3b k3bVar = (k3b) objQ;
                    List list = (List) k3bVar.q;
                    List list2 = (List) k3bVar.t;
                    n5g n5gVar4 = z3eVar3.J;
                    do {
                        value4 = n5gVar4.getValue();
                    } while (!n5gVar4.i(value4, p2e.a((p2e) value4, false, false, null, ayc.h0(list), ayc.h0(list2), null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -58, 16383)));
                    z3eVar3.x();
                    return woiVar;
                } catch (CancellationException e3) {
                    throw e3;
                }
            case 11:
                z3e z3eVar4 = (z3e) this.A;
                n5g n5gVar5 = z3eVar4.J;
                boolean z12 = this.x;
                try {
                    if (!z12) {
                        d26.N(obj);
                        ArrayList arrayListR = z3eVar4.r();
                        p2e p2eVar = (p2e) obj2;
                        ArrayList arrayList = new ArrayList();
                        int size2 = arrayListR.size();
                        while (i < size2) {
                            Object obj3 = arrayListR.get(i);
                            i++;
                            if (p2eVar.Q.contains(((mui) obj3).h)) {
                                arrayList.add(obj3);
                            }
                        }
                        it = arrayList.iterator();
                        z3eVar2 = z3eVar4;
                    } else {
                        if (!z12) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Iterator it2 = (Iterator) this.z;
                        z3e z3eVar5 = (z3e) this.y;
                        d26.N(obj);
                        it = it2;
                        z3eVar2 = z3eVar5;
                    }
                    while (it.hasNext()) {
                        iqh iqhVarZ = z3eVar2.z((mui) it.next());
                        this.y = z3eVar2;
                        this.z = it;
                        this.x = true;
                        z3e z3eVar6 = z3eVar2;
                        Object objH = z3eVar6.g.H((String) iqhVarZ.a, (String) iqhVarZ.b, (String) iqhVarZ.c, (String) iqhVarZ.d, (Integer) iqhVarZ.e, (Integer) iqhVarZ.f, (String) iqhVarZ.g, true, this);
                        if (objH != jc3Var) {
                            objH = woiVar;
                        }
                        if (objH == jc3Var) {
                            return jc3Var;
                        }
                        z3eVar2 = z3eVar6;
                        break;
                    }
                    do {
                        value6 = n5gVar5.getValue();
                    } while (!n5gVar5.i(value6, p2e.a((p2e) value6, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -1, 16367)));
                    z3eVar4.t();
                    return woiVar;
                } catch (Throwable th) {
                    do {
                        value5 = n5gVar5.getValue();
                    } while (!n5gVar5.i(value5, p2e.a((p2e) value5, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -1, 16367)));
                    z3eVar4.t();
                    throw th;
                }
            case 12:
                return z(obj);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return A(obj);
            case 14:
                return B(obj);
            case 15:
                return C(obj);
            case 16:
                return E(obj);
            case 17:
                return F(obj);
            case 18:
                return G(obj);
            case 19:
                return H(obj);
            case 20:
                return I(obj);
            case 21:
                return J(obj);
            case 22:
                return K(obj);
            case 23:
                return L(obj);
            case 24:
                return M(obj);
            case 25:
                return N(obj);
            case 26:
                return O(obj);
            case 27:
                return P(obj);
            default:
                hc3 hc3Var = (hc3) this.y;
                boolean z13 = this.x;
                if (z13) {
                    if (z13) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                List list3 = (List) this.z;
                v2k v2kVar = (v2k) obj2;
                String str6 = (String) this.A;
                ArrayList arrayList2 = new ArrayList(rl2.t0(list3, 10));
                Iterator it3 = list3.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(i53.c(hc3Var, null, new av2(((Number) it3.next()).longValue(), v2kVar, str6, (ja3) null), 3));
                }
                this.y = null;
                this.x = true;
                Object objT = jn4.t(arrayList2, this);
                return objT == jc3Var ? jc3Var : objT;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y7a(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.A = obj;
        this.B = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y7a(z3e z3eVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 10;
        this.B = z3eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y7a(cyf cyfVar, LinkedHashMap linkedHashMap, wv0 wv0Var, wv0 wv0Var2, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 20;
        this.B = cyfVar;
        this.y = linkedHashMap;
        this.z = wv0Var;
        this.A = wv0Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y7a(Object obj, cyf cyfVar, String str, String str2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.B = cyfVar;
        this.A = str;
        this.z = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y7a(Object obj, Object obj2, Object obj3, Object obj4, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
        this.B = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y7a(Object obj, Object obj2, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.B = obj2;
        this.A = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y7a(Object obj, String str, Object obj2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.A = str;
        this.B = obj2;
    }
}
