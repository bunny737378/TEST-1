package com.google.firebase.abt.component;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.b14;
import defpackage.c4;
import defpackage.cw2;
import defpackage.cz4;
import defpackage.dw2;
import defpackage.io;
import defpackage.rw2;
import defpackage.ual;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AbtRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-abt";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ c4 lambda$getComponents$0(rw2 rw2Var) {
        return new c4((Context) rw2Var.a(Context.class), rw2Var.c(io.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<dw2> getComponents() {
        cw2 cw2VarB = dw2.b(c4.class);
        cw2VarB.a = LIBRARY_NAME;
        cw2VarB.a(b14.b(Context.class));
        cw2VarB.a(new b14(0, 1, io.class));
        cw2VarB.f = new cz4();
        return Arrays.asList(cw2VarB.b(), ual.w(LIBRARY_NAME, "24.0.0"));
    }
}
