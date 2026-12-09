package defpackage;

import com.cinopsys.movieshows.data.worker.DriveBackupWorker;

/* JADX INFO: loaded from: classes2.dex */
public final class gj4 extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ DriveBackupWorker y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gj4(DriveBackupWorker driveBackupWorker, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = driveBackupWorker;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((gj4) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        DriveBackupWorker driveBackupWorker = this.y;
        switch (b) {
            case 0:
                return new gj4(driveBackupWorker, ja3Var, (byte) 0);
            case 1:
                return new gj4(driveBackupWorker, ja3Var, (byte) 1);
            default:
                return new gj4(driveBackupWorker, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        DriveBackupWorker driveBackupWorker = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                c46 c46Var = driveBackupWorker.g;
                this.x = true;
                Object objM = c46Var.m(this);
                return objM == jc3Var ? jc3Var : objM;
            case 1:
                c46 c46Var2 = driveBackupWorker.g;
                boolean z2 = this.x;
                try {
                    if (!z2) {
                        d26.N(obj);
                        DriveBackupWorker.j.getClass();
                        this.x = true;
                        obj = c46Var2.r(this);
                        if (obj == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    ui4 ui4Var = (ui4) obj;
                    c46Var2.e();
                    return ui4Var;
                } catch (Throwable th) {
                    c46Var2.e();
                    throw th;
                }
            default:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    n61 n61Var = driveBackupWorker.i;
                    gu3 gu3Var = gu3.a;
                    long jA = gu3.A();
                    this.x = true;
                    if (n61Var.d(jA, this, "TRANSIENT") == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woi.a;
        }
    }
}
