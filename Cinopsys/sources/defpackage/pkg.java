package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pkg extends fu5 implements gt5 {
    public final /* synthetic */ kie A;
    public final /* synthetic */ hc3 B;
    public final /* synthetic */ e4a C;
    public final /* synthetic */ e4a D;
    public final /* synthetic */ e4a E;
    public final /* synthetic */ cyf F;
    public final /* synthetic */ LinkedHashMap G;
    public final /* synthetic */ wv0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pkg(wv0 wv0Var, kie kieVar, hc3 hc3Var, e4a e4aVar, e4a e4aVar2, e4a e4aVar3, cyf cyfVar, LinkedHashMap linkedHashMap) {
        super(1, d77.class, "onTileTap", "SyncAndBackupScreen$onTileTap(Lcom/cinopsys/movieshows/core/common/Backend;Lcom/cinopsys/movieshows/ui/screens/settings/SettingsViewModel;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/material3/SnackbarHostState;Ljava/util/Map;Lcom/cinopsys/movieshows/core/common/Backend;)V", 0);
        this.z = wv0Var;
        this.A = kieVar;
        this.B = hc3Var;
        this.C = e4aVar;
        this.D = e4aVar2;
        this.E = e4aVar3;
        this.F = cyfVar;
        this.G = linkedHashMap;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        wv0 wv0Var;
        wv0 wv0Var2 = (wv0) obj;
        wv0Var2.getClass();
        e4a e4aVar = this.C;
        rkg rkgVar = (rkg) e4aVar.getValue();
        wv0 wv0Var3 = rkgVar.a;
        deb debVar = rkgVar.d;
        if (rkgVar.c || debVar.contains(wv0Var3)) {
            wv0Var = wv0Var3;
        } else {
            wv0Var = debVar.contains(wv0Var2) ? wv0Var2 : null;
        }
        hw0 hw0VarA = ((rkg) e4aVar.getValue()).a(wv0Var2);
        wv0 wv0Var4 = this.z;
        int iOrdinal = c6e.y0(hw0VarA, wv0Var2 == wv0Var4, wv0Var != null).ordinal();
        if (iOrdinal == 0) {
            this.D.setValue(wv0Var2);
        } else if (iOrdinal == 1) {
            this.E.setValue(wv0Var2);
        } else if (iOrdinal == 2) {
            this.A.k(wv0Var2);
        } else if (iOrdinal == 3) {
            i53.A(this.B, null, null, new y7a(this.F, this.G, wv0Var, wv0Var4, (ja3) null), 3);
        } else if (iOrdinal != 4) {
            qp3.c();
            return null;
        }
        return woi.a;
    }
}
