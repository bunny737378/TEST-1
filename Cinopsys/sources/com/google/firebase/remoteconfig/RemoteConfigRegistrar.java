package com.google.firebase.remoteconfig;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.b14;
import defpackage.c4;
import defpackage.cw2;
import defpackage.dw2;
import defpackage.io;
import defpackage.jd5;
import defpackage.nd5;
import defpackage.o3d;
import defpackage.plc;
import defpackage.rw2;
import defpackage.se5;
import defpackage.ual;
import defpackage.wd5;
import defpackage.yw3;
import defpackage.zj1;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class RemoteConfigRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-rc";

    /* JADX INFO: Access modifiers changed from: private */
    public static o3d lambda$getComponents$0(plc plcVar, rw2 rw2Var) {
        jd5 jd5Var;
        Context context = (Context) rw2Var.a(Context.class);
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) rw2Var.g(plcVar);
        nd5 nd5Var = (nd5) rw2Var.a(nd5.class);
        wd5 wd5Var = (wd5) rw2Var.a(wd5.class);
        c4 c4Var = (c4) rw2Var.a(c4.class);
        synchronized (c4Var) {
            if (!c4Var.a.containsKey("frc")) {
                c4Var.a.put("frc", new jd5(c4Var.b));
            }
            jd5Var = (jd5) c4Var.a.get("frc");
        }
        return new o3d(context, scheduledExecutorService, nd5Var, wd5Var, jd5Var, rw2Var.c(io.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<dw2> getComponents() {
        plc plcVar = new plc(zj1.class, ScheduledExecutorService.class);
        cw2 cw2Var = new cw2(o3d.class, se5.class);
        cw2Var.a = LIBRARY_NAME;
        cw2Var.a(b14.b(Context.class));
        cw2Var.a(new b14(plcVar, 1, 0));
        cw2Var.a(b14.b(nd5.class));
        cw2Var.a(b14.b(wd5.class));
        cw2Var.a(b14.b(c4.class));
        cw2Var.a(new b14(0, 1, io.class));
        cw2Var.f = new yw3(plcVar, (byte) 2);
        cw2Var.c();
        return Arrays.asList(cw2Var.b(), ual.w(LIBRARY_NAME, "24.0.1"));
    }
}
