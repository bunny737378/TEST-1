package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ob2 implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ oyc t;

    public /* synthetic */ ob2(oyc oycVar, byte b) {
        this.q = b;
        this.t = oycVar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0092  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:61:0x0101  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        mb2 mb2Var;
        x6a x6aVar;
        b7h b7hVar;
        d7h d7hVar;
        f7h f7hVar;
        byte b = this.q;
        oyc oycVar = this.t;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof mb2) {
                    mb2Var = (mb2) ja3Var;
                    int i = mb2Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        mb2Var.w = i - Integer.MIN_VALUE;
                    } else {
                        mb2Var = new mb2(this, ja3Var);
                    }
                } else {
                    mb2Var = new mb2(this, ja3Var);
                }
                Object obj = mb2Var.v;
                int i2 = mb2Var.w;
                if (i2 != 0) {
                    if (i2 == 1) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                u91 u91Var = new u91(sg5Var, (byte) 7);
                mb2Var.w = 1;
                oycVar.a(u91Var, mb2Var);
                return jc3Var;
            case 1:
                if (ja3Var instanceof x6a) {
                    x6aVar = (x6a) ja3Var;
                    int i3 = x6aVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        x6aVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        x6aVar = new x6a(this, ja3Var);
                    }
                } else {
                    x6aVar = new x6a(this, ja3Var);
                }
                Object obj2 = x6aVar.v;
                int i4 = x6aVar.w;
                if (i4 != 0) {
                    if (i4 == 1) {
                        d26.N(obj2);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj2);
                kh9 kh9Var = new kh9(sg5Var, (byte) 5);
                x6aVar.w = 1;
                oycVar.a(kh9Var, x6aVar);
                return jc3Var;
            case 2:
                if (ja3Var instanceof b7h) {
                    b7hVar = (b7h) ja3Var;
                    int i5 = b7hVar.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        b7hVar.w = i5 - Integer.MIN_VALUE;
                    } else {
                        b7hVar = new b7h(this, ja3Var);
                    }
                } else {
                    b7hVar = new b7h(this, ja3Var);
                }
                Object obj3 = b7hVar.v;
                int i6 = b7hVar.w;
                if (i6 != 0) {
                    if (i6 == 1) {
                        d26.N(obj3);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj3);
                jig jigVar = new jig(sg5Var, (byte) 18);
                b7hVar.w = 1;
                oycVar.a(jigVar, b7hVar);
                return jc3Var;
            case 3:
                if (ja3Var instanceof d7h) {
                    d7hVar = (d7h) ja3Var;
                    int i7 = d7hVar.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        d7hVar.w = i7 - Integer.MIN_VALUE;
                    } else {
                        d7hVar = new d7h(this, ja3Var);
                    }
                } else {
                    d7hVar = new d7h(this, ja3Var);
                }
                Object obj4 = d7hVar.v;
                int i8 = d7hVar.w;
                if (i8 != 0) {
                    if (i8 == 1) {
                        d26.N(obj4);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj4);
                jig jigVar2 = new jig(sg5Var, (byte) 19);
                d7hVar.w = 1;
                oycVar.a(jigVar2, d7hVar);
                return jc3Var;
            default:
                if (ja3Var instanceof f7h) {
                    f7hVar = (f7h) ja3Var;
                    int i9 = f7hVar.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        f7hVar.w = i9 - Integer.MIN_VALUE;
                    } else {
                        f7hVar = new f7h(this, ja3Var);
                    }
                } else {
                    f7hVar = new f7h(this, ja3Var);
                }
                Object obj5 = f7hVar.v;
                int i10 = f7hVar.w;
                if (i10 != 0) {
                    if (i10 == 1) {
                        d26.N(obj5);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj5);
                jig jigVar3 = new jig(sg5Var, (byte) 20);
                f7hVar.w = 1;
                oycVar.a(jigVar3, f7hVar);
                return jc3Var;
        }
    }
}
