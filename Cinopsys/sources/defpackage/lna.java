package defpackage;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class lna extends sn6 {
    public static final cvg B = new cvg(new n9a((byte) 2));
    public final Map A;
    public final ina w;
    public final Set x = ze0.f1(new tn6[]{tq6.a, a9j.a, kjd.a});
    public final yb3 y;
    public final yb3 z;

    public lna(ina inaVar) {
        this.w = inaVar;
        byte b = 1;
        Map mapSynchronizedMap = Collections.synchronizedMap(new of7(new b0(1, this, lna.class, "createOkHttpClient", "createOkHttpClient(Lio/ktor/client/plugins/HttpTimeoutConfig;)Lokhttp3/OkHttpClient;", 0, (byte) 8), new x5a((byte) 9)));
        mapSynchronizedMap.getClass();
        this.A = mapSynchronizedMap;
        if (System.getProperty("kotlinx.io.pool.size.bytes") == null && e77.i(System.getProperty("java.vm.name"), "Dalvik") && Runtime.getRuntime().maxMemory() > 10000000) {
            System.setProperty("kotlinx.io.pool.size.bytes", "2097152");
        }
        yb3 yb3VarG = i53.G(new ufg(ick.X(super.i())), new ic3(ya6.w, b));
        this.y = yb3VarG;
        this.z = super.i().O(yb3VarG);
        i53.z(t26.q, super.i(), lc3.u, new x40(this, null, (byte) 12));
    }

    @Override // defpackage.sn6, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        super.close();
        wb3 wb3VarR = this.y.R(akd.H);
        wb3VarR.getClass();
        ((w97) wb3VarR).s0();
    }

    @Override // defpackage.sn6, defpackage.hc3
    public final yb3 i() {
        return this.z;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object l(ty2 ty2Var, la3 la3Var) {
        jna jnaVar;
        ty2 ty2Var2;
        Object obj;
        String strE;
        String strE2;
        ty2 ty2Var3;
        ead eadVarH;
        xh9 xh9VarV;
        if (la3Var instanceof jna) {
            jnaVar = (jna) la3Var;
            int i = jnaVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                jnaVar.y = i - Integer.MIN_VALUE;
            } else {
                jnaVar = new jna(this, la3Var);
            }
        } else {
            jnaVar = new jna(this, la3Var);
        }
        jna jnaVar2 = jnaVar;
        Object obj2 = jnaVar2.w;
        int i2 = jnaVar2.y;
        Object obj3 = jc3.q;
        if (i2 == 0) {
            d26.N(obj2);
            ty2Var2 = ty2Var;
            jnaVar2.v = ty2Var2;
            jnaVar2.y = 1;
            w02 w02Var = cwi.a;
            yb3 yb3Var = jnaVar2.t;
            yb3Var.getClass();
            wb3 wb3VarR = yb3Var.R(lf7.t);
            wb3VarR.getClass();
            obj = ((lf7) wb3VarR).q;
            if (obj != obj3) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2 || i2 == 3) {
                d26.N(obj2);
                return obj2;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ty2 ty2Var4 = jnaVar2.v;
        d26.N(obj2);
        obj = obj2;
        ty2Var2 = ty2Var4;
        yb3 yb3Var2 = (yb3) obj;
        bm2 bm2Var = new bm2((byte) 12);
        psi psiVar = (psi) ty2Var2.t;
        qua quaVar = (qua) ty2Var2.w;
        bm2Var.w(psiVar.v);
        boolean zJ = qqh.j(((psi) ty2Var2.t).y);
        qo6 qo6Var = (qo6) ty2Var2.u;
        Set set = ro6.a;
        qo6Var.getClass();
        String str = qo6Var.a;
        byte b = 0;
        boolean z = ro6.a.contains(qo6Var) && (quaVar instanceof gp4);
        ua6 ua6Var = (ua6) ty2Var2.v;
        mna mnaVar = new mna(z, zJ, bm2Var);
        w02 w02Var2 = cwi.a;
        ra6 ra6Var = new ra6(b);
        int i3 = ua6Var.f;
        for (int i4 = 0; i4 < i3; i4++) {
            String str2 = ua6Var.d[i4];
            List list = ua6Var.e[i4];
            str2.getClass();
            list.getClass();
            ra6Var.f(str2, list);
        }
        quaVar.c().getClass();
        for (Map.Entry entry : tp4.q) {
            String str3 = (String) entry.getKey();
            List list2 = (List) entry.getValue();
            str3.getClass();
            list2.getClass();
            ra6Var.f(str3, list2);
        }
        new ua6((Map) ra6Var.q, true).b(new m0(mnaVar, (byte) 15));
        if (ua6Var.e("User-Agent") == null && quaVar.c().e("User-Agent") == null) {
            int i5 = qkb.a;
            mnaVar.p("User-Agent", "ktor-client");
        }
        o83 o83VarB = quaVar.b();
        if (o83VarB != null) {
            strE = o83VarB.toString();
        } else {
            strE = quaVar.c().e("Content-Type");
            if (strE == null) {
                strE = ua6Var.e("Content-Type");
            }
        }
        Long lA = quaVar.a();
        if ((lA == null || (strE2 = String.valueOf(lA.longValue())) == null) && (strE2 = quaVar.c().e("Content-Length")) == null) {
            strE2 = ua6Var.e("Content-Length");
        }
        if (strE != null) {
            mnaVar.p("Content-Type", strE);
        }
        if (strE2 != null) {
            mnaVar.p("Content-Length", strE2);
        }
        if (ayc.V(str)) {
            yb3Var2.getClass();
            this.w.getClass();
            if (quaVar instanceof pua) {
                byte[] bArrD = ((pua) quaVar).d();
                int i6 = ead.a;
                z1d z1dVar = xh9.e;
                try {
                    xh9VarV = qt.v(String.valueOf(quaVar.b()));
                } catch (IllegalArgumentException unused) {
                    xh9VarV = null;
                }
                eadVarH = okb.h(bArrD.length, xh9VarV, bArrD);
            } else if (quaVar instanceof ry3) {
                eadVarH = new rbg(yb3Var2, quaVar.a(), new ok5((Object) quaVar, (byte) 17));
            } else {
                if (!(quaVar instanceof gp4)) {
                    qp3.c();
                    return null;
                }
                int i7 = ead.a;
                ty2Var3 = null;
                eadVarH = okb.h(0, null, new byte[0]);
            }
            ty2Var3 = null;
        } else {
            ty2Var3 = null;
            eadVarH = null;
        }
        bm2Var.l(str, eadVarH);
        bad badVar = new bad(bm2Var);
        hna hnaVar = (hna) this.A.get(ty2Var2.j());
        if (hnaVar == null) {
            ds.r("OkHttpClient can't be constructed because HttpTimeout plugin is not installed");
            return ty2Var3;
        }
        al0 al0Var = kp6.a;
        jnaVar2.v = ty2Var3;
        jnaVar2.y = 3;
        Object objM = m(hnaVar, badVar, yb3Var2, ty2Var2, jnaVar2);
        return objM == obj3 ? obj3 : objM;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object m(hna hnaVar, bad badVar, yb3 yb3Var, ty2 ty2Var, la3 la3Var) {
        kna knaVar;
        yb3 yb3Var2;
        ku5 ku5Var;
        ty2 ty2Var2 = ty2Var;
        if (la3Var instanceof kna) {
            knaVar = (kna) la3Var;
            int i = knaVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                knaVar.A = i - Integer.MIN_VALUE;
            } else {
                knaVar = new kna(this, la3Var);
            }
        } else {
            knaVar = new kna(this, la3Var);
        }
        Object obj = knaVar.y;
        int i2 = knaVar.A;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            ku5 ku5VarA = wq3.a(null);
            knaVar.v = yb3Var;
            knaVar.w = ty2Var2;
            knaVar.x = ku5VarA;
            knaVar.A = 1;
            fy1 fy1Var = new fy1(1, ayc.J(knaVar));
            fy1Var.w();
            hnaVar.getClass();
            badVar.getClass();
            uyc uycVar = new uyc(hnaVar, badVar, false);
            wb3 wb3VarR = yb3Var.R(akd.H);
            wb3VarR.getClass();
            ((u97) wb3VarR).M(true, new uo1(uycVar, (byte) 3), true);
            FirebasePerfOkHttpClient.enqueue(uycVar, new pq6(ty2Var2, fy1Var));
            Object objT = fy1Var.t();
            jc3 jc3Var = jc3.q;
            if (objT == jc3Var) {
                return jc3Var;
            }
            yb3Var2 = yb3Var;
            ku5Var = ku5VarA;
            obj = objT;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ku5 ku5Var2 = knaVar.x;
            ty2Var2 = knaVar.w;
            yb3 yb3Var3 = knaVar.v;
            d26.N(obj);
            ku5Var = ku5Var2;
            yb3Var2 = yb3Var3;
        }
        obd obdVar = (obd) obj;
        sbd sbdVar = obdVar.y;
        i53.A(bv3.a(this.y.O((ac3) this.q.getValue()).O(new dc3("okhttp-response-body-close"))), null, lc3.u, new oy0((byte) 19, ja3Var, (Object) yb3Var2, (Object) sbdVar), 1);
        wp1 wp1VarY = sbdVar.Y();
        ps1 ps1Var = new ps1(false);
        zs1 zs1Var = (zs1) ul8.i0(t26.q, yb3Var2, ps1Var, new nna(wp1VarY, yb3Var2, ps1Var, ty2Var2, null)).t;
        qq6 qq6Var = new qq6(obdVar.v, obdVar.u);
        dgc dgcVar = obdVar.t;
        dgcVar.getClass();
        int iOrdinal = dgcVar.ordinal();
        zo6 zo6Var = zo6.e;
        switch (iOrdinal) {
            case 0:
                zo6Var = zo6.g;
                break;
            case 1:
                zo6Var = zo6.f;
                break;
            case 2:
                zo6Var = zo6.h;
                break;
            case 3:
            case 4:
                break;
            case 5:
                zo6Var = zo6.i;
                break;
            case 6:
                zo6Var = zo6.d;
                break;
            default:
                qp3.c();
                return null;
        }
        zo6 zo6Var2 = zo6Var;
        rna rnaVar = new rna(obdVar.x);
        if (zs1Var == null || ((j23) ty2Var2.y).d(kp6.a) == null) {
            return new yp6(qq6Var, ku5Var, rnaVar, zo6Var2, zs1Var, yb3Var2);
        }
        w46.o();
        return null;
    }
}
