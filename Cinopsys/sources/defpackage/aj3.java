package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class aj3 extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ nj3 y;
    public final /* synthetic */ fj3 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aj3(nj3 nj3Var, fj3 fj3Var, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = nj3Var;
        this.z = fj3Var;
        this.A = str;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((aj3) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new aj3(this.y, this.z, this.A, ja3Var, (byte) 0);
            default:
                return new aj3(this.y, this.z, this.A, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        n5g n5gVar;
        String str;
        Object objA;
        Object value;
        Object objM;
        Object value2;
        Object value3;
        yj3 yj3Var;
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        fj3 fj3Var = this.z;
        nj3 nj3Var = this.y;
        String str2 = this.A;
        switch (b) {
            case 0:
                n5g n5gVar2 = fj3Var.i;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        objA = obj;
                        n5gVar = n5gVar2;
                        str = str2;
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                wh9 wh9VarK = ry1.K(nj3Var.a);
                nma nmaVar = fj3Var.c;
                String str3 = nj3Var.b;
                String str4 = nj3Var.c;
                String str5 = nj3Var.e;
                Integer numG0 = nj3Var.r;
                if (numG0 == null) {
                    String str6 = nj3Var.d;
                    if (str6 != null) {
                        numG0 = edg.G0(10, str6);
                    } else {
                        numG0 = null;
                    }
                }
                String str7 = nj3Var.f;
                Double d = nj3Var.g;
                String str8 = nj3Var.h;
                String str9 = nj3Var.i;
                Integer num = nj3Var.j;
                String str10 = nj3Var.k;
                Integer num2 = nj3Var.l;
                Integer num3 = numG0;
                Integer num4 = nj3Var.m;
                Integer num5 = nj3Var.n;
                String str11 = nj3Var.o;
                Integer num6 = nj3Var.p;
                String str12 = nj3Var.q;
                this.x = true;
                n5gVar = n5gVar2;
                str = str2;
                objA = nmaVar.a(this.A, wh9VarK, str3, str4, str5, num3, str7, d, str8, num4, num5, str9, num, str10, num2, str11, num6, str12, this);
                if (objA == jc3Var) {
                    return jc3Var;
                }
                qma qmaVar = (qma) objA;
                if (!(qmaVar instanceof pma)) {
                    n5g n5gVar3 = n5gVar;
                    if (!(qmaVar instanceof oma)) {
                        qp3.c();
                        return null;
                    }
                    do {
                        value = n5gVar3.getValue();
                    } while (!n5gVar3.i(value, yj3.a((yj3) value, false, null, null, null, null, false, false, false, false, null, null, ((oma) qmaVar).a, null, false, false, false, false, false, false, false, false, null, null, null, 33550335)));
                    return woiVar;
                }
                while (true) {
                    Object value4 = n5gVar.getValue();
                    yj3 yj3Var2 = (yj3) value4;
                    String str13 = str;
                    n5g n5gVar4 = n5gVar;
                    if (n5gVar4.i(value4, yj3.a(yj3Var2, false, null, null, null, yj3Var2.e.d(str13), false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33554415))) {
                        return woiVar;
                    }
                    str = str13;
                    n5gVar = n5gVar4;
                }
                break;
            default:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        objM = obj;
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                wh9 wh9VarK2 = ry1.K(nj3Var.a);
                nma nmaVar2 = fj3Var.c;
                String str14 = nj3Var.b;
                this.x = true;
                objM = nmaVar2.m(this, wh9VarK2, str2, str14);
                if (objM == jc3Var) {
                    return jc3Var;
                }
                qma qmaVar2 = (qma) objM;
                if (qmaVar2 instanceof pma) {
                    n5g n5gVar5 = fj3Var.i;
                    do {
                        value3 = n5gVar5.getValue();
                        yj3Var = (yj3) value3;
                    } while (!n5gVar5.i(value3, yj3.a(yj3Var, false, null, null, null, yj3Var.e.l(str2), false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33554415)));
                    return woiVar;
                }
                if (!(qmaVar2 instanceof oma)) {
                    qp3.c();
                    return null;
                }
                n5g n5gVar6 = fj3Var.i;
                do {
                    value2 = n5gVar6.getValue();
                } while (!n5gVar6.i(value2, yj3.a((yj3) value2, false, null, null, null, null, false, false, false, false, null, null, ((oma) qmaVar2).a, null, false, false, false, false, false, false, false, false, null, null, null, 33550335)));
                return woiVar;
        }
    }
}
