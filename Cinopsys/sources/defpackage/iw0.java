package defpackage;

import com.cinopsys.movieshows.core.database.db.CinopsysDatabase;

/* JADX INFO: loaded from: classes.dex */
public final class iw0 extends ojg implements vt5 {
    public final /* synthetic */ uw0 A;
    public final /* synthetic */ wv0 B;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ sg5 y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iw0(ja3 ja3Var, uw0 uw0Var, wv0 wv0Var, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.A = uw0Var;
        this.B = wv0Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        wv0 wv0Var = this.B;
        uw0 uw0Var = this.A;
        sg5 sg5Var = (sg5) obj;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                iw0 iw0Var = new iw0(ja3Var, uw0Var, wv0Var, (byte) 0);
                iw0Var.y = sg5Var;
                iw0Var.z = obj2;
                return iw0Var.x(woiVar);
            default:
                iw0 iw0Var2 = new iw0(ja3Var, uw0Var, wv0Var, (byte) 1);
                iw0Var2.y = sg5Var;
                iw0Var2.z = obj2;
                return iw0Var2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        rg5 ba0Var;
        rg5 ba0Var2;
        byte b = this.w;
        woi woiVar = woi.a;
        wv0 wv0Var = this.B;
        uw0 uw0Var = this.A;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                uqi uqiVar = uw0Var.d;
                sg5 sg5Var = this.y;
                Object obj2 = this.z;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                if (((Boolean) obj2).booleanValue()) {
                    uqiVar.getClass();
                    c83 c83VarD = jn4.D(uqiVar.c(wv0Var).a, new String[]{"unsynced_item"}, new tse(2, null, (byte) 19));
                    uqiVar.getClass();
                    ba0Var = new c83(c83VarD, jn4.D(uqiVar.c(wv0Var).a, new String[]{"unsynced_item"}, new mqi(null, (byte) 1)), new jw0(), (byte) 1);
                } else {
                    ba0Var = new ba0(new k3b(new Integer(0), new Integer(0)), (byte) 7);
                }
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var, ba0Var, this) == jc3Var ? jc3Var : woiVar;
            default:
                sg5 sg5Var2 = this.y;
                Object obj3 = this.z;
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                if (((Boolean) obj3).booleanValue()) {
                    iy0 iy0Var = uw0Var.b;
                    iy0Var.getClass();
                    ba0Var2 = jn4.D(((CinopsysDatabase) jk8.R(wv0Var, iy0Var.a)).P().a, new String[]{"sync_queue"}, new tse(2, null, (byte) 16));
                } else {
                    ba0Var2 = new ba0(new Integer(0), (byte) 7);
                }
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var2, ba0Var2, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
