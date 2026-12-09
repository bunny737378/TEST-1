package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jrg extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Enum C;
    public final /* synthetic */ byte w = 1;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jrg(utg utgVar, rmg rmgVar, String str, int i, int i2, ja3 ja3Var) {
        super(2, ja3Var);
        vh9 vh9Var = wh9.Companion;
        this.B = utgVar;
        this.C = rmgVar;
        this.y = str;
        this.z = i;
        this.A = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((jrg) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            default:
                return ((jrg) v((ja3) obj2, (bjd) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Enum r1 = this.C;
        Object obj2 = this.B;
        switch (b) {
            case 0:
                jrg jrgVar = new jrg((zsg) obj2, (wv0) r1, this.y, this.z, this.A, ja3Var);
                jrgVar.x = obj;
                return jrgVar;
            default:
                vh9 vh9Var = wh9.Companion;
                jrg jrgVar2 = new jrg((utg) obj2, (rmg) r1, this.y, this.z, this.A, ja3Var);
                jrgVar2.x = obj;
                return jrgVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        int i = this.A;
        int i2 = this.z;
        String str = this.y;
        Enum r4 = this.C;
        Object obj2 = this.x;
        switch (b) {
            case 0:
                t3a t3aVar = (t3a) obj2;
                d26.N(obj);
                wv0 wv0Var = (wv0) r4;
                qpb qpbVarP = zsg.P(wv0Var, str);
                Integer num = new Integer(i2);
                t3aVar.getClass();
                t3aVar.f(qpbVarP, num);
                t3aVar.f(zsg.O(wv0Var, str), new Integer(i));
                return woi.a;
            default:
                d26.N(obj);
                jjd jjdVarF0 = ((bjd) obj2).f0("\n        SELECT COUNT(*) FROM sync_queue\n        WHERE operation_type = ?\n        AND media_type = ?\n        AND backend_id = ?\n        AND season_number = ?\n        AND episode_number = ?\n    ");
                try {
                    jjdVarF0.A(1, ((rmg) r4).name());
                    vh9 vh9Var = wh9.Companion;
                    jjdVarF0.A(2, "EPISODE");
                    jjdVarF0.A(3, str);
                    jjdVarF0.e(4, i2);
                    jjdVarF0.e(5, i);
                    return lra.l(jjdVarF0, jjdVarF0.Z() ? (int) jjdVarF0.getLong(0) : 0);
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jrg(zsg zsgVar, wv0 wv0Var, String str, int i, int i2, ja3 ja3Var) {
        super(2, ja3Var);
        this.B = zsgVar;
        this.C = wv0Var;
        this.y = str;
        this.z = i;
        this.A = i2;
    }
}
