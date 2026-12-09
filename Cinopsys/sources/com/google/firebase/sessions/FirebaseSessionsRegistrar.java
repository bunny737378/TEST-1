package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.ac3;
import defpackage.ai2;
import defpackage.ayc;
import defpackage.az4;
import defpackage.b14;
import defpackage.bm2;
import defpackage.bn1;
import defpackage.cf5;
import defpackage.cw2;
import defpackage.dw2;
import defpackage.ehd;
import defpackage.fsc;
import defpackage.gy0;
import defpackage.hgc;
import defpackage.igc;
import defpackage.isb;
import defpackage.lb5;
import defpackage.le4;
import defpackage.mhi;
import defpackage.nd5;
import defpackage.pe8;
import defpackage.plc;
import defpackage.qp3;
import defpackage.rw2;
import defpackage.u11;
import defpackage.uae;
import defpackage.ual;
import defpackage.ul8;
import defpackage.vgl;
import defpackage.vm3;
import defpackage.w25;
import defpackage.wd5;
import defpackage.we5;
import defpackage.yb3;
import defpackage.ye5;
import defpackage.zj1;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final cf5 Companion = new cf5();
    private static final plc appContext = plc.a(Context.class);
    private static final plc firebaseApp = plc.a(nd5.class);
    private static final plc firebaseInstallationsApi = plc.a(wd5.class);
    private static final plc backgroundDispatcher = new plc(u11.class, ac3.class);
    private static final plc blockingDispatcher = new plc(zj1.class, ac3.class);
    private static final plc transportFactory = plc.a(mhi.class);
    private static final plc firebaseSessionsComponent = plc.a(ye5.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final we5 getComponents$lambda$0(rw2 rw2Var) {
        return (we5) ((vm3) ((ye5) rw2Var.g(firebaseSessionsComponent))).p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ye5 getComponents$lambda$1(rw2 rw2Var) {
        Object objG = rw2Var.g(appContext);
        objG.getClass();
        Object objG2 = rw2Var.g(backgroundDispatcher);
        objG2.getClass();
        Object objG3 = rw2Var.g(blockingDispatcher);
        objG3.getClass();
        Object objG4 = rw2Var.g(firebaseApp);
        objG4.getClass();
        Object objG5 = rw2Var.g(firebaseInstallationsApi);
        objG5.getClass();
        hgc hgcVarF = rw2Var.f(transportFactory);
        hgcVarF.getClass();
        vm3 vm3Var = new vm3();
        vm3Var.a = w25.a((nd5) objG4);
        w25 w25VarA = w25.a((Context) objG);
        vm3Var.b = w25VarA;
        vm3Var.c = le4.a(new vgl((Object) w25VarA, (byte) 15));
        vm3Var.d = le4.a(ul8.b);
        vm3Var.e = w25.a((wd5) objG5);
        byte b = 1;
        vm3Var.f = le4.a(new az4(vm3Var.a, b));
        w25 w25VarA2 = w25.a((yb3) objG3);
        vm3Var.g = w25VarA2;
        vm3Var.h = le4.a(new isb(vm3Var.f, w25VarA2));
        vm3Var.i = w25.a((yb3) objG2);
        vm3Var.j = le4.a(new uae(vm3Var.c, le4.a(new bm2((Object) vm3Var.d, (Object) vm3Var.e, (Object) vm3Var.f, (Object) vm3Var.h, (Object) le4.a(new fsc(vm3Var.i, vm3Var.d, le4.a(new pe8(vm3Var.b, vm3Var.g)), (byte) 6)), (byte) 11)), b));
        igc igcVarA = le4.a(ayc.q);
        vm3Var.k = igcVarA;
        byte b2 = 0;
        vm3Var.l = le4.a(new uae(vm3Var.d, igcVarA, b2));
        vm3Var.m = le4.a(new bm2((Object) vm3Var.a, (Object) vm3Var.e, (Object) vm3Var.j, (Object) le4.a(new az4(w25.a(hgcVarF), b2)), (Object) vm3Var.i, (byte) 17));
        vm3Var.n = le4.a(new ai2((Object) vm3Var.b, (Object) vm3Var.g, (Object) le4.a(new vgl((Object) vm3Var.l, (byte) 25)), (byte) 18));
        igc igcVarA2 = le4.a(new lb5(vm3Var.j, vm3Var.l, vm3Var.m, vm3Var.d, vm3Var.n, le4.a(new isb(vm3Var.b, vm3Var.k)), vm3Var.i, (byte) 3));
        vm3Var.o = igcVarA2;
        vm3Var.p = le4.a(new gy0(vm3Var.a, vm3Var.j, vm3Var.i, le4.a(new ehd(igcVarA2)), (byte) 8));
        return vm3Var;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<dw2> getComponents() {
        cw2 cw2VarB = dw2.b(we5.class);
        cw2VarB.a = LIBRARY_NAME;
        cw2VarB.a(b14.a(firebaseSessionsComponent));
        cw2VarB.f = new qp3((byte) 24);
        cw2VarB.c();
        dw2 dw2VarB = cw2VarB.b();
        cw2 cw2VarB2 = dw2.b(ye5.class);
        cw2VarB2.a = "fire-sessions-component";
        cw2VarB2.a(b14.a(appContext));
        cw2VarB2.a(b14.a(backgroundDispatcher));
        cw2VarB2.a(b14.a(blockingDispatcher));
        cw2VarB2.a(b14.a(firebaseApp));
        cw2VarB2.a(b14.a(firebaseInstallationsApi));
        cw2VarB2.a(new b14(transportFactory, 1, 1));
        cw2VarB2.f = new qp3((byte) 25);
        return bn1.O(dw2VarB, cw2VarB2.b(), ual.w(LIBRARY_NAME, "4.0.2"));
    }
}
