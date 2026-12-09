package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qzd extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ String B;
    public long w;
    public long x;
    public byte y;
    public final /* synthetic */ wzd z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qzd(wzd wzdVar, int i, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = wzdVar;
        this.A = i;
        this.B = str;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((qzd) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new qzd(this.z, this.A, this.B, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x021f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:? A[PHI: r2 r4
      PHI (r2v5 long) = (r2v4 long), (r2v4 long), (r2v7 long) binds: [B:24:0x0067, B:26:0x0074, B:12:0x0027] A[DONT_GENERATE, DONT_INLINE]
      PHI (r4v4 long) = (r4v3 long), (r4v3 long), (r4v6 long) binds: [B:24:0x0067, B:26:0x0074, B:12:0x0027] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        long j;
        long jA;
        Object value2;
        fy6 fy6Var;
        wzd wzdVar = this.z;
        n5g n5gVar = wzdVar.z;
        byte b = this.y;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        try {
            if (b == 0) {
                d26.N(obj);
                gu3 gu3Var = gu3.a;
                long jA2 = gu3.A();
                w6j w6jVar = wzdVar.k;
                String str = wzdVar.v;
                int i = this.A;
                String str2 = this.B;
                this.w = jA2;
                this.y = (byte) 1;
                w6jVar.getClass();
                Object objQ = w6jVar.Q(this, new Integer(i), str, str2, "WatchedStatusRepository.rewatchSeasonEpisodes");
                if (objQ != jc3Var) {
                    objQ = woiVar;
                }
                if (objQ != jc3Var) {
                    j = jA2;
                }
                return jc3Var;
            }
            if (b == 1) {
                long j2 = this.w;
                d26.N(obj);
                j = j2;
            } else if (b == 2) {
                jA = this.x;
                j = this.w;
                d26.N(obj);
                do {
                    value2 = n5gVar.getValue();
                } while (!n5gVar.i(value2, tyd.a((tyd) value2, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -4097, 536870911)));
                fy6Var = wzdVar.s;
                this.w = j;
                this.x = jA;
                this.y = (byte) 3;
                if (fy6Var.b(this) == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (b != 3) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
            return woiVar;
            gu3 gu3Var2 = gu3.a;
            jA = gu3.A() - j;
            if (jA < 600) {
                this.w = j;
                this.x = jA;
                this.y = (byte) 2;
                if (bf3.p(600 - jA, this) != jc3Var) {
                    do {
                        value2 = n5gVar.getValue();
                    } while (!n5gVar.i(value2, tyd.a((tyd) value2, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -4097, 536870911)));
                    fy6Var = wzdVar.s;
                    this.w = j;
                    this.x = jA;
                    this.y = (byte) 3;
                    if (fy6Var.b(this) == jc3Var) {
                        return woiVar;
                    }
                }
            } else {
                do {
                    value2 = n5gVar.getValue();
                } while (!n5gVar.i(value2, tyd.a((tyd) value2, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -4097, 536870911)));
                fy6Var = wzdVar.s;
                this.w = j;
                this.x = jA;
                this.y = (byte) 3;
                if (fy6Var.b(this) == jc3Var) {
                    return woiVar;
                }
            }
            return jc3Var;
        } catch (Exception e) {
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, tyd.a((tyd) value, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, e.getMessage(), false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -4225, 536870911)));
        }
    }
}
