package com.google.firebase;

import android.content.Context;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.ab6;
import defpackage.ax3;
import defpackage.b14;
import defpackage.cw2;
import defpackage.dw2;
import defpackage.kf7;
import defpackage.nd5;
import defpackage.plc;
import defpackage.qp3;
import defpackage.sq0;
import defpackage.u11;
import defpackage.ual;
import defpackage.vy3;
import defpackage.ya6;
import defpackage.yw3;
import defpackage.za6;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static String a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        String str;
        ArrayList arrayList = new ArrayList();
        cw2 cw2VarB = dw2.b(vy3.class);
        cw2VarB.a(new b14(2, 0, sq0.class));
        cw2VarB.f = new qp3((byte) 2);
        arrayList.add(cw2VarB.b());
        plc plcVar = new plc(u11.class, Executor.class);
        cw2 cw2Var = new cw2(ax3.class, za6.class, ab6.class);
        cw2Var.a(b14.b(Context.class));
        cw2Var.a(b14.b(nd5.class));
        cw2Var.a(new b14(2, 0, ya6.class));
        cw2Var.a(new b14(1, 1, vy3.class));
        cw2Var.a(new b14(plcVar, 1, 0));
        cw2Var.f = new yw3(plcVar, (byte) 0);
        arrayList.add(cw2Var.b());
        arrayList.add(ual.w("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(ual.w("fire-core", "23.0.0"));
        arrayList.add(ual.w("device-name", a(Build.PRODUCT)));
        arrayList.add(ual.w("device-model", a(Build.DEVICE)));
        arrayList.add(ual.w("device-brand", a(Build.BRAND)));
        arrayList.add(ual.E("android-target-sdk", new qp3((byte) 14)));
        arrayList.add(ual.E("android-min-sdk", new qp3((byte) 15)));
        arrayList.add(ual.E("android-platform", new qp3((byte) 16)));
        arrayList.add(ual.E("android-installer", new qp3((byte) 17)));
        try {
            kf7.t.getClass();
            str = "2.4.21";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(ual.w("kotlin", str));
        }
        return arrayList;
    }
}
