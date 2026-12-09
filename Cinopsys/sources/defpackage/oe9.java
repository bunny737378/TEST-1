package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oe9 extends ojg implements vt5 {
    public final /* synthetic */ ff9 A;
    public final /* synthetic */ String B;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ sg5 y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oe9(ja3 ja3Var, ff9 ff9Var, String str, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.A = ff9Var;
        this.B = str;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        String str = this.B;
        ff9 ff9Var = this.A;
        sg5 sg5Var = (sg5) obj;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                oe9 oe9Var = new oe9(ja3Var, ff9Var, str, (byte) 0);
                oe9Var.y = sg5Var;
                oe9Var.z = obj2;
                return oe9Var.x(woiVar);
            case 1:
                oe9 oe9Var2 = new oe9(ja3Var, ff9Var, str, (byte) 1);
                oe9Var2.y = sg5Var;
                oe9Var2.z = obj2;
                return oe9Var2.x(woiVar);
            case 2:
                oe9 oe9Var3 = new oe9(ja3Var, ff9Var, str, (byte) 2);
                oe9Var3.y = sg5Var;
                oe9Var3.z = obj2;
                return oe9Var3.x(woiVar);
            case 3:
                oe9 oe9Var4 = new oe9(ja3Var, ff9Var, str, (byte) 3);
                oe9Var4.y = sg5Var;
                oe9Var4.z = obj2;
                return oe9Var4.x(woiVar);
            default:
                oe9 oe9Var5 = new oe9(ja3Var, ff9Var, str, (byte) 4);
                oe9Var5.y = sg5Var;
                oe9Var5.z = obj2;
                return oe9Var5.x(woiVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x023d  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        uh9 uh9Var;
        rg5 ba0Var;
        boolean z;
        boolean z2;
        c83 c83VarD;
        c83 c83VarD2;
        byte b = this.w;
        byte b2 = 0;
        byte b3 = 2;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        ff9 ff9Var = this.A;
        String str = this.B;
        byte b4 = 1;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                sg5 sg5Var = this.y;
                Object obj2 = this.z;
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
                mv9 mv9Var = ff9Var.b;
                mv9Var.getClass();
                str.getClass();
                f42 f42VarB = di5.b(jn4.D(mv9Var.a, new String[]{"movies"}, new yu9(str, mv9Var, ja3Var, b3)), new oe9(ja3Var, ff9Var, str, (byte) 1));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var, f42VarB, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                sg5 sg5Var2 = this.y;
                Object obj3 = this.z;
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
                n0a n0aVar = (n0a) obj3;
                if (n0aVar != null) {
                    ff9Var.getClass();
                    d3j d3jVar = n0aVar.h;
                    boolean z5 = d3jVar == d3j.t;
                    Integer num = n0aVar.i;
                    Double d = n0aVar.j;
                    if (d3jVar == d3j.u) {
                        z = true;
                        z2 = true;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    uh9Var = new uh9(z5, num, z, z2, n0aVar.k, n0aVar.s, d, 48);
                } else {
                    uh9Var = new uh9(false, null, false, false, null, 0, null, 511);
                }
                if (uh9Var.c) {
                    gu3 gu3Var = gu3.a;
                    if (gu3.s(uh9Var.g)) {
                        w1j w1jVar = ff9Var.f;
                        w1jVar.getClass();
                        str.getClass();
                        ba0Var = new my0(jn4.D(w1jVar.a, new String[]{"watch_history"}, new o1j(str, ja3Var, (byte) 11)), uh9Var, (byte) 12);
                    } else {
                        ba0Var = new ba0(uh9Var, (byte) 7);
                    }
                } else {
                    ba0Var = new ba0(uh9Var, (byte) 7);
                }
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var2, ba0Var, this) == jc3Var ? jc3Var : woiVar;
            case 2:
                sg5 sg5Var3 = this.y;
                Object obj4 = this.z;
                boolean z6 = this.x;
                if (z6) {
                    if (z6) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                rg5 rg5VarA0 = leg.a0(di5.b(v8h.a(), new oe9(ja3Var, ff9Var, str, (byte) 3)));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var3, rg5VarA0, this) == jc3Var ? jc3Var : woiVar;
            case 3:
                rud rudVar = ff9Var.d;
                wu4 wu4Var = ff9Var.e;
                sg5 sg5Var4 = this.y;
                Object obj5 = this.z;
                boolean z7 = this.x;
                if (z7) {
                    if (z7) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                gu3 gu3Var2 = gu3.a;
                String strB = gu3.B();
                rudVar.getClass();
                str.getClass();
                c83 c83VarD3 = jn4.D(rudVar.a, new String[]{"seasons"}, new rbc(str, ja3Var, (byte) 19));
                wu4Var.getClass();
                c83 c83VarD4 = jn4.D(wu4Var.a, new String[]{"episodes"}, new ku4(strB, str, ja3Var, b2));
                wu4Var.getClass();
                c83 c83VarD5 = jn4.D(wu4Var.a, new String[]{"episodes"}, new ku4(strB, str, ja3Var, (byte) 3));
                wu4Var.getClass();
                c83 c83VarD6 = jn4.D(wu4Var.a, new String[]{"episodes"}, new n90(str, ja3Var, (byte) 27));
                rudVar.getClass();
                ph5 ph5VarN = bv3.n(c83VarD3, c83VarD4, c83VarD5, c83VarD6, jn4.D(rudVar.a, new String[]{"local_list_items", "seasons"}, new rbc(str, ja3Var, (byte) 20)), new ax4(ja3Var, (byte) 1));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var4, ph5VarN, this) == jc3Var ? jc3Var : woiVar;
            default:
                wu4 wu4Var2 = ff9Var.e;
                sg5 sg5Var5 = this.y;
                Object obj6 = this.z;
                boolean z8 = this.x;
                if (z8) {
                    if (z8) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                boolean zBooleanValue = ((Boolean) obj6).booleanValue();
                gu3 gu3Var3 = gu3.a;
                String strB2 = gu3.B();
                if (zBooleanValue) {
                    wu4Var2.getClass();
                    str.getClass();
                    c83VarD = jn4.D(wu4Var2.a, new String[]{"episodes", "hidden_items"}, new ku4(str, strB2, ja3Var, b3));
                    wu4Var2.getClass();
                    c83VarD2 = jn4.D(wu4Var2.a, new String[]{"episodes", "hidden_items"}, new ku4(strB2, str, ja3Var, (byte) 5));
                } else {
                    wu4Var2.getClass();
                    str.getClass();
                    c83VarD = jn4.D(wu4Var2.a, new String[]{"episodes", "hidden_items"}, new ku4(str, strB2, ja3Var, b4));
                    wu4Var2.getClass();
                    c83VarD2 = jn4.D(wu4Var2.a, new String[]{"episodes", "hidden_items"}, new ku4(strB2, str, ja3Var, (byte) 4));
                }
                ate ateVar = ff9Var.c;
                ateVar.getClass();
                str.getClass();
                ph5 ph5VarP = bv3.p(jn4.D(ateVar.a, new String[]{"shows"}, new sse(str, ja3Var, (byte) 6)), c83VarD, c83VarD2, new ve9(ff9Var, null));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var5, ph5VarP, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
