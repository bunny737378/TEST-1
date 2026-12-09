package com.google.firebase.perf.network;

import defpackage.bad;
import defpackage.br6;
import defpackage.cx1;
import defpackage.ds;
import defpackage.ead;
import defpackage.ix1;
import defpackage.kaa;
import defpackage.kn4;
import defpackage.laa;
import defpackage.obd;
import defpackage.qbh;
import defpackage.qhi;
import defpackage.rc4;
import defpackage.ryc;
import defpackage.sbd;
import defpackage.uyc;
import defpackage.xh9;
import defpackage.yib;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class FirebasePerfOkHttpClient {
    public static void a(obd obdVar, kaa kaaVar, long j, long j2) {
        bad badVar = obdVar.q;
        if (badVar == null) {
            return;
        }
        kaaVar.j(badVar.a.j().toString());
        kaaVar.c(badVar.b);
        ead eadVar = badVar.d;
        if (eadVar != null) {
            long jA = eadVar.a();
            if (jA != -1) {
                kaaVar.e(jA);
            }
        }
        sbd sbdVar = obdVar.y;
        if (sbdVar != null) {
            long jC = sbdVar.c();
            if (jC != -1) {
                kaaVar.h(jC);
            }
            xh9 xh9VarG = sbdVar.g();
            if (xh9VarG != null) {
                kaaVar.g(xh9VarG.a);
            }
        }
        kaaVar.d(obdVar.v);
        kaaVar.f(j);
        kaaVar.i(j2);
        kaaVar.b();
    }

    public static void enqueue(cx1 cx1Var, ix1 ix1Var) {
        qbh qbhVar = new qbh();
        kn4 kn4Var = new kn4(ix1Var, qhi.K, qbhVar, qbhVar.q);
        uyc uycVar = (uyc) cx1Var;
        if (!uycVar.y.compareAndSet(false, true)) {
            ds.r("Already Executed");
            return;
        }
        yib yibVar = yib.a;
        uycVar.z = yib.a.h();
        uycVar.w.getClass();
        rc4 rc4Var = uycVar.q.a;
        ryc rycVar = new ryc(uycVar, kn4Var);
        rc4Var.getClass();
        rc4.c(rc4Var, rycVar, null, null, 6);
    }

    public static obd execute(cx1 cx1Var) throws IOException {
        kaa kaaVar = new kaa(qhi.K);
        long jE = qbh.e();
        long jA = qbh.a();
        try {
            obd obdVarD = ((uyc) cx1Var).d();
            qbh.e();
            a(obdVarD, kaaVar, jE, qbh.a() - jA);
            return obdVarD;
        } catch (IOException e) {
            bad badVar = ((uyc) cx1Var).t;
            if (badVar != null) {
                br6 br6Var = badVar.a;
                if (br6Var != null) {
                    kaaVar.j(br6Var.j().toString());
                }
                String str = badVar.b;
                if (str != null) {
                    kaaVar.c(str);
                }
            }
            kaaVar.f(jE);
            qbh.e();
            kaaVar.i(qbh.a() - jA);
            laa.a(kaaVar);
            throw e;
        }
    }
}
