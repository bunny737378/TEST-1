package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.ac3;
import defpackage.akd;
import defpackage.b14;
import defpackage.bn1;
import defpackage.boi;
import defpackage.ct7;
import defpackage.cw2;
import defpackage.dw2;
import defpackage.plc;
import defpackage.pp6;
import defpackage.u11;
import defpackage.xe8;
import defpackage.ya6;
import defpackage.zj1;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<dw2> getComponents() {
        cw2 cw2VarA = dw2.a(new plc(u11.class, ac3.class));
        cw2VarA.a(new b14(new plc(u11.class, Executor.class), 1, 0));
        cw2VarA.f = xe8.O;
        dw2 dw2VarB = cw2VarA.b();
        cw2 cw2VarA2 = dw2.a(new plc(ct7.class, ac3.class));
        cw2VarA2.a(new b14(new plc(ct7.class, Executor.class), 1, 0));
        cw2VarA2.f = akd.E;
        dw2 dw2VarB2 = cw2VarA2.b();
        cw2 cw2VarA3 = dw2.a(new plc(zj1.class, ac3.class));
        cw2VarA3.a(new b14(new plc(zj1.class, Executor.class), 1, 0));
        cw2VarA3.f = ya6.z;
        dw2 dw2VarB3 = cw2VarA3.b();
        cw2 cw2VarA4 = dw2.a(new plc(boi.class, ac3.class));
        cw2VarA4.a(new b14(new plc(boi.class, Executor.class), 1, 0));
        cw2VarA4.f = pp6.C;
        return bn1.O(dw2VarB, dw2VarB2, dw2VarB3, cw2VarA4.b());
    }
}
