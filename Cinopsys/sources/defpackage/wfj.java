package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wfj extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ wgj y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wfj(wgj wgjVar, int i, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = wgjVar;
        this.z = i;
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
            case 2:
                break;
        }
        return ((wfj) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        int i = this.z;
        wgj wgjVar = this.y;
        switch (b) {
            case 0:
                return new wfj(wgjVar, i, ja3Var, (byte) 0);
            case 1:
                return new wfj(wgjVar, i, ja3Var, (byte) 1);
            case 2:
                return new wfj(wgjVar, i, ja3Var, (byte) 2);
            default:
                return new wfj(wgjVar, i, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws ifj {
        byte b = this.w;
        int i = this.z;
        wgj wgjVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    hhi hhiVar = wgjVar.d;
                    this.x = true;
                    obj = hhiVar.d(i, this);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                thb thbVar = (thb) obj;
                if (thbVar != null) {
                    return thbVar;
                }
                throw new ifj();
            case 1:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                String strValueOf = String.valueOf(i);
                this.x = true;
                obj = wgjVar.S("tmdb", strValueOf, "person", this);
                if (obj == jc3Var) {
                    return jc3Var;
                }
                Long l = (Long) obj;
                if (l != null) {
                    return String.valueOf(l.longValue());
                }
                return null;
            case 2:
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                zmh zmhVar = wgjVar.c;
                String strD0 = wgjVar.d0();
                this.x = true;
                Object objD = zmhVar.d(i, this, strD0, "release_dates,images");
                return objD == jc3Var ? jc3Var : objD;
            default:
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                zmh zmhVar2 = wgjVar.c;
                String strD1 = wgjVar.d0();
                this.x = true;
                Object objJ = zmhVar2.j(i, this, strD1, "content_ratings,external_ids,images");
                return objJ == jc3Var ? jc3Var : objJ;
        }
    }
}
