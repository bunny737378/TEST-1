package defpackage;

import com.cinopsys.movieshows.data.worker.DriveBackupWorker;

/* JADX INFO: loaded from: classes2.dex */
public final class y31 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ kie x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y31(byte b, ja3 ja3Var, kie kieVar) {
        super(2, ja3Var);
        this.w = b;
        this.x = kieVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((y31) v(ja3Var, hc3Var)).x(woiVar);
                break;
            case 1:
                ((y31) v(ja3Var, hc3Var)).x(woiVar);
                break;
            default:
                ((y31) v(ja3Var, hc3Var)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        kie kieVar = this.x;
        switch (b) {
            case 0:
                return new y31((byte) 0, ja3Var, kieVar);
            case 1:
                return new y31((byte) 1, ja3Var, kieVar);
            default:
                return new y31((byte) 2, ja3Var, kieVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        kie kieVar = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                kieVar.h(jde.a);
                break;
            case 1:
                d26.N(obj);
                i41 i41Var = ((lhe) kieVar.h0.getValue()).u0;
                fck fckVar = kieVar.f0;
                fckVar.getClass();
                ef8 ef8Var = DriveBackupWorker.j;
                ae0.o(fckVar.a, i41Var, x05.q);
                break;
            default:
                d26.N(obj);
                kieVar.getClass();
                i53.A(e9e.r(kieVar), null, null, new uhe((byte) 0, null, kieVar), 3);
                break;
        }
        return woiVar;
    }
}
