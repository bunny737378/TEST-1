package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f6i extends ojg implements vt5 {
    public final /* synthetic */ f7i A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ int y;
    public /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f6i(f7i f7iVar, ja3 ja3Var, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.A = f7iVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        f7i f7iVar = this.A;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                f6i f6iVar = new f6i(f7iVar, ja3Var, (byte) 0);
                f6iVar.y = iIntValue;
                f6iVar.z = iIntValue2;
                return f6iVar.x(woiVar);
            case 1:
                f6i f6iVar2 = new f6i(f7iVar, ja3Var, (byte) 1);
                f6iVar2.y = iIntValue;
                f6iVar2.z = iIntValue2;
                return f6iVar2.x(woiVar);
            case 2:
                f6i f6iVar3 = new f6i(f7iVar, ja3Var, (byte) 2);
                f6iVar3.y = iIntValue;
                f6iVar3.z = iIntValue2;
                return f6iVar3.x(woiVar);
            case 3:
                f6i f6iVar4 = new f6i(f7iVar, ja3Var, (byte) 3);
                f6iVar4.y = iIntValue;
                f6iVar4.z = iIntValue2;
                return f6iVar4.x(woiVar);
            case 4:
                f6i f6iVar5 = new f6i(f7iVar, ja3Var, (byte) 4);
                f6iVar5.y = iIntValue;
                f6iVar5.z = iIntValue2;
                return f6iVar5.x(woiVar);
            default:
                f6i f6iVar6 = new f6i(f7iVar, ja3Var, (byte) 5);
                f6iVar6.y = iIntValue;
                f6iVar6.z = iIntValue2;
                return f6iVar6.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        f7i f7iVar = this.A;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                int i = this.y;
                int i2 = this.z;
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
                ydi ydiVar = f7iVar.b;
                this.y = i;
                this.z = i2;
                this.x = true;
                bm2 bm2Var = ydiVar.a;
                Object objE = bm2Var.e(qo6.b, "sync/favorites/movies", new sw6(i, i2, (byte) 18), new w9i(bm2Var, (byte) 27), this);
                return objE == jc3Var ? jc3Var : objE;
            case 1:
                int i3 = this.y;
                int i4 = this.z;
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
                ydi ydiVar2 = f7iVar.b;
                this.y = i3;
                this.z = i4;
                this.x = true;
                bm2 bm2Var2 = ydiVar2.a;
                Object objE2 = bm2Var2.e(qo6.b, "sync/favorites/shows", new sw6(i3, i4, (byte) 17), new w9i(bm2Var2, (byte) 28), this);
                return objE2 == jc3Var ? jc3Var : objE2;
            case 2:
                int i5 = this.y;
                int i6 = this.z;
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
                ydi ydiVar3 = f7iVar.b;
                this.y = i5;
                this.z = i6;
                this.x = true;
                bm2 bm2Var3 = ydiVar3.a;
                Object objE3 = bm2Var3.e(qo6.b, "sync/collection/movies", new sw6(i5, i6, (byte) 8), new w9i(bm2Var3, (byte) 24), this);
                return objE3 == jc3Var ? jc3Var : objE3;
            case 3:
                int i7 = this.y;
                int i8 = this.z;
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
                ydi ydiVar4 = f7iVar.b;
                this.y = i7;
                this.z = i8;
                this.x = true;
                bm2 bm2Var4 = ydiVar4.a;
                Object objE4 = bm2Var4.e(qo6.b, "sync/watched/movies", new sw6(i7, i8, (byte) 9), new wdi(bm2Var4, (byte) 17), this);
                return objE4 == jc3Var ? jc3Var : objE4;
            case 4:
                int i9 = this.y;
                int i10 = this.z;
                boolean z5 = this.x;
                if (z5) {
                    if (z5) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ydi ydiVar5 = f7iVar.b;
                this.y = i9;
                this.z = i10;
                this.x = true;
                bm2 bm2Var5 = ydiVar5.a;
                Object objE5 = bm2Var5.e(qo6.b, "sync/collection/shows", new sw6(i9, i10, (byte) 11), new w9i(bm2Var5, (byte) 25), this);
                return objE5 == jc3Var ? jc3Var : objE5;
            default:
                int i11 = this.y;
                int i12 = this.z;
                boolean z6 = this.x;
                if (z6) {
                    if (z6) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ydi ydiVar6 = f7iVar.b;
                this.y = i11;
                this.z = i12;
                this.x = true;
                bm2 bm2Var6 = ydiVar6.a;
                Object objE6 = bm2Var6.e(qo6.b, "sync/watched/shows", new sw6(i11, i12, (byte) 7), new wdi(bm2Var6, (byte) 18), this);
                return objE6 == jc3Var ? jc3Var : objE6;
        }
    }
}
