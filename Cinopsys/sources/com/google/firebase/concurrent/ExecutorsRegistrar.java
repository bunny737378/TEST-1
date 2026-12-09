package com.google.firebase.concurrent;

import android.os.Build;
import android.os.StrictMode;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.ak7;
import defpackage.b04;
import defpackage.boi;
import defpackage.ct7;
import defpackage.cw2;
import defpackage.dl3;
import defpackage.dw2;
import defpackage.plc;
import defpackage.qp3;
import defpackage.qt;
import defpackage.ry2;
import defpackage.u11;
import defpackage.zj1;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final ak7 a = new ak7(new ry2((byte) 1));
    public static final ak7 b = new ak7(new ry2((byte) 2));
    public static final ak7 c = new ak7(new ry2((byte) 3));
    public static final ak7 d = new ak7(new ry2((byte) 4));

    public static b04 a() {
        StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        builderDetectNetwork.detectResourceMismatches();
        if (Build.VERSION.SDK_INT >= 26) {
            builderDetectNetwork.detectUnbufferedIo();
        }
        return new b04(Executors.newFixedThreadPool(4, new dl3("Firebase Background", 10, builderDetectNetwork.penaltyLog().build())), (ScheduledExecutorService) d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        plc plcVar = new plc(u11.class, ScheduledExecutorService.class);
        plc[] plcVarArr = {new plc(u11.class, ExecutorService.class), new plc(u11.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(plcVar);
        for (int i = 0; i < 2; i++) {
            qt.h("Null interface", plcVarArr[i]);
        }
        Collections.addAll(hashSet, plcVarArr);
        dw2 dw2Var = new dw2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new qp3((byte) 9), hashSet3);
        plc plcVar2 = new plc(zj1.class, ScheduledExecutorService.class);
        plc[] plcVarArr2 = {new plc(zj1.class, ExecutorService.class), new plc(zj1.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(plcVar2);
        for (int i2 = 0; i2 < 2; i2++) {
            qt.h("Null interface", plcVarArr2[i2]);
        }
        Collections.addAll(hashSet4, plcVarArr2);
        dw2 dw2Var2 = new dw2(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new qp3((byte) 10), hashSet6);
        plc plcVar3 = new plc(ct7.class, ScheduledExecutorService.class);
        plc[] plcVarArr3 = {new plc(ct7.class, ExecutorService.class), new plc(ct7.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(plcVar3);
        for (int i3 = 0; i3 < 2; i3++) {
            qt.h("Null interface", plcVarArr3[i3]);
        }
        Collections.addAll(hashSet7, plcVarArr3);
        dw2 dw2Var3 = new dw2(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new qp3((byte) 11), hashSet9);
        cw2 cw2VarA = dw2.a(new plc(boi.class, Executor.class));
        cw2VarA.f = new qp3((byte) 12);
        return Arrays.asList(dw2Var, dw2Var2, dw2Var3, cw2VarA.b());
    }
}
