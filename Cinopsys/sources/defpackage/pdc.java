package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pdc extends ojg implements vt5 {
    public final /* synthetic */ yec A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ sg5 y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pdc(byte b, ja3 ja3Var, yec yecVar) {
        super(3, ja3Var);
        this.w = b;
        this.A = yecVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        yec yecVar = this.A;
        sg5 sg5Var = (sg5) obj;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                pdc pdcVar = new pdc((byte) 0, ja3Var, yecVar);
                pdcVar.y = sg5Var;
                pdcVar.z = obj2;
                return pdcVar.x(woiVar);
            case 1:
                pdc pdcVar2 = new pdc((byte) 1, ja3Var, yecVar);
                pdcVar2.y = sg5Var;
                pdcVar2.z = obj2;
                return pdcVar2.x(woiVar);
            case 2:
                pdc pdcVar3 = new pdc((byte) 2, ja3Var, yecVar);
                pdcVar3.y = sg5Var;
                pdcVar3.z = obj2;
                return pdcVar3.x(woiVar);
            case 3:
                pdc pdcVar4 = new pdc((byte) 3, ja3Var, yecVar);
                pdcVar4.y = sg5Var;
                pdcVar4.z = obj2;
                return pdcVar4.x(woiVar);
            default:
                pdc pdcVar5 = new pdc((byte) 4, ja3Var, yecVar);
                pdcVar5.y = sg5Var;
                pdcVar5.z = obj2;
                return pdcVar5.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        rg5 ba0Var;
        byte b = this.w;
        byte b2 = 2;
        woi woiVar = woi.a;
        yec yecVar = this.A;
        jc3 jc3Var = jc3.q;
        int i = 1;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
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
                c83 c83VarD = jn4.D(yecVar.C.a, new String[]{"genres", "movies"}, new mu4(2, null, (byte) 17));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var, c83VarD, this) == jc3Var ? jc3Var : woiVar;
            case 1:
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
                c83 c83VarD2 = jn4.D(yecVar.C.a, new String[]{"genres", "shows"}, new mu4(2, null, (byte) 18));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var2, c83VarD2, this) == jc3Var ? jc3Var : woiVar;
            case 2:
                z6c z6cVar = yecVar.c;
                sg5 sg5Var3 = this.y;
                Object obj4 = this.z;
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                if (((wv0) obj4) == wv0.v) {
                    ba0Var = qt.p(new c83(z6cVar.d(true), jn4.D(z6cVar.c.a, new String[]{"hidden_items", "shows", "media_cache"}, new ab4(i, ja3Var, (byte) 21, false)), new wj1(3, ja3Var, b2), (byte) 1), 300L);
                } else {
                    mp4 mp4Var = mp4.q;
                    ba0Var = new ba0(new k3b(mp4Var, mp4Var), (byte) 7);
                }
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var3, ba0Var, this) == jc3Var ? jc3Var : woiVar;
            case 3:
                sg5 sg5Var4 = this.y;
                Object obj5 = this.z;
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                String str = (String) obj5;
                y2j y2jVar = yecVar.B;
                y2jVar.getClass();
                str.getClass();
                c83 c83VarD3 = jn4.D(y2jVar.a, new String[]{"watch_providers"}, new ku4(str, "show", null, (byte) 23));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var4, c83VarD3, this) == jc3Var ? jc3Var : woiVar;
            default:
                sg5 sg5Var5 = this.y;
                Object obj6 = this.z;
                boolean z5 = this.x;
                if (z5) {
                    if (z5) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                String str2 = (String) obj6;
                y2j y2jVar2 = yecVar.B;
                y2jVar2.getClass();
                str2.getClass();
                c83 c83VarD4 = jn4.D(y2jVar2.a, new String[]{"watch_providers"}, new ku4(str2, "movie", null, (byte) 23));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var5, c83VarD4, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
