package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lng extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ zsg y;
    public final /* synthetic */ wv0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lng(zsg zsgVar, wv0 wv0Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = zsgVar;
        this.z = wv0Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        t3a t3aVar = (t3a) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((lng) v(ja3Var, t3aVar)).x(woiVar);
                break;
            default:
                ((lng) v(ja3Var, t3aVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        wv0 wv0Var = this.z;
        zsg zsgVar = this.y;
        switch (b) {
            case 0:
                lng lngVar = new lng(zsgVar, wv0Var, ja3Var, (byte) 0);
                lngVar.x = obj;
                return lngVar;
            default:
                lng lngVar2 = new lng(zsgVar, wv0Var, ja3Var, (byte) 1);
                lngVar2.x = obj;
                return lngVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        wv0 wv0Var = this.z;
        t3a t3aVar = (t3a) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                t3aVar.d(zsg.y(wv0Var));
                t3aVar.d(zsg.z(wv0Var));
                t3aVar.d(zsg.w(wv0Var));
                break;
            default:
                d26.N(obj);
                if (!e77.i(t3aVar.c(zsg.x(wv0Var)), Boolean.TRUE)) {
                    t3aVar.d(zsg.v(wv0Var));
                }
                break;
        }
        return woiVar;
    }
}
