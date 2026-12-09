package defpackage;

import android.content.Context;
import com.google.firebase.perf.FirebasePerfRegistrar;
import com.google.firebase.remoteconfig.RemoteConfigRegistrar;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yw3 implements vw2 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ plc t;

    public /* synthetic */ yw3(plc plcVar, byte b) {
        this.q = b;
        this.t = plcVar;
    }

    @Override // defpackage.vw2
    public final Object g(v70 v70Var) {
        byte b = this.q;
        plc plcVar = this.t;
        switch (b) {
            case 0:
                return new ax3((Context) v70Var.a(Context.class), ((nd5) v70Var.a(nd5.class)).d(), v70Var.b(plc.a(ya6.class)), v70Var.c(vy3.class), (Executor) v70Var.g(plcVar));
            case 1:
                return FirebasePerfRegistrar.lambda$getComponents$0(plcVar, v70Var);
            default:
                return RemoteConfigRegistrar.lambda$getComponents$0(plcVar, v70Var);
        }
    }
}
