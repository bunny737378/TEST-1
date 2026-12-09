package androidx.work;

import android.content.Context;
import defpackage.ac3;
import defpackage.ack;
import defpackage.bv3;
import defpackage.e77;
import defpackage.i53;
import defpackage.ick;
import defpackage.ja3;
import defpackage.jc3;
import defpackage.jn4;
import defpackage.k6;
import defpackage.kp5;
import defpackage.l9e;
import defpackage.mc3;
import defpackage.nal;
import defpackage.ne5;
import defpackage.o78;
import defpackage.ox1;
import defpackage.pu5;
import defpackage.w97;
import defpackage.woi;
import defpackage.x40;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public abstract class CoroutineWorker extends o78 {
    public final WorkerParameters e;
    public final mc3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.e = workerParameters;
        this.f = mc3.u;
    }

    @Override // defpackage.o78
    public final ox1 a() {
        ac3 ac3VarD = d();
        w97 w97VarI = ick.i();
        ac3VarD.getClass();
        return bv3.E(i53.G(ac3VarD, w97VarI), new k6((Object) this, (ja3) null, (byte) 15));
    }

    @Override // defpackage.o78
    public final ox1 b() {
        ac3 ac3VarD = !e77.i(d(), mc3.u) ? d() : this.e.f;
        ac3VarD.getClass();
        return bv3.E(i53.G(ac3VarD, ick.i()), new x40(this, null, (byte) 3));
    }

    public abstract Object c(ja3 ja3Var);

    public ac3 d() {
        return this.f;
    }

    public Object e(ja3 ja3Var) {
        throw new IllegalStateException("Not implemented");
    }

    public final Object f(kp5 kp5Var, ja3 ja3Var) throws Throwable {
        WorkerParameters workerParameters = this.b;
        ack ackVar = workerParameters.i;
        UUID uuid = workerParameters.a;
        l9e l9eVar = ackVar.a.a;
        pu5 pu5Var = new pu5(ackVar, uuid, kp5Var, this.a, (byte) 2);
        l9eVar.getClass();
        Object objS = jn4.s(nal.r(new ne5(l9eVar, "setForegroundAsync", pu5Var, (byte) 1)), ja3Var);
        return objS == jc3.q ? objS : woi.a;
    }
}
