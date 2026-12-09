package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.b14;
import defpackage.bw2;
import defpackage.cw2;
import defpackage.dw2;
import defpackage.h9e;
import defpackage.nd5;
import defpackage.plc;
import defpackage.qp3;
import defpackage.rw2;
import defpackage.u11;
import defpackage.ual;
import defpackage.vd5;
import defpackage.wd5;
import defpackage.ya6;
import defpackage.za6;
import defpackage.zj1;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static wd5 lambda$getComponents$0(rw2 rw2Var) {
        return new vd5((nd5) rw2Var.a(nd5.class), rw2Var.c(za6.class), (ExecutorService) rw2Var.g(new plc(u11.class, ExecutorService.class)), new h9e((Executor) rw2Var.g(new plc(zj1.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<dw2> getComponents() {
        cw2 cw2VarB = dw2.b(wd5.class);
        cw2VarB.a = LIBRARY_NAME;
        cw2VarB.a(b14.b(nd5.class));
        byte b = 0;
        cw2VarB.a(new b14(0, 1, za6.class));
        cw2VarB.a(new b14(new plc(u11.class, ExecutorService.class), 1, 0));
        cw2VarB.a(new b14(new plc(zj1.class, Executor.class), 1, 0));
        cw2VarB.f = new qp3((byte) 19);
        dw2 dw2VarB = cw2VarB.b();
        ya6 ya6Var = new ya6(b);
        cw2 cw2VarB2 = dw2.b(ya6.class);
        cw2VarB2.e = true;
        cw2VarB2.f = new bw2(ya6Var, b);
        return Arrays.asList(dw2VarB, cw2VarB2.b(), ual.w(LIBRARY_NAME, "20.0.0"));
    }
}
