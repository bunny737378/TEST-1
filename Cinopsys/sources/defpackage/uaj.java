package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uaj extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ mbj z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uaj(String str, mbj mbjVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = mbjVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        t3a t3aVar = (t3a) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((uaj) v(ja3Var, t3aVar)).x(woiVar);
                break;
            default:
                ((uaj) v(ja3Var, t3aVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        mbj mbjVar = this.z;
        String str = this.y;
        switch (b) {
            case 0:
                uaj uajVar = new uaj(str, mbjVar, ja3Var, (byte) 0);
                uajVar.x = obj;
                return uajVar;
            default:
                uaj uajVar2 = new uaj(str, mbjVar, ja3Var, (byte) 1);
                uajVar2.x = obj;
                return uajVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        mbj mbjVar = this.z;
        String str = this.y;
        t3a t3aVar = (t3a) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                if (str != null) {
                    t3aVar.e(mbjVar.r, str);
                }
                break;
            default:
                d26.N(obj);
                if (str != null) {
                    if (xcg.X0(str)) {
                        str = null;
                    }
                    if (str != null) {
                        t3aVar.e(mbjVar.s, str);
                    }
                }
                break;
        }
        return woiVar;
    }
}
