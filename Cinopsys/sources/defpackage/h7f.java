package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class h7f extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ w7f z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h7f(w7f w7fVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = w7fVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        List list = (List) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((h7f) v(ja3Var, list)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        w7f w7fVar = this.z;
        switch (b) {
            case 0:
                h7f h7fVar = new h7f(w7fVar, ja3Var, (byte) 0);
                h7fVar.y = obj;
                return h7fVar;
            default:
                h7f h7fVar2 = new h7f(w7fVar, ja3Var, (byte) 1);
                h7fVar2.y = obj;
                return h7fVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        w7f w7fVar = this.z;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                List list = (List) this.y;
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
                mv9 mv9Var = w7fVar.h;
                this.y = null;
                this.x = true;
                mv9Var.getClass();
                StringBuilder sb = new StringBuilder();
                sb.append("SELECT backend_id, tmdb_id FROM movies WHERE tmdb_id IN (");
                Object objM0 = leg.M0(this, new nw1(lra.q(")", sb, list), list, ja3Var, (byte) 16), mv9Var.a, true, false);
                return objM0 == jc3Var ? jc3Var : objM0;
            default:
                List list2 = (List) this.y;
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ate ateVar = w7fVar.g;
                this.y = null;
                this.x = true;
                ateVar.getClass();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("SELECT backend_id, tmdb_id, is_anime FROM shows WHERE tmdb_id IN (");
                Object objM1 = leg.M0(this, new mud(lra.q(")", sb2, list2), list2, ja3Var, (byte) 9), ateVar.a, true, false);
                return objM1 == jc3Var ? jc3Var : objM1;
        }
    }
}
