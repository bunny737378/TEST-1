package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.b14;
import defpackage.bf5;
import defpackage.bh;
import defpackage.ct7;
import defpackage.cw2;
import defpackage.dw2;
import defpackage.io;
import defpackage.lbe;
import defpackage.nd5;
import defpackage.od5;
import defpackage.plc;
import defpackage.se3;
import defpackage.se5;
import defpackage.u11;
import defpackage.ual;
import defpackage.wd5;
import defpackage.ze5;
import defpackage.zj1;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int d = 0;
    public final plc a = new plc(u11.class, ExecutorService.class);
    public final plc b = new plc(zj1.class, ExecutorService.class);
    public final plc c = new plc(ct7.class, ExecutorService.class);

    static {
        Map map = bf5.b;
        lbe lbeVar = lbe.q;
        if (map.containsKey(lbeVar)) {
            Log.d("FirebaseSessions", "Dependency " + lbeVar + " already added.");
            return;
        }
        map.put(lbeVar, new ze5(new CountDownLatch(1)));
        Log.d("FirebaseSessions", "Dependency to " + lbeVar + " added.");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        cw2 cw2VarB = dw2.b(od5.class);
        cw2VarB.a = "fire-cls";
        cw2VarB.a(b14.b(nd5.class));
        cw2VarB.a(b14.b(wd5.class));
        cw2VarB.a(new b14(this.a, 1, 0));
        cw2VarB.a(new b14(this.b, 1, 0));
        cw2VarB.a(new b14(this.c, 1, 0));
        cw2VarB.a(new b14(0, 2, se3.class));
        cw2VarB.a(new b14(0, 2, io.class));
        cw2VarB.a(new b14(0, 2, se5.class));
        cw2VarB.f = new bh(this, (byte) 3);
        cw2VarB.c();
        return Arrays.asList(cw2VarB.b(), ual.w("fire-cls", "21.1.0"));
    }
}
