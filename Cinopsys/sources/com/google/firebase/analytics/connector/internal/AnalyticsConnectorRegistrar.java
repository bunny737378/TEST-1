package com.google.firebase.analytics.connector.internal;

import android.content.Context;
import android.os.Bundle;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.aeg;
import defpackage.b14;
import defpackage.cw2;
import defpackage.dw2;
import defpackage.io;
import defpackage.jo;
import defpackage.nd5;
import defpackage.rw2;
import defpackage.ual;
import defpackage.uug;
import defpackage.uyk;
import defpackage.yy4;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static io lambda$getComponents$0(rw2 rw2Var) {
        nd5 nd5Var = (nd5) rw2Var.a(nd5.class);
        Context context = (Context) rw2Var.a(Context.class);
        aeg aegVar = (aeg) rw2Var.a(aeg.class);
        ual.p(nd5Var);
        ual.p(context);
        ual.p(aegVar);
        ual.p(context.getApplicationContext());
        if (jo.c == null) {
            synchronized (jo.class) {
                if (jo.c == null) {
                    Bundle bundle = new Bundle(1);
                    nd5Var.a();
                    if ("[DEFAULT]".equals(nd5Var.b)) {
                        ((yy4) aegVar).a();
                        bundle.putBoolean("dataCollectionDefaultEnabled", nd5Var.h());
                    }
                    jo.c = new jo(uyk.e(context, bundle).b);
                }
            }
        }
        return jo.c;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<dw2> getComponents() {
        cw2 cw2VarB = dw2.b(io.class);
        cw2VarB.a(b14.b(nd5.class));
        cw2VarB.a(b14.b(Context.class));
        cw2VarB.a(b14.b(aeg.class));
        cw2VarB.f = uug.u;
        cw2VarB.c();
        return Arrays.asList(cw2VarB.b(), ual.w("fire-analytics", "24.0.0"));
    }
}
