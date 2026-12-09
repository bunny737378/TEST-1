package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b6i extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ int y;
    public final /* synthetic */ f7i z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b6i(byte b, int i, ja3 ja3Var, f7i f7iVar) {
        super(2, ja3Var);
        this.w = b;
        this.z = f7iVar;
        this.A = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        int iIntValue = ((Number) obj).intValue();
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
        }
        return ((b6i) v(ja3Var, Integer.valueOf(iIntValue))).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        int i = this.A;
        f7i f7iVar = this.z;
        switch (b) {
            case 0:
                b6i b6iVar = new b6i((byte) 0, i, ja3Var, f7iVar);
                b6iVar.y = ((Number) obj).intValue();
                return b6iVar;
            case 1:
                b6i b6iVar2 = new b6i((byte) 1, i, ja3Var, f7iVar);
                b6iVar2.y = ((Number) obj).intValue();
                return b6iVar2;
            case 2:
                b6i b6iVar3 = new b6i((byte) 2, i, ja3Var, f7iVar);
                b6iVar3.y = ((Number) obj).intValue();
                return b6iVar3;
            case 3:
                b6i b6iVar4 = new b6i((byte) 3, i, ja3Var, f7iVar);
                b6iVar4.y = ((Number) obj).intValue();
                return b6iVar4;
            case 4:
                b6i b6iVar5 = new b6i((byte) 4, i, ja3Var, f7iVar);
                b6iVar5.y = ((Number) obj).intValue();
                return b6iVar5;
            case 5:
                b6i b6iVar6 = new b6i((byte) 5, i, ja3Var, f7iVar);
                b6iVar6.y = ((Number) obj).intValue();
                return b6iVar6;
            case 6:
                b6i b6iVar7 = new b6i((byte) 6, i, ja3Var, f7iVar);
                b6iVar7.y = ((Number) obj).intValue();
                return b6iVar7;
            case 7:
                b6i b6iVar8 = new b6i((byte) 7, i, ja3Var, f7iVar);
                b6iVar8.y = ((Number) obj).intValue();
                return b6iVar8;
            case 8:
                b6i b6iVar9 = new b6i((byte) 8, i, ja3Var, f7iVar);
                b6iVar9.y = ((Number) obj).intValue();
                return b6iVar9;
            case 9:
                b6i b6iVar10 = new b6i((byte) 9, i, ja3Var, f7iVar);
                b6iVar10.y = ((Number) obj).intValue();
                return b6iVar10;
            default:
                b6i b6iVar11 = new b6i((byte) 10, i, ja3Var, f7iVar);
                b6iVar11.y = ((Number) obj).intValue();
                return b6iVar11;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        byte b2 = 3;
        byte b3 = 16;
        byte b4 = 14;
        byte b5 = 6;
        byte b6 = 4;
        int i = this.A;
        f7i f7iVar = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                int i2 = this.y;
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
                this.y = i2;
                this.x = true;
                bm2 bm2Var = ydiVar.a;
                Object objE = bm2Var.e(qo6.b, "users/reactions/comments", new sw6(i2, i, (byte) 13), new wdi(bm2Var, (byte) 7), this);
                return objE == jc3Var ? jc3Var : objE;
            case 1:
                int i3 = this.y;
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
                this.x = true;
                bm2 bm2Var2 = ydiVar2.a;
                Object objE2 = bm2Var2.e(qo6.b, "sync/ratings/episodes", new sw6(i3, i, (byte) 10), new wdi(bm2Var2, b2), this);
                return objE2 == jc3Var ? jc3Var : objE2;
            case 2:
                int i4 = this.y;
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
                this.y = i4;
                this.x = true;
                Object objC = ydi.c(ydiVar3, "progress_watched", "season", i4, this.A, this);
                return objC == jc3Var ? jc3Var : objC;
            case 3:
                int i5 = this.y;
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
                this.y = i5;
                this.x = true;
                bm2 bm2Var3 = ydiVar4.a;
                Object objE3 = bm2Var3.e(qo6.b, "users/me/likes/lists", new sw6(i5, i, (byte) 3), new wdi(bm2Var3, (byte) 0), this);
                return objE3 == jc3Var ? jc3Var : objE3;
            case 4:
                int i6 = this.y;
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
                this.y = i6;
                this.x = true;
                bm2 bm2Var4 = ydiVar5.a;
                Object objE4 = bm2Var4.e(qo6.b, "sync/ratings/movies", new sw6(i6, i, (byte) 15), new wdi(bm2Var4, b6), this);
                return objE4 == jc3Var ? jc3Var : objE4;
            case 5:
                int i7 = this.y;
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
                this.y = i7;
                this.x = true;
                bm2 bm2Var5 = ydiVar6.a;
                Object objE5 = bm2Var5.e(qo6.b, "sync/watchlist/movies", new sw6(i7, i, (byte) 16), new wdi(bm2Var5, (byte) 19), this);
                return objE5 == jc3Var ? jc3Var : objE5;
            case 6:
                int i8 = this.y;
                boolean z7 = this.x;
                if (z7) {
                    if (z7) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ydi ydiVar7 = f7iVar.b;
                this.y = i8;
                this.x = true;
                bm2 bm2Var6 = ydiVar7.a;
                Object objE6 = bm2Var6.e(qo6.b, "users/{id}/comments/{comment_type}/{type}", new sw6(i8, i, (byte) 6), new wdi(bm2Var6, b4), this);
                return objE6 == jc3Var ? jc3Var : objE6;
            case 7:
                int i9 = this.y;
                boolean z8 = this.x;
                if (z8) {
                    if (z8) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ydi ydiVar8 = f7iVar.b;
                this.y = i9;
                this.x = true;
                bm2 bm2Var7 = ydiVar8.a;
                Object objE7 = bm2Var7.e(qo6.b, "users/{id}/notes/{type}", new sw6(i9, i, (byte) 14), new wdi(bm2Var7, b3), this);
                return objE7 == jc3Var ? jc3Var : objE7;
            case 8:
                int i10 = this.y;
                boolean z9 = this.x;
                if (z9) {
                    if (z9) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ydi ydiVar9 = f7iVar.b;
                this.y = i10;
                this.x = true;
                bm2 bm2Var8 = ydiVar9.a;
                Object objE8 = bm2Var8.e(qo6.b, "sync/ratings/seasons", new sw6(i10, i, (byte) 5), new wdi(bm2Var8, (byte) 5), this);
                return objE8 == jc3Var ? jc3Var : objE8;
            case 9:
                int i11 = this.y;
                boolean z10 = this.x;
                if (z10) {
                    if (z10) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ydi ydiVar10 = f7iVar.b;
                this.y = i11;
                this.x = true;
                bm2 bm2Var9 = ydiVar10.a;
                Object objE9 = bm2Var9.e(qo6.b, "sync/ratings/shows", new sw6(i11, i, (byte) 12), new wdi(bm2Var9, b5), this);
                return objE9 == jc3Var ? jc3Var : objE9;
            default:
                int i12 = this.y;
                boolean z11 = this.x;
                if (z11) {
                    if (z11) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ydi ydiVar11 = f7iVar.b;
                this.y = i12;
                this.x = true;
                bm2 bm2Var10 = ydiVar11.a;
                Object objE10 = bm2Var10.e(qo6.b, "sync/watchlist/shows", new sw6(i12, i, (byte) 4), new wdi(bm2Var10, (byte) 20), this);
                return objE10 == jc3Var ? jc3Var : objE10;
        }
    }
}
