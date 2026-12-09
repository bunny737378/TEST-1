package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class v6c extends ojg implements vt5 {
    public final /* synthetic */ z6c A;
    public final /* synthetic */ boolean B;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ sg5 y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v6c(ja3 ja3Var, z6c z6cVar, boolean z, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.A = z6cVar;
        this.B = z;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        boolean z = this.B;
        z6c z6cVar = this.A;
        sg5 sg5Var = (sg5) obj;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                v6c v6cVar = new v6c(ja3Var, z6cVar, z, (byte) 0);
                v6cVar.y = sg5Var;
                v6cVar.z = obj2;
                return v6cVar.x(woiVar);
            case 1:
                v6c v6cVar2 = new v6c(ja3Var, z6cVar, z, (byte) 1);
                v6cVar2.y = sg5Var;
                v6cVar2.z = obj2;
                return v6cVar2.x(woiVar);
            default:
                v6c v6cVar3 = new v6c(ja3Var, z6cVar, z, (byte) 2);
                v6cVar3.y = sg5Var;
                v6cVar3.z = obj2;
                return v6cVar3.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        z6c z6cVar = this.A;
        jc3 jc3Var = jc3.q;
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
                gu3 gu3Var = gu3.a;
                String strB = gu3.B();
                ate ateVar = z6cVar.c;
                ateVar.getClass();
                c83 c83VarD = jn4.D(ateVar.a, new String[]{"shows"}, new f7(strB, this.B ? 1 : 0, ja3Var, (byte) 8));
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
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                gu3 gu3Var2 = gu3.a;
                String strB2 = gu3.B();
                ate ateVar2 = z6cVar.c;
                ateVar2.getClass();
                c83 c83VarD2 = jn4.D(ateVar2.a, new String[]{"shows", "show_genre_concat", "media_cache", "hidden_items", "episodes"}, new use((byte) 0, this.B ? 1 : 0, null, strB2, zBooleanValue));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var2, c83VarD2, this) == jc3Var ? jc3Var : woiVar;
            default:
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
                boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
                gu3 gu3Var3 = gu3.a;
                String strB3 = gu3.B();
                ate ateVar3 = z6cVar.c;
                ateVar3.getClass();
                c83 c83VarD3 = jn4.D(ateVar3.a, new String[]{"shows", "show_genre_concat", "media_cache", "hidden_items", "episodes"}, new use((byte) 1, this.B ? 1 : 0, null, strB3, zBooleanValue2));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var3, c83VarD3, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
