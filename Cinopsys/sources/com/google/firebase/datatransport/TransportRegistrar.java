package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.b14;
import defpackage.bu1;
import defpackage.cw2;
import defpackage.dw2;
import defpackage.gq7;
import defpackage.khi;
import defpackage.mhi;
import defpackage.plc;
import defpackage.rhi;
import defpackage.rw2;
import defpackage.ual;
import defpackage.vbd;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ mhi lambda$getComponents$0(rw2 rw2Var) {
        rhi.b((Context) rw2Var.a(Context.class));
        return rhi.a().c(bu1.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ mhi lambda$getComponents$1(rw2 rw2Var) {
        rhi.b((Context) rw2Var.a(Context.class));
        return rhi.a().c(bu1.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ mhi lambda$getComponents$2(rw2 rw2Var) {
        rhi.b((Context) rw2Var.a(Context.class));
        return rhi.a().c(bu1.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<dw2> getComponents() {
        cw2 cw2VarB = dw2.b(mhi.class);
        cw2VarB.a = LIBRARY_NAME;
        cw2VarB.a(b14.b(Context.class));
        cw2VarB.f = new vbd((byte) 15);
        dw2 dw2VarB = cw2VarB.b();
        cw2 cw2VarA = dw2.a(new plc(gq7.class, mhi.class));
        cw2VarA.a(b14.b(Context.class));
        cw2VarA.f = new vbd((byte) 16);
        dw2 dw2VarB2 = cw2VarA.b();
        cw2 cw2VarA2 = dw2.a(new plc(khi.class, mhi.class));
        cw2VarA2.a(b14.b(Context.class));
        cw2VarA2.f = new vbd((byte) 17);
        return Arrays.asList(dw2VarB, dw2VarB2, cw2VarA2.b(), ual.w(LIBRARY_NAME, "21.0.0"));
    }
}
