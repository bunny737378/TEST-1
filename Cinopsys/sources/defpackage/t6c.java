package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t6c extends ojg implements vt5 {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ z6c B;
    public final /* synthetic */ kv1 C;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ sg5 y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t6c(ja3 ja3Var, boolean z, z6c z6cVar, kv1 kv1Var, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.A = z;
        this.B = z6cVar;
        this.C = kv1Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        sg5 sg5Var = (sg5) obj;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                t6c t6cVar = new t6c(ja3Var, this.A, this.B, this.C, (byte) 0);
                t6cVar.y = sg5Var;
                t6cVar.z = obj2;
                return t6cVar.x(woiVar);
            default:
                t6c t6cVar2 = new t6c(ja3Var, this.A, this.B, this.C, (byte) 1);
                t6cVar2.y = sg5Var;
                t6cVar2.z = obj2;
                return t6cVar2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        int i;
        c83 c83VarD;
        int i2;
        byte b = this.w;
        woi woiVar = woi.a;
        kv1 kv1Var = this.C;
        jc3 jc3Var = jc3.q;
        z6c z6cVar = this.B;
        switch (b) {
            case 0:
                sg5 sg5Var = this.y;
                Object obj2 = this.z;
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    gu3 gu3Var = gu3.a;
                    String string = rn3.t(gu3.N(), gu3.J()).toString();
                    String strI = gu3.I();
                    int iOrdinal = kv1Var.ordinal();
                    if (iOrdinal == 0) {
                        i = 0;
                    } else if (iOrdinal == 1) {
                        i = 1;
                    } else if (iOrdinal == 2) {
                        i = 2;
                    } else {
                        qp3.c();
                    }
                    wu4 wu4Var = z6cVar.d;
                    boolean z2 = this.A;
                    if (zBooleanValue) {
                        wu4Var.getClass();
                        c83VarD = jn4.D(wu4Var.a, new String[]{"episodes", "shows", "show_genre_concat", "media_cache", "hidden_items"}, new nu4(string, strI, z2 ? 1 : 0, i, null, (byte) 0));
                    } else {
                        wu4Var.getClass();
                        c83VarD = jn4.D(wu4Var.a, new String[]{"episodes", "shows", "show_genre_concat", "media_cache", "hidden_items"}, new nu4(string, strI, z2 ? 1 : 0, i, null, (byte) 1));
                    }
                    this.y = null;
                    this.z = null;
                    this.x = true;
                    return ual.y(sg5Var, c83VarD, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                sg5 sg5Var2 = this.y;
                Object obj3 = this.z;
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                    gu3 gu3Var2 = gu3.a;
                    String string2 = rn3.t(gu3.N(), gu3.J()).toString();
                    int iOrdinal2 = kv1Var.ordinal();
                    if (iOrdinal2 == 0) {
                        i2 = 0;
                    } else if (iOrdinal2 == 1) {
                        i2 = 1;
                    } else if (iOrdinal2 == 2) {
                        i2 = 2;
                    } else {
                        qp3.c();
                    }
                    wu4 wu4Var2 = z6cVar.d;
                    boolean z4 = this.A;
                    c83 c83VarU = zBooleanValue2 ? wu4.u(wu4Var2, string2, z4 ? 1 : 0, 0, i2, 4) : wu4.v(wu4Var2, string2, z4 ? 1 : 0, 0, i2, 4);
                    this.y = null;
                    this.z = null;
                    this.x = true;
                    return ual.y(sg5Var2, c83VarU, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
